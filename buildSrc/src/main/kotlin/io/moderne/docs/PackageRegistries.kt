package io.moderne.docs

/// Resolves the recipe modules published to npm, NuGet, PyPI or as Go modules alone, which have no Maven artifact
/// with their recipes to resolve a version from.
class PackageRegistries(codegenomeUsername: String, codegenomePassword: String) {
    private enum class Registry(val ecosystem: Ecosystem) {
        CodeGenomeNpm(Ecosystem.Npm),
        CodeGenomeNuGet(Ecosystem.NuGet),
        CodeGenomePip(Ecosystem.Pip),
        Go(Ecosystem.Go),
    }

    private class Package(val groupId: String, val artifactId: String, val name: String, val repository: String, val registry: Registry)

    private val codegenomeAuthorization = basicAuthorization(codegenomeUsername, codegenomePassword)

    fun modules(warn: (String) -> Unit): List<Module> = PACKAGES.mapNotNull { pkg ->
        runCatching { latestVersion(pkg) }
            .onFailure { warn("Could not resolve the latest version of ${pkg.name}: ${it.message}") }
            .getOrNull()
            ?.let { Module(pkg.groupId, pkg.artifactId, it, License.Proprietary, pkg.repository, pkg.registry.ecosystem, pkg.name) }
    }

    private fun latestVersion(pkg: Package): String? = when (pkg.registry) {
        // moderneinc/recipes-javascript stopped publishing to registry.npmjs.org at 0.1.2.
        Registry.CodeGenomeNpm ->
            (codegenomeJson("npm/${pkg.name}")["dist-tags"] as Map<*, *>)["latest"] as String?
        // The Code Genome Project replaces nuget.org as the registry these are published to.
        Registry.CodeGenomeNuGet ->
            (codegenomeJson("nuget/v3/flatcontainer/${pkg.name.lowercase()}/index.json")["versions"] as List<*>)
                .map { it as String }
                .lastOrNull { '-' !in it }
        Registry.CodeGenomePip ->
            (codegenomeJson("pypi/simple/${pkg.name}/", mapOf("Accept" to "application/vnd.pypi.simple.v1+json"))["files"] as List<*>)
                .mapNotNull { FINAL_PIP_RELEASE.find((it as Map<*, *>)["filename"] as String)?.groupValues?.get(1) }
                .maxWithOrNull(VERSION_ORDER)
        Registry.Go -> {
            val escaped = pkg.name.replace(Regex("[A-Z]")) { "!" + it.value.lowercase() }
            (json("https://proxy.golang.org/$escaped/@latest")["Version"] as String).removePrefix("v").takeIf { '-' !in it }
        }
    }

    private fun codegenomeJson(path: String, headers: Map<String, String> = emptyMap()) =
        json("https://artifacts.codegenomeproject.org/$path", headers + ("Authorization" to codegenomeAuthorization))

    private fun json(url: String, headers: Map<String, String> = emptyMap()) = httpGetJson(url, headers) as Map<*, *>

    private companion object {
        const val RECIPES_JAVASCRIPT = "https://github.com/moderneinc/recipes-javascript"
        const val RECIPES_CSHARP = "https://github.com/moderneinc/recipes-csharp"

        /// A wheel or sdist file name with a final release version, leaving out dev, pre and post releases.
        val FINAL_PIP_RELEASE = Regex("^[^-]+-(\\d+(?:\\.\\d+)*)(?:-.+\\.whl|\\.tar\\.gz)$")

        val VERSION_ORDER = Comparator<String> { a, b ->
            val left = a.split('.').map(String::toInt)
            val right = b.split('.').map(String::toInt)
            left.zip(right).map { (l, r) -> l.compareTo(r) }.firstOrNull { it != 0 } ?: left.size.compareTo(right.size)
        }

        val RECIPES_JAVASCRIPT_PACKAGES = listOf(
            "code-quality", "date-libraries", "esm", "express", "fastify", "lodash", "nodejs", "playwright", "primeng", "testing",
            "typescript", "ui5",
        )

        val PACKAGES = RECIPES_JAVASCRIPT_PACKAGES.map {
            Package("io.moderne.recipe", "recipes-javascript-$it", "@moderneinc/recipes-$it", RECIPES_JAVASCRIPT, Registry.CodeGenomeNpm)
        } + listOf(
            Package("io.moderne.recipe", "recipes-code-quality", "OpenRewrite.Recipes.CSharp.CodeQuality", RECIPES_CSHARP, Registry.CodeGenomeNuGet),
            Package("io.moderne.recipe", "recipes-migrate-dotnet", "OpenRewrite.Recipes.CSharp.Migration.Dotnet", RECIPES_CSHARP, Registry.CodeGenomeNuGet),
            Package("io.moderne.recipe", "recipes-tunit", "OpenRewrite.Recipes.CSharp.Migration.TUnit", RECIPES_CSHARP, Registry.CodeGenomeNuGet),
            Package("io.moderne.recipe", "recipes-csharp-core", "OpenRewrite.Recipes.CSharp.Core", RECIPES_CSHARP, Registry.CodeGenomeNuGet),
            Package("org.openrewrite.recipe", "recipes-go", "github.com/moderneinc/recipes-go", "https://github.com/moderneinc/recipes-go", Registry.Go),
            // moderne-recipe-bom manages a Maven artifact for each of these too, but it ships no recipes.
            Package("io.moderne.recipe", "recipes-csharp-security", "OpenRewrite.Recipes.CSharp.Security", "https://github.com/moderneinc/recipes-csharp-security", Registry.CodeGenomeNuGet),
            Package("io.moderne.recipe", "recipes-javascript-security", "@openrewrite/recipes-javascript-security", "https://github.com/moderneinc/recipes-javascript-security", Registry.CodeGenomeNpm),
            Package("io.moderne.recipe", "recipes-python-security", "openrewrite-python-security", "https://github.com/moderneinc/recipes-python-security", Registry.CodeGenomePip),
            // Versioned apart from io.moderne.recipe:rewrite-static-analysis, which is built from the same repository.
            Package("io.moderne.recipe", "rewrite-static-analysis-python", "openrewrite-static-analysis", "https://github.com/moderneinc/rewrite-static-analysis", Registry.CodeGenomePip),
        )
    }
}
