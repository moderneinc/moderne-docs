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

configurations.all {
    // Far short of the nightly cadence of the docs updates, so each run sees the latest releases.
    resolutionStrategy.cacheDynamicVersionsFor(1, TimeUnit.HOURS)
}

tasks.register<UpdateLatestVersions>("updateLatestVersions") {
    group = "documentation"
    description = "Updates the latest versions of every OpenRewrite module."
    rewriteBomPom.from(latestPom("org.openrewrite:rewrite-bom"))
    rewriteRecipeBomPom.from(latestPom("org.openrewrite.recipe:rewrite-recipe-bom"))
    moderneRecipeBomPom.from(latestPom("io.moderne.recipe:moderne-recipe-bom"))
    gradlePluginPom.from(latestPom("org.openrewrite:plugin"))
    mavenPluginPom.from(latestPom("org.openrewrite.maven:rewrite-maven-plugin"))
    rewriteTemplatingPom.from(latestPom("org.openrewrite:rewrite-templating"))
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

fun latestPom(module: String) = pom("$module:latest.release")

// Detached configurations are not in the configuration container, so `configurations.all` above never sees them.
fun pom(coordinate: String) = configurations.detachedConfiguration(dependencies.create("$coordinate@pom"))
    .apply { resolutionStrategy.cacheDynamicVersionsFor(1, TimeUnit.HOURS) }
