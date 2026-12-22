package io.moderne.docs

//language=markdown
internal val HEADER = """
---
description: The latest version of every OpenRewrite and Moderne recipe module, grouped by the package ecosystem you install it from.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# Latest versions of every OpenRewrite module

OpenRewrite and Moderne recipe modules are published to the [Code Genome Project](https://codegenomeproject.org/).
You will need credentials to download them, as described in [configuring the Code Genome Project repository](#configure-the-code-genome-project-repository).
Keep Maven Central in your build as well. OpenRewrite's own dependencies still resolve from there.

The Gradle plugin is published to the Code Genome Project too, not to the Gradle Plugin Portal.
The [Gradle plugin configuration](https://docs.openrewrite.org/reference/gradle-plugin-configuration) shows how to resolve it.

## Bills of materials and build tools

You should align your module versions with a bill of materials (BOM) rather than pin each module.
Use `moderne-recipe-bom` when you depend on Moderne recipe modules, or `rewrite-recipe-bom` when you only use open source OpenRewrite modules.
With a BOM in place, you only need to set the versions of the BOM and the build plugin.
If you write Refaster-style recipes, you will also need `rewrite-templating` as an annotation processor.

| Module | Version | Released | License |
| ------ | ------- | -------- | ------- |
""".removePrefix("\n")

//language=markdown
internal val RECIPE_MODULES = """

## Recipe modules

These tables list every package in the [Code Genome Project recipe catalog](https://codegenomeproject.org/recipes), grouped by the package ecosystem you install it from.
A module that ships for more than one ecosystem, such as `rewrite-python`, appears in each of them under its own package name.
Each package links to its GitHub repository, or to its versions in the Code Genome Project when its source is not public.
""".removePrefix("\n")

//language=markdown
internal val CLI_INSTALLATION = """

## Configure the Code Genome Project repository

Every download from the Code Genome Project requires authentication. Use the token as the
password in your build, and the email or username you signed in with as the username. See
[Accessing the Code Genome Project](../user-documentation/recipes/accessing-the-code-genome-project.md)
for how to obtain credentials.

If your organization mirrors the Code Genome Project in an internal artifact repository such as
Artifactory or Nexus, point your build at that mirror instead and skip the credentials below.
That same guide covers onboarding it as a remote repository in Artifactory or Nexus.

<Tabs groupId="codegenomeRepository">
<TabItem value="maven" label="Maven">

Declare the repository in your `pom.xml`:

```xml title="pom.xml"
<repositories>
  <repository>
    <id>codegenome</id>
    <url>https://artifacts.codegenomeproject.org/maven</url>
  </repository>
</repositories>
```

Keep the credentials out of the POM by putting them in your `settings.xml`, matched to the
repository by `id`:

```xml title="settings.xml"
<settings>
  <servers>
    <server>
      <id>codegenome</id>
      <username>USERNAME</username>
      <password>TOKEN</password>
    </server>
  </servers>
</settings>
```

</TabItem>
<TabItem value="gradle" label="Gradle">

Keep the credentials out of the build script by putting them in `~/.gradle/gradle.properties`:

```properties title="~/.gradle/gradle.properties"
codegenomeUsername=USERNAME
codegenomePassword=TOKEN
```

Then declare the repository, keeping Maven Central alongside it. The Code Genome Project hosts
only `org/openrewrite` and `io/moderne`, so OpenRewrite's own transitive dependencies still
resolve from Maven Central.

```kotlin title="build.gradle.kts"
repositories {
    mavenCentral()
    maven {
        url = uri("https://artifacts.codegenomeproject.org/maven")
        credentials {
            username = providers.gradleProperty("codegenomeUsername").get()
            password = providers.gradleProperty("codegenomePassword").get()
        }
    }
}
```

```groovy title="build.gradle"
repositories {
    mavenCentral()
    maven {
        url = 'https://artifacts.codegenomeproject.org/maven'
        credentials {
            username = providers.gradleProperty('codegenomeUsername').get()
            password = providers.gradleProperty('codegenomePassword').get()
        }
    }
}
```

</TabItem>
</Tabs>

## CLI installation

Point the CLI at the Code Genome Project so it can resolve recipe artifacts. Skip this if you
resolve through an internal artifact repository that already mirrors it.

```bash
mod config recipes artifacts maven add https://artifacts.codegenomeproject.org/maven --user USERNAME --password TOKEN
```

Then install the latest versions of all the OpenRewrite recipe modules into the Moderne CLI:

<Tabs groupId="cliInstall">
<TabItem value="pinned" label="Pinned versions">

```bash
""".removePrefix("\n")

//language=markdown
internal val LATEST_CLI_INSTALLATION = """
```

</TabItem>
<TabItem value="latest" label="Latest versions">

Install without a pinned version so you can later run `mod config recipes upgrade` to pull the newest versions without editing this command.

```bash
""".removePrefix("\n")

//language=markdown
internal val MODERNE_INSTALLATION = """
```

</TabItem>
</Tabs>

## Moderne installation

Install the latest versions of all the OpenRewrite [recipe modules into Moderne](../administrator-documentation/moderne-platform/how-to-guides/importing-external-recipes.md#importing-recipes-via-a-graphql-api-call) using the GraphQL endpoint.

The mutation below uses `installRecipesUniversal`, which installs into the universal marketplace (visible to everyone) and requires the `admin` role.

<details>
<summary>
Show GraphQL mutation.
</summary>

```graphql
mutation seedOpenRewriteArtifacts {
""".removePrefix("\n")

//language=markdown
internal val MARKETPLACE_SYNC = """
}
```

</details>

## Marketplace sync

As an alternative to installing modules one by one, the Moderne CLI can mirror an entire recipe marketplace into your local CLI.

### Option 1: Sync from app.moderne.io

The default tenant is the free public Moderne instance at [app.moderne.io](https://app.moderne.io), which already publishes every OpenRewrite recipe artifact listed in the table above. Point the CLI at it (or any other Moderne tenant you have access to), log in, and sync:

```bash
mod config moderne edit https://app.moderne.io
mod config moderne login
mod config recipes moderne sync
```

### Option 2: Import a self-hosted CSV

If you cannot reach a Moderne tenant — for example in an air-gapped environment — you can supply your own CSV in the same [recipes-v5.csv format](../user-documentation/moderne-cli/references/recipes-csv.md#csv-format) and import it directly:

```bash
mod config recipes import csv path/to/recipes.csv
```

Recipes with the same name are replaced by the imported version, so this can be re-run to refresh the marketplace. Pair it with the matching JAR/pip/npm/NuGet installs from [CLI installation](#cli-installation) above so the recipes resolve when run.

### Additional sync details

Under the hood, `mod config recipes moderne sync` picks one of two paths against the configured Moderne tenant:

1. **Preferred — REST CSV (SaaS v2):** the CLI first tries `GET <apiHost>/api/recipes`. If the endpoint responds, the body is written to `~/.moderne/cli/recipes-v5.csv` and sync is done. The CSV has one row per recipe, with columns: `ecosystem`, `packageName`, `requestedVersion`, `version`, `name`, `displayName`, `description`, `recipeCount`, `category1`–`category6`, `category1Description`–`category6Description`, `options`, and `dataTables`. The CLI uses this catalog for search, tab completion, and MCP tooling. The same CSV is a good starting point for [Option 2](#option-2-import-a-self-hosted-csv): fetch it once from a tenant you have access to, then host or distribute it as the seed for `mod config recipes import csv` in environments that cannot reach Moderne directly.
2. **Fallback — GraphQL + per-artifact install (SaaS v1):** if the REST endpoint is unavailable, the CLI issues a GraphQL query for every finished recipe deployment and installs each artifact from Maven, the same way `mod config recipes jar install` would:

   ```graphql
   query {
     recipeDeployments(state: FINISHED) {
       artifact {
         groupId
         artifactId
         version
         requestedVersion
         datedSnapshotVersion
       }
     }
   }
   ```
""".removePrefix("\n")
