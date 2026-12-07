package io.moderne.docs

import java.time.LocalDate
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.entry as mapEntry
import org.junit.jupiter.api.Test

class LatestVersionsTest {
    private val rewrite = "https://github.com/openrewrite/rewrite"
    private val recipesCsharp = "https://github.com/moderneinc/recipes-csharp"
    private val codegenome = PackageRegistries.CODEGENOME
    private val released = LocalDate.of(2026, 12, 7)
    private val latestVersions = LatestVersions(
        rewriteBom = Module("org.openrewrite", "rewrite-bom", "8.95.0", License.Apache2, rewrite, released = released),
        mavenPlugin = Module("org.openrewrite.maven", "rewrite-maven-plugin", "6.52.0", License.Apache2, "https://github.com/openrewrite/rewrite-maven-plugin", packageName = "org.openrewrite:rewrite-maven-plugin"),
        gradlePlugin = Module("org.openrewrite", "plugin", "7.44.1", License.Apache2, "https://github.com/openrewrite/rewrite-gradle-plugin", packageName = "org.openrewrite:rewrite-gradle-plugin"),
        rewriteRecipeBom = Module("org.openrewrite.recipe", "rewrite-recipe-bom", "3.43.0", License.Apache2, "https://github.com/openrewrite/rewrite-recipe-bom"),
        moderneRecipeBom = Module("io.moderne.recipe", "moderne-recipe-bom", "0.48.0", License.Proprietary, ""),
        modules = listOf(
            Module("org.openrewrite", "rewrite-python", "8.95.0", License.MSAL, rewrite, released = released),
            Module("org.openrewrite", "rewrite-core", "8.95.0", License.Apache2, rewrite),
            Module("org.openrewrite", "rewrite-templating", "1.48.0", License.Apache2, "https://github.com/openrewrite/rewrite-templating"),
            Module("io.moderne.recipe", "rewrite-spring", "0.46.0", License.Proprietary, ""),
            Module("io.moderne.recipe", "recipes-code-quality", "0.11.0", License.Proprietary, recipesCsharp, Ecosystem.NuGet, "OpenRewrite.Recipes.CSharp.CodeQuality"),
            Module("io.moderne.recipe", "recipes-javascript-code-quality", "0.5.0", License.Proprietary, "", Ecosystem.Npm, "@moderneinc/recipes-code-quality"),
            Module("pypi", "openrewrite-python-security", "0.15.0", License.Proprietary, "https://github.com/moderneinc/recipes-python-security", Ecosystem.Pip, "openrewrite-python-security"),
            Module("org.openrewrite.recipe", "recipes-go", "0.14.0", License.Proprietary, "https://github.com/moderneinc/recipes-go", Ecosystem.Go, "github.com/moderneinc/recipes-go"),
        ),
    )

    @Test
    fun javascriptHasEveryModule() {
        assertThat(latestVersions.javascript()).isEqualTo(
            """
            const latestVersions = {
              "{{VERSION_REWRITE_RECIPE_BOM}}": "3.43.0",
              "{{VERSION_REWRITE_GRADLE_PLUGIN}}": "7.44.1",
              "{{VERSION_REWRITE_MAVEN_PLUGIN}}": "6.52.0",
              "{{VERSION_IO_MODERNE_RECIPE_RECIPES_CODE_QUALITY}}": "0.11.0",
              "{{VERSION_IO_MODERNE_RECIPE_RECIPES_JAVASCRIPT_CODE_QUALITY}}": "0.5.0",
              "{{VERSION_IO_MODERNE_RECIPE_REWRITE_SPRING}}": "0.46.0",
              "{{VERSION_ORG_OPENREWRITE_REWRITE_CORE}}": "8.95.0",
              "{{VERSION_ORG_OPENREWRITE_REWRITE_PYTHON}}": "8.95.0",
              "{{VERSION_ORG_OPENREWRITE_REWRITE_TEMPLATING}}": "1.48.0",
              "{{VERSION_ORG_OPENREWRITE_RECIPE_RECIPES_GO}}": "0.14.0",
              "{{VERSION_PYPI_OPENREWRITE_PYTHON_SECURITY}}": "0.15.0",
            };
            export default latestVersions;

            """.trimIndent()
        )
    }

    @Test
    fun headlineTableListsTheBomsAndBuildPlugins() {
        val rows = latestVersions.markdown().substringAfter("## Bills of materials and build plugins").substringBefore("## Recipe modules")
            .lines().filter { it.startsWith("| ") }.drop(2)

        assertThat(rows).containsExactly(
            "| [**org.openrewrite:rewrite-bom**]($rewrite) | **[8.95.0]($rewrite/releases/tag/v8.95.0)** | 2026-12-07 | ${License.Apache2.markdown()} |",
            "| [**org.openrewrite:rewrite-maven-plugin**](https://github.com/openrewrite/rewrite-maven-plugin) | **[6.52.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.52.0)** |  | ${License.Apache2.markdown()} |",
            "| [**org.openrewrite:rewrite-gradle-plugin**](https://github.com/openrewrite/rewrite-gradle-plugin) | **[7.44.1](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.44.1)** |  | ${License.Apache2.markdown()} |",
            "| [**org.openrewrite.recipe:rewrite-recipe-bom**](https://github.com/openrewrite/rewrite-recipe-bom) | **[3.43.0](https://github.com/openrewrite/rewrite-recipe-bom/releases/tag/v3.43.0)** |  | ${License.Apache2.markdown()} |",
            "| [**io.moderne.recipe:moderne-recipe-bom**]($codegenome/maven/io/moderne/recipe/moderne-recipe-bom/) | **[0.48.0]($codegenome/maven/io/moderne/recipe/moderne-recipe-bom/0.48.0/)** |  | ${License.Proprietary.markdown()} |",
        )
    }

    @Test
    fun recipeModulesAreGroupedByTheEcosystemTheyInstallFrom() {
        val sections = latestVersions.markdown().substringAfter("## Recipe modules").substringBefore("## Configure")
            .split("\n### ").drop(1)
            .associate { section -> section.lines().first() to section.lines().filter { it.startsWith("| ") }.drop(2) }

        assertThat(sections).containsExactly(
            entry(
                "Maven",
                "| [io.moderne.recipe:rewrite-spring]($codegenome/maven/io/moderne/recipe/rewrite-spring/) | [0.46.0]($codegenome/maven/io/moderne/recipe/rewrite-spring/0.46.0/) |  | ${License.Proprietary.markdown()} |",
                "| [org.openrewrite:rewrite-core]($rewrite) | [8.95.0]($rewrite/releases/tag/v8.95.0) |  | ${License.Apache2.markdown()} |",
                "| [org.openrewrite:rewrite-python]($rewrite) | [8.95.0]($rewrite/releases/tag/v8.95.0) | 2026-12-07 | ${License.MSAL.markdown()} |",
                "| [org.openrewrite:rewrite-templating](https://github.com/openrewrite/rewrite-templating) | [1.48.0](https://github.com/openrewrite/rewrite-templating/releases/tag/v1.48.0) |  | ${License.Apache2.markdown()} |",
            ),
            entry(
                "PyPI",
                "| [openrewrite]($rewrite) | [8.95.0]($rewrite/releases/tag/v8.95.0) | 2026-12-07 | ${License.MSAL.markdown()} |",
                "| [openrewrite-python-security](https://github.com/moderneinc/recipes-python-security) | [0.15.0](https://github.com/moderneinc/recipes-python-security/releases/tag/v0.15.0) |  | ${License.Proprietary.markdown()} |",
            ),
            entry("npm", "| [@moderneinc/recipes-code-quality]($codegenome/npm/@moderneinc/recipes-code-quality/) | [0.5.0]($codegenome/npm/@moderneinc/recipes-code-quality/0.5.0/) |  | ${License.Proprietary.markdown()} |"),
            entry("NuGet", "| [OpenRewrite.Recipes.CSharp.CodeQuality]($recipesCsharp) | [0.11.0]($recipesCsharp/releases/tag/v0.11.0) |  | ${License.Proprietary.markdown()} |"),
            entry("Go", "| [github.com/moderneinc/recipes-go](https://github.com/moderneinc/recipes-go) | [0.14.0](https://github.com/moderneinc/recipes-go/releases/tag/v0.14.0) |  | ${License.Proprietary.markdown()} |"),
        )
    }

    private fun entry(ecosystem: String, vararg rows: String) = mapEntry(ecosystem, rows.toList())

    @Test
    fun installsEveryModuleThatShipsRecipes() {
        val installs = latestVersions.markdown().lines().filter { it.startsWith("mod config recipes") && " install " in it }

        assertThat(installs).containsExactly(
            "mod config recipes jar install io.moderne.recipe:rewrite-spring:{{VERSION_IO_MODERNE_RECIPE_REWRITE_SPRING}} org.openrewrite:rewrite-core:{{VERSION_ORG_OPENREWRITE_REWRITE_CORE}} org.openrewrite:rewrite-python:{{VERSION_ORG_OPENREWRITE_REWRITE_PYTHON}}",
            "mod config recipes pip install openrewrite=={{VERSION_ORG_OPENREWRITE_REWRITE_PYTHON}} openrewrite-python-security=={{VERSION_PYPI_OPENREWRITE_PYTHON_SECURITY}}",
            "mod config recipes npm install @moderneinc/recipes-code-quality@{{VERSION_IO_MODERNE_RECIPE_RECIPES_JAVASCRIPT_CODE_QUALITY}}",
            "mod config recipes nuget install OpenRewrite.Recipes.CSharp.CodeQuality@{{VERSION_IO_MODERNE_RECIPE_RECIPES_CODE_QUALITY}}",
            "mod config recipes go install github.com/moderneinc/recipes-go@v{{VERSION_ORG_OPENREWRITE_RECIPE_RECIPES_GO}}",
            "mod config recipes jar install io.moderne.recipe:rewrite-spring:LATEST org.openrewrite:rewrite-core:LATEST org.openrewrite:rewrite-python:LATEST",
            "mod config recipes pip install openrewrite openrewrite-python-security",
            "mod config recipes npm install @moderneinc/recipes-code-quality",
            "mod config recipes nuget install OpenRewrite.Recipes.CSharp.CodeQuality",
            "mod config recipes go install github.com/moderneinc/recipes-go",
        )
    }

    @Test
    fun mutationInstallsEachModuleOnceFromItsOwnEcosystem() {
        val bundles = latestVersions.markdown().lines().filter { it.startsWith("  load_") }

        assertThat(bundles).containsExactly(
            "  load_io_moderne_recipe_rewrite_spring: installRecipesUniversal(bundle: { maven: { groupId: \"io.moderne.recipe\", artifactId: \"rewrite-spring\", version: \"LATEST\" } }) {",
            "  load_org_openrewrite_rewrite_core: installRecipesUniversal(bundle: { maven: { groupId: \"org.openrewrite\", artifactId: \"rewrite-core\", version: \"LATEST\" } }) {",
            "  load_org_openrewrite_rewrite_python: installRecipesUniversal(bundle: { maven: { groupId: \"org.openrewrite\", artifactId: \"rewrite-python\", version: \"LATEST\" } }) {",
            "  load_pypi_openrewrite_python_security: installRecipesUniversal(bundle: { pip: { packageName: \"openrewrite-python-security\" } }) {",
            "  load_io_moderne_recipe_recipes_javascript_code_quality: installRecipesUniversal(bundle: { npm: { packageName: \"@moderneinc/recipes-code-quality\", version: \"latest\" } }) {",
            "  load_io_moderne_recipe_recipes_code_quality: installRecipesUniversal(bundle: { nuget: { packageName: \"OpenRewrite.Recipes.CSharp.CodeQuality\", version: \"*-*\" } }) {",
            "  load_org_openrewrite_recipe_recipes_go: installRecipesUniversal(bundle: { go: { packageName: \"github.com/moderneinc/recipes-go\" } }) {",
        )
    }
}
