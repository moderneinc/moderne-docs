package io.moderne.docs

import java.time.LocalDate

/// Where a module's recipes install from, named after the `mod config recipes` subcommand that installs them.
enum class Ecosystem(val cli: String, val title: String, val catalog: String) {
    Maven("jar", "Maven", "maven"),
    Pip("pip", "PyPI", "pip"),
    Npm("npm", "npm", "npm"),
    NuGet("nuget", "NuGet", "nuget"),
    Go("go", "Go", "go");

    fun pinned(packageName: String, version: String) = when (this) {
        Maven -> "$packageName:$version"
        Pip -> "$packageName==$version"
        Npm, NuGet -> "$packageName@$version"
        Go -> "$packageName@v$version"
    }

    fun latest(packageName: String) = if (this == Maven) "$packageName:LATEST" else packageName

    /// The Code Genome Project page listing every version of a package, which anyone can browse.
    fun listing(module: Module): String? = when (this) {
        Maven -> "${PackageRegistries.CODEGENOME}/maven/${module.groupId.replace('.', '/')}/${module.artifactId}/"
        Pip -> "${PackageRegistries.CODEGENOME}/pypi/${module.packageName}/"
        Npm -> "${PackageRegistries.CODEGENOME}/npm/${module.packageName}/"
        NuGet -> "${PackageRegistries.CODEGENOME}/nuget/${module.packageName.lowercase()}/"
        Go -> null
    }

    companion object {
        fun ofCatalog(name: String): Ecosystem? = entries.firstOrNull { it.catalog == name }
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

    val versionToken get() = "{{${identifier("VERSION")}}}"

    /// A name made of word characters only, as the docs site recognizes `{{VERSION_...}}` tokens by `\w+`.
    fun identifier(prefix: String) = "${prefix}_${groupId}_$artifactId".uppercase().replace(Regex("[^A-Z0-9]+"), "_")

    companion object {
        fun of(pom: Pom) = Module(pom.groupId, pom.artifactId, pom.version, pom.license, pom.repository)

        /// A package with no Maven coordinates, named by its ecosystem and package name instead.
        fun of(ecosystem: Ecosystem, packageName: String, version: String, license: License, repository: String, released: LocalDate?) =
            Module(ecosystem.catalog, packageName, version, license, repository, ecosystem, packageName, released)
    }
}

class LatestVersions(
    val rewriteBom: Module,
    val mavenPlugin: Module,
    val gradlePlugin: Module,
    val rewriteRecipeBom: Module,
    val moderneRecipeBom: Module,
    val rewriteTemplating: Module,
    modules: Collection<Module>,
) {
    private val headlines = listOf(rewriteBom, mavenPlugin, gradlePlugin, rewriteRecipeBom, moderneRecipeBom, rewriteTemplating)

    // By group first, so `org.openrewrite:` sorts ahead of `org.openrewrite.recipe:`.
    val modules = modules.sortedWith(compareBy({ it.ecosystem }, { it.packageName.substringBefore(':') }, { it.packageName }))

    fun javascript(): String = buildString {
        appendLine("const latestVersions = {")
        appendLine("  \"{{VERSION_REWRITE_RECIPE_BOM}}\": \"${rewriteRecipeBom.version}\",")
        appendLine("  \"{{VERSION_REWRITE_GRADLE_PLUGIN}}\": \"${gradlePlugin.version}\",")
        appendLine("  \"{{VERSION_REWRITE_MAVEN_PLUGIN}}\": \"${mavenPlugin.version}\",")
        for (module in headlines + modules) {
            appendLine("  \"${module.versionToken}\": \"${module.version}\",")
        }
        appendLine("};")
        appendLine("export default latestVersions;")
    }

    fun markdown(): String = buildString {
        append(HEADER)
        for (module in headlines) {
            appendLine(row(module, bold = true))
        }
        append(RECIPE_MODULES)
        for ((ecosystem, rows) in modules.groupBy(Module::ecosystem)) {
            appendLine()
            appendLine("### ${ecosystem.title}")
            appendLine()
            appendLine("| Package | Version | Released | License |")
            appendLine("| ------- | ------- | -------- | ------- |")
            for (module in rows) {
                appendLine(row(module))
            }
        }
        append(CLI_INSTALLATION)
        appendLine(installCommands { it.ecosystem.pinned(it.packageName, it.versionToken) })
        append(LATEST_CLI_INSTALLATION)
        appendLine(installCommands { it.ecosystem.latest(it.packageName) })
        append(MODERNE_INSTALLATION)
        append(installMutations())
        append(MARKETPLACE_SYNC)
    }

    /// Links to the GitHub repository and release when its source is public, or else to the Code Genome Project listing.
    private fun row(module: Module, bold: Boolean = false): String {
        val (nameUrl, versionUrl) = if (module.repository.isNotEmpty()) {
            module.repository to "${module.repository}/releases/tag/v${module.version}"
        } else {
            module.ecosystem.listing(module)?.let { it to "$it${module.version}/" } ?: (null to null)
        }
        val emphasis = if (bold) "**" else ""
        val label = "$emphasis${module.packageName}$emphasis"
        val linked = if (nameUrl == null) label else "[$label]($nameUrl)"
        val version = if (versionUrl == null) module.version else "[${module.version}]($versionUrl)"
        return "| $linked | $emphasis$version$emphasis | ${module.released ?: ""} | ${module.license.markdown()} |"
    }

    private fun installCommands(packageReference: (Module) -> String): String =
        modules.groupBy(Module::ecosystem).entries.joinToString("\n") { (ecosystem, packages) ->
            "mod config recipes ${ecosystem.cli} install ${packages.joinToString(" ", transform = packageReference)}"
        }

    private fun installMutations(): String = modules.joinToString("") { module ->
        val alias = module.identifier("load").lowercase()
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
}
