package io.moderne.docs

import org.gradle.api.DefaultTask
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.Internal
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction
import org.gradle.api.tasks.UntrackedTask

@UntrackedTask(because = "The recipe catalog and package registries are not tracked as inputs")
abstract class UpdateLatestVersions : DefaultTask() {
    @get:InputFiles
    abstract val rewriteBomPom: ConfigurableFileCollection

    @get:InputFiles
    abstract val rewriteRecipeBomPom: ConfigurableFileCollection

    @get:InputFiles
    abstract val moderneRecipeBomPom: ConfigurableFileCollection

    @get:InputFiles
    abstract val gradlePluginPom: ConfigurableFileCollection

    @get:InputFiles
    abstract val mavenPluginPom: ConfigurableFileCollection

    @get:InputFiles
    abstract val rewriteTemplatingPom: ConfigurableFileCollection

    @get:Internal
    abstract val codegenomeUsername: Property<String>

    @get:Internal
    abstract val codegenomePassword: Property<String>

    @get:OutputFile
    abstract val markdownFile: RegularFileProperty

    @get:OutputFile
    abstract val javascriptFile: RegularFileProperty

    @TaskAction
    fun update() {
        val registries = PackageRegistries(codegenomeUsername.get(), codegenomePassword.get())
        val rewriteBom = headline(rewriteBomPom, "org.openrewrite:rewrite-bom", "https://github.com/openrewrite/rewrite", License.Apache2)
        val mavenPlugin = headline(mavenPluginPom, "org.openrewrite:rewrite-maven-plugin", "https://github.com/openrewrite/rewrite-maven-plugin", License.Apache2)
        val gradlePlugin = headline(gradlePluginPom, "org.openrewrite:rewrite-gradle-plugin", "https://github.com/openrewrite/rewrite-gradle-plugin", License.Apache2)
        val rewriteRecipeBom = headline(rewriteRecipeBomPom, "org.openrewrite.recipe:rewrite-recipe-bom", "https://github.com/openrewrite/rewrite-recipe-bom", License.Apache2)
        val moderneRecipeBom = headline(moderneRecipeBomPom, "io.moderne.recipe:moderne-recipe-bom", "https://github.com/moderneinc/moderne-recipe-bom", License.Proprietary)
        val rewriteTemplating = headline(rewriteTemplatingPom, "org.openrewrite:rewrite-templating", "https://github.com/openrewrite/rewrite-templating", License.Apache2)
        val modules = RecipeCatalog.packages().mapNotNull { pkg ->
            runCatching { registries.module(pkg, logger::warn) }
                .onFailure { logger.warn("Could not look up ${pkg.name} ${pkg.version}: ${it.message}") }
                .getOrNull()
        }

        val headlines = listOf(rewriteBom, mavenPlugin, gradlePlugin, rewriteRecipeBom, moderneRecipeBom, rewriteTemplating)
        val publicRepository = (headlines + modules).map(Module::repository).filter(String::isNotEmpty).distinct().associateWith { repository ->
            // Keep the link when GitHub cannot say, rather than drop every link on a bad night.
            runCatching { isPublicRepository(repository) }
                .onFailure { logger.warn("Could not tell whether $repository is public: ${it.message}") }
                .getOrDefault(true)
        }
        val published = { module: Module ->
            module.copy(
                released = module.released
                    ?: module.takeIf { it.ecosystem == Ecosystem.Maven }?.let { registries.mavenReleaseDate(it, logger::warn) },
                repository = module.repository.takeIf { publicRepository[it] == true }.orEmpty(),
            )
        }

        val latestVersions = LatestVersions(
            rewriteBom = published(rewriteBom),
            mavenPlugin = published(mavenPlugin),
            gradlePlugin = published(gradlePlugin),
            rewriteRecipeBom = published(rewriteRecipeBom),
            moderneRecipeBom = published(moderneRecipeBom),
            rewriteTemplating = published(rewriteTemplating),
            modules = modules.map(published),
        )
        markdownFile.get().asFile.writeText(latestVersions.markdown())
        javascriptFile.get().asFile.writeText(latestVersions.javascript())
    }

    private fun headline(pom: ConfigurableFileCollection, name: String, repository: String, license: License) =
        Module.of(Pom.parse(pom.singleFile)).copy(license = license, repository = repository, packageName = name)
}
