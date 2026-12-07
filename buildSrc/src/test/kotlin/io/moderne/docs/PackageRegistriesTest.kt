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
    fun latestFinalWheelSkipsDevReleasesAndSdists() {
        val latest = listOf(
            "openrewrite_static_analysis-0.3.0.dev20261027215107-py3-none-any.whl",
            "openrewrite_static_analysis-0.10.0-py3-none-any.whl",
            "openrewrite_static_analysis-0.9.1-py3-none-any.whl",
            "openrewrite_static_analysis-0.11.0.tar.gz",
        )
            .mapNotNull { PackageRegistries.FINAL_WHEEL.find(it)?.groupValues?.get(1) }
            .maxWithOrNull(PackageRegistries.VERSION_ORDER)

        assertThat(latest).isEqualTo("0.10.0")
    }
}
