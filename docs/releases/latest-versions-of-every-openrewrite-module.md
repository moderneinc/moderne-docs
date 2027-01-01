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
| [**org.openrewrite:rewrite-bom**](https://github.com/openrewrite/rewrite) | **[8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0)** | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [**org.openrewrite:rewrite-maven-plugin**](https://github.com/openrewrite/rewrite-maven-plugin) | **[6.107.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.107.0)** | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [**org.openrewrite:rewrite-gradle-plugin**](https://github.com/openrewrite/rewrite-gradle-plugin) | **[7.44.1](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.44.1)** | 2026-10-15 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [**org.openrewrite.recipe:rewrite-recipe-bom**](https://github.com/openrewrite/rewrite-recipe-bom) | **[3.97.0](https://github.com/openrewrite/rewrite-recipe-bom/releases/tag/v3.97.0)** | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [**io.moderne.recipe:moderne-recipe-bom**](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/moderne-recipe-bom/) | **[0.104.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/moderne-recipe-bom/0.104.0/)** | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [**org.openrewrite:rewrite-templating**](https://github.com/openrewrite/rewrite-templating) | **[1.102.0](https://github.com/openrewrite/rewrite-templating/releases/tag/v1.102.0)** | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |

## Recipe modules

These tables list every package in the [Code Genome Project recipe catalog](https://codegenomeproject.org/recipes), grouped by the package ecosystem you install it from.
A module that ships for more than one ecosystem, such as `rewrite-python`, appears in each of them under its own package name.
Each package links to its GitHub repository, or to its versions in the Code Genome Project when its source is not public.

### Maven

| Package | Version | Released | License |
| ------- | ------- | -------- | ------- |
| [io.moderne.recipe:recipes-kotlin](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/recipes-kotlin/) | [0.65.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/recipes-kotlin/0.65.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:recipes-mainframe](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/recipes-mainframe/) | [0.57.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/recipes-mainframe/0.57.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:recipes-scala](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/recipes-scala/) | [0.63.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/recipes-scala/0.63.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-ai](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-ai/) | [0.62.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-ai/0.62.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-angular](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-angular/) | [1.71.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-angular/1.71.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-axon](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-axon/) | [0.25.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-axon/0.25.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-camunda](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-camunda/) | [0.26.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-camunda/0.26.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-cassandra](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-cassandra/) | [0.25.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-cassandra/0.25.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-cryptography](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-cryptography/) | [0.75.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-cryptography/0.75.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-cxf](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-cxf/) | [0.3.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-cxf/0.3.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-devcenter](https://github.com/moderneinc/rewrite-devcenter) | [1.91.0](https://github.com/moderneinc/rewrite-devcenter/releases/tag/v1.91.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [io.moderne.recipe:rewrite-dropwizard](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-dropwizard/) | [0.65.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-dropwizard/0.65.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-ehcache](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-ehcache/) | [0.25.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-ehcache/0.25.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-elastic](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-elastic/) | [0.66.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-elastic/0.66.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-feature-flags](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-feature-flags/) | [0.15.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-feature-flags/0.15.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-go-security](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-go-security/) | [0.38.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-go-security/0.38.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-hibernate](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-hibernate/) | [0.87.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-hibernate/0.87.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-jasperreports](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-jasperreports/) | [0.64.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-jasperreports/0.64.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-java-application-server](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-java-application-server/) | [0.69.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-java-application-server/0.69.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-java-build-tool](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-java-build-tool/) | [0.13.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-java-build-tool/0.13.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-kafka](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-kafka/) | [0.65.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-kafka/0.65.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-mybatis](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-mybatis/) | [0.25.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-mybatis/0.25.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-nextjs](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-nextjs/) | [0.18.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-nextjs/0.18.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-nullability](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-nullability/) | [0.66.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-nullability/0.66.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-prethink](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-prethink/) | [0.76.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-prethink/0.76.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-primefaces](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-primefaces/) | [0.47.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-primefaces/0.47.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-program-analysis](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-program-analysis/) | [0.78.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-program-analysis/0.78.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-react](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-react/) | [0.65.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-react/0.65.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-spring](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-spring/) | [0.103.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-spring/0.103.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-static-analysis](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-static-analysis/) | [0.60.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-static-analysis/0.60.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-tapestry](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-tapestry/) | [0.64.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-tapestry/0.64.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [io.moderne.recipe:rewrite-vertx](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-vertx/) | [0.26.0](https://artifacts.codegenomeproject.org/maven/io/moderne/recipe/rewrite-vertx/0.26.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite:rewrite-android](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite:rewrite-coldfusion](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite:rewrite-core](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-csharp](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite:rewrite-docker](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-go](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite:rewrite-gradle](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-groovy](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-hcl](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-java](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-javascript](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite:rewrite-json](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-kotlin](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-mainframe](https://github.com/moderneinc/rewrite-mainframe) | [3.60.0](https://github.com/moderneinc/rewrite-mainframe/releases/tag/v3.60.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite:rewrite-maven](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-properties](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-python](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite:rewrite-ruby](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite:rewrite-scala](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite:rewrite-toml](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-xml](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite:rewrite-yaml](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite.recipe:rewrite-all](https://github.com/openrewrite/rewrite-all) | [1.87.0](https://github.com/openrewrite/rewrite-all/releases/tag/v1.87.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite.recipe:rewrite-android](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-android/) | [0.77.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-android/0.77.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-apache](https://github.com/openrewrite/rewrite-apache) | [2.91.0](https://github.com/openrewrite/rewrite-apache/releases/tag/v2.91.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-circleci](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-circleci/) | [3.70.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-circleci/3.70.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-compiled-analysis](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-compiled-analysis/) | [0.73.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-compiled-analysis/0.73.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-concourse](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-concourse/) | [3.69.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-concourse/3.69.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-cucumber-jvm](https://github.com/openrewrite/rewrite-cucumber-jvm) | [2.77.0](https://github.com/openrewrite/rewrite-cucumber-jvm/releases/tag/v2.77.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-dotnet](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-dotnet/) | [0.75.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-dotnet/0.75.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-github-actions](https://github.com/openrewrite/rewrite-github-actions) | [3.90.0](https://github.com/openrewrite/rewrite-github-actions/releases/tag/v3.90.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-gitlab](https://github.com/openrewrite/rewrite-gitlab) | [0.82.0](https://github.com/openrewrite/rewrite-gitlab/releases/tag/v0.82.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-hibernate](https://github.com/openrewrite/rewrite-hibernate) | [2.84.0](https://github.com/openrewrite/rewrite-hibernate/releases/tag/v2.84.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-jackson](https://github.com/openrewrite/rewrite-jackson) | [1.88.0](https://github.com/openrewrite/rewrite-jackson/releases/tag/v1.88.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite.recipe:rewrite-java-dependencies](https://github.com/openrewrite/rewrite-java-dependencies) | [1.121.0](https://github.com/openrewrite/rewrite-java-dependencies/releases/tag/v1.121.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite.recipe:rewrite-java-security](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-java-security/) | [3.102.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-java-security/3.102.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-jenkins](https://github.com/openrewrite/rewrite-jenkins) | [0.95.0](https://github.com/openrewrite/rewrite-jenkins/releases/tag/v0.95.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-joda](https://github.com/openrewrite/rewrite-joda) | [0.69.0](https://github.com/openrewrite/rewrite-joda/releases/tag/v0.69.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-kubernetes](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-kubernetes/) | [3.77.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-kubernetes/3.77.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-liberty](https://github.com/openrewrite/rewrite-liberty) | [1.85.0](https://github.com/openrewrite/rewrite-liberty/releases/tag/v1.85.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite.recipe:rewrite-logging-frameworks](https://github.com/openrewrite/rewrite-logging-frameworks) | [3.91.0](https://github.com/openrewrite/rewrite-logging-frameworks/releases/tag/v3.91.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-micrometer](https://github.com/openrewrite/rewrite-micrometer) | [0.88.0](https://github.com/openrewrite/rewrite-micrometer/releases/tag/v0.88.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-micronaut](https://github.com/openrewrite/rewrite-micronaut) | [2.96.0](https://github.com/openrewrite/rewrite-micronaut/releases/tag/v2.96.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite.recipe:rewrite-migrate-gradle](https://github.com/openrewrite/rewrite-migrate-gradle) | [0.54.0](https://github.com/openrewrite/rewrite-migrate-gradle/releases/tag/v0.54.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-migrate-java](https://github.com/openrewrite/rewrite-migrate-java) | [3.103.0](https://github.com/openrewrite/rewrite-migrate-java/releases/tag/v3.103.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-migrate-kotlin](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-migrate-kotlin/) | [0.67.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-migrate-kotlin/0.67.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-migrate-python](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-migrate-python/) | [0.73.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-migrate-python/0.73.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-netty](https://github.com/openrewrite/rewrite-netty) | [0.70.0](https://github.com/openrewrite/rewrite-netty/releases/tag/v0.70.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite.recipe:rewrite-nodejs](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-nodejs/) | [0.109.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-nodejs/0.109.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-okhttp](https://github.com/openrewrite/rewrite-okhttp) | [0.82.0](https://github.com/openrewrite/rewrite-okhttp/releases/tag/v0.82.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-openapi](https://github.com/openrewrite/rewrite-openapi) | [0.92.0](https://github.com/openrewrite/rewrite-openapi/releases/tag/v0.92.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite.recipe:rewrite-pmd](https://github.com/openrewrite/rewrite-pmd) | [0.58.0](https://github.com/openrewrite/rewrite-pmd/releases/tag/v0.58.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-prethink](https://github.com/openrewrite/rewrite-prethink) | [1.63.0](https://github.com/openrewrite/rewrite-prethink/releases/tag/v1.63.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-quarkus](https://github.com/openrewrite/rewrite-quarkus) | [2.93.0](https://github.com/openrewrite/rewrite-quarkus/releases/tag/v2.93.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| [org.openrewrite.recipe:rewrite-reactive-streams](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-reactive-streams/) | [0.78.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-reactive-streams/0.78.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-rewrite](https://github.com/openrewrite/rewrite-rewrite) | [0.92.0](https://github.com/openrewrite/rewrite-rewrite/releases/tag/v0.92.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-spring](https://github.com/openrewrite/rewrite-spring) | [6.98.0](https://github.com/openrewrite/rewrite-spring/releases/tag/v6.98.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-spring-to-quarkus](https://github.com/openrewrite/rewrite-spring-to-quarkus) | [0.70.0](https://github.com/openrewrite/rewrite-spring-to-quarkus/releases/tag/v0.70.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-sql](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-sql/) | [2.77.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-sql/2.77.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-static-analysis](https://github.com/openrewrite/rewrite-static-analysis) | [2.102.0](https://github.com/openrewrite/rewrite-static-analysis/releases/tag/v2.102.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-struts](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-struts/) | [0.87.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-struts/0.87.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-terraform](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-terraform/) | [3.73.0](https://artifacts.codegenomeproject.org/maven/org/openrewrite/recipe/rewrite-terraform/3.73.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [org.openrewrite.recipe:rewrite-testing-frameworks](https://github.com/openrewrite/rewrite-testing-frameworks) | [3.106.0](https://github.com/openrewrite/rewrite-testing-frameworks/releases/tag/v3.106.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [org.openrewrite.recipe:rewrite-third-party](https://github.com/openrewrite/rewrite-third-party) | [0.106.0](https://github.com/openrewrite/rewrite-third-party/releases/tag/v0.106.0) | 2026-12-31 | [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) |

### PyPI

| Package | Version | Released | License |
| ------- | ------- | -------- | ------- |
| [openrewrite](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |
| [openrewrite-migrate-python](https://artifacts.codegenomeproject.org/pypi/openrewrite-migrate-python/) | [0.73.0](https://artifacts.codegenomeproject.org/pypi/openrewrite-migrate-python/0.73.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [openrewrite-python-security](https://artifacts.codegenomeproject.org/pypi/openrewrite-python-security/) | [0.36.0](https://artifacts.codegenomeproject.org/pypi/openrewrite-python-security/0.36.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |

### npm

| Package | Version | Released | License |
| ------- | ------- | -------- | ------- |
| [@moderneinc/recipes-aws-sdk](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-aws-sdk/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-aws-sdk/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-bootstrap](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-bootstrap/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-bootstrap/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-code-quality](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-code-quality/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-code-quality/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-date-libraries](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-date-libraries/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-date-libraries/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-esm](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-esm/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-esm/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-express](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-express/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-express/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-fastify](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-fastify/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-fastify/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-fs-extra](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-fs-extra/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-fs-extra/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-jquery](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-jquery/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-jquery/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-lodash](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-lodash/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-lodash/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-nestjs](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-nestjs/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-nestjs/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-nodejs](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-nodejs/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-nodejs/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-playwright](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-playwright/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-playwright/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-primeng](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-primeng/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-primeng/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-rollup](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-rollup/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-rollup/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-solid](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-solid/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-solid/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-storybook](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-storybook/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-storybook/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-svelte](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-svelte/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-svelte/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-testing](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-testing/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-testing/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-typescript](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-typescript/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-typescript/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-ui5](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-ui5/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-ui5/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-vite](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-vite/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-vite/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-vue](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-vue/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-vue/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-webpack](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-webpack/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-webpack/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@moderneinc/recipes-whatwg-url](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-whatwg-url/) | [0.59.0](https://artifacts.codegenomeproject.org/npm/@moderneinc/recipes-whatwg-url/0.59.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@openrewrite/recipes-angular](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-angular/) | [1.71.0](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-angular/1.71.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@openrewrite/recipes-javascript-security](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-javascript-security/) | [0.36.0](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-javascript-security/0.36.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@openrewrite/recipes-nextjs](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-nextjs/) | [0.18.0](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-nextjs/0.18.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@openrewrite/recipes-nodejs](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-nodejs/) | [0.109.0](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-nodejs/0.109.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@openrewrite/recipes-react](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-react/) | [0.65.0](https://artifacts.codegenomeproject.org/npm/@openrewrite/recipes-react/0.65.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |
| [@openrewrite/rewrite](https://github.com/openrewrite/rewrite) | [8.149.0](https://github.com/openrewrite/rewrite/releases/tag/v8.149.0) | 2026-12-31 | [Source Available](../licensing/moderne-source-available-license.md) |

### NuGet

| Package | Version | Released | License |
| ------- | ------- | -------- | ------- |
| [OpenRewrite.Recipes.CSharp.CodeQuality](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.codequality/) | [0.53.0](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.codequality/0.53.0/) | 2026-12-17 | [Proprietary](../licensing/overview.md) |
| [OpenRewrite.Recipes.CSharp.Core](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.core/) | [0.56.0](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.core/0.56.0/) | 2026-12-21 | [Proprietary](../licensing/overview.md) |
| [OpenRewrite.Recipes.CSharp.Migration.Dotnet](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.migration.dotnet/) | [0.54.0](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.migration.dotnet/0.54.0/) | 2026-12-18 | [Proprietary](../licensing/overview.md) |
| [OpenRewrite.Recipes.CSharp.Migration.TUnit](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.migration.tunit/) | [0.56.0](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.migration.tunit/0.56.0/) | 2026-12-21 | [Proprietary](../licensing/overview.md) |
| [OpenRewrite.Recipes.CSharp.Security](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.security/) | [0.36.0](https://artifacts.codegenomeproject.org/nuget/openrewrite.recipes.csharp.security/0.36.0/) | 2026-12-31 | [Proprietary](../licensing/overview.md) |

### Go

| Package | Version | Released | License |
| ------- | ------- | -------- | ------- |
| [github.com/moderneinc/recipes-go](https://github.com/moderneinc/recipes-go) | [0.69.0](https://github.com/moderneinc/recipes-go/releases/tag/v0.69.0) | 2026-12-30 | [Proprietary](../licensing/overview.md) |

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
mod config recipes jar install io.moderne.recipe:recipes-kotlin:{{VERSION_IO_MODERNE_RECIPE_RECIPES_KOTLIN}} io.moderne.recipe:recipes-mainframe:{{VERSION_IO_MODERNE_RECIPE_RECIPES_MAINFRAME}} io.moderne.recipe:recipes-scala:{{VERSION_IO_MODERNE_RECIPE_RECIPES_SCALA}} io.moderne.recipe:rewrite-ai:{{VERSION_IO_MODERNE_RECIPE_REWRITE_AI}} io.moderne.recipe:rewrite-angular:{{VERSION_IO_MODERNE_RECIPE_REWRITE_ANGULAR}} io.moderne.recipe:rewrite-axon:{{VERSION_IO_MODERNE_RECIPE_REWRITE_AXON}} io.moderne.recipe:rewrite-camunda:{{VERSION_IO_MODERNE_RECIPE_REWRITE_CAMUNDA}} io.moderne.recipe:rewrite-cassandra:{{VERSION_IO_MODERNE_RECIPE_REWRITE_CASSANDRA}} io.moderne.recipe:rewrite-cryptography:{{VERSION_IO_MODERNE_RECIPE_REWRITE_CRYPTOGRAPHY}} io.moderne.recipe:rewrite-cxf:{{VERSION_IO_MODERNE_RECIPE_REWRITE_CXF}} io.moderne.recipe:rewrite-devcenter:{{VERSION_IO_MODERNE_RECIPE_REWRITE_DEVCENTER}} io.moderne.recipe:rewrite-dropwizard:{{VERSION_IO_MODERNE_RECIPE_REWRITE_DROPWIZARD}} io.moderne.recipe:rewrite-ehcache:{{VERSION_IO_MODERNE_RECIPE_REWRITE_EHCACHE}} io.moderne.recipe:rewrite-elastic:{{VERSION_IO_MODERNE_RECIPE_REWRITE_ELASTIC}} io.moderne.recipe:rewrite-feature-flags:{{VERSION_IO_MODERNE_RECIPE_REWRITE_FEATURE_FLAGS}} io.moderne.recipe:rewrite-go-security:{{VERSION_IO_MODERNE_RECIPE_REWRITE_GO_SECURITY}} io.moderne.recipe:rewrite-hibernate:{{VERSION_IO_MODERNE_RECIPE_REWRITE_HIBERNATE}} io.moderne.recipe:rewrite-jasperreports:{{VERSION_IO_MODERNE_RECIPE_REWRITE_JASPERREPORTS}} io.moderne.recipe:rewrite-java-application-server:{{VERSION_IO_MODERNE_RECIPE_REWRITE_JAVA_APPLICATION_SERVER}} io.moderne.recipe:rewrite-java-build-tool:{{VERSION_IO_MODERNE_RECIPE_REWRITE_JAVA_BUILD_TOOL}} io.moderne.recipe:rewrite-kafka:{{VERSION_IO_MODERNE_RECIPE_REWRITE_KAFKA}} io.moderne.recipe:rewrite-mybatis:{{VERSION_IO_MODERNE_RECIPE_REWRITE_MYBATIS}} io.moderne.recipe:rewrite-nextjs:{{VERSION_IO_MODERNE_RECIPE_REWRITE_NEXTJS}} io.moderne.recipe:rewrite-nullability:{{VERSION_IO_MODERNE_RECIPE_REWRITE_NULLABILITY}} io.moderne.recipe:rewrite-prethink:{{VERSION_IO_MODERNE_RECIPE_REWRITE_PRETHINK}} io.moderne.recipe:rewrite-primefaces:{{VERSION_IO_MODERNE_RECIPE_REWRITE_PRIMEFACES}} io.moderne.recipe:rewrite-program-analysis:{{VERSION_IO_MODERNE_RECIPE_REWRITE_PROGRAM_ANALYSIS}} io.moderne.recipe:rewrite-react:{{VERSION_IO_MODERNE_RECIPE_REWRITE_REACT}} io.moderne.recipe:rewrite-spring:{{VERSION_IO_MODERNE_RECIPE_REWRITE_SPRING}} io.moderne.recipe:rewrite-static-analysis:{{VERSION_IO_MODERNE_RECIPE_REWRITE_STATIC_ANALYSIS}} io.moderne.recipe:rewrite-tapestry:{{VERSION_IO_MODERNE_RECIPE_REWRITE_TAPESTRY}} io.moderne.recipe:rewrite-vertx:{{VERSION_IO_MODERNE_RECIPE_REWRITE_VERTX}} org.openrewrite:rewrite-android:{{VERSION_ORG_OPENREWRITE_REWRITE_ANDROID}} org.openrewrite:rewrite-coldfusion:{{VERSION_ORG_OPENREWRITE_REWRITE_COLDFUSION}} org.openrewrite:rewrite-core:{{VERSION_ORG_OPENREWRITE_REWRITE_CORE}} org.openrewrite:rewrite-csharp:{{VERSION_ORG_OPENREWRITE_REWRITE_CSHARP}} org.openrewrite:rewrite-docker:{{VERSION_ORG_OPENREWRITE_REWRITE_DOCKER}} org.openrewrite:rewrite-go:{{VERSION_ORG_OPENREWRITE_REWRITE_GO}} org.openrewrite:rewrite-gradle:{{VERSION_ORG_OPENREWRITE_REWRITE_GRADLE}} org.openrewrite:rewrite-groovy:{{VERSION_ORG_OPENREWRITE_REWRITE_GROOVY}} org.openrewrite:rewrite-hcl:{{VERSION_ORG_OPENREWRITE_REWRITE_HCL}} org.openrewrite:rewrite-java:{{VERSION_ORG_OPENREWRITE_REWRITE_JAVA}} org.openrewrite:rewrite-javascript:{{VERSION_ORG_OPENREWRITE_REWRITE_JAVASCRIPT}} org.openrewrite:rewrite-json:{{VERSION_ORG_OPENREWRITE_REWRITE_JSON}} org.openrewrite:rewrite-kotlin:{{VERSION_ORG_OPENREWRITE_REWRITE_KOTLIN}} org.openrewrite:rewrite-mainframe:{{VERSION_ORG_OPENREWRITE_REWRITE_MAINFRAME}} org.openrewrite:rewrite-maven:{{VERSION_ORG_OPENREWRITE_REWRITE_MAVEN}} org.openrewrite:rewrite-properties:{{VERSION_ORG_OPENREWRITE_REWRITE_PROPERTIES}} org.openrewrite:rewrite-python:{{VERSION_ORG_OPENREWRITE_REWRITE_PYTHON}} org.openrewrite:rewrite-ruby:{{VERSION_ORG_OPENREWRITE_REWRITE_RUBY}} org.openrewrite:rewrite-scala:{{VERSION_ORG_OPENREWRITE_REWRITE_SCALA}} org.openrewrite:rewrite-toml:{{VERSION_ORG_OPENREWRITE_REWRITE_TOML}} org.openrewrite:rewrite-xml:{{VERSION_ORG_OPENREWRITE_REWRITE_XML}} org.openrewrite:rewrite-yaml:{{VERSION_ORG_OPENREWRITE_REWRITE_YAML}} org.openrewrite.recipe:rewrite-all:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_ALL}} org.openrewrite.recipe:rewrite-android:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_ANDROID}} org.openrewrite.recipe:rewrite-apache:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_APACHE}} org.openrewrite.recipe:rewrite-circleci:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_CIRCLECI}} org.openrewrite.recipe:rewrite-compiled-analysis:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_COMPILED_ANALYSIS}} org.openrewrite.recipe:rewrite-concourse:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_CONCOURSE}} org.openrewrite.recipe:rewrite-cucumber-jvm:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_CUCUMBER_JVM}} org.openrewrite.recipe:rewrite-dotnet:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_DOTNET}} org.openrewrite.recipe:rewrite-github-actions:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_GITHUB_ACTIONS}} org.openrewrite.recipe:rewrite-gitlab:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_GITLAB}} org.openrewrite.recipe:rewrite-hibernate:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_HIBERNATE}} org.openrewrite.recipe:rewrite-jackson:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_JACKSON}} org.openrewrite.recipe:rewrite-java-dependencies:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_JAVA_DEPENDENCIES}} org.openrewrite.recipe:rewrite-java-security:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_JAVA_SECURITY}} org.openrewrite.recipe:rewrite-jenkins:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_JENKINS}} org.openrewrite.recipe:rewrite-joda:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_JODA}} org.openrewrite.recipe:rewrite-kubernetes:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_KUBERNETES}} org.openrewrite.recipe:rewrite-liberty:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_LIBERTY}} org.openrewrite.recipe:rewrite-logging-frameworks:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_LOGGING_FRAMEWORKS}} org.openrewrite.recipe:rewrite-micrometer:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_MICROMETER}} org.openrewrite.recipe:rewrite-micronaut:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_MICRONAUT}} org.openrewrite.recipe:rewrite-migrate-gradle:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_MIGRATE_GRADLE}} org.openrewrite.recipe:rewrite-migrate-java:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_MIGRATE_JAVA}} org.openrewrite.recipe:rewrite-migrate-kotlin:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_MIGRATE_KOTLIN}} org.openrewrite.recipe:rewrite-migrate-python:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_MIGRATE_PYTHON}} org.openrewrite.recipe:rewrite-netty:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_NETTY}} org.openrewrite.recipe:rewrite-nodejs:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_NODEJS}} org.openrewrite.recipe:rewrite-okhttp:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_OKHTTP}} org.openrewrite.recipe:rewrite-openapi:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_OPENAPI}} org.openrewrite.recipe:rewrite-pmd:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_PMD}} org.openrewrite.recipe:rewrite-prethink:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_PRETHINK}} org.openrewrite.recipe:rewrite-quarkus:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_QUARKUS}} org.openrewrite.recipe:rewrite-reactive-streams:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_REACTIVE_STREAMS}} org.openrewrite.recipe:rewrite-rewrite:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_REWRITE}} org.openrewrite.recipe:rewrite-spring:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_SPRING}} org.openrewrite.recipe:rewrite-spring-to-quarkus:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_SPRING_TO_QUARKUS}} org.openrewrite.recipe:rewrite-sql:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_SQL}} org.openrewrite.recipe:rewrite-static-analysis:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_STATIC_ANALYSIS}} org.openrewrite.recipe:rewrite-struts:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_STRUTS}} org.openrewrite.recipe:rewrite-terraform:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_TERRAFORM}} org.openrewrite.recipe:rewrite-testing-frameworks:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_TESTING_FRAMEWORKS}} org.openrewrite.recipe:rewrite-third-party:{{VERSION_ORG_OPENREWRITE_RECIPE_REWRITE_THIRD_PARTY}}
mod config recipes pip install openrewrite=={{VERSION_PIP_OPENREWRITE}} openrewrite-migrate-python=={{VERSION_PIP_OPENREWRITE_MIGRATE_PYTHON}} openrewrite-python-security=={{VERSION_PIP_OPENREWRITE_PYTHON_SECURITY}}
mod config recipes npm install @moderneinc/recipes-aws-sdk@{{VERSION_NPM_MODERNEINC_RECIPES_AWS_SDK}} @moderneinc/recipes-bootstrap@{{VERSION_NPM_MODERNEINC_RECIPES_BOOTSTRAP}} @moderneinc/recipes-code-quality@{{VERSION_NPM_MODERNEINC_RECIPES_CODE_QUALITY}} @moderneinc/recipes-date-libraries@{{VERSION_NPM_MODERNEINC_RECIPES_DATE_LIBRARIES}} @moderneinc/recipes-esm@{{VERSION_NPM_MODERNEINC_RECIPES_ESM}} @moderneinc/recipes-express@{{VERSION_NPM_MODERNEINC_RECIPES_EXPRESS}} @moderneinc/recipes-fastify@{{VERSION_NPM_MODERNEINC_RECIPES_FASTIFY}} @moderneinc/recipes-fs-extra@{{VERSION_NPM_MODERNEINC_RECIPES_FS_EXTRA}} @moderneinc/recipes-jquery@{{VERSION_NPM_MODERNEINC_RECIPES_JQUERY}} @moderneinc/recipes-lodash@{{VERSION_NPM_MODERNEINC_RECIPES_LODASH}} @moderneinc/recipes-nestjs@{{VERSION_NPM_MODERNEINC_RECIPES_NESTJS}} @moderneinc/recipes-nodejs@{{VERSION_NPM_MODERNEINC_RECIPES_NODEJS}} @moderneinc/recipes-playwright@{{VERSION_NPM_MODERNEINC_RECIPES_PLAYWRIGHT}} @moderneinc/recipes-primeng@{{VERSION_NPM_MODERNEINC_RECIPES_PRIMENG}} @moderneinc/recipes-rollup@{{VERSION_NPM_MODERNEINC_RECIPES_ROLLUP}} @moderneinc/recipes-solid@{{VERSION_NPM_MODERNEINC_RECIPES_SOLID}} @moderneinc/recipes-storybook@{{VERSION_NPM_MODERNEINC_RECIPES_STORYBOOK}} @moderneinc/recipes-svelte@{{VERSION_NPM_MODERNEINC_RECIPES_SVELTE}} @moderneinc/recipes-testing@{{VERSION_NPM_MODERNEINC_RECIPES_TESTING}} @moderneinc/recipes-typescript@{{VERSION_NPM_MODERNEINC_RECIPES_TYPESCRIPT}} @moderneinc/recipes-ui5@{{VERSION_NPM_MODERNEINC_RECIPES_UI5}} @moderneinc/recipes-vite@{{VERSION_NPM_MODERNEINC_RECIPES_VITE}} @moderneinc/recipes-vue@{{VERSION_NPM_MODERNEINC_RECIPES_VUE}} @moderneinc/recipes-webpack@{{VERSION_NPM_MODERNEINC_RECIPES_WEBPACK}} @moderneinc/recipes-whatwg-url@{{VERSION_NPM_MODERNEINC_RECIPES_WHATWG_URL}} @openrewrite/recipes-angular@{{VERSION_NPM_OPENREWRITE_RECIPES_ANGULAR}} @openrewrite/recipes-javascript-security@{{VERSION_NPM_OPENREWRITE_RECIPES_JAVASCRIPT_SECURITY}} @openrewrite/recipes-nextjs@{{VERSION_NPM_OPENREWRITE_RECIPES_NEXTJS}} @openrewrite/recipes-nodejs@{{VERSION_NPM_OPENREWRITE_RECIPES_NODEJS}} @openrewrite/recipes-react@{{VERSION_NPM_OPENREWRITE_RECIPES_REACT}} @openrewrite/rewrite@{{VERSION_NPM_OPENREWRITE_REWRITE}}
mod config recipes nuget install OpenRewrite.Recipes.CSharp.CodeQuality@{{VERSION_NUGET_OPENREWRITE_RECIPES_CSHARP_CODEQUALITY}} OpenRewrite.Recipes.CSharp.Core@{{VERSION_NUGET_OPENREWRITE_RECIPES_CSHARP_CORE}} OpenRewrite.Recipes.CSharp.Migration.Dotnet@{{VERSION_NUGET_OPENREWRITE_RECIPES_CSHARP_MIGRATION_DOTNET}} OpenRewrite.Recipes.CSharp.Migration.TUnit@{{VERSION_NUGET_OPENREWRITE_RECIPES_CSHARP_MIGRATION_TUNIT}} OpenRewrite.Recipes.CSharp.Security@{{VERSION_NUGET_OPENREWRITE_RECIPES_CSHARP_SECURITY}}
mod config recipes go install github.com/moderneinc/recipes-go@v{{VERSION_GO_GITHUB_COM_MODERNEINC_RECIPES_GO}}
```

</TabItem>
<TabItem value="latest" label="Latest versions">

Install without a pinned version so you can later run `mod config recipes upgrade` to pull the newest versions without editing this command.

```bash
mod config recipes jar install io.moderne.recipe:recipes-kotlin:LATEST io.moderne.recipe:recipes-mainframe:LATEST io.moderne.recipe:recipes-scala:LATEST io.moderne.recipe:rewrite-ai:LATEST io.moderne.recipe:rewrite-angular:LATEST io.moderne.recipe:rewrite-axon:LATEST io.moderne.recipe:rewrite-camunda:LATEST io.moderne.recipe:rewrite-cassandra:LATEST io.moderne.recipe:rewrite-cryptography:LATEST io.moderne.recipe:rewrite-cxf:LATEST io.moderne.recipe:rewrite-devcenter:LATEST io.moderne.recipe:rewrite-dropwizard:LATEST io.moderne.recipe:rewrite-ehcache:LATEST io.moderne.recipe:rewrite-elastic:LATEST io.moderne.recipe:rewrite-feature-flags:LATEST io.moderne.recipe:rewrite-go-security:LATEST io.moderne.recipe:rewrite-hibernate:LATEST io.moderne.recipe:rewrite-jasperreports:LATEST io.moderne.recipe:rewrite-java-application-server:LATEST io.moderne.recipe:rewrite-java-build-tool:LATEST io.moderne.recipe:rewrite-kafka:LATEST io.moderne.recipe:rewrite-mybatis:LATEST io.moderne.recipe:rewrite-nextjs:LATEST io.moderne.recipe:rewrite-nullability:LATEST io.moderne.recipe:rewrite-prethink:LATEST io.moderne.recipe:rewrite-primefaces:LATEST io.moderne.recipe:rewrite-program-analysis:LATEST io.moderne.recipe:rewrite-react:LATEST io.moderne.recipe:rewrite-spring:LATEST io.moderne.recipe:rewrite-static-analysis:LATEST io.moderne.recipe:rewrite-tapestry:LATEST io.moderne.recipe:rewrite-vertx:LATEST org.openrewrite:rewrite-android:LATEST org.openrewrite:rewrite-coldfusion:LATEST org.openrewrite:rewrite-core:LATEST org.openrewrite:rewrite-csharp:LATEST org.openrewrite:rewrite-docker:LATEST org.openrewrite:rewrite-go:LATEST org.openrewrite:rewrite-gradle:LATEST org.openrewrite:rewrite-groovy:LATEST org.openrewrite:rewrite-hcl:LATEST org.openrewrite:rewrite-java:LATEST org.openrewrite:rewrite-javascript:LATEST org.openrewrite:rewrite-json:LATEST org.openrewrite:rewrite-kotlin:LATEST org.openrewrite:rewrite-mainframe:LATEST org.openrewrite:rewrite-maven:LATEST org.openrewrite:rewrite-properties:LATEST org.openrewrite:rewrite-python:LATEST org.openrewrite:rewrite-ruby:LATEST org.openrewrite:rewrite-scala:LATEST org.openrewrite:rewrite-toml:LATEST org.openrewrite:rewrite-xml:LATEST org.openrewrite:rewrite-yaml:LATEST org.openrewrite.recipe:rewrite-all:LATEST org.openrewrite.recipe:rewrite-android:LATEST org.openrewrite.recipe:rewrite-apache:LATEST org.openrewrite.recipe:rewrite-circleci:LATEST org.openrewrite.recipe:rewrite-compiled-analysis:LATEST org.openrewrite.recipe:rewrite-concourse:LATEST org.openrewrite.recipe:rewrite-cucumber-jvm:LATEST org.openrewrite.recipe:rewrite-dotnet:LATEST org.openrewrite.recipe:rewrite-github-actions:LATEST org.openrewrite.recipe:rewrite-gitlab:LATEST org.openrewrite.recipe:rewrite-hibernate:LATEST org.openrewrite.recipe:rewrite-jackson:LATEST org.openrewrite.recipe:rewrite-java-dependencies:LATEST org.openrewrite.recipe:rewrite-java-security:LATEST org.openrewrite.recipe:rewrite-jenkins:LATEST org.openrewrite.recipe:rewrite-joda:LATEST org.openrewrite.recipe:rewrite-kubernetes:LATEST org.openrewrite.recipe:rewrite-liberty:LATEST org.openrewrite.recipe:rewrite-logging-frameworks:LATEST org.openrewrite.recipe:rewrite-micrometer:LATEST org.openrewrite.recipe:rewrite-micronaut:LATEST org.openrewrite.recipe:rewrite-migrate-gradle:LATEST org.openrewrite.recipe:rewrite-migrate-java:LATEST org.openrewrite.recipe:rewrite-migrate-kotlin:LATEST org.openrewrite.recipe:rewrite-migrate-python:LATEST org.openrewrite.recipe:rewrite-netty:LATEST org.openrewrite.recipe:rewrite-nodejs:LATEST org.openrewrite.recipe:rewrite-okhttp:LATEST org.openrewrite.recipe:rewrite-openapi:LATEST org.openrewrite.recipe:rewrite-pmd:LATEST org.openrewrite.recipe:rewrite-prethink:LATEST org.openrewrite.recipe:rewrite-quarkus:LATEST org.openrewrite.recipe:rewrite-reactive-streams:LATEST org.openrewrite.recipe:rewrite-rewrite:LATEST org.openrewrite.recipe:rewrite-spring:LATEST org.openrewrite.recipe:rewrite-spring-to-quarkus:LATEST org.openrewrite.recipe:rewrite-sql:LATEST org.openrewrite.recipe:rewrite-static-analysis:LATEST org.openrewrite.recipe:rewrite-struts:LATEST org.openrewrite.recipe:rewrite-terraform:LATEST org.openrewrite.recipe:rewrite-testing-frameworks:LATEST org.openrewrite.recipe:rewrite-third-party:LATEST
mod config recipes pip install openrewrite openrewrite-migrate-python openrewrite-python-security
mod config recipes npm install @moderneinc/recipes-aws-sdk @moderneinc/recipes-bootstrap @moderneinc/recipes-code-quality @moderneinc/recipes-date-libraries @moderneinc/recipes-esm @moderneinc/recipes-express @moderneinc/recipes-fastify @moderneinc/recipes-fs-extra @moderneinc/recipes-jquery @moderneinc/recipes-lodash @moderneinc/recipes-nestjs @moderneinc/recipes-nodejs @moderneinc/recipes-playwright @moderneinc/recipes-primeng @moderneinc/recipes-rollup @moderneinc/recipes-solid @moderneinc/recipes-storybook @moderneinc/recipes-svelte @moderneinc/recipes-testing @moderneinc/recipes-typescript @moderneinc/recipes-ui5 @moderneinc/recipes-vite @moderneinc/recipes-vue @moderneinc/recipes-webpack @moderneinc/recipes-whatwg-url @openrewrite/recipes-angular @openrewrite/recipes-javascript-security @openrewrite/recipes-nextjs @openrewrite/recipes-nodejs @openrewrite/recipes-react @openrewrite/rewrite
mod config recipes nuget install OpenRewrite.Recipes.CSharp.CodeQuality OpenRewrite.Recipes.CSharp.Core OpenRewrite.Recipes.CSharp.Migration.Dotnet OpenRewrite.Recipes.CSharp.Migration.TUnit OpenRewrite.Recipes.CSharp.Security
mod config recipes go install github.com/moderneinc/recipes-go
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
  load_io_moderne_recipe_recipes_kotlin: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "recipes-kotlin", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_recipes_mainframe: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "recipes-mainframe", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_recipes_scala: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "recipes-scala", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_ai: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-ai", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_angular: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-angular", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_axon: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-axon", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_camunda: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-camunda", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_cassandra: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-cassandra", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_cryptography: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-cryptography", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_cxf: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-cxf", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_devcenter: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-devcenter", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_dropwizard: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-dropwizard", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_ehcache: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-ehcache", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_elastic: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-elastic", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_feature_flags: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-feature-flags", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_go_security: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-go-security", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_hibernate: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-hibernate", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_jasperreports: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-jasperreports", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_java_application_server: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-java-application-server", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_java_build_tool: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-java-build-tool", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_kafka: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-kafka", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_mybatis: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-mybatis", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_nextjs: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-nextjs", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_nullability: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-nullability", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_prethink: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-prethink", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_primefaces: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-primefaces", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_program_analysis: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-program-analysis", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_react: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-react", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_spring: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-spring", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_static_analysis: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-static-analysis", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_tapestry: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-tapestry", version: "LATEST" } }) {
    id
  }
  load_io_moderne_recipe_rewrite_vertx: installRecipesUniversal(bundle: { maven: { groupId: "io.moderne.recipe", artifactId: "rewrite-vertx", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_android: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-android", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_coldfusion: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-coldfusion", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_core: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-core", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_csharp: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-csharp", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_docker: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-docker", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_go: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-go", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_gradle: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-gradle", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_groovy: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-groovy", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_hcl: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-hcl", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_java: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-java", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_javascript: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-javascript", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_json: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-json", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_kotlin: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-kotlin", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_mainframe: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-mainframe", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_maven: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-maven", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_properties: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-properties", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_python: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-python", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_ruby: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-ruby", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_scala: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-scala", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_toml: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-toml", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_xml: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-xml", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_rewrite_yaml: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite", artifactId: "rewrite-yaml", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_all: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-all", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_android: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-android", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_apache: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-apache", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_circleci: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-circleci", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_compiled_analysis: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-compiled-analysis", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_concourse: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-concourse", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_cucumber_jvm: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-cucumber-jvm", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_dotnet: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-dotnet", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_github_actions: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-github-actions", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_gitlab: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-gitlab", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_hibernate: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-hibernate", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_jackson: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-jackson", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_java_dependencies: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-java-dependencies", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_java_security: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-java-security", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_jenkins: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-jenkins", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_joda: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-joda", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_kubernetes: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-kubernetes", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_liberty: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-liberty", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_logging_frameworks: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-logging-frameworks", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_micrometer: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-micrometer", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_micronaut: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-micronaut", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_migrate_gradle: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-migrate-gradle", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_migrate_java: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-migrate-java", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_migrate_kotlin: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-migrate-kotlin", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_migrate_python: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-migrate-python", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_netty: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-netty", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_nodejs: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-nodejs", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_okhttp: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-okhttp", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_openapi: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-openapi", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_pmd: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-pmd", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_prethink: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-prethink", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_quarkus: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-quarkus", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_reactive_streams: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-reactive-streams", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_rewrite: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-rewrite", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_spring: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-spring", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_spring_to_quarkus: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-spring-to-quarkus", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_sql: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-sql", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_static_analysis: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-static-analysis", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_struts: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-struts", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_terraform: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-terraform", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_testing_frameworks: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-testing-frameworks", version: "LATEST" } }) {
    id
  }
  load_org_openrewrite_recipe_rewrite_third_party: installRecipesUniversal(bundle: { maven: { groupId: "org.openrewrite.recipe", artifactId: "rewrite-third-party", version: "LATEST" } }) {
    id
  }
  load_pip_openrewrite: installRecipesUniversal(bundle: { pip: { packageName: "openrewrite" } }) {
    id
  }
  load_pip_openrewrite_migrate_python: installRecipesUniversal(bundle: { pip: { packageName: "openrewrite-migrate-python" } }) {
    id
  }
  load_pip_openrewrite_python_security: installRecipesUniversal(bundle: { pip: { packageName: "openrewrite-python-security" } }) {
    id
  }
  load_npm_moderneinc_recipes_aws_sdk: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-aws-sdk", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_bootstrap: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-bootstrap", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_code_quality: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-code-quality", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_date_libraries: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-date-libraries", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_esm: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-esm", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_express: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-express", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_fastify: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-fastify", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_fs_extra: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-fs-extra", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_jquery: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-jquery", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_lodash: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-lodash", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_nestjs: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-nestjs", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_nodejs: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-nodejs", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_playwright: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-playwright", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_primeng: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-primeng", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_rollup: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-rollup", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_solid: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-solid", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_storybook: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-storybook", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_svelte: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-svelte", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_testing: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-testing", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_typescript: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-typescript", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_ui5: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-ui5", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_vite: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-vite", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_vue: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-vue", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_webpack: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-webpack", version: "latest" } }) {
    id
  }
  load_npm_moderneinc_recipes_whatwg_url: installRecipesUniversal(bundle: { npm: { packageName: "@moderneinc/recipes-whatwg-url", version: "latest" } }) {
    id
  }
  load_npm_openrewrite_recipes_angular: installRecipesUniversal(bundle: { npm: { packageName: "@openrewrite/recipes-angular", version: "latest" } }) {
    id
  }
  load_npm_openrewrite_recipes_javascript_security: installRecipesUniversal(bundle: { npm: { packageName: "@openrewrite/recipes-javascript-security", version: "latest" } }) {
    id
  }
  load_npm_openrewrite_recipes_nextjs: installRecipesUniversal(bundle: { npm: { packageName: "@openrewrite/recipes-nextjs", version: "latest" } }) {
    id
  }
  load_npm_openrewrite_recipes_nodejs: installRecipesUniversal(bundle: { npm: { packageName: "@openrewrite/recipes-nodejs", version: "latest" } }) {
    id
  }
  load_npm_openrewrite_recipes_react: installRecipesUniversal(bundle: { npm: { packageName: "@openrewrite/recipes-react", version: "latest" } }) {
    id
  }
  load_npm_openrewrite_rewrite: installRecipesUniversal(bundle: { npm: { packageName: "@openrewrite/rewrite", version: "latest" } }) {
    id
  }
  load_nuget_openrewrite_recipes_csharp_codequality: installRecipesUniversal(bundle: { nuget: { packageName: "OpenRewrite.Recipes.CSharp.CodeQuality", version: "*-*" } }) {
    id
  }
  load_nuget_openrewrite_recipes_csharp_core: installRecipesUniversal(bundle: { nuget: { packageName: "OpenRewrite.Recipes.CSharp.Core", version: "*-*" } }) {
    id
  }
  load_nuget_openrewrite_recipes_csharp_migration_dotnet: installRecipesUniversal(bundle: { nuget: { packageName: "OpenRewrite.Recipes.CSharp.Migration.Dotnet", version: "*-*" } }) {
    id
  }
  load_nuget_openrewrite_recipes_csharp_migration_tunit: installRecipesUniversal(bundle: { nuget: { packageName: "OpenRewrite.Recipes.CSharp.Migration.TUnit", version: "*-*" } }) {
    id
  }
  load_nuget_openrewrite_recipes_csharp_security: installRecipesUniversal(bundle: { nuget: { packageName: "OpenRewrite.Recipes.CSharp.Security", version: "*-*" } }) {
    id
  }
  load_go_github_com_moderneinc_recipes_go: installRecipesUniversal(bundle: { go: { packageName: "github.com/moderneinc/recipes-go" } }) {
    id
  }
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
