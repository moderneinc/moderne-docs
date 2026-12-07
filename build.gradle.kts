import io.moderne.docs.Pom
import io.moderne.docs.UpdateCliReleases
import io.moderne.docs.UpdateLatestVersions

repositories {
    maven {
        name = "codegenome"
        url = uri("https://artifacts.codegenomeproject.org/maven")
        credentials(PasswordCredentials::class)
        content {
            includeGroupAndSubgroups("org.openrewrite")
            includeGroupAndSubgroups("io.moderne")
            includeVersionByRegex(".*", ".*", ".*-backpatch-.*")
        }
    }
    // For the BOMs that module POMs import
    mavenCentral()
}

val moderneRecipeBom = "io.moderne.recipe:moderne-recipe-bom"
val recipeBomGroups = setOf("org.openrewrite", "org.openrewrite.recipe", "io.moderne.recipe")
val nonRecipeBomModules = setOf("org.openrewrite:plugin", "org.openrewrite:rewrite-test")
// Parsers, Lombok support and test harness for rewrite-java
val javaSupportModule = Regex("org\\.openrewrite:rewrite-java-.+")
val modulesOutsideBom = setOf("io.moderne.recipe:rewrite-cve-2026-22732")
// Empty jars standing in for recipes published to npm, NuGet and PyPI, which PackageRegistries resolves instead
val placeholderModules = setOf(
    "io.moderne.recipe:recipes-csharp-security",
    "io.moderne.recipe:recipes-javascript-security",
    "io.moderne.recipe:recipes-python-security",
)

// Each module at its latest release rather than the version the BOM pins, so the docs show its latest patch release.
val recipeModulePoms = configurations.create("recipeModulePoms") {
    isCanBeConsumed = false
    withDependencies {
        (bomModules("$moderneRecipeBom:latest.release") + modulesOutsideBom)
            .filter { it.substringBefore(':') in recipeBomGroups }
            .filterNot { it in nonRecipeBomModules || it in placeholderModules || javaSupportModule.matches(it) }
            .forEach { add(project.dependencies.create("$it:latest.release@pom")) }
    }
}

configurations.all {
    // Far short of the nightly cadence of the docs updates, so each run sees the latest releases.
    resolutionStrategy.cacheDynamicVersionsFor(1, TimeUnit.HOURS)
}

tasks.register<UpdateLatestVersions>("updateLatestVersions") {
    group = "documentation"
    description = "Updates the latest versions of every OpenRewrite module."
    modulePoms.from(recipeModulePoms)
    rewriteBomPom.from(latestPom("org.openrewrite:rewrite-bom"))
    rewriteRecipeBomPom.from(latestPom("org.openrewrite.recipe:rewrite-recipe-bom"))
    moderneRecipeBomPom.from(latestPom(moderneRecipeBom))
    gradlePluginPom.from(latestPom("org.openrewrite:plugin"))
    mavenPluginPom.from(latestPom("org.openrewrite.maven:rewrite-maven-plugin"))
    codegenomeUsername = providers.gradleProperty("codegenomeUsername")
    codegenomePassword = providers.gradleProperty("codegenomePassword")
    markdownFile = layout.projectDirectory.file("docs/user-documentation/recipes/lists/latest-versions-of-every-openrewrite-module.md")
    javascriptFile = layout.projectDirectory.file("src/plugins/latest-versions.js")
}

tasks.register<UpdateCliReleases>("updateCliReleases") {
    group = "documentation"
    description = "Adds the Moderne CLI releases newer than those on the CLI releases page."
    githubToken = providers.environmentVariable("GITHUB_TOKEN")
    markdownFile = layout.projectDirectory.file("docs/releases/cli-releases.md")
}

/// Returns the `groupId:artifactId` of every module managed by the BOM at [coordinate], following `import`-scoped BOMs.
fun bomModules(coordinate: String): Set<String> =
    Pom.parse(pom(coordinate).singleFile).managedDependencies.flatMapTo(mutableSetOf()) {
        if (it.scope == "import") bomModules("${it.groupId}:${it.artifactId}:${it.version}")
        else setOf("${it.groupId}:${it.artifactId}")
    }

fun latestPom(module: String) = pom("$module:latest.release")

// Detached configurations are not in the configuration container, so `configurations.all` above never sees them.
fun pom(coordinate: String) = configurations.detachedConfiguration(dependencies.create("$coordinate@pom"))
    .apply { resolutionStrategy.cacheDynamicVersionsFor(1, TimeUnit.HOURS) }
