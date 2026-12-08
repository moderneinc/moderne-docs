package io.moderne.docs

import java.io.Reader
import org.apache.commons.csv.CSVFormat

/// A package in the Code Genome Project recipe catalog, at the release the catalog lists.
data class CatalogPackage(val ecosystem: Ecosystem, val name: String, val version: String)

/// The packages that ship recipes, read from the recipe catalog that `mod config recipes csv sync` installs.
object RecipeCatalog {
    const val URL = "${PackageRegistries.CODEGENOME}/recipes.csv"

    fun packages(): List<CatalogPackage> =
        httpGetStream(URL).also { check(it.statusCode() == 200) { "GET $URL returned ${it.statusCode()}" } }
            .body().reader().use(::parse)

    /// One entry per package, as the catalog has a row for each of its recipes.
    fun parse(csv: Reader): List<CatalogPackage> =
        CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get().parse(csv).use { records ->
            records.mapNotNull { record ->
                Ecosystem.ofCatalog(record["ecosystem"])
                    ?.let { CatalogPackage(it, record["packageName"], record["version"].removePrefix("v")) }
            }.distinct()
        }
}
