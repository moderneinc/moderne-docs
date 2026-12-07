package io.moderne.docs

import java.time.LocalDate
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.util.zip.ZipInputStream

/// Resolves the recipe modules published to npm, NuGet, PyPI or as Go modules alone, which have no Maven artifact
/// with their recipes to resolve a version from, and the day each module was released.
class PackageRegistries(codegenomeUsername: String, codegenomePassword: String) {
    private enum class Registry(val ecosystem: Ecosystem) {
        CodeGenomeNpm(Ecosystem.Npm),
        CodeGenomeNuGet(Ecosystem.NuGet),
        Go(Ecosystem.Go),
    }

    private class Package(val groupId: String, val artifactId: String, val name: String, val repository: String, val registry: Registry)

    private class Release(val version: String, val date: LocalDate?)

    private val codegenomeAuthorization = basicAuthorization(codegenomeUsername, codegenomePassword)

    fun modules(warn: (String) -> Unit): List<Module> = PACKAGES.mapNotNull { pkg ->
        runCatching { latestRelease(pkg, warn) }
            .onFailure { warn("Could not resolve the latest version of ${pkg.name}: ${it.message}") }
            .getOrNull()
            ?.let { Module(pkg.groupId, pkg.artifactId, it.version, License.Proprietary, pkg.repository, pkg.registry.ecosystem, pkg.name, it.date) }
    } + pypiModules(warn)

    /// The day [module]'s Maven artifact was published to the Code Genome Project, or `null` when that is unknown.
    fun mavenReleaseDate(module: Module, warn: (String) -> Unit): LocalDate? {
        val path = "${module.groupId.replace('.', '/')}/${module.artifactId}/${module.version}/${module.artifactId}-${module.version}.pom"
        return releaseDate("$CODEGENOME/maven/$path", module.coordinates, warn)
    }

    private fun latestRelease(pkg: Package, warn: (String) -> Unit): Release? = when (pkg.registry) {
        // moderneinc/recipes-javascript stopped publishing to registry.npmjs.org at 0.1.2.
        Registry.CodeGenomeNpm -> {
            val packument = codegenomeJson("npm/${pkg.name}")
            ((packument["dist-tags"] as Map<*, *>)["latest"] as String?)?.let { version ->
                val dist = ((packument["versions"] as Map<*, *>)[version] as Map<*, *>)["dist"] as Map<*, *>
                Release(version, releaseDate(dist["tarball"] as String, pkg.name, warn))
            }
        }
        // The Code Genome Project replaces nuget.org as the registry these are published to.
        Registry.CodeGenomeNuGet -> {
            val id = pkg.name.lowercase()
            (codegenomeJson("nuget/v3/flatcontainer/$id/index.json")["versions"] as List<*>)
                .map { it as String }
                .lastOrNull { '-' !in it }
                ?.let { Release(it, releaseDate("$CODEGENOME/nuget/v3/flatcontainer/$id/$it/$id.$it.nupkg", pkg.name, warn)) }
        }
        Registry.Go -> {
            val escaped = pkg.name.replace(Regex("[A-Z]")) { "!" + it.value.lowercase() }
            val latest = json("https://proxy.golang.org/$escaped/@latest")
            (latest["Version"] as String).removePrefix("v").takeIf { '-' !in it }?.let {
                Release(it, OffsetDateTime.parse(latest["Time"] as String).withOffsetSameInstant(ZoneOffset.UTC).toLocalDate())
            }
        }
    }

    private fun releaseDate(url: String, name: String, warn: (String) -> Unit): LocalDate? =
        runCatching { httpLastModified(url, if (url.startsWith(CODEGENOME)) mapOf("Authorization" to codegenomeAuthorization) else emptyMap()) }
            .onFailure { warn("Could not resolve the release date of $name: ${it.message}") }
            .getOrNull()

    /// Every project the Code Genome Project hosts on PyPI, except those installed alongside their Maven artifact.
    private fun pypiModules(warn: (String) -> Unit): List<Module> =
        runCatching { (pypiJson("")["projects"] as List<*>).map { (it as Map<*, *>)["name"] as String } }
            .onFailure { warn("Could not list the PyPI projects: ${it.message}") }
            .getOrDefault(emptyList())
            .filterNot { it in LatestVersions.PIP_PACKAGES.values || it in PYPI_NON_RECIPE_PROJECTS }
            .mapNotNull { project ->
                runCatching { pypiModule(project, warn) }
                    .onFailure { warn("Could not resolve the latest version of $project: ${it.message}") }
                    .getOrNull()
            }

    private fun pypiModule(project: String, warn: (String) -> Unit): Module? {
        val (version, wheelPath) = (pypiJson("$project/")["files"] as List<*>)
            .map { it as Map<*, *> }
            .mapNotNull { file -> FINAL_WHEEL.find(file["filename"] as String)?.let { it.groupValues[1] to file["url"] as String } }
            .maxWithOrNull(compareBy(VERSION_ORDER) { it.first })
            ?: return null
        val metadata = WheelMetadata.parse(wheelMetadata("$CODEGENOME$wheelPath"))
        val released = releaseDate("$CODEGENOME$wheelPath", project, warn)
        return Module("pypi", project, version, metadata.license, metadata.repository, Ecosystem.Pip, project, released)
    }

    private fun wheelMetadata(url: String): String {
        val response = httpGetStream(url, mapOf("Authorization" to codegenomeAuthorization))
        check(response.statusCode() == 200) { "GET $url returned ${response.statusCode()}" }
        ZipInputStream(response.body()).use { wheel ->
            generateSequence { wheel.nextEntry }.forEach { entry ->
                if (entry.name.endsWith(".dist-info/METADATA")) return wheel.readAllBytes().toString(Charsets.UTF_8)
            }
        }
        error("$url has no METADATA")
    }

    private fun pypiJson(path: String) =
        codegenomeJson("pypi/simple/$path", mapOf("Accept" to "application/vnd.pypi.simple.v1+json"))

    private fun codegenomeJson(path: String, headers: Map<String, String> = emptyMap()) =
        json("$CODEGENOME/$path", headers + ("Authorization" to codegenomeAuthorization))

    private fun json(url: String, headers: Map<String, String> = emptyMap()) = httpGetJson(url, headers) as Map<*, *>

    internal companion object {
        const val CODEGENOME = "https://artifacts.codegenomeproject.org"
        const val RECIPES_JAVASCRIPT = "https://github.com/moderneinc/recipes-javascript"
        const val RECIPES_CSHARP = "https://github.com/moderneinc/recipes-csharp"

        val PYPI_NON_RECIPE_PROJECTS = setOf("moderne-visualizations-misc")

        /// A wheel file name with a final release version, leaving out dev, pre and post releases.
        val FINAL_WHEEL = Regex("^[^-]+-(\\d+(?:\\.\\d+)*)-.+\\.whl$")

        val VERSION_ORDER = Comparator<String> { a, b ->
            val left = a.split('.').map(String::toInt)
            val right = b.split('.').map(String::toInt)
            left.zip(right).map { (l, r) -> l.compareTo(r) }.firstOrNull { it != 0 } ?: left.size.compareTo(right.size)
        }

        val RECIPES_JAVASCRIPT_PACKAGES = listOf(
            "code-quality", "date-libraries", "esm", "express", "fastify", "lodash", "nodejs", "playwright", "primeng", "testing",
            "typescript", "ui5",
        )

        private val PACKAGES = RECIPES_JAVASCRIPT_PACKAGES.map {
            Package("io.moderne.recipe", "recipes-javascript-$it", "@moderneinc/recipes-$it", RECIPES_JAVASCRIPT, Registry.CodeGenomeNpm)
        } + listOf(
            Package("io.moderne.recipe", "recipes-code-quality", "OpenRewrite.Recipes.CSharp.CodeQuality", RECIPES_CSHARP, Registry.CodeGenomeNuGet),
            Package("io.moderne.recipe", "recipes-migrate-dotnet", "OpenRewrite.Recipes.CSharp.Migration.Dotnet", RECIPES_CSHARP, Registry.CodeGenomeNuGet),
            Package("io.moderne.recipe", "recipes-tunit", "OpenRewrite.Recipes.CSharp.Migration.TUnit", RECIPES_CSHARP, Registry.CodeGenomeNuGet),
            Package("io.moderne.recipe", "recipes-csharp-core", "OpenRewrite.Recipes.CSharp.Core", RECIPES_CSHARP, Registry.CodeGenomeNuGet),
            Package("org.openrewrite.recipe", "recipes-go", "github.com/moderneinc/recipes-go", "https://github.com/moderneinc/recipes-go", Registry.Go),
            Package("io.moderne.recipe", "recipes-csharp-security", "OpenRewrite.Recipes.CSharp.Security", "https://github.com/moderneinc/recipes-csharp-security", Registry.CodeGenomeNuGet),
            Package("io.moderne.recipe", "recipes-javascript-security", "@openrewrite/recipes-javascript-security", "https://github.com/moderneinc/recipes-javascript-security", Registry.CodeGenomeNpm),
        )
    }
}

/// The license and GitHub repository a wheel's `METADATA` file declares.
internal class WheelMetadata(val license: License, val repository: String) {
    companion object {
        fun parse(metadata: String): WheelMetadata {
            val headers = metadata.lineSequence().takeWhile(String::isNotBlank)
                .mapNotNull { line -> line.split(": ", limit = 2).takeIf { it.size == 2 }?.let { it[0] to it[1].trim() } }
                .toList()
            val license = headers.firstOrNull { it.first == "License-Expression" || it.first == "License" }?.second
            val repository = headers.filter { it.first == "Project-URL" || it.first == "Home-page" }
                .firstNotNullOfOrNull { Pom.GITHUB_REPOSITORY.find(it.second)?.value }
            return WheelMetadata(License.named(license), repository.orEmpty())
        }
    }
}
