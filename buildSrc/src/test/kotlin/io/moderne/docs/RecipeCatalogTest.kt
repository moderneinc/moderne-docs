package io.moderne.docs

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class RecipeCatalogTest {
    @Test
    fun onePackagePerEcosystemAndName() {
        val csv = """
            ecosystem,packageName,requestedVersion,version,name,displayName,description
            maven,io.moderne.recipe:rewrite-spring,LATEST,0.81.0,io.moderne.java.spring.A,A,"Spans, commas
            and a second line"
            maven,io.moderne.recipe:rewrite-spring,LATEST,0.81.0,io.moderne.java.spring.B,B,""
            npm,@moderneinc/recipes-esm,latest,0.39.0,io.moderne.javascript.C,C,""
            go,github.com/moderneinc/recipes-go,latest,v0.49.0,org.openrewrite.golang.D,D,""
            cargo,some-crate,latest,1.0.0,E,E,""
        """.trimIndent()

        assertThat(RecipeCatalog.parse(csv.reader())).containsExactly(
            CatalogPackage(Ecosystem.Maven, "io.moderne.recipe:rewrite-spring", "0.81.0"),
            CatalogPackage(Ecosystem.Npm, "@moderneinc/recipes-esm", "0.39.0"),
            CatalogPackage(Ecosystem.Go, "github.com/moderneinc/recipes-go", "0.49.0"),
        )
    }
}
