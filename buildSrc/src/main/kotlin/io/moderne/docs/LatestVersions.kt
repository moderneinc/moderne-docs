package io.moderne.docs

import java.time.LocalDate

/// Where a module's recipes install from, named after the `mod config recipes` subcommand that installs them.
enum class Ecosystem(val cli: String, val title: String) {
    Maven("jar", "Maven"),
    Pip("pip", "PyPI"),
    Npm("npm", "npm"),
    NuGet("nuget", "NuGet"),
    Go("go", "Go");

    fun pinned(packageName: String, version: String) = when (this) {
        Maven -> "$packageName:$version"
        Pip -> "$packageName==$version"
        Npm, NuGet -> "$packageName@$version"
        Go -> "$packageName@v$version"
    }

    fun latest(packageName: String) = if (this == Maven) "$packageName:LATEST" else packageName

    /// The Code Genome Project page listing every version of a package, which anyone can browse.
    fun listing(module: Module, packageName: String): String? = when (this) {
        Maven -> "${PackageRegistries.CODEGENOME}/maven/${module.groupId.replace('.', '/')}/${module.artifactId}/"
        Pip -> "${PackageRegistries.CODEGENOME}/pypi/$packageName/"
        Npm -> "${PackageRegistries.CODEGENOME}/npm/$packageName/"
        NuGet -> "${PackageRegistries.CODEGENOME}/nuget/${packageName.lowercase()}/"
        Go -> null
    }
}

data class Module(
    val groupId: String,
    val artifactId: String,
    val version: String,
    val license: License,
    /// The public GitHub repository the module is built from, or empty when there is none or it is private.
    val repository: String,
    val ecosystem: Ecosystem = Ecosystem.Maven,
    /// The name the module installs by, which differs from its coordinates for modules with no Maven artifact.
    val packageName: String = "$groupId:$artifactId",
    val released: LocalDate? = null,
) {
    val coordinates get() = "$groupId:$artifactId"

    val versionToken get() = "{{VERSION_${groupId}_$artifactId}}".uppercase().replace('-', '_').replace('.', '_')

    companion object {
        fun of(pom: Pom) = Module(pom.groupId, pom.artifactId, pom.version, pom.license, pom.repository)
    }
}

class LatestVersions(
    val rewriteBom: Module,
    val mavenPlugin: Module,
    val gradlePlugin: Module,
    val rewriteRecipeBom: Module,
    val moderneRecipeBom: Module,
    modules: Collection<Module>,
) {
    val modules = modules.sortedWith(compareBy(Module::groupId, Module::artifactId))

    /// A name to install a module's recipes by from one ecosystem.
    private class Package(val module: Module, val ecosystem: Ecosystem, val name: String)

    private val packages = this.modules
        .flatMap { module ->
            if (module.ecosystem != Ecosystem.Maven) {
                listOf(Package(module, module.ecosystem, module.packageName))
            } else {
                listOfNotNull(
                    Package(module, Ecosystem.Maven, module.coordinates),
                    PIP_PACKAGES[module.artifactId]?.let { Package(module, Ecosystem.Pip, it) },
                    NPM_PACKAGES[module.artifactId]?.let { Package(module, Ecosystem.Npm, it) },
                )
            }
        }
        // By group first, so `org.openrewrite:` sorts ahead of `org.openrewrite.recipe:`.
        .sortedWith(compareBy({ it.ecosystem }, { it.name.substringBefore(':') }, { it.name }))

    private val installs = packages.filter { it.module.artifactId !in VERSION_ONLY_MODULES }

    fun javascript(): String = buildString {
        appendLine("const latestVersions = {")
        appendLine("  \"{{VERSION_REWRITE_RECIPE_BOM}}\": \"${rewriteRecipeBom.version}\",")
        appendLine("  \"{{VERSION_REWRITE_GRADLE_PLUGIN}}\": \"${gradlePlugin.version}\",")
        appendLine("  \"{{VERSION_REWRITE_MAVEN_PLUGIN}}\": \"${mavenPlugin.version}\",")
        for (module in modules) {
            appendLine("  \"${module.versionToken}\": \"${module.version}\",")
        }
        appendLine("};")
        appendLine("export default latestVersions;")
    }

    fun markdown(): String = buildString {
        append(HEADER)
        for (module in listOf(rewriteBom, mavenPlugin, gradlePlugin, rewriteRecipeBom, moderneRecipeBom)) {
            appendLine(row(module, Ecosystem.Maven, module.packageName, bold = true))
        }
        append(RECIPE_MODULES)
        for ((ecosystem, rows) in packages.groupBy(Package::ecosystem)) {
            appendLine()
            appendLine("### ${ecosystem.title}")
            appendLine()
            appendLine("| Package | Version | Released | License |")
            appendLine("| ------- | ------- | -------- | ------- |")
            for (pkg in rows) {
                appendLine(row(pkg.module, pkg.ecosystem, pkg.name))
            }
        }
        append(CLI_INSTALLATION)
        appendLine(installCommands { install -> install.ecosystem.pinned(install.name, install.module.versionToken) })
        append(LATEST_CLI_INSTALLATION)
        appendLine(installCommands { install -> install.ecosystem.latest(install.name) })
        append(MODERNE_INSTALLATION)
        append(installMutations())
        append(MARKETPLACE_SYNC)
    }

    /// Links to the GitHub repository and release when its source is public, or else to the Code Genome Project listing.
    private fun row(module: Module, ecosystem: Ecosystem, name: String, bold: Boolean = false): String {
        val (nameUrl, versionUrl) = if (module.repository.isNotEmpty()) {
            module.repository to "${module.repository}/releases/tag/v${module.version}"
        } else {
            ecosystem.listing(module, name)?.let { it to "$it${module.version}/" } ?: (null to null)
        }
        val emphasis = if (bold) "**" else ""
        val label = "$emphasis$name$emphasis"
        val linked = if (nameUrl == null) label else "[$label]($nameUrl)"
        val version = if (versionUrl == null) module.version else "[${module.version}]($versionUrl)"
        return "| $linked | $emphasis$version$emphasis | ${module.released ?: ""} | ${module.license.markdown()} |"
    }

    private fun installCommands(packageReference: (Package) -> String): String =
        installs.groupBy(Package::ecosystem).entries.joinToString("\n") { (ecosystem, packages) ->
            "mod config recipes ${ecosystem.cli} install ${packages.joinToString(" ", transform = packageReference)}"
        }

    private fun installMutations(): String = installs.map(Package::module).distinct().joinToString("") { module ->
        val alias = "load_${module.groupId}_${module.artifactId}".replace('-', '_').replace('.', '_')
        val bundle = when (module.ecosystem) {
            Ecosystem.Maven ->
                "maven: { groupId: \"${module.groupId}\", artifactId: \"${module.artifactId}\", version: \"LATEST\" }"
            Ecosystem.Pip -> "pip: { packageName: \"${module.packageName}\" }"
            Ecosystem.Npm -> "npm: { packageName: \"${module.packageName}\", version: \"latest\" }"
            // `*-*` is the NuGet floating version for the newest package, prereleases included.
            Ecosystem.NuGet -> "nuget: { packageName: \"${module.packageName}\", version: \"*-*\" }"
            Ecosystem.Go -> "go: { packageName: \"${module.packageName}\" }"
        }
        "  $alias: installRecipesUniversal(bundle: { $bundle }) {\n    id\n  }\n"
    }

    companion object {
        /// Modules listed for their version alone, as they ship no recipes to install.
        val VERSION_ONLY_MODULES = setOf(
            "rewrite-polyglot",
            "rewrite-templating",
            // Its Maven artifact is empty, and its Go module is in a private repository the Go module proxy cannot fetch.
            "recipes-go-security",
        )

        val PIP_PACKAGES = mapOf(
            "rewrite-python" to "openrewrite",
            "rewrite-migrate-python" to "openrewrite-migrate-python",
        )

        val NPM_PACKAGES = mapOf(
            "rewrite-javascript" to "@openrewrite/rewrite",
            "rewrite-nodejs" to "@openrewrite/recipes-nodejs",
            "rewrite-angular" to "@openrewrite/recipes-angular",
            "rewrite-react" to "@openrewrite/recipes-react",
        )
    }
}
