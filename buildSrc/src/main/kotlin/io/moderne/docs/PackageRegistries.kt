package io.moderne.docs

import java.io.InputStream
import java.net.http.HttpResponse
import java.time.LocalDate
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.util.zip.ZipInputStream
import javax.xml.parsers.DocumentBuilderFactory
import org.w3c.dom.Element

/// Looks up the license, source repository and release date of the packages in the recipe catalog, from the
/// registry each one is published to.
class PackageRegistries(codegenomeUsername: String, codegenomePassword: String) {
    private val authorization = mapOf("Authorization" to basicAuthorization(codegenomeUsername, codegenomePassword))

    fun module(pkg: CatalogPackage, warn: (String) -> Unit): Module = when (pkg.ecosystem) {
        Ecosystem.Maven -> maven(pkg, warn)
        Ecosystem.Npm -> npm(pkg, warn)
        Ecosystem.NuGet -> nuget(pkg)
        Ecosystem.Pip -> pip(pkg, warn)
        Ecosystem.Go -> go(pkg, warn)
    }

    /// The day [module]'s Maven artifact was published to the Code Genome Project, or `null` when that is unknown.
    fun mavenReleaseDate(module: Module, warn: (String) -> Unit): LocalDate? =
        releaseDate(pomUrl(module.groupId, module.artifactId, module.version), module.coordinates, warn)

    private fun maven(pkg: CatalogPackage, warn: (String) -> Unit): Module {
        val (groupId, artifactId) = pkg.name.split(':', limit = 2)
        val pom = codegenome(pomUrl(groupId, artifactId, pkg.version)).body().use(Pom::parse)
        return Module.of(pom).copy(released = mavenReleaseDate(Module.of(pom), warn))
    }

    // moderneinc/recipes-javascript stopped publishing to registry.npmjs.org at 0.1.2.
    private fun npm(pkg: CatalogPackage, warn: (String) -> Unit): Module {
        val manifest = (httpGetJson("$CODEGENOME/npm/${pkg.name}", authorization) as Map<*, *>)
            .let { (it["versions"] as Map<*, *>)[pkg.version] as Map<*, *> }
        val repository = when (val declared = manifest["repository"]) {
            is Map<*, *> -> declared["url"] as String?
            else -> declared as String?
        }
        val tarball = (manifest["dist"] as Map<*, *>)["tarball"] as String
        return Module.of(
            Ecosystem.Npm, pkg.name, pkg.version, License.named(manifest["license"] as String?), github(repository),
            releaseDate(tarball, pkg.name, warn),
        )
    }

    // The Code Genome Project replaces nuget.org as the registry these are published to.
    private fun nuget(pkg: CatalogPackage): Module {
        val id = pkg.name.lowercase()
        val response = codegenome("$CODEGENOME/nuget/v3/flatcontainer/$id/${pkg.version}/$id.${pkg.version}.nupkg")
        val nupkg = ZipInputStream(response.body()).use { zip ->
            generateSequence { zip.nextEntry }.filterNot { it.isDirectory }
                .associate { it.name to zip.readAllBytes().toString(Charsets.UTF_8) }
        }
        val nuspec = Nuspec.parse(nupkg.entries.first { it.key.endsWith(".nuspec") }.value)
        val license = nuspec.licenseExpression ?: nuspec.licenseFile?.let(nupkg::get)
        return Module.of(Ecosystem.NuGet, pkg.name, pkg.version, License.named(license), github(nuspec.repository), lastModified(response))
    }

    private fun pip(pkg: CatalogPackage, warn: (String) -> Unit): Module {
        val wheelPath = (pypiJson("${pkg.name}/")["files"] as List<*>)
            .map { (it as Map<*, *>)["filename"] as String to it["url"] as String }
            .first { (filename, _) -> FINAL_WHEEL.find(filename)?.groupValues?.get(1) == pkg.version }
            .second
        val metadata = WheelMetadata.parse(wheelMetadata("$CODEGENOME$wheelPath"))
        return Module.of(Ecosystem.Pip, pkg.name, pkg.version, metadata.license, metadata.repository, releaseDate("$CODEGENOME$wheelPath", pkg.name, warn))
    }

    private fun go(pkg: CatalogPackage, warn: (String) -> Unit): Module {
        val escaped = pkg.name.replace(Regex("[A-Z]")) { "!" + it.value.lowercase() }
        val info = httpGetJson("https://proxy.golang.org/$escaped/@v/v${pkg.version}.info") as Map<*, *>
        val origin = info["Origin"] as Map<*, *>?
        val repository = github(origin?.get("URL") as String?)
        // The module zip holds the LICENSE too, but runs to megabytes, so read it from the tagged source instead.
        val license = repository.takeIf(String::isNotEmpty)?.let { github ->
            runCatching { httpGetBody("${github.replace("github.com", "raw.githubusercontent.com")}/${origin!!["Ref"]}/LICENSE") }
                .onFailure { warn("Could not read the license of ${pkg.name}: ${it.message}") }
                .getOrNull()
        }
        val released = OffsetDateTime.parse(info["Time"] as String).withOffsetSameInstant(ZoneOffset.UTC).toLocalDate()
        return Module.of(Ecosystem.Go, pkg.name, pkg.version, License.named(license), repository, released)
    }

    private fun releaseDate(url: String, name: String, warn: (String) -> Unit): LocalDate? =
        runCatching { httpLastModified(url, if (url.startsWith(CODEGENOME)) authorization else emptyMap()) }
            .onFailure { warn("Could not resolve the release date of $name: ${it.message}") }
            .getOrNull()

    private fun wheelMetadata(url: String): String {
        ZipInputStream(codegenome(url).body()).use { wheel ->
            generateSequence { wheel.nextEntry }.forEach { entry ->
                if (entry.name.endsWith(".dist-info/METADATA")) return wheel.readAllBytes().toString(Charsets.UTF_8)
            }
        }
        error("$url has no METADATA")
    }

    private fun codegenome(url: String): HttpResponse<InputStream> {
        val response = httpGetStream(url, authorization)
        check(response.statusCode() == 200) { "GET $url returned ${response.statusCode()}" }
        return response
    }

    private fun pypiJson(path: String) =
        httpGetJson("$CODEGENOME/pypi/simple/$path", authorization + ("Accept" to "application/vnd.pypi.simple.v1+json")) as Map<*, *>

    internal companion object {
        const val CODEGENOME = "https://artifacts.codegenomeproject.org"

        /// A wheel file name with a final release version, leaving out dev, pre and post releases.
        val FINAL_WHEEL = Regex("^[^-]+-(\\d+(?:\\.\\d+)*)-.+\\.whl$")

        fun pomUrl(groupId: String, artifactId: String, version: String) =
            "$CODEGENOME/maven/${groupId.replace('.', '/')}/$artifactId/$version/$artifactId-$version.pom"

        fun github(url: String?): String = url?.let { Pom.GITHUB_REPOSITORY.find(it)?.value }.orEmpty()
    }
}

/// The license and source repository a `.nuspec` file declares.
internal class Nuspec(val licenseExpression: String?, val licenseFile: String?, val repository: String?) {
    companion object {
        fun parse(xml: String): Nuspec {
            val factory = DocumentBuilderFactory.newInstance()
            val metadata = factory.newDocumentBuilder().parse(xml.trimStart('﻿').byteInputStream()).documentElement
                .getElementsByTagName("metadata").item(0) as org.w3c.dom.Element
            val license = metadata.getElementsByTagName("license").item(0) as org.w3c.dom.Element?
            val repository = metadata.getElementsByTagName("repository").item(0) as org.w3c.dom.Element?
            val licenseText = license?.textContent?.trim()
            return Nuspec(
                licenseExpression = licenseText.takeIf { license?.getAttribute("type") == "expression" },
                licenseFile = licenseText.takeIf { license?.getAttribute("type") == "file" },
                repository = repository?.getAttribute("url")?.takeIf(String::isNotEmpty),
            )
        }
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
