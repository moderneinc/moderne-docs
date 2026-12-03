---
sidebar_label: "Module 1: CLI setup and running recipes"
description: How to set up the Moderne CLI and run recipes.
---

# Module 1: CLI setup and running recipes

In this module, you'll learn the key concepts behind OpenRewrite and get hands-on experience setting up and using the Moderne CLI to run recipes across repositories.

## Key concepts

Before diving into running recipes, it's important to understand some fundamental concepts. The summaries below provide a high-level overview of these ideas. Follow the links in each summary for more details.

### Lossless Semantic Tree (LST)

The [Lossless Semantic Tree (LST)](../../user-documentation/recipes/authoring-recipes/concepts/lossless-semantic-trees.md) is a tree representation of your source code that preserves all formatting, comments, and whitespace while also capturing type information. This is what enables OpenRewrite to make precise changes without disrupting the style of your code.

Key characteristics of the LST:

* **Lossless**: Every part of the original source is preserved, including whitespace and comments, so it can be reproduced exactly.
* **Format-preserving**: Changes made to the LST will result in code that matches the original formatting style.
* **Type-aware**: The tree is type-attributed, meaning it understands the specific types of each variable and method.

### Recipes

[Recipes](../../user-documentation/recipes/authoring-recipes/concepts/recipes.md) are the unit of work in OpenRewrite. A recipe can:

* Make changes to source code (by modifying the LST then printing it out as code)
* Search for specific patterns and code structures (methods, types, annotations, etc.) then mark results
* Produce data tables with extracted information
* Be composed of other recipes

### Deterministic code changes

OpenRewrite recipes produce **deterministic** code changes. This means that running the same recipe on the same codebase will always produce the same result. This predictability is essential for automated code refactoring at scale.

### Running recipes: build plugins vs. Moderne tools

There are several ways to run OpenRewrite recipes:

* **Maven and Gradle plugins**: Run recipes directly in your build by configuring the OpenRewrite plugin. This works well for a single project, but running on many repositories typically means adding/configuring the plugin in each repo individually.
* **Moderne CLI**: Run recipes across one or more repositories locally without having to modify each repository to add a build plugin first. Serializes the LST to disk for faster subsequent runs.
* **Moderne Platform (SaaS)**: Run recipes at scale through a web UI with some additional capabilities like a recipe builder and data visualizations.

You can find more details about the [differences between the Moderne CLI and the OpenRewrite build plugins in the documentation](../../user-documentation/moderne-cli/getting-started/cli-intro.md#differences-between-the-moderne-cli-and-the-openrewrite-build-plugins).

For this workshop, you'll start by using the **Moderne CLI**, and then try the **Moderne Platform** as a comparison.

## Exercise 1-1: CLI setup

In this exercise, you'll download, install, and configure the Moderne CLI, then run your first recipe.

### Goals for this exercise

* Download and install the Moderne CLI
* Connect the CLI to the Moderne Platform
* Sync recipes and repositories
* Run a recipe across multiple repositories

### Steps

#### Step 1: Download and install the CLI

The recommended way to install the Moderne CLI is via the install script:

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

<Tabs groupId="cli-install-os" queryString="os">
<TabItem value="linux-macos" label="Linux / macOS" default>

```bash
curl https://app.moderne.io/cli | bash
```

</TabItem>
<TabItem value="windows" label="Windows">

```powershell
irm https://app.moderne.io/cli/windows | iex
```

</TabItem>
</Tabs>

The script makes `mod` available in your terminal, points the CLI to app.moderne.io, and then opens your browser so you can authorize it. Sign in if you aren't already, then click **Yes** when asked whether the CLI can create a personal access token on your behalf.

<figure>
  ![Grant Access to Moderne CLI dialog requesting email, profile, and PAT permissions](./assets/grant-access.png)
  <figcaption>_The authorization prompt. Click Yes to let the CLI create a token._</figcaption>
</figure>

Once you've confirmed, close the browser tab and return to the terminal. The CLI stores the token on your machine and then syncs the recipe marketplace. The sync takes a few minutes.

<details>
<summary>Installing with Homebrew or Chocolatey</summary>

You can also install the wrapper with a package manager:

* **Homebrew** (macOS/Linux): `brew install moderneinc/moderne/mod`
* **Chocolatey** (Windows): `choco install mod --prerelease`

A package manager installs only the wrapper. You will need to connect the CLI to app.moderne.io and authorize it yourself:

```bash
mod config moderne edit https://app.moderne.io
mod login
```

The login command opens your browser for the same authorization, then syncs the recipe marketplace.
</details>

Verify the installation by opening a terminal and typing:

```bash
mod --help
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

Usage:

mod [-h] [--version] [COMMAND]

Description:

Automated code remediation.

Options:

  -h, --help      Display this help message.
      --version   Display version info.
Commands:

  audit                (INCUBATING) Perform an audit of recent activity.
  batch                Add batch changes to the Moderne platform.
  build                Generates LST artifacts for one or more repositories.
  clean                Clean build and run artifacts produced by the CLI.
  config               Global configuration options that are required by some
                         CLI commands.
  devcenter            Generate DevCenter dashboards.
  exec                 Execute an arbitrary shell command recursively on
                         selected repository roots.
  generate-completion  Generate bash/zsh completion script for mod.
  git                  Multi-repository git operations.
  log                  Manages a log aggregate.
  list                 Lists the repositories that can be built and published.
  monitor              (INCUBATING) Launches an HTTP server used to monitor the
                         CLI.
  publish              Publishes the LST artifacts for one or more projects.
  run                  Runs an OpenRewrite recipe locally on pre-built LSTs.
  run-history          Get information about the most recent recipe runs. This
                         will be transitioning to mod audit runs list
                         eventually. A deprecation notice will be added here
                         when we suggest adopting the alternative.
  study                Produces studies from OpenRewrite recipe data tables
                         locally.
  trace                Manages trace analysis tools.
```

</details>

You should see a list of available commands.

#### Step 2: Confirm the recipes are available

Search for the first recipe you'll run in this workshop:

```bash
mod config recipes search CommonStaticAnalysis
```

The CLI lists the closest matches and asks you to pick one. You should see `org.openrewrite.staticanalysis.CommonStaticAnalysis` at the top of the list. Enter its number to see the recipe's description and options, or press `Enter` on its own to leave the list. You'll choose recipes explicitly with `--recipe` later.

<details>
<summary>If the search finds nothing</summary>

The marketplace sync didn't complete. The usual cause is a network that can't reach the marketplace. You can install the recipe JARs this workshop needs directly from the artifact repository instead:

```bash
mod config recipes jar install \
  org.openrewrite:rewrite-java \
  org.openrewrite.recipe:rewrite-migrate-java \
  org.openrewrite.recipe:rewrite-java-dependencies \
  org.openrewrite.recipe:rewrite-static-analysis \
  org.openrewrite.recipe:rewrite-java-security
```

Then run the search again.

If this step also fails, your network is probably blocking the artifact repository too. See [Deploying the CLI from an internal artifact repository](../../user-documentation/moderne-cli/getting-started/cli-internal-mirror.md) for how to install the CLI and recipes from your organization's internal artifact repository (Artifactory/Nexus/etc.).
</details>

:::tip
If you only need a _single_ recipe, use `mod config recipes moderne install <search term>` (for example, `mod config recipes moderne install DependencyVulnerabilityCheck`). The CLI will list the closest matches for you to choose from.
:::

#### Step 3: Set up a workspace and sync repositories

1. First, create a directory to use as your workspace for this workshop:

```bash
mkdir ~/moderne-workshop
cd ~/moderne-workshop
```

2. An **organization** in Moderne is a logical grouping of repositories. Orgs may contain nested sub-organizations which get mirrored as subdirectories when you sync with the CLI. For this exercise, you will use the public `Sample Estate` org. To sync it to the current working directory, run the following command:

```bash
mod git sync moderne . --organization "Sample Estate" --with-sources
```

:::info
This command will download any pre-built LSTs from the platform for the given organization. If you don't include the `--with-sources` flag, the CLI only downloads LSTs, not the source code itself. With the LSTs, you will still be able to run recipes, but once you're ready to apply changes to the code, you'll need to sync the source as well. 

You'll also need the source if there are no pre-existing LSTs to download. In this case, you will need to explicitly build LSTs with the CLI. You will see how to do this in a later module.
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

● Retrieving organization from Moderne

Found organization ALL/Open Source/Sample Estate
Organization written to disk at file:///Users/somebody/moderne-workshop/.moderne/repos.csv

● Analyzing organization structure

Done (1s)

Selected organization ALL/Open Source/Sample Estate

● Synchronizing organization directory structure

Found 96 repositories in 11 organizations

Adding organization Sample Estate
Adding organization C# Estate
Adding organization C# Core
Adding organization C# Pomelo
Adding organization Java Estate
Adding organization Java Apps
Adding organization Legacy Java Apps
Adding organization JavaScript Estate
Adding organization Python Estate
Adding organization Python Core
Adding organization Python Data
Adjusted 11 organization directories. (1s)

● Performing Git operations on repositories

▶ Yelp/pyramid_zipkin@master
    ✓ Checked out 7409c1f on branch master
▶ davlgd/site2md@main
    ✓ Checked out 19b1f4d on branch main
▶ ibigbug/dawarich-cleaner@master
    ✓ Checked out dd0c979 on branch master
▶ ardalis/ApiEndpoints@main
    ✓ Checked out 98206e8 on branch main
▶ Zyphra/Zonos@main
    ✓ Checked out bc40d98 on branch main
▶ hauxir/rapidbay@master
    ✓ Checked out 6b02a4b on branch master
... (90 more repositories)
Done (55s)

● Downloading LSTs for repositories

▶ ardalis/ApiEndpoints@main
    ✓ Downloaded LST from https://api.app.moderne.io/organizations/lsts/2026/1201/20261201111426-8pHag.jar
▶ Yelp/pyramid_zipkin@master
    ✓ Downloaded LST from https://api.app.moderne.io/organizations/lsts/2026/1202/20261202033431-xzgi7.jar
▶ ibigbug/dawarich-cleaner@master
    ✓ Downloaded LST from https://api.app.moderne.io/organizations/lsts/2026/1201/20261201060727-JGIGV.jar
▶ Zyphra/Zonos@main
    ✓ Downloaded LST from https://api.app.moderne.io/organizations/lsts/2026/1201/20261201091655-JbsKh.jar
▶ davlgd/site2md@main
    ✓ Downloaded LST from https://api.app.moderne.io/organizations/lsts/2026/1201/20261201125307-UPxrO.jar
▶ hauxir/rapidbay@master
    ✓ Downloaded LST from https://api.app.moderne.io/organizations/lsts/2026/1201/20261201042247-n7ong.jar
... (90 more repositories)
Done (14s)

Synced 96 repositories in 11 organizations.

● What to do next
    > Run mod build . to build LSTs from the synced sources
    > Run mod log syncs add . syncs.zip --last-sync to aggregate sync logs
    > Examine clone telemetry at file:///Users/somebody/moderne-workshop/.moderne/sync/20261202181330-kBi47/trace.csv
    > Read what synced and what failed in file:///Users/somebody/moderne-workshop/.moderne/sync/20261202181330-kBi47/receipt.json

MOD SUCCEEDED in 1m 11s
```

</details>

:::info
If some LSTs fail to download, you can still continue the exercise. Recipes run against every repository that has an LST available.
:::

3. To confirm the repositories were synced, list the repositories and their LST status:

```bash
mod list .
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

● Listing partitions

▶ ardalis/ApiEndpoints@main
▶ danielgerlag/workflow-core@master
▶ ElectronNET/Electron.NET@main
▶ fluentscheduler/FluentScheduler@version-5
▶ genaray/Arch@master
▶ loic-sharma/BaGet@main
... (90 more repositories)
Done (1s)

Listed 96 partitions.

MOD SUCCEEDED in 1s
```
</details>

This command mirrors how other Moderne CLI commands discover repositories and makes it clear which repos have LSTs available for recipe runs. If a repository does not have an LST built, it will let you know with a `(no LST)` message for that repo. 

#### Step 4: Run a recipe

Now you're ready to run your first recipe! Let's run a recipe that fixes common static analysis issues with the following command:

```bash
mod run . --recipe CommonStaticAnalysis
```
:::tip
If you don't know the exact name of the recipe you want to run, you can use `mod config recipes search <query>` to search for available recipes.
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

● Running recipe org.openrewrite.staticanalysis.CommonStaticAnalysis

▶ fhsinchy/movieist@master
    ● Update(src/main/java/dev/farhan/movieist/movies/MovieController.java)
         17   
         18       @GetMapping
         19       public ResponseEntity<List<Movie>> getMovies() {
         20 -         return new ResponseEntity<List<Movie>>(service.findAllMovies(), HttpStatus.OK);
         20 +         return new ResponseEntity<>(service.findAllMovies(), HttpStatus.OK);
         21       }
         22   
         23       @GetMapping("/{imdbId}")
         24       public ResponseEntity<Optional<Movie>> getSingleMovie(@PathVariable String imdbId){
         25 -         return new ResponseEntity<Optional<Movie>>(service.findMovieByImdbId(imdbId), HttpStatus.OK);
         25 +         return new ResponseEntity<>(service.findMovieByImdbId(imdbId), HttpStatus.OK);
         26       }
         27   }
         28   
    
    ● Update(src/main/java/dev/farhan/movieist/movies/ReviewController.java)
         17       @PostMapping()
         18       public ResponseEntity<Review> createReview(@RequestBody Map<String, String> payload) {
         19   
         20 -         return new ResponseEntity<Review>(service.createReview(payload.get("reviewBody"), payload.get("imdbId")), HttpStatus.OK);
         20 +         return new ResponseEntity<>(service.createReview(payload.get("reviewBody"), payload.get("imdbId")), HttpStatus.OK);
         21       }
         22   }
         23   
    
    Fix results at file:///Users/somebody/moderne-workshop/Java%20Estate/Java%20Apps/fhsinchy/movieist/.moderne/run/20261202181448-s20uE/fix.patch
    ✓ Recipe run complete
▶ davlgd/site2md@main
    ● Update(src/site2md/api.py)
        169                   favicon_path = f"{settings.static_dir}/favicon.ico"
        170                   if os.path.exists(favicon_path):
        171                       return FileResponse(favicon_path)
        172 -                 else:
        173 -                     raise HTTPException(status_code=404, detail="Favicon not found")
        172 +                 raise HTTPException(status_code=404, detail="Favicon not found")
        173   
        174           if settings.rate_limiter:
        175               client_ip = get_client_ip(request, settings.trusted_proxies)
        176   
    
    Fix results at file:///Users/somebody/moderne-workshop/Python%20Estate/Python%20Data/davlgd/site2md/.moderne/run/20261202181448-s20uE/fix.patch
    ✓ Recipe run complete
▶ eniklas/gamatrix@master
    No changes
    ✓ Recipe run complete
▶ hauxir/rapidbay@master
    No changes
    ✓ Recipe run complete
... (92 more repositories)
Done (1m 9s)

1h 56m saved by using previously built LSTs
553h 37m saved by using recipes

Produced results for 96 repositories.

● What to do next
    > Run mod study to examine the following data tables produced by this recipe:
          > mod study . --last-recipe-run --data-table AnonymousFunctionalInterfaceImplementations
          > mod study . --last-recipe-run --data-table RecipeRunStats
          > mod study . --last-recipe-run --data-table SourcesFileResults
    > Run mod git checkout . -b refactor/CommonStaticAnalysis --last-recipe-run to prepare a refactor/CommonStaticAnalysis branch for applying the changes
    > Run mod git apply . --last-recipe-run to apply the changes
    > Run mod git apply . --recipe-run 20261202181448-s20uE to apply the changes
    > Run mod trace runs analyze . --last-run to launch an interactive trace analyzer for this recipe run
    > Run mod log runs add . logs.zip --last-recipe-run to aggregate run logs
    > Examine run telemetry at file:///Users/somebody/moderne-workshop/.moderne/run/20261202181448-s20uE/trace.csv

MOD SUCCEEDED in 1m 9s
```

</details>

The CLI will run the recipe against the downloaded LSTs for all repositories in your workspace.

:::warning
You might see `The latest LST is not up to date` or `Skipped recipe run because no LST was found` for some repositories, meaning the downloaded LST is stale or doesn't exist. Don't worry, you can still move on and continue the exercise with the repositories that do have LSTs.

A repository can also fail with an exception. The run then ends with `PARTIAL SUCCESS`. The results for every other repository are still usable.
:::

#### Step 5: View and apply changes

As the recipe runs, the CLI prints the diff for each repository it would change, followed by a `Fix results` link to the patch file. Open the link to review the full diff for that repository. (From a terminal, you can use command-click on Mac or ctrl-click on Windows to open the files.)

Right now, the CLI has only generated a patch for each repository, so no code has been modified yet. You'll still need to apply the patch to make changes to the code. While you could choose to do that directly on whatever branch is currently checked out, it's generally best practice to create a new branch first so you can review, test, and submit a PR cleanly.

1. Create a branch for the last recipe run:

```bash
mod git checkout . -b refactor/common-static-analysis --last-recipe-run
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
Found recipe run 20261202181448-s20uE

● Executing git checkout

Command output will be written to file:///Users/somebody/moderne-workshop/.moderne/git-checkout.log. Each repository's git output will be written to .moderne/checkout/20261202181559-verep/git-checkout.log in the repository.

▶ themesberg/volt-react-dashboard@master
    Skipped because there are no results to commit
▶ sidhantpanda/docker-express-typescript-boilerplate@master
    Skipped because there are no results to commit
▶ zaughterCoding/OrderWeave@main
    Skipped because there are no results to commit
▶ Saluki/nestjs-template@master
    Skipped because there are no results to commit
▶ NarrativeScience-old/log.io@master
    Skipped because there are no results to commit
▶ mkosir/typeorm-express-typescript@main
    Skipped because there are no results to commit
... (90 more repositories)
Done (1s)

Checked out 81 repositories.

● What to do next
    > Run mod git apply . --last-recipe-run to apply the changes
    > Commit your changes using mod git commit . -m "commit message" --last-recipe-run.

MOD SUCCEEDED in 1s
```

</details>

2. Apply the changes to the checked-out repositories:

```bash
mod git apply . --last-recipe-run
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
Found recipe run 20261202181448-s20uE

● Executing git apply

Command output will be written to file:///Users/somebody/moderne-workshop/.moderne/git-apply.log

▶ ardalis/ApiEndpoints@refactor/common-static-analysis
    ✓ Applied file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/ardalis/ApiEndpoints/.moderne/run/20261202181448-s20uE/fix.patch
▶ danielgerlag/workflow-core@refactor/common-static-analysis
    ✓ Applied file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/danielgerlag/workflow-core/.moderne/run/20261202181448-s20uE/fix.patch
▶ ElectronNET/Electron.NET@refactor/common-static-analysis
    ✓ Applied file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/ElectronNET/Electron.NET/.moderne/run/20261202181448-s20uE/fix.patch
▶ fluentscheduler/FluentScheduler@refactor/common-static-analysis
    ✓ Applied file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/fluentscheduler/FluentScheduler/.moderne/run/20261202181448-s20uE/fix.patch
▶ genaray/Arch@refactor/common-static-analysis
    ✓ Applied file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/genaray/Arch/.moderne/run/20261202181448-s20uE/fix.patch
▶ loic-sharma/BaGet@refactor/common-static-analysis
    ✓ Applied file:///Users/somebody/moderne-workshop/C%23%20Estate/C%23%20Core/loic-sharma/BaGet/.moderne/run/20261202181448-s20uE/fix.patch
... (90 more repositories)
Done (8s)

Applied patches to 81 repositories.

● What to do next
    > Run mod git add . --last-recipe-run to add the changes to the index
    > Run mod exec . --last-recipe-run MODERNE_BUILD_TOOL_CHECK to verify the changes locally

MOD SUCCEEDED in 9s
```

</details>

:::info
If a patch no longer applies to a repository, for example because a file changed after its LST was built, the CLI reports `PARTIAL SUCCESS` and still applies the patches for every other repository.
:::

3. Now you can navigate to any repository folder and run `git status`, or use `mod git status .` to check all repositories at once, to confirm there are local unstaged, uncommitted modifications. Before committing, you would normally make sure the changes didn't break the build and that all tests still pass successfully. In this exercise, assume that is the case and move on to adding and committing the changes in each repository:

:::tip
 If you want to verify the builds locally you can use `mod exec . --last-recipe-run MODERNE_BUILD_TOOL_CHECK` to trigger the same Gradle/Maven checks CI would run across all the affected repositories.
:::

```bash
mod git add . --last-recipe-run
mod git commit . -m "Test common static analysis changes" --last-recipe-run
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
Found recipe run 20261202181448-s20uE

● Executing git add

Command output will be written to file:///Users/somebody/moderne-workshop/.moderne/git-add.log

▶ ardalis/ApiEndpoints@refactor/common-static-analysis
    ✓ Added 7 files to index
▶ danielgerlag/workflow-core@refactor/common-static-analysis
    ✓ Added 142 files to index
▶ ElectronNET/Electron.NET@refactor/common-static-analysis
    ✓ Added 25 files to index
▶ fluentscheduler/FluentScheduler@refactor/common-static-analysis
    ✓ Added 10 files to index
▶ genaray/Arch@refactor/common-static-analysis
    ✓ Added 12 files to index
▶ loic-sharma/BaGet@refactor/common-static-analysis
    ✓ Added 33 files to index
... (90 more repositories)
Done (35s)

Added files for 81 repositories.

● What to do next
    > Run mod git checkout . <branch-name> -b --last-recipe-run to create a new branch for your changes
    > Run mod git commit . --last-recipe-run --message '<message>' to commit your changes to the current branch

MOD SUCCEEDED in 35s

   ▛▀▀▚▖  ▗▄▟▜
   ▌   ▜▄▟▀  ▐
   ▛▀▀█▀▛▀▀▀▀▜
   ▌▟▀  ▛▀▀▀▀▜
   ▀▀▀▀▀▀▀▀▀▀▀
Moderne CLI 4.14.6

● Reading organization

Found 11 organizations containing 96 git repositories (1s)
Found recipe run 20261202181448-s20uE

● Executing git commit

Command output will be written to file:///Users/somebody/moderne-workshop/.moderne/git-commit.log

▶ ardalis/ApiEndpoints@refactor/common-static-analysis
    ✓ Committed changes.
▶ danielgerlag/workflow-core@refactor/common-static-analysis
    ✓ Committed changes.
▶ ElectronNET/Electron.NET@refactor/common-static-analysis
    ✓ Committed changes.
▶ fluentscheduler/FluentScheduler@refactor/common-static-analysis
    ✓ Committed changes.
▶ genaray/Arch@refactor/common-static-analysis
    ✓ Committed changes.
▶ loic-sharma/BaGet@refactor/common-static-analysis
    ✓ Committed changes.
... (90 more repositories)
Done (3s)

Committed changes for 81 repositories.

● What to do next
    > Run mod git push . --last-recipe-run to push the changes to your remote repository
    > Run mod git push . --last-recipe-run --set-upstream to push and track the changes to your remote repository

MOD SUCCEEDED in 3s
```

</details>

#### Wrap-up: Pushing changes at scale

If this code were in repositories that you own or have write access to, you could now push the changes and submit PRs if you wanted to. However, since these are public open-source repositories that you are working with, you don't want to go any further than this. The following section is for reference only.

:::warning
**Do not run any of the following commands on these example repositories. They are for reference only.**
:::

```bash
# Don't run this command for this workshop (for reference only)
mod git push . -u origin refactor/common-static-analysis
```

:::tip
You can also run arbitrary commands across every repository in your workspace with `mod exec`. For example, if you have the GitHub CLI installed and authenticated, you could open pull requests in bulk:

```bash
# Don't run this command for this workshop (for reference only)
mod exec . -- gh pr create --title "Apply CommonStaticAnalysis" --body "Automated refactor via Moderne CLI"
```
:::

## Exercise 1-2: Run recipes using the Moderne Platform

In addition to the CLI, you can run recipes using the Moderne Platform.

### Goals for this exercise

* Navigate the Moderne Platform
* Run a recipe using the web UI
* Compare the experience with the CLI

### Steps

#### Step 1: Find the recipe in the Marketplace

1. Navigate to [app.moderne.io](https://app.moderne.io/) and sign in. Use "Sign in with GitHub" if you have an account there since most of the open-source repositories in the platform are from GitHub.
2. Make sure the `Sample Estate` organization is selected in the organization dropdown.

<figure>
![Organization selector showing Sample Estate selected](./assets/sample-estate-org.png)
<figcaption>_The organization selector in the upper left of the screen._</figcaption>
</figure>

3. Click on `Marketplace` in the left navigation if you're not already there.
4. Search for `CommonStaticAnalysis` and click on the recipe to see available actions.

<figure>
![Marketplace search for CommonStaticAnalysis showing one matching recipe](./assets/marketplace-search-csa.png)
<figcaption>_Search the marketplace to find the recipe you're looking for._</figcaption>
</figure>

#### Step 2: Run a dry run and review results

1. Click **Dry Run** to run the recipe against the `Sample Estate` organization's repositories.

![Common static analysis issues recipe with Dry run button and action options](./assets/csa-dry-run.png)

:::note
In the Moderne Platform, `Dry Run` is conceptually similar to what you did with the CLI earlier: it computes results and shows you diffs, but it does not commit changes. In both cases, you review the patch first and then explicitly choose to apply/commit via a separate action.
:::

2. Wait for the recipe to complete. As it runs, notice the summary of results on the left side and the diff viewer on the right.
3. Explore the results and the code changes in the diff viewer.

#### Step 3: Preview the commit/PR workflow (do not submit)

1. Click the `Commit all results` button at the bottom of the summary pane to explore how the Platform would help you apply changes. (You can also use the checkboxes next to each repository and commit only those selected results.)
2. Notice the different strategies provided in the dropdown, including "Create a Pull Request", "Create a Branch", etc.

![Commit strategy dropdown with options for direct commit, branch, fork, and pull request](./assets/commit-strategy-dropdown.png)

3. Since these are open-source repositories and you don't want to commit any changes, click `Cancel` to get out of the workflow.

:::warning
**Do not create commits or open pull requests against these public example repositories. This step is only to show you what the workflow looks like.**
:::

:::info
Depending on the run, you may also see additional tabs (for example, data tables or visualizations). You'll revisit those capabilities in a future module.
:::

### Takeaways

* The Moderne Platform provides a rich UI for running and exploring recipe results
* The CLI is better suited for local development and automation
* Both the CLI and Platform are well-suited for reviewing changes and (when appropriate) creating commits/PRs at scale

## Learn more

* [Follow the quickstart](../../user-documentation/moderne-cli/getting-started/cli-getting-started.md), a complete agent chat session that upgrades an organization to Java 25
* [Running your first recipe on the Platform](../../user-documentation/moderne-platform/getting-started/running-your-first-recipe.md)
* [Differences between OpenRewrite and Moderne](https://docs.openrewrite.org/#refactoring-at-scale-with-moderne)
