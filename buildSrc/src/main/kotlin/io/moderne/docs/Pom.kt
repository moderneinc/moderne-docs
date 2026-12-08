package io.moderne.docs

import java.io.File
import java.io.InputStream
import javax.xml.parsers.DocumentBuilderFactory
import org.w3c.dom.Element

/// Moderne licenses link relative to the latest versions page, so the docs build checks them.
/// Titles are kept short so the version tables fit without wrapping.
enum class License(val title: String, val url: String) {
    Apache2("Apache 2.0", "https://www.apache.org/licenses/LICENSE-2.0"),
    MSAL("Source Available", "../../../licensing/moderne-source-available-license.md"),
    Proprietary("Proprietary", "../../../licensing/overview.md"),
    Unknown("Unknown", "");

    fun markdown() = if (url.isEmpty()) title else "[$title]($url)"

    companion object {
        fun of(url: String?): License = when {
            url == null -> Unknown
            "apache.org/licenses/LICENSE-2.0" in url -> Apache2
            url.endsWith("/moderne-source-available-license") -> MSAL
            url.endsWith("/licensing/overview") -> Proprietary
            else -> Unknown
        }

        /// Matches a license by name, as an SPDX expression such as `LicenseRef-Moderne-Source-Available` or as prose.
        fun named(name: String?): License {
            val words = name?.replace('-', ' ') ?: return Unknown
            return when {
                "Apache" in words -> Apache2
                "Source Available" in words -> MSAL
                "Proprietary" in words -> Proprietary
                else -> Unknown
            }
        }
    }
}

data class ManagedDependency(val groupId: String, val artifactId: String, val version: String, val scope: String?) {
    val coordinates get() = "$groupId:$artifactId"
}

class Pom(
    val groupId: String,
    val artifactId: String,
    val version: String,
    val license: License,
    /// The GitHub repository the module is built from, e.g. `https://github.com/openrewrite/rewrite`, or empty.
    val repository: String,
    val managedDependencies: List<ManagedDependency>,
) {
    val coordinates get() = "$groupId:$artifactId"

    companion object {
        internal val GITHUB_REPOSITORY = Regex("https://github\\.com/[^/]+/[^/]+?(?=\\.git|/|$)")

        fun parse(file: File): Pom = file.inputStream().use(::parse)

        fun parse(pom: InputStream): Pom {
            val project = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(pom).documentElement
            val parent = project.child("parent")
            val managed = project.child("dependencyManagement")?.child("dependencies")
                ?.children("dependency")
                ?.map {
                    ManagedDependency(it.text("groupId")!!, it.text("artifactId")!!, it.text("version")!!, it.text("scope"))
                }
                .orEmpty()
            return Pom(
                groupId = project.text("groupId") ?: parent!!.text("groupId")!!,
                artifactId = project.text("artifactId")!!,
                version = project.text("version") ?: parent!!.text("version")!!,
                license = License.of(project.child("licenses")?.child("license")?.text("url")),
                repository = project.child("scm")?.text("url")?.let { GITHUB_REPOSITORY.find(it)?.value }.orEmpty(),
                managedDependencies = managed,
            )
        }

        private fun Element.children(name: String): List<Element> {
            val nodes = childNodes
            return (0 until nodes.length).map(nodes::item).filterIsInstance<Element>().filter { it.tagName == name }
        }

        private fun Element.child(name: String): Element? = children(name).firstOrNull()

        private fun Element.text(name: String): String? = child(name)?.textContent?.trim()
    }
}
