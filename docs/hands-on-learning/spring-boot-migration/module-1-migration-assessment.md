---
sidebar_label: "Module 1: Migration assessment"
description: Run an initial migration and gather code insight data in the Moderne Platform.
---

# Module 1: Migration assessment in the Moderne Platform

In this module, you will run the Spring Boot 4 migration recipe in the Moderne Platform, then use code insight recipes to find the biggest risks and blockers. The idea is to see what breaks before investing time in fixes.

## Exercise 1-1: Capture a DevCenter baseline

### Goals for this exercise

* Get an idea of the starting point for Java and Spring Boot versions

### Steps

1. Navigate to [app.moderne.io](https://app.moderne.io/) and sign in. Select **Moderne - Training** from the organization dropdown.
2. Click **DevCenter** in the left nav. DevCenter is a dashboard that shows the upgrade status of your repositories at a glance — Java versions, Spring Boot versions, security issues, and more.
3. Note the current status of Java and Spring Boot versions.
4. Keep this page handy so you can compare after upgrading each group of repositories.

<figure>
  ![DevCenter baseline showing Spring Boot, Java, and JUnit upgrade status across 11 repos](./assets/dev-center-baseline.png)
  <figcaption>_DevCenter baseline_</figcaption>
</figure>

## Exercise 1-2: Run the full migration recipe in the Moderne Platform

### Goals for this exercise

* Run the Spring Boot 4 migration recipe across an organization
* Inspect failures and identify migration blockers

### Steps

#### Step 1: Open the Moderne Platform

1. If you haven't already, navigate to [app.moderne.io](https://app.moderne.io/) and sign in.
2. Confirm that **Moderne - Training** is selected in the organization dropdown.

<figure>
  ![Organization selector with Moderne - Training selected under the Moderne group](./assets/moderne-training-org.png)
  <figcaption>_'Moderne - Training' org_</figcaption>
</figure>

#### Step 2: Create a migration recipe

1. Click **Builder** in the left navigation.

<figure>
  ![Left sidebar with Builder navigation link highlighted](../../user-documentation/moderne-platform/how-to-guides/assets/builder-link.png)
  <figcaption>_Builder link_</figcaption>
</figure>

2. Click **+ New recipe** at the bottom of the "Manage my recipes" screen. If the builder already has a recipe open, click the recipe name in the upper left and select **New**.

<figure>
  ![Recipe builder welcome modal with New recipe button highlighted](../../user-documentation/moderne-platform/how-to-guides/assets/recipe-welcome-modal.png)
  <figcaption>_Welcome modal_</figcaption>
</figure>

<figure>
  ![Recipe name dropdown opening to show the New option](../../user-documentation/moderne-platform/how-to-guides/assets/new-recipe-menu.gif)
  <figcaption>_New recipe menu_</figcaption>
</figure>

3. Enter the name `Try Spring Boot 4 Upgrade` and save.

<figure>
  ![New recipe modal with name set to Try Spring Boot 4](./assets/try-spring-boot-4.png)
  <figcaption>_New recipe modal_</figcaption>
</figure>

4. Mouse over the root node in the recipe list and click the `+` button.

<figure>
  ![Recipe builder showing the root node with an empty recipe list and search field](../../user-documentation/moderne-platform/how-to-guides/assets/list-recipe-details.gif)
  <figcaption>_Add recipes from the recipe list_</figcaption>
</figure>

5. Search for `Migrate to Spring Boot 4.0` ([`io.moderne.java.spring.boot4.UpgradeSpringBoot_4_0`](https://codegenomeproject.org/recipes/io.moderne.java.spring.boot4.UpgradeSpringBoot_4_0)) and select it.
6. Click **Add recipe**.

<figure>
  ![Add a recipe dialog with Migrate to Spring Boot 4.0 selected](./assets/add-spring-boot-4-recipe.png)
  <figcaption>_Add 'Migrate to Spring Boot 4.0' recipe_</figcaption>
</figure>

7. Click the `+` next to the root node in the recipe list again and search for `Verify compilation` ([`io.moderne.compiled.verification.VerifyCompilation`](https://codegenomeproject.org/recipes/io.moderne.compiled.verification.VerifyCompilation)) this time. Click **Add recipe** to add it.

<figure>
  ![Recipe list with Migrate to Spring Boot 4.0 and Verify compilation sub-recipes](./assets/try-spring-boot-4-custom-recipe.png)
  <figcaption>_Custom recipe to run Spring Boot migration and then verify compilation_</figcaption>
</figure>

#### Step 3: Run the recipe and review the migration

1. Run the recipe against the organization by clicking the **Dry Run** button above the recipe list. A dry run executes the recipe across all repositories in the selected organization and shows you what changes it would make, without actually modifying any code.
2. Open the change tree and click into a few files to review. Look for failures highlighted in the diffs by yellow squiggly lines.
3. Take a few minutes to review the failures and note missing or incompatible classes and dependencies.

Common blockers include:

   * Incompatible build tool versions, plugins, or inconsistent configuration
   * Third-party dependencies that are incompatible, no longer exist, or have moved
   * Generated code that is tied to older Java or Spring APIs
   * Inter-repository dependencies that need to be built in a specific order

In this workshop, you will likely see:

* Missing "Q" classes from QueryDSL code generation (for example, `QOrder`, `QInventory`)
* Test compile errors from Spring Boot test API changes or older JUnit versions
* Missing managed dependency versions caused by a Spring Boot starter being moved, replaced, or some particular functionality being deprecated or removed (for example, `spring-cloud-starter-zipkin` no longer managed by Spring Boot 4)

These are common migration speed bumps. The rest of the workshop is structured to handle them methodically.

<figure>
  ![Recipe results showing compilation errors from QueryDSL generated classes](./assets/build-failure-querydsl.png)
  <figcaption>_One example of a compilation error is caused by the QueryDSL code generator._</figcaption>
</figure>

:::tip
A migration dry run plus the `Verify compilation` recipe ([`io.moderne.compiled.verification.VerifyCompilation`](https://codegenomeproject.org/recipes/io.moderne.compiled.verification.VerifyCompilation)) gives you a quick picture of what will break before you start the real work.
:::

## Exercise 1-3: Run code insight recipes

### Goals for this exercise

* Identify Java versions and build tooling in use
* Discover current Spring Boot versions across your repositories
* Find `javax.*` usage hotspots and code generators

### Steps

#### Step 1: Understand your Java adoption

1. Click **Marketplace** in the left navigation to browse available recipes. Search for and select `Plan a Java version migration` ([`org.openrewrite.java.migrate.search.PlanJavaMigration`](https://codegenomeproject.org/recipes/org.openrewrite.java.migrate.search.PlanJavaMigration)).
2. Make sure **Moderne - Training** is still selected and click **Dry run** to run the recipe against the org.
3. After the recipe run, click on the **Data tables** tab. Some recipes do not modify code — instead they analyze it and produce structured output called "data tables." Download and open the `Java version migration plan` data table as a CSV or Excel file.

<figure>
  ![Data tables tab with Java version migration plan available for download](./assets/java-version-migration-plan-data-table.png)
  <figcaption>_Download the 'Java version migration plan' data table_</figcaption>
</figure>

:::note
You won't see any diff results when running this recipe. It only generates data tables that you can access from the **Data tables** tab.
:::

This helps you confirm the baseline Java versions and build tooling in use so you know what you are starting from. For this example, you're using Java 8 and Maven across the board.

#### Step 2: Inspect Spring Boot versions

1. From the Marketplace, search for and select `Dependency insight for Gradle and Maven` ([`org.openrewrite.java.dependencies.DependencyInsight`](https://codegenomeproject.org/recipes/org.openrewrite.java.dependencies.DependencyInsight)).
2. Configure the options:
   * **Group pattern:** `org.springframework.boot`
   * **Artifact pattern:** `*`
   * **Scope:** `runtime`
3. Click **Dry run** and wait for the recipe run to complete. Now open the `Dependencies in use` data table and download the CSV.
4. On the **Visualizations** tab, run the `Dependency usage visualization`. Visualizations offer interactive views of the data produced by the recipe run.

<figure>
  ![Dependency usage visualization with Run visualization button](./assets/dependency-usage-visualization.png)
  <figcaption>_'Dependency usage' visualization_</figcaption>
</figure>

The data table and visualization give you a distribution view of current Spring Boot versions, which is useful to help you cluster repos into upgrade groups.

#### Step 3: Find `javax.*` usage

While you can run libraries compiled with an older version of Java in newer versions of the JVM, the Java runtime has deprecated specific APIs and ultimately removed or refactored those as it has evolved. Perhaps the most prominent example of this is the many `javax.*` APIs that were moved out of the JVM and into the Jakarta namespace. When you see high `javax.*` usage, expect more work to move to `jakarta.*` during the Spring Boot 4 upgrade. 

1. From the Marketplace, search for and select `Find types` ([`org.openrewrite.java.search.FindTypes`](https://codegenomeproject.org/recipes/org.openrewrite.java.search.FindTypes)).
2. Configure the option:
   * **Fully qualified type name:** `javax..*`
3. Click **Dry run**.
4. Open the `Type uses` data table and note the top usage hotspots.

You can see that some of these projects use the validation and persistence APIs. This is something to keep an eye on to make sure that migration recipes upgrade to the new packages.

#### Step 4: Locate code generators (QueryDSL)

Code generators like QueryDSL are often the hardest blockers because they can emit code that is tightly coupled to older Java and Spring APIs.

1. From the Marketplace, search for and select `Find Maven plugins` ([`org.openrewrite.maven.search.FindPlugin`](https://codegenomeproject.org/recipes/org.openrewrite.maven.search.FindPlugin)).
2. Configure the options:
   * **Group ID:** `com.mysema.maven`
   * **Artifact ID:** `apt-maven-plugin`
3. Click **Dry run**.
4. Open the `SearchResults` data table and note which repos use QueryDSL.

You should see four services that are using QueryDSL as part of their persistence layer.

:::tip
Other useful code insight recipes you may want to explore later: `FindInternalJavaxApis` ([`org.openrewrite.java.migrate.search.FindInternalJavaxApis`](https://codegenomeproject.org/recipes/org.openrewrite.java.migrate.search.FindInternalJavaxApis)), `FindDeprecatedUses` ([`org.openrewrite.java.search.FindDeprecatedUses`](https://codegenomeproject.org/recipes/org.openrewrite.java.search.FindDeprecatedUses)), and `RelocatedDependencyCheck` ([`org.openrewrite.java.dependencies.RelocatedDependencyCheck`](https://codegenomeproject.org/recipes/org.openrewrite.java.dependencies.RelocatedDependencyCheck)).
:::

## Takeaways

* A full migration dry run surfaces real blockers before you start making changes.
* Code insight recipes help you quantify Java, Spring Boot, and `javax.*` usage hotspots.
* DevCenter gives you a baseline view to compare against after each wave.
