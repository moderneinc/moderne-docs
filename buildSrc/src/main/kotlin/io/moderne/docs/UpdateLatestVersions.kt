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

@UntrackedTask(because = "Versions from npm, NuGet and the Go module proxy are not tracked as inputs")
abstract class UpdateLatestVersions : DefaultTask() {
    @get:InputFiles
    abstract val modulePoms: ConfigurableFileCollection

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
        val registryModules = PackageRegistries(codegenomeUsername.get(), codegenomePassword.get()).modules(logger::warn)
        val registryCoordinates = registryModules.mapTo(mutableSetOf(), Module::coordinates)
        val latestVersions = LatestVersions(
            rewriteBom = version(rewriteBomPom),
            rewriteRecipeBom = version(rewriteRecipeBomPom),
            moderneRecipeBom = version(moderneRecipeBomPom),
            gradlePlugin = version(gradlePluginPom),
            mavenPlugin = version(mavenPluginPom),
            modules = modulePoms.map { Module.of(Pom.parse(it)) }.filterNot { it.coordinates in registryCoordinates } + registryModules,
        )
        markdownFile.get().asFile.writeText(latestVersions.markdown())
        javascriptFile.get().asFile.writeText(latestVersions.javascript())
    }

    private fun version(pom: ConfigurableFileCollection) = Pom.parse(pom.singleFile).version
}
