---
title: Proof of value (POV) process
sidebar_label: Proof of value process
description: Describes what a typical proof of value process looks like.
---

import ReactPlayer from '@site/src/components/VideoPlayer';
import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# Proof of value (POV) process

:::info
Before starting the POV process, make sure your team has completed the [prerequisites checklist](./proof-of-value-prerequisites.md).
:::

Moderne automates code maintenance tasks like framework migrations, security vulnerability fixes, and code quality improvements. Work that traditionally takes months can be completed in minutes, freeing developers to focus on delivering business value.

In this guide, we will walk you through what a typical POV looks like. You'll start with simpler tasks, like code quality improvements, and then work your way up to larger migrations. Along the way, you'll use a coding agent to run Moderne recipes across all of your repositories at once.

We won't try to finish an entire migration during the POV. Instead, the goal is to show you and your leadership that your developers _can_ finish one with Moderne. The same goes for all of the security and modernization work you'll need to do in the future.

Moderne's value lies in working horizontally across all of your repositories simultaneously. Consider a modernization task that needs to happen across 125 repositories:

<figure>
  ![Grid showing 80% modernized with 100 of 125 repositories completed horizontally](./assets/horizontal-moderne-way.png)
  <figcaption>**The Moderne approach**: Even if you only complete 80% of the work on each repository, that's 80% progress business-wide (100 of 125 tasks done).</figcaption>
</figure>

<figure>
  ![Grid showing 4% modernized with only 5 of 125 repositories completed sequentially](./assets/horizontal-traditional-way.png)
  <figcaption>**The traditional approach**: If you fully complete one repository before moving to the next, you achieve 100% on that single repo, but that's only 4% progress across the organization (5 of 125 tasks).</figcaption>
</figure>

This is why the POV focuses on making changes across many repositories at once. We won't try to get any single repository to 100%.

During the POV, we will also teach you how to use building block recipes and how to write your own. Those are what will start to close that last 20%. After the POV, we will keep working with you on the rest.

## Proof of value steps

<Tabs>
<TabItem value="platform" label="Moderne Platform">

1. **Platform provisioning** - Moderne provisions an isolated platform in your chosen cloud provider and region (takes ~1 hour).

2. **Mass Ingest** - Your team [sets up an ingestion pipeline](../../../administrator-documentation/moderne-platform/how-to-guides/mass-ingest.md) to build and publish LST artifacts for your repositories. You should start with 100 or more diverse repositories for best results. This step does not require you to make any changes to the repositories themselves (such as installing build plugins).

3. **Connector setup** - Your team sets up the Moderne Connector following our [Connector configuration doc](../../../administrator-documentation/moderne-platform/how-to-guides/connector-configuration/connector-config.md). The Connector runs as a Docker image or JAR and connects to your source code manager (SCM) and artifact repository using read-only service accounts (takes less than 1 hour with accounts ready).

4. **Install the Moderne CLI** - Follow the [installation steps in the CLI documentation](../../moderne-cli/getting-started/cli-intro.md#installation-and-configuration) to install the CLI and log in to your tenant. You'll need the CLI to start the agent chats in the rest of this guide.

5. **Set up your coding agent** - Install one of the [agents that agent chat supports](../../agent-tools/agent-chat.md#supported-agents), such as Claude Code, and check that it meets the [agent chat requirements](../../agent-tools/agent-chat.md#requirements). Start the agent once on its own to make sure you are logged in to it.

6. **Run the prompts** - Each recipe in the sections below comes with a command that starts an [agent chat](../../agent-tools/agent-chat.md) with a prompt. Create an empty directory, copy the command into a terminal there, and replace `<your organization>` with the name of your organization in Moderne. The agent will find the right recipes, run them in Moderne against every repository in that organization, and tell you what it found.

</TabItem>
<TabItem value="cli" label="Moderne CLI">

1. **Install the Moderne CLI** – Follow the [installation steps in the CLI documentation](../../moderne-cli/getting-started/cli-intro.md#installation-and-configuration) to install the CLI for your platform.
    * **Note:** You may experience a few speed bumps related to your internal nexus/scanners that block recipe JARs. For example, the Spring migrations recipes have migrations going back a few major versions. Those versions call out now vulnerable dependencies – but those calls may get blocked by your firewall as it doesn't recognize what the purpose of the recipe is. Ideally this is not an issue, but if it is, please let us know, and we'll work together with you to address it.

2. **Clone repos to your local machine** – In order for the CLI to run recipes against your code, you will need to provide it with [a repos.csv file](../../moderne-cli/references/repos-csv.md).
    * Once you've created the `repos.csv` file, create a directory somewhere on your machine and run the following command:
        ```bash
        mod git sync csv . repos.csv --with-sources
        ```

3. **Build LSTs for the repos you cloned** – With all of the repositories cloned to your machine, you'll need to build the LSTs for them by running the following command:
        ```bash
        mod build .
        ```
    
    * **Note**: All of your LSTs may not build successfully. This is a normal experience during initial ingestion as there are always unique configurations and environmental factors that need to be accounted for. We can work with you to investigate these issues on a call.
      * The CLI stack trace will give some hints as to the issue. There is also a `build.log` file produced for every repo that will contain more context. You can also run the following command to aggregate the build logs:

      ```bash
      mod log builds add . logs.zip --last-build
      ```
      
      * **Common reasons LSTs may fail to build:**
        * Using Java versions older than Java 8
        * Partially checked-in or outdated wrapper files that are not used in CI
        * Builds that depend on system properties or environment variables that are set locally or in CI but not documented
        * Using Gradle versions older than 4.10
        * Non-standard locations for Maven's `settings.xml` or local repository
        * Unusual Maven profile activation conditions

4. **Add your CLI key** – By now, you should have received a CLI key for the purposes of this POV. Run the following command to add the key, which will allow you to download and run recipes:

    ```bash
    mod config license edit <insert provided key here>
    ```

5. **Install the recipes** – Install the recipe modules used by the recommended recipes below. This single command covers every recipe in this guide:

    ```bash
    mod config recipes jar install org.openrewrite.recipe:rewrite-all:LATEST org.openrewrite.recipe:rewrite-static-analysis:LATEST org.openrewrite.recipe:rewrite-java-security:LATEST org.openrewrite.recipe:rewrite-java-dependencies:LATEST org.openrewrite.recipe:rewrite-sql:LATEST org.openrewrite.recipe:rewrite-spring:LATEST org.openrewrite.recipe:rewrite-logging-frameworks:LATEST org.openrewrite.recipe:rewrite-testing-frameworks:LATEST org.openrewrite.recipe:rewrite-migrate-java:LATEST io.moderne.recipe:rewrite-cryptography:LATEST io.moderne.recipe:rewrite-spring:LATEST io.moderne.recipe:rewrite-prethink:LATEST io.moderne.recipe:rewrite-devcenter:LATEST
    ```

    * **Note**: This installs only the modules needed for the proof of value recipes. To install every available recipe module instead, copy and run the [Moderne CLI command under CLI installation](../../recipes/lists/latest-versions-of-every-openrewrite-module.md#cli-installation).

6. **Set up your coding agent** – Install one of the [agents that agent chat supports](../../agent-tools/agent-chat.md#supported-agents), such as Claude Code, and check that it meets the [agent chat requirements](../../agent-tools/agent-chat.md#requirements). Start the agent once on its own to make sure you are logged in to it.

7. **Run the prompts** – Each recipe in the sections below comes with a command that starts an [agent chat](../../agent-tools/agent-chat.md) with a prompt. Run it from the directory that holds your repositories. Before you run each command, remove `--org "<your organization>"` from it. Without that option, the agent will [work on the LSTs you built in step 3](../../agent-tools/agent-chat.md#without-a-moderne-platform-organization).

</TabItem>
</Tabs>

The recipes below go from simple to complex. Each one links to its page in the [recipe catalog](https://codegenomeproject.org/recipes), where you can read what it does.

:::tip
The commands in this guide use Claude Code. If you use a different agent, replace `claude` with its name. For example, `mod copilot chat` will start GitHub Copilot, and `mod codex chat` will start OpenAI Codex. You can find the full list under [supported agents](../../agent-tools/agent-chat.md#supported-agents).
:::

:::warning
Agent chat lets the agent work without asking for your approval first. It will run commands and edit files on its own.

To keep it from going further than you want, each prompt that changes code ends with "don't commit anything or open pull requests". We recommend leaving that in until you're ready for the agent to commit its changes.
:::

## Code quality recipes

### [Common static analysis issues](https://codegenomeproject.org/recipes/org.openrewrite.staticanalysis.CommonStaticAnalysis)

> Resolves common static analysis issues (SAST issues) to improve code quality, fix mistakes, eliminate legacy patterns, and resolve performance issues.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Fix the common static analysis issues across these repositories. Show me what would change and how much time it saves, but don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![Code diff showing static analysis fixes adding curly braces to if statements](./assets/code-quality-saas.png)
  <figcaption>_Static analysis fixes_</figcaption>
</figure>

## Code search and impact analysis

Many developers use Moderne every day for code search. Need to plan a refactor? Want to understand how an API is used? Trying to assess security concerns? All of these questions can be answered by searching across your repositories.

This is possible because Moderne treats your code like a data warehouse. Our type-aware search capabilities go far beyond simple text searches. They understand your code's structure, inheritance hierarchies, and semantic relationships. It's effectively like running a database query across your entire codebase.

One of the most powerful applications of search is **impact analysis** – understanding what will be affected before you make changes. Checking the scope of a potential transformation ahead of time gives you confidence before running large-scale refactors or migrations.

To learn more about impact analysis and how to automate it, check out this video:

<ReactPlayer className="reactPlayer" url='https://youtu.be/jMxSWB5jJ5M?t=306' controls="true" />

### Code Search

Imagine you wanted to find every place you used `StringUtils.isEmpty`. A text search would give you matches from Apache Commons, Spring, and whatever else happened to define a method with that name.

A better way to search for code is with Moderne [Code Search](./code-search.md). Since it's built on an index of your LSTs, it knows which `isEmpty` is which - and it can answer questions about dependencies, inheritance, and annotations that text search can't.

To explore Code Search further, select which product you're evaluating and then follow the instructions below:

<Tabs>
<TabItem value="platform" label="Moderne Platform">

Navigate to your Moderne tenant and click on **Code search** in the left nav bar. Ensure you've selected the organization you want to search and type in a query (or select one of the examples).

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![Navigating to Code Search and searching for code](./assets/FullCodeSearch.gif)
  <figcaption>_Navigating to Code Search and searching for code_</figcaption>
</figure>

By default, searches disappear once you leave the page. If you find something worth sharing (say, every call to a deprecated API), click **Save and export**. Moderne will run the search across the whole organization, save the matches to a data table, and list the search in the [activity view](./activity-view.md) next to your recipe runs.

Since a saved search is also a changeset, you can use the CLI to [pull down exactly the repositories that matched](../../moderne-cli/cli-reference.md#mod-git-sync-moderne) when you're ready to make changes.

You can also ask an agent a question about your code. The agent will use Code Search to answer it:

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Which of these repositories still depend on JUnit 4?"
```

</TabItem>
<TabItem value="cli" label="Moderne CLI/DX">

Open up a terminal and navigate to the root directory of your repositories. Then start an agent chat with a question about your code. The agent will use Code Search to answer it:

```bash
mod claude chat . \
  --prompt "Which of these repositories still depend on JUnit 4?"
```

</TabItem>
</Tabs>

Here are some ideas for how you might use Code Search to gain insights about your code. You can type each query into the Platform, or ask the agent the question:

| Question                                         | Query                                                              |
|--------------------------------------------------|--------------------------------------------------------------------|
| Which repositories still depend on JUnit 4?      | `dependency:junit:junit:4.x select:file`                           |
| Where is a specific API called?                  | `call:org.apache.commons.lang3.StringUtils.isEmpty`                |
| Which classes extend a framework type?           | `extends:WebSecurityConfigurerAdapter`                             |
| Which classes carry an annotation?               | `annotated:org.springframework.web.bind.annotation.RestController` |
| Where does production code print to the console? | `System.out.println -file:src/test`                                |

For more information on customizing queries, check out the [Code Search guide](./code-search.md#writing-queries) and the [Code Search query reference](../../agent-tools/code-search.md#query-reference).

Code Search isn't the answer to everything, though. It can't count lines or produce a structure report like a bill of materials. This is where recipes come into play - such as the ones listed below.

### [Language composition report](https://codegenomeproject.org/recipes/org.openrewrite.LanguageComposition)

> Counts the lines of source code and data formats parsed across your repositories, broken down per repository, per folder, and per file. It makes no changes to your code, making it the fastest way to judge up front what kinds of projects you're dealing with — which languages and frameworks are present, and at what scale — before planning any deeper work.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Please identify what languages exist across these repositories and tell me how many lines of code there are for each language."
```

#### Recipe results

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![Language composition visualization showing the breakdown of programming languages and data file formats across repositories](./assets/language-composition-example.png)
  <figcaption>_Understanding the language composition of your repositories_</figcaption>
</figure>

### [Find sensitive API endpoints](https://codegenomeproject.org/recipes/org.openrewrite.java.security.search.FindSensitiveApiEndpoints)

> Discovers REST API endpoints that handle sensitive data. Essential for security audits, understanding data exposure, and planning privacy improvements.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Which REST API endpoints in these repositories handle personal data such as names and email addresses?"
```

#### Recipe results

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![Spring controller with highlighted Owner return type on findOwner endpoint](./assets/find-sensitive-api-endpoints-1.png)
  <figcaption>_Identifying sensitive API endpoints for security review_</figcaption>
</figure>

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![Search result popup showing Person getLastName and getFirstName as sensitive fields](./assets/find-sensitive-api-endpoints-2.png)
  <figcaption>_Sensitive values can be found on super classes of types used in API endpoints_</figcaption>
</figure>

### [Find SQL statements](https://codegenomeproject.org/recipes/org.openrewrite.sql.FindSql)

> Identifies SQL statements in your codebase, including those constructed through string concatenation. Useful for understanding database dependencies, finding potential SQL injection vulnerabilities, and planning schema changes.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Find every SQL statement in these repositories and tell me which tables and columns they use."
```

#### Recipe results

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![Java code with highlighted SQL SELECT statements in JPA named query annotations](./assets/find-sql-example.png)
  <figcaption>_Discovering SQL statements across the codebase_</figcaption>
</figure>

### [Find call graph](https://codegenomeproject.org/recipes/org.openrewrite.FindCallGraph)

> Produces a data table where each row represents a method call.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Which methods in these repositories are called from the most places?"
```

#### Recipe results

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![JSON call graph data table showing caller and callee method relationships](./assets/call-graph.png)
  <figcaption>_Example call graph._</figcaption>
</figure>

### [Find Spring API endpoints](https://codegenomeproject.org/recipes/org.openrewrite.java.spring.search.FindApiEndpoints)

> Find all HTTP API endpoints exposed by Spring applications. More specifically, this marks method declarations annotated with `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`, and `@PatchMapping` as search results.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "What HTTP endpoints do the Spring applications in these repositories expose?"
```

#### Recipe results

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![Spring controller with highlighted GetMapping and PostMapping endpoint annotations](./assets/spring-api-endpoints.png)
  <figcaption>_Finding Spring API endpoints._</figcaption>
</figure>

### [Software bill of materials](https://codegenomeproject.org/recipes/org.openrewrite.java.dependencies.SoftwareBillOfMaterials)

> Produces a software bill of materials (SBOM) for a project. An SBOM is a complete list of all dependencies used in a project, including transitive dependencies. The produced SBOM is in the CycloneDX XML format. Supports Gradle and Maven. Places a file named `sbom.xml` adjacent to the Gradle or Maven build file.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Produce a software bill of materials for each of these repositories. Don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![Generated CycloneDX XML SBOM file showing component metadata and dependencies](./assets/sbom-example.png)
  <figcaption>_Example of an SBOM file created from the recipe._</figcaption>
</figure>

### [Post quantum cryptography](https://codegenomeproject.org/recipes/io.moderne.cryptography.PostQuantumCryptography)

> This recipe searches for instances in code that may be impacted by post quantum cryptography. Applications may need to support larger key sizes, different algorithms, or use crypto agility to handle the migration. The recipe includes detection of hardcoded values that affect behavior in a post-quantum world, programmatic configuration that may prevent algorithm changes, and general cryptographic usage patterns that should be reviewed.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Are these repositories ready for post-quantum cryptography?"
```

#### Recipe results

<figure style={{maxWidth: '700px', margin: '0 auto'}}>
  ![Java code with highlighted cryptographic usage patterns flagged for post-quantum review](./assets/post-quantum.png)
  <figcaption>_Identifying code that will be affected by post quantum cryptography._</figcaption>
</figure>

### [Dependency insight for Gradle and Maven](https://codegenomeproject.org/recipes/org.openrewrite.java.dependencies.DependencyInsight)

> Finds all dependencies (including transitive) across Gradle and Maven projects. Useful for identifying version inconsistencies that can cause runtime issues.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Which versions of the Jackson libraries do these repositories use? Include transitive dependencies."
```

#### Recipe results

<figure>
  ![DependenciesInUse data table with repository, group, artifact, version, and depth columns](./assets/dependency-insight-dt.png)
  <figcaption>_A data table that includes information about what repositories use the dependency we specified above._</figcaption>
</figure>

<figure style={{maxWidth: '400px', margin: '0 auto'}}>
  ![Violin chart showing Jackson artifact version distribution across repositories](./assets/dep-insight-vis.png)
  <figcaption>_A visualization generated from the recipe results that shows the different versions of the specified dependencies across the selected repositories._</figcaption>
</figure>

## Logging improvements

### [Parameterize SLF4J logging statements](https://codegenomeproject.org/recipes/org.openrewrite.java.logging.slf4j.ParameterizedLogging)

> Converts string concatenation in log statements to parameterized logging for significant performance boosts, especially when log levels are disabled.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Change the SLF4J log statements in these repositories to use parameterized logging. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '500px', margin: '0 auto'}}>
  ![Code diff replacing string concatenation in logger.debug with parameterized placeholders](./assets/parameterized-logging-saas.png)
  <figcaption>_Logging improvements_</figcaption>
</figure>

### [Complete exception logging](https://codegenomeproject.org/recipes/org.openrewrite.java.logging.slf4j.CompleteExceptionLogging)

> Ensures exceptions are logged with full stack traces rather than just messages. Many exception types lack useful messages, and stack traces are critical for debugging.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Fix the places in these repositories where an exception is logged without its stack trace. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '500px', margin: '0 auto'}}>
  ![Code diff adding ioException parameter to log.warn for complete stack trace logging](./assets/complete-exception-saas.png)
  <figcaption>_Adding useful exceptions to logs_</figcaption>
</figure>

### [SLF4J best practices](https://codegenomeproject.org/recipes/org.openrewrite.java.logging.slf4j.Slf4jBestPractices)

> Applies a comprehensive set of SLF4J logging best practices in a single recipe. Bundles both recipes above and adds more, including naming loggers for their enclosing class, making logger fields `private`, parameterizing `String.format()` and `MessageFormat.format()` calls, unpacking object arrays into varargs, guarding expensive log statements, stripping unnecessary `toString()` calls, and removing redundant log level guards. Because it captures more improvements in a single run, it surfaces greater estimated time savings during a proof of value.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Apply SLF4J logging best practices across these repositories. Show me what would change, but don't commit anything or open pull requests."
```

## DevCenter

A [DevCenter](https://codegenomeproject.org/recipes/io.moderne.devcenter.DevCenterStarter) gives you a high-level, single-page overview of where every repository in your organization stands. It tracks upgrade and migration progress (such as Spring Boot, Java, and JUnit versions), surfaces outstanding security issues, suggests how to upgrade, and reports organization statistics like repository counts, contributing developers, and lines of code. This makes it an effective way to frame a proof of value for leadership before diving into individual recipes.

There are two ways to view a DevCenter:

* **In the Moderne Platform** – organizations configured with a DevCenter display it via the `DevCenter` link in the left navigation. See [Understanding the Moderne DevCenter](./dev-center.md) for a walkthrough of each component.
* **Locally with the CLI** – you can generate an HTML dashboard for any set of repositories you have cloned and built. See [Generating DevCenters locally](../../moderne-cli/how-to-guides/cli-dev-center.md) for the full guide.

### [DevCenter starter](https://codegenomeproject.org/recipes/io.moderne.devcenter.DevCenterStarter)

> Generates the data tables needed to build a DevCenter dashboard that tracks Spring Boot, Java, and JUnit upgrade progress, security issues, and organization statistics.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Run the DevCenter starter recipe on this organization and tell me what it shows."
```

#### Recipe results

<figure style={{maxWidth: '800px', margin: '0 auto'}}>
  ![DevCenter dashboard showing organizational ownership, change campaigns, and security sections](./assets/large-devcenter.png)
  <figcaption>_Example DevCenter dashboard_</figcaption>
</figure>

:::tip
`DevCenterStarter` targets the JVM ecosystem by default, but DevCenters are available for many other ecosystems too – including Python, Node.js, C#/.NET, Angular, Kotlin, Quarkus, and Apache Maven. Browse the full set in the [DevCenter recipe catalog](https://codegenomeproject.org/recipes?q=io.moderne.devcenter), or learn how to [create a custom DevCenter recipe](../../../administrator-documentation/moderne-platform/how-to-guides/creating-a-devcenter-recipe.md).
:::

## Dependency management

### [Update Gradle wrapper](https://codegenomeproject.org/recipes/org.openrewrite.gradle.UpdateGradleWrapper)

> Updates Gradle wrapper to the latest version, querying `services.gradle.org` for available releases while respecting your artifact repository configuration.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Update the Gradle wrapper in these repositories to the latest version. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '500px', margin: '0 auto'}}>
  ![Diff updating Gradle wrapper distributionUrl from 8.5 to 9.0.0 with new SHA-256 hash](./assets/gradle-wrapper-update-saas.png)
  <figcaption>_Updating the Gradle wrapper_</figcaption>
</figure>

### [Update Gradle plugins](https://codegenomeproject.org/recipes/org.openrewrite.gradle.plugins.UpgradePluginVersion)

> Updates Gradle plugins by ID to newer versions.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Upgrade the Spring Boot Gradle plugin in these repositories to the latest 4.1 release. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure>
  ![Diff updating Spring Boot Gradle plugin version from 3.3.0 to 3.4.9](./assets/gradle-plugin-update.png)
  <figcaption>_An example `build.gradle` change._</figcaption>
</figure>

### [Update Maven wrapper](https://codegenomeproject.org/recipes/org.openrewrite.maven.UpdateMavenWrapper)

> Update the version of Maven used in an existing Maven wrapper.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Update the Maven wrapper in these repositories to the latest version. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '500px', margin: '0 auto'}}>
  ![Diff updating Maven wrapper properties with new distribution URL and SHA-256 hash](./assets/maven-wrapper-update.png)
  <figcaption>_Updating the Maven wrapper_</figcaption>
</figure>

### [Update Maven plugins](https://codegenomeproject.org/recipes/org.openrewrite.maven.UpgradePluginVersion)

> Upgrade the version of a plugin using Node Semver advanced range selectors, allowing more precise control over version updates to patch or minor releases.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Upgrade the Spring Boot Maven plugin in these repositories to the latest 4.1 release. Show me what would change, but don't commit anything or open pull requests."
```

## Security

### [Find secrets](https://codegenomeproject.org/recipes/org.openrewrite.java.security.secrets.FindSecrets)

> Locates secrets like passwords, API keys, and tokens stored in plain text.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Find any passwords, API keys, or tokens committed to these repositories."
```

#### Recipe results

<figure>
  ![Java test file with highlighted hardcoded JWT token string flagged as a secret](./assets/find-secrets-example.png)
  <figcaption>_Example of a secret being found in the code._</figcaption>
</figure>

### [Use secure random](https://codegenomeproject.org/recipes/org.openrewrite.java.security.SecureRandom)

> Replaces `java.util.Random` with cryptographically secure `java.security.SecureRandom`.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Replace java.util.Random with java.security.SecureRandom across these repositories. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '500px', margin: '0 auto'}}>
  ![Code diff replacing new Random with new SecureRandom and adding import](./assets/secure-random-example.png)
  <figcaption>_Example demonstrating `Random` being replaced with `SecureRandom`._</figcaption>
</figure>

### [Java security best practices](https://codegenomeproject.org/recipes/org.openrewrite.java.security.JavaSecurityBestPractices)

> Applies multiple security improvements including XML parser XXE vulnerability fixes, secure temporary file creation, Zip slip vulnerability remediation, file descriptor leak prevention, and loop condition safety checks.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Fix the common Java security weaknesses in these repositories. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure>
  ![Code diff adding Zip slip path traversal check before extracting zip entries](./assets/java-security-example.png)
  <figcaption>_Example demonstrating how this recipe handles security issues such as the Zip slip vulnerability._</figcaption>
</figure>

### [OWASP Top Ten](https://codegenomeproject.org/recipes/org.openrewrite.java.security.OwaspTopTen)

> Identifies and remediates vulnerabilities from the OWASP Top Ten including broken access control, cryptographic failures, injection, security misconfiguration, vulnerable components, and data integrity failures.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Fix the OWASP Top Ten issues in these repositories. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<div style={{display: 'flex'}}>
  <figure style={{maxWidth: '400px'}}>
    ![New SecurityConfig class with CSRF token repository configuration to prevent attacks](./assets/owasp-top-ten-example.png)
    <figcaption>_Example demonstrating how this recipe fixes security issues such as CSRF attacks._</figcaption>
  </figure>

  <figure style={{maxWidth: '400px'}}>
    ![Vulnerability report table with CVE IDs, artifact versions, fix versions, and severity](./assets/owasp-data-table-example.png)
    <figcaption>_A vulnerability report that includes detailed information about the affected artifact and the corresponding CVEs._</figcaption>
  </figure>
</div>

<figure style={{maxWidth: '400px', margin: '0 auto'}}>
  ![Vulnerability report columns showing severity, depth, and CWE classifications](./assets/vuln-report-depth.png)
  <figcaption>_The vulnerability report also shows the severity of the CVE and the depth (transitivity) of the dependency. ~80% of vulnerable dependencies are transitive._</figcaption>
</figure>

### [Find and fix vulnerable dependencies](https://codegenomeproject.org/recipes/org.openrewrite.java.dependencies.DependencyVulnerabilityCheck)

> Software composition analysis (SCA) tool that detects and upgrades dependencies with known CVEs. Uses GitHub Security Advisory Database which aggregates multiple vulnerability databases including the National Vulnerability Database.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Use patch-level upgrades to fix the vulnerable direct and transitive dependencies in these repositories. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<div style={{display: 'flex'}}>
  <figure style={{maxWidth: '400px'}}>
    ![Pom.xml diff upgrading jose4j and xstream dependency versions for security fixes](./assets/vuln-report-example.png)
    <figcaption>_Example demonstrating how this recipe updates minor versions to get critical security fixes._</figcaption>
  </figure>

  <figure style={{maxWidth: '400px'}}>
    ![Vulnerability report table with CVE IDs, artifact versions, fix versions, and severity](./assets/owasp-data-table-example.png)
    <figcaption>_A vulnerability report that includes detailed information about the affected artifact and the corresponding CVEs._</figcaption>
  </figure>
</div>

<figure style={{maxWidth: '400px', margin: '0 auto'}}>
  ![Vulnerability report columns showing severity, depth, and CWE classifications](./assets/vuln-report-depth.png)
  <figcaption>_The vulnerability report also shows the severity of the CVE and the depth (transitivity) of the dependency. ~80% of vulnerable dependencies are transitive._</figcaption>
</figure>

## Test modernization

### [JUnit 6 best practices](https://codegenomeproject.org/recipes/org.openrewrite.java.testing.junit.JUnit6BestPractices)

> Migrates to JUnit 6 and applies best practices to tests. This recipe will: migrate from JUnit 4.x or 5.x to JUnit 6, statically import JUnit Jupiter assertions, remove the test prefix and public visibility from tests, add `@ParameterizedTest` annotations, and clean up assertions – among other things.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Migrate the tests in these repositories to JUnit 6 and apply JUnit best practices. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '600px', margin: '0 auto'}}>
  ![Code diff removing unused imports, dropping the test prefix from a method name, and replacing assertEquals with assertTrue and assertFalse](./assets/junit-best-practices-example.png)
  <figcaption>_Applying best practices to JUnit tests._</figcaption>
</figure>

### [AssertJ best practices](https://codegenomeproject.org/recipes/org.openrewrite.java.testing.assertj.Assertj)

> Migrates assertions to AssertJ for better readability. Migrates from JUnit, Hamcrest, Fest, and TestNG assertions, statically imports `assertThat`, simplifies chained assertions, and adopts type-specific assertions.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Migrate the test assertions in these repositories to AssertJ. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '600px', margin: '0 auto'}}>
  ![Code diff migrating from JUnit assertions to AssertJ assertThatThrownBy pattern](./assets/assertj-best-practices-example.png)
  <figcaption>_Applying AssertJ best practices to a test class._</figcaption>
</figure>

## Major migrations

Major migrations are complex transformations that typically automate 80-90% of the work, with the remainder requiring manual developer intervention. They are typically composed of multiple, complex recipes.

### [Migrate to Java 25](https://codegenomeproject.org/recipes/org.openrewrite.java.migrate.UpgradeToJava25)

> Comprehensive migration from Java 8/11 to Java 25. Updates build files for Java 25 target/source, replaces deprecated APIs, adopts new language features, upgrades plugins to Java 25 compatible versions, and updates GitHub Actions configurations. Swap in the recipe for another target version (such as `org.openrewrite.java.migrate.UpgradeToJava17`) when you need to target an earlier release.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Upgrade these repositories to Java 25. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<div style={{display: 'flex'}}>
  <figure style={{maxWidth: '400px'}}>
    ![Pom.xml diff changing javaVersion property from 8 to 25](./assets/java-version-change.png)
    <figcaption>_Updating the Java version_</figcaption>
  </figure>

  <figure style={{maxWidth: '400px'}}>
    ![Code diff replacing Runtime.exec(String) with Runtime.exec(String.split) for safety](./assets/java-deprecated-method.png)
    <figcaption>_Fixing deprecated methods_</figcaption>
  </figure>
</div>

### [Java best practices](https://codegenomeproject.org/recipes/org.openrewrite.java.migrate.JavaBestPractices)

> Applies opinionated best practices for Java projects targeting Java 25. Includes the full Java 25 upgrade chain plus additional improvements to code style, API usage, and third-party dependency reduction that go beyond what the version migration recipes apply.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Apply Java best practices across these repositories. Show me what would change, but don't commit anything or open pull requests."
```

### [Spring Boot 4 best practices](https://codegenomeproject.org/recipes/io.moderne.java.spring.boot4.SpringBoot4BestPractices)

> Migrates to Spring Boot 4 and applies best practices. Includes upgrades from prior Spring Boot versions with configuration updates and dependency alignment.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Migrate these repositories to Spring Boot 4 and apply Spring Boot best practices. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure style={{maxWidth: '600px', margin: '0 auto'}}>
  ![Code diff migrating javax to jakarta imports and updating Spring annotations](./assets/spring-boot-best-practice-example.png)
  <figcaption>_Applying Spring Boot best practices to a Java class._</figcaption>
</figure>

## AI agent context

AI coding agents like Claude Code, Cursor, and GitHub Copilot work better when they have structured knowledge about your codebase rather than inferring architecture from raw code. Prethink generates this context automatically, mapping service endpoints, dependencies, test coverage, and architecture so agents reason over facts instead of guessing. To learn more, please [check out our Prethink documentation](../../agent-tools/prethink.md).

### [Update Prethink context](https://codegenomeproject.org/recipes/io.moderne.prethink.UpdatePrethinkContextStarter)

> Generates Prethink context files with architectural discovery, test coverage mapping, dependency inventory, and FINOS CALM architecture diagrams.

#### Agent prompt

```bash
mod claude chat . --org "<your organization>" \
  --prompt "Generate Moderne Prethink context for these repositories. Show me what would change, but don't commit anything or open pull requests."
```

#### Recipe results

<figure>
  ![Recipe results listing generated .moderne/context files for architecture and conventions](./assets/prethink-noai-results.png)
  <figcaption>_Context files generated by the Prethink recipe._</figcaption>
</figure>
