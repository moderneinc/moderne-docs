---
sidebar_label: "Module 3: Data tables and visualizations"
description: Understanding search markers, data tables, and visualizations.
---

# Module 3: Data tables, search markers, and visualizations

In this module, you'll explore how recipes can do more than transform code. They can also search for patterns, extract insights, and produce rich data outputs. One of the most powerful ideas in OpenRewrite is that these “searches” are **semantic**. Recipes operate on the Lossless Semantic Tree (LST), so searches aren’t limited to text or regex matching. They can match based on types, method signatures, and relationships in the code, even if that information is buried levels deep.

## Key concepts

### Data tables

[Data tables](../../user-documentation/moderne-platform/getting-started/data-tables.md) are structured outputs that recipes can produce alongside (or instead of) code changes. This output comes in the form of tabular data (like a spreadsheet) that can capture insights discovered during recipe execution.

Data tables are particularly useful when you want to:

* Extract attributes or inferences from code
* Generate reports about your codebase
* Analyze patterns across many repositories
* Track metrics like security vulnerabilities or technical debt

Recipes may include **recipe-specific data tables** with a custom set of columns defined by the recipe, but most recipes also include a few data tables by default: 

1. **Recipe performance table**: Provides insights into the recipe's execution (available for all recipes)
2. **Source file table**: Information about changed files (available when changes are made)
3. **Errors table**: Includes details of all errors produced by a recipe run (if there are errors)
4. **Search results table**: Available for any recipe that returns search results (see next section)

### Search result markers

For search recipes, in addition to (or instead of) a data table, recipes may add **search result markers** to matching LST elements so that matches are highlighted directly in diffs. When present, search markers:

* Visually highlight matches in the code diff view
* Allow other recipes to act on the marked elements
* Provide context about why something was marked

In code views, search markers typically appear in comments as `~~>` indicators near the matched code, and the corresponding matches are also listed in the `SearchResults` data table.

### Visualizations

[Visualizations](../../user-documentation/moderne-platform/getting-started/visualizations.md) provide graphical ways to explore the data produced by recipes. They can be:

* Complex diagrams showing relationships between nodes
* Interactive charts for exploring dependencies
* Visual representations for exploring large datasets

Not all recipes produce visualizations, but those that do offer powerful ways to understand your codebase at a glance.

## Exercise 3-1: Run search recipes and export data tables with the CLI

In this exercise, you'll run search-oriented recipes with the CLI and learn how to review results via search markers and exported data tables.

### Goals for this exercise

* Run search recipes with the CLI
* Review search results markers (when present)
* Export recipe data tables with `mod study`

### Steps

#### Step 1: Sync sources and build LSTs

1. Navigate back to your workspace directory:

```bash
cd ~/moderne-workshop
```

2. In the first module, you synced the source code from the `Sample Estate` organization and applied some changes to it from a recipe run. Because of that, your LSTs no longer accurately reflect the current code state. To make sure you have the most up-to-date LSTs, run the following command to build them locally:

```bash
mod build .
```

:::info
Building LSTs for the whole `Sample Estate` takes 30 minutes to an hour, because the CLI runs each repository's own build tooling to parse and type-attribute the code. The estate contains C#, Java, JavaScript, and Python repositories, so you will need the .NET SDK, a JDK, Node.js, and Python installed. If you run into JDK-related errors, verify that `java -version` works and that your environment is using a supported JDK.
:::

<details>
<summary>Reference output</summary>

```text
   ▛▀▀▚▖  ▗▄▟▜
   ▌   ▜▄▟▀  ▐
   ▛▀▀█▀▛▀▀▀▀▜
   ▌▟▀  ▛▀▀▀▀▜
   ▀▀▀▀▀▀▀▀▀▀▀
Moderne CLI 4.14.6

● Reading organization

Found 11 organizations containing 96 git repositories (1s)

● Building LST(s)

▶ ardalis/ApiEndpoints@refactor/common-static-analysis
    Build output will be written to file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/ardalis/ApiEndpoints/.moderne/build/20261202181752-D7FFj/build.log
    Starting C# solution parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/ardalis/ApiEndpoints/Ardalis.ApiEndpoints.sln
    Discovered 69 files to parse
    ✓ .NET (15s)
▶ danielgerlag/workflow-core@refactor/common-static-analysis
    Build output will be written to file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/danielgerlag/workflow-core/.moderne/build/20261202181752-D7FFj/build.log
    Starting C# solution parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/danielgerlag/workflow-core/WorkflowCore.sln
    Discovered 776 files to parse
    ✓ .NET (1m)
▶ ElectronNET/Electron.NET@refactor/common-static-analysis
    Build output will be written to file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/ElectronNET/Electron.NET/.moderne/build/20261202181752-D7FFj/build.log
    Starting project parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/ElectronNET/Electron.NET/src/ElectronNET.WebApp/ElectronHostHook
    Discovered 10 files to parse
    Starting project parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/ElectronNET/Electron.NET/src/ElectronNET.Host
    Discovered 60 files to parse
    Starting project parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/ElectronNET/Electron.NET/src/ElectronNET.Samples.ElectronHostHook/ElectronHostHook
    Discovered 5 files to parse
    Starting C# solution parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/ElectronNET/Electron.NET/nuke/_build.csproj
    Discovered 8 files to parse
    Starting C# solution parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/ElectronNET/Electron.NET/src/ElectronNET.Lean.sln
    Discovered 208 files to parse
    Starting C# solution parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/ElectronNET/Electron.NET/src/ElectronNET.sln
    Discovered 286 files to parse
    ✓ JavaScript (45s)
▶ fluentscheduler/FluentScheduler@refactor/common-static-analysis
    Build output will be written to file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/fluentscheduler/FluentScheduler/.moderne/build/20261202181752-D7FFj/build.log
    Starting C# solution parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/fluentscheduler/FluentScheduler/FluentScheduler.sln
    Discovered 74 files to parse
    ✓ .NET (6s)
▶ genaray/Arch@refactor/common-static-analysis
    Build output will be written to file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/genaray/Arch/.moderne/build/20261202181752-D7FFj/build.log
    Starting C# solution parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/genaray/Arch/Arch.sln
    Discovered 149 files to parse
    ✓ .NET (23s)
▶ loic-sharma/BaGet@refactor/common-static-analysis
    Build output will be written to file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/loic-sharma/BaGet/.moderne/build/20261202181752-D7FFj/build.log
    Starting C# solution parsing: /Users/somebody/moderne-workshop/C# Estate/C# Core/loic-sharma/BaGet/BaGet.sln
    Discovered 322 files to parse
    ✓ .NET (20s)
... (90 more repositories)
Done (28m 46s)

Built 78 repositories.

● What to do next
    > Run mod run . --recipe=<RecipeName>
    > Analyze build results with mod trace builds analyze . --last-build
    > Run mod log builds add . logs.zip --last-build to aggregate build logs

PARTIAL SUCCESS: mod partially succeeded with an exception

● Cause:
src/test/java/org/rrd4j/graph/TemplateTest.java:[41,6] incompatible types: org.rrd4j.graph.Rule cannot be converted to java.lang.annotation.Annotation

● What went wrong:
18 repositories failed to build. The first failure was on rrd4j/rrd4j@refactor/common-static-analysis, as shown above.

Failures by reason:
  3  (use -source 8 or higher to enable lambda expressions)
  1  'java.lang.String org.gradle.api.artifacts.Configuration.getUploadTaskName()'
  1  'java.util.Set org.gradle.api.artifacts.LenientConfiguration.getArtifacts(org.gradle.api.specs.Spec)'
  1  (see https://errorprone.info/bugpattern/NullArgumentForNonNullParameter)
  1  An unknown compilation problem occurred
  1  Could not transfer artifact from/to com.springsource.repository.bundles.external (https://repository.springsource.com/maven/bundles/external): repository.springsource.com
  1  both method addAll(java.util.Collection<? extends E>) in java.util.ArrayList and method addAll(java.util.List<java.lang.String>) in org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow match
  1  both method registerMessageListener(org.apache.rocketmq.client.consumer.listener.MessageListenerConcurrently) in org.apache.rocketmq.client.consumer.DefaultMQPushConsumer and method registerMessageListener(org.apache.rocketmq.client.consumer.listener.MessageListenerOrderly) in org.apache.rocketmq.cl
  1  core/common/src/test/java/com/alipay/sofa/rpc/common/utils/ClassTypeUtilsTest.java:[35,24] incompatible types: java.lang.Object is not a functional interface
  1  findsecbugs-samples-deps/src/main/java/android/os/Parcel.java:[565,9] unreachable statement
  and 6 other reasons

● Try:
▶ Report to support@moderne.io

MOD PARTIALLY SUCCEEDED in (28m 46s)
```

</details>

This may take an hour or more. Feel free to continue to the next exercise and come back once it finishes.

:::warning
You might still see `The latest LST is not up to date` for some repositories even after running `mod build .` (for example, if a repo failed to build, the checkout changed after the build, or the CLI used a downloaded LST that doesn’t match your local sources). You may also see some repositories fail to build the LST. In either case, recipes can still run on repos with LSTs, so you can safely continue the exercise.
:::

:::tip
By default, `mod build` may try to download LSTs from Moderne if they’re available. To force a local build, use `mod build . --no-download`.
:::

#### Step 2: Run a search recipe that produces a report

1. Run a search recipe to find specific method calls:

```bash
mod run . --recipe org.openrewrite.java.search.FindMethods -PmethodPattern="java.util.List add(..)"
```

:::tip
The `-P` flag sets a recipe option at runtime, similarly to how you set options under a recipe in YAML in Module 2. Here, we’re setting the `methodPattern` option for `FindMethods` to target a specific method signature. For more detail on the pattern syntax, see the OpenRewrite [method patterns reference](../../user-documentation/recipes/authoring-recipes/references/method-patterns.md).
:::

<details>
<summary>Reference output</summary>

```text
   ▛▀▀▚▖  ▗▄▟▜
   ▌   ▜▄▟▀  ▐
   ▛▀▀█▀▛▀▀▀▀▜
   ▌▟▀  ▛▀▀▀▀▜
   ▀▀▀▀▀▀▀▀▀▀▀
Moderne CLI 4.14.6

● Reading organization

Found 11 organizations containing 96 git repositories (1s)

● Running recipe org.openrewrite.java.search.FindMethods

▶ naveenchr/SeleniumTDD@refactor/common-static-analysis
    ● Update(src/main/java/com/test/framework/BaseClass.java)
        196           logger.debug(testCaseID);
        197   
        198           List<Long> testRunInfo = new ArrayList<>();
        199           testRunInfo.add(tcStartTime);
        200           testRunInfo.add(tcEndTime);
        201           if (executionStatus) {
        202               testRunInfo.add(1L);
        203           } else {
        204               testRunInfo.add(0L);
        205           }
        206   
        207           logger.debug("testRunInfo :{} ", testRunInfo);
        208   
    
    ✓ Recipe run complete
▶ techa03/goodsKill@refactor/common-static-analysis
    ● Update(goodskill-spring-boot-starter/src/main/java/com/goodskill/autoconfigure/oauth2/OAuth2LoginConfig.java)
         47           OAuth2ClientPropertiesMapper oAuth2ClientPropertiesMapper = new OAuth2ClientPropertiesMapper(properties);
         48           Collection<ClientRegistration> values = oAuth2ClientPropertiesMapper.asClientRegistrations().values();
         49           List<ClientRegistration> registrations = new ArrayList<>(values);
         50           registrations.add(giteeClientRegistration());
         51           registrations.add(goodskillClientRegistration());
         52           return new InMemoryClientRegistrationRepository(registrations);
         53       }
         54   
         55   
    
    ✓ Recipe run complete
▶ paulc4/microservices-demo@refactor/common-static-analysis
    ● Update(src/test/java/io/pivotal/microservices/accounts/AccountsControllerTests.java)
         26               List<Account> accounts = new ArrayList<Account>();
         27   
         28               if (ACCOUNT_1_NAME.toLowerCase().indexOf(partialName.toLowerCase()) != -1)
         29                   accounts.add(theAccount);
         30   
         31               return accounts;
         32           }
         33   
    
    ✓ Recipe run complete
... (93 more repositories)
Done (42s)

43m 3s saved by using previously built LSTs
91h 15m saved by using recipes

Produced results for 96 repositories.

● What to do next
    > Run mod study to examine the following data tables produced by this recipe:
          > mod study . --last-recipe-run --data-table MethodCalls
          > mod study . --last-recipe-run --data-table RecipeRunStats
          > mod study . --last-recipe-run --data-table SearchResults
          > mod study . --last-recipe-run --data-table SourcesFileResults
    > Run mod trace runs analyze . --last-run to launch an interactive trace analyzer for this recipe run
    > Run mod log runs add . logs.zip --last-recipe-run to aggregate run logs
    > Examine run telemetry at file:///Users/somebody/moderne-workshop/.moderne/run/20261202184641-4ndwH/trace.csv

MOD SUCCEEDED in 43s
```

</details>

This is a search-only recipe and should not modify source code.

2. Examine the output. For each repository with matches, the CLI prints the matching lines under an `● Update(<file>)` heading. A search recipe produces no patch to apply, so there is no `Fix results` link.
   * If the recipe produced data tables, you’ll see suggested `mod study` commands you can run next.

#### Step 3: Export data tables with `mod study`

After running a recipe, the CLI will suggest commands to view data tables:

```bash
● What to do next
    > Run mod study to examine the following data tables produced by this recipe:
          > mod study . --last-recipe-run --data-table MethodCalls
          > mod study . --last-recipe-run --data-table RecipeRunStats
          > mod study . --last-recipe-run --data-table SearchResults
          > mod study . --last-recipe-run --data-table SourcesFileResults
    > Run mod trace runs analyze . --last-run to launch an interactive trace analyzer for this recipe run
    > Run mod log runs add . logs.zip --last-recipe-run to aggregate run logs
    > Examine run telemetry at file:///Users/somebody/moderne-workshop/.moderne/run/20261202184641-4ndwH/trace.csv
```

1. Export the `MethodCalls` data table:

```bash
mod study . --last-recipe-run --data-table MethodCalls
```

<details>
<summary>Reference output</summary>

```text
   ▛▀▀▚▖  ▗▄▟▜
   ▌   ▜▄▟▀  ▐
   ▛▀▀█▀▛▀▀▀▀▜
   ▌▟▀  ▛▀▀▀▀▜
   ▀▀▀▀▀▀▀▀▀▀▀
Moderne CLI 4.14.6

● Reading organization

Found 11 organizations containing 96 git repositories (1s)
Found recipe run 20261202184641-4ndwH

● Building CSV output for each organization

▶ C# Core
    No data table output for this organization
▶ C# Pomelo
    No data table output for this organization
▶ C# Estate
    No data table output for this organization
▶ Legacy Java Apps
    ✓ Data table produced at file:///Users/somebody/moderne-workshop/Java%20Estate/Java%20Apps/Legacy%20Java%20Apps/.moderne/run/20261202184641-4ndwH/datatables/org.openrewrite.java.table.MethodCalls.csv
▶ Java Apps
    ✓ Data table produced at file:///Users/somebody/moderne-workshop/Java%20Estate/Java%20Apps/.moderne/run/20261202184641-4ndwH/datatables/org.openrewrite.java.table.MethodCalls.csv
▶ Java Estate
    ✓ Data table produced at file:///Users/somebody/moderne-workshop/Java%20Estate/.moderne/run/20261202184641-4ndwH/datatables/org.openrewrite.java.table.MethodCalls.csv
▶ JavaScript Estate
    No data table output for this organization
▶ Python Core
    No data table output for this organization
▶ Python Data
    No data table output for this organization
▶ Python Estate
    No data table output for this organization
▶ Sample Estate
    ✓ Data table produced at file:///Users/somebody/moderne-workshop/.moderne/run/20261202184641-4ndwH/datatables/org.openrewrite.java.table.MethodCalls.csv
Done (1s)

Data tables for each organization with rows are linked above

MOD SUCCEEDED in 1s
```

</details>

This creates a CSV file for each organization that produced rows, listing the method calls found by the recipe. Open one by using ctrl-click (Windows), command-click (Mac), or copying the path, in whatever spreadsheet application you prefer. If you'd rather have an Excel file, pass `--output-file` with a path ending in `.xlsx`.

2. Export `SearchResults` data table:

```bash
mod study . --last-recipe-run --data-table SearchResults
```

This will have similar output to the `MethodCalls` table, but this is a table that is provided whenever search markers are added to the code, regardless of whether the results are also included in a different table (like `MethodCalls`). Open the generated CSV file(s) and compare the search marker highlights in the diff view from the previous step with rows in the exported `SearchResults` file.

### Takeaways

* Search recipes can find code patterns semantically (type-aware), not via text matching
* When present, search markers highlight matches directly in diffs
* Data tables can be exported and analyzed outside the CLI with `mod study`

## Exercise 3-2: Explore data tables and visualizations in the Platform

In this exercise, you'll run recipes in the Moderne Platform and use the `Data Tables` and `Visualizations` views to explore results.

### Goals for this exercise

* Run recipes using the Platform UI
* Download data tables from the Platform
* Explore visualizations when available

### Steps

#### Step 1: Run a recipe and open its results

1. Navigate to [app.moderne.io](https://app.moderne.io/) and sign in if you're not already.
2. Make sure the `Sample Estate` organization is still selected.
3. From the Marketplace, search for and select `Dependency insight for Gradle and Maven`.
4. Configure the options using a broad pattern to get results across many repositories:
   * **Group pattern:** `*`
   * **Artifact pattern:** `jackson*`
   * You can leave all of the other options blank/default.

<figure>
![Dependency insight recipe options with group pattern and artifact pattern fields](./assets/dependency-insight-configure.png)
<figcaption>_Configuring the Dependency Insight recipe_</figcaption>
</figure>

5. Click **Dry Run** to kick off the recipe.
6. When it's finished, notice the results don't show a diff with the usual red/green styling, but rather highlight the search results in yellow. The code still includes the markers as you saw in the previous exercise (e.g. `/*~~>*/`), but the UI renders them as highlighted code to make it easier to see and understand. If you mouseover a highlighted portion, you will see some additional detail.

<figure>
![Diff view with Jackson dependencies highlighted in yellow and search result tooltip](./assets/search-results-ui.png)
<figcaption>_Highlighted search results in the platform_</figcaption>
</figure>

#### Step 2: Explore visualizations and download data tables in the platform

1. From the recipe results page, open the `Visualizations` tab and run the `Dependency usage` visualization.

<figure>
![Visualizations tab with Dependency usage selected, showing a sample preview of the violin chart and a Run button](./assets/run-dependency-usage-visualization.png)
<figcaption>_Click **Run** to see the violin chart for your data._</figcaption>
</figure>

2. Once it renders, you will see a **violin chart** showing the version distribution for the specified libraries across repositories.
3. Now return to the results screen and open the `Data Tables` tab. Download the `Dependencies in use` table as a CSV or Excel file and open it in your preferred application for deeper analysis. This table is what's driving the underlying data for the visualization you just saw.

<figure>
![Data tables tab listing the five tables the recipe produced, each with Inspect and Download CSV buttons](./assets/download-dependency-usage-data-table.png)
<figcaption>_Click **Download CSV**, or open the dropdown next to it to pick another format._</figcaption>
</figure>

#### Step 3: Run a recipe that produces a vulnerability report

1. To see one more kind of visualization, return to the Marketplace and search for the `Find and fix vulnerable dependencies` recipe.
2. Run the recipe and click on the `Visualizations` tab on the results page once it's completed.
3. Run the `Dependency vulnerability profile` visualization. You don't need to provide any options.
4. Once it renders, you will see a stacked bar chart representing dependency vulnerabilities categorized by severity level and fix type. Mouseover any of the bars for more detailed numbers.
5. If you want to explore the corresponding data table as before, download the `Vulnerability report` on the `Data Tables` tab to get the CSV.

### Takeaways

* The Platform makes it easy to review results, download tables, and explore visualizations.
* Data tables are the source of “tabular” outputs. Visualizations are graphical views of those outputs.

## Learn more

* [Getting started with data tables](../../user-documentation/moderne-platform/getting-started/data-tables.md)
* [Getting started with visualizations](../../user-documentation/moderne-platform/getting-started/visualizations.md)
* [Working with data tables in the CLI](../../user-documentation/moderne-cli/getting-started/cli-intro.md#working-with-data-tables)
