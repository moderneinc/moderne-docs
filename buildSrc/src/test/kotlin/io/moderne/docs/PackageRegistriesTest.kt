package io.moderne.docs

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class PackageRegistriesTest {
    @Test
    fun wheelMetadataNamesLicenseAndRepository() {
        val metadata = WheelMetadata.parse(
            """
            Metadata-Version: 2.4
            Name: openrewrite-static-analysis
            Version: 0.3.0
            Project-URL: Documentation, https://docs.openrewrite.org
            Project-URL: Repository, https://github.com/moderneinc/rewrite-static-analysis.git
            License: Moderne Proprietary

            # Project-URL: https://github.com/elsewhere/in-the-description
            """.trimIndent()
        )

        assertThat(metadata.license).isEqualTo(License.Proprietary)
        assertThat(metadata.repository).isEqualTo("https://github.com/moderneinc/rewrite-static-analysis")
    }

    @Test
    fun finalWheelSkipsDevReleasesAndSdists() {
        val versions = listOf(
            "openrewrite_static_analysis-0.3.0.dev20261027215107-py3-none-any.whl",
            "openrewrite_static_analysis-0.10.0-py3-none-any.whl",
            "openrewrite_static_analysis-0.11.0.tar.gz",
        ).mapNotNull { PackageRegistries.FINAL_WHEEL.find(it)?.groupValues?.get(1) }

        assertThat(versions).containsExactly("0.10.0")
    }

    @Test
    fun nuspecNamesLicenseFileAndRepository() {
        val nuspec = Nuspec.parse(
            "\uFEFF" + """
            <?xml version="1.0" encoding="utf-8"?>
            <package xmlns="http://schemas.microsoft.com/packaging/2012/06/nuspec.xsd">
              <metadata>
                <id>OpenRewrite.Recipes.CSharp.Security</id>
                <license type="file">LICENSE</license>
                <repository type="git" url="https://github.com/moderneinc/recipes-csharp-security" commit="9b846cb" />
              </metadata>
            </package>
            """.trimIndent()
        )

        assertThat(nuspec.licenseFile).isEqualTo("LICENSE")
        assertThat(nuspec.licenseExpression).isNull()
        assertThat(PackageRegistries.github(nuspec.repository)).isEqualTo("https://github.com/moderneinc/recipes-csharp-security")
    }

    @Test
    fun licensesMatchBySpdxExpressionOrProse() {
        assertThat(License.named("LicenseRef-Moderne-Source-Available")).isEqualTo(License.MSAL)
        assertThat(License.named("Apache-2.0")).isEqualTo(License.Apache2)
        assertThat(License.named("Moderne Proprietary. Only for use by Moderne customers.")).isEqualTo(License.Proprietary)
        assertThat(License.named(null)).isEqualTo(License.Unknown)
    }
}
