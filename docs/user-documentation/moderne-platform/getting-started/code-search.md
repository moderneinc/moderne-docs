---
title: Getting started with Code Search
sidebar_label: Code Search
description: Learn how to find code by what it calls, uses, and depends on across all of your repositories, save what you find, and let your agents run the same searches.
---

# Getting started with Code Search

Imagine you want to find every place your company calls `StringUtils.isEmpty`. If you searched for it on GitHub, you'd end up finding results from packages like Apache Commons, Spring, and probably a few others all mixed together.

This is where Moderne Code Search comes into play. Since it's powered by [Trigrep](../../agent-tools/code-search.md#how-code-search-works) and the index it searches is built from your LSTs rather than raw text, it lets you perform **type-aware** searches. That means it can tell whether `isEmpty` is coming from Spring or some other library you don't care about.

This doc will walk you through everything you need to know to get started with Code Search, whether you search from the Moderne Platform, the CLI, or your agent.

## Before you begin

* If the left nav bar does not have a **Code search** icon, ask your Moderne admin to enable it.
* You will need to select an organization to run Code Search against - the Global org will not work.
* Code Search can only search across repositories whose LST includes a search index.
  * `mod build` only writes that index when it builds version 3 LSTs. Moderne CLI 4.16.0 and later build them by default. On an earlier version, run `mod config features lst --version 3` first. If the search page reports that some repositories were skipped, rebuild their LSTs as version 3 and republish them.

## Running a search

Click on **Code search** in the left nav bar. You'll be taken to a page with a search box and a set of example queries that you can click on to try.

<figure>
  ![Navigating to the code search page](./assets/CodeSearch.gif)
  <figcaption></figcaption>
</figure>

We'd recommend starting by selecting the language you're interested in and reviewing the examples. If none of those meet your needs, click on the search box and begin typing what you want to search for (we'll cover [query formatting](#writing-queries) later on). The search box will suggest filters you can use:

<figure>
  ![The Code search box with its filter suggestions open, listing filters such as call:, ref:, sym:, lang:, and file:](./assets/code-search-box.png)
  <figcaption></figcaption>
</figure>

Keep in mind that you can configure how you want the search to handle capitalization and regular expressions. On the right side of the search box:

* **Aa** matches the exact case of your search. It's off by default. If you want your search to be case-sensitive, click on it to turn it on.
* **.\*** reads unquoted terms as regular expressions instead of literal text.

<figure>
  ![Case and regex toggles on the search box](./assets/code-search-formatting.png)
  <figcaption></figcaption>
</figure>

## Reviewing results

Moderne will group your results by repository and then by file. It will highlight each match. From the results, you can:

* Click on a line or its line number to open the file at that line.
* Click on a file name to open the file at the line that matched.
* Click on a repository name to add that repository to your search.

Once a file is open, you can click the **Open in** link next to its path to view it in your source control system. Files from a library or the JDK won't have one.

<figure>
  ![Search results for System.out outside test directories, showing a matched file with highlighted lines](./assets/code-search-results.png)
  <figcaption></figcaption>
</figure>

Above the results, you can see how many repositories were searched. For instance, in the above image, we can see that 228 of the 250 repositories were searched. The repositories that were left out are ones without an indexed LST.

:::note
Each page of search results is capped at ten seconds. If the search runs out of time before the page fills up, you'll see a **Keep searching** button that will pick up where it left off.
:::

:::info
A search only covers repositories you have permission to read. An empty result can mean no access as well as no match.
:::

### Seeing what a match resolved to

Some matches come with a note that explains why they matched. To read it, click on the highlighted match and the note will open in a popover. For example, the note on a `dependency:` match gives the version the code compiled against, such as `com.fasterxml.jackson.core:jackson-databind:2.9.2`. That version can differ from the one in the build file.

<figure>
  ![Code search results for a dependency: query, with one match's note open in a popover that shows com.fasterxml.jackson.core:jackson-databind:2.9.2](./assets/code-search-match-note.png)
  <figcaption></figcaption>
</figure>

### Going to definitions and finding references

In the results or in an open file, you can [go to a symbol's definition or find its references](../../agent-tools/code-navigation.md#code-navigation-in-the-moderne-platform), even when they're in another repository or in a dependency.

### Working with tabs

Tabs work like preview tabs in VS Code:

* The first tab is the search home. It will always be there for you to jump back to.
* When you search for something, the preview tab will show you what was found. You can tell it's a preview tab because the title will be in italics. If you want to keep it open, double-click on the tab.
* If you click on a line in a tab that you've decided to keep, the file will be opened in a new preview tab.
* If you want to open a definition in a new tab, middle-click on a symbol.
* Each tab has back and forward arrows that step through what you've opened in that tab.

## Writing queries

The example queries on the search page are the best place to learn the syntax. We'd recommend clicking on one and tweaking it rather than starting from scratch.

Some tips to keep in mind when writing or modifying search queries:

* **You don't have to spell out the full package name.** If you only know the class, that's fine:
  * `call:List.add` finds `List.add` in any package.
  * `call:requests..get` finds the Python `get` function however it's imported.
* **Searches follow the type hierarchy.** `call:java.util.Collection.add` also finds `add` called on a `List`, a `Set`, or any other class that implements `Collection`.
* **You can pick out one overload.** Add an argument list, with `*` for any one argument and `..` for any number. For example, `call:java.util.List.remove(int)` finds removals by index but not by element.
* **Versions don't have to be exact.**
  * `dependency:junit:junit:4.x` matches any 4.x release.
  * `dependency:jackson-databind:^2.15` and `~2.15.1` style ranges work as well.
  * Maven ranges need quotes: `dependency:"log4j-core:[2.0,2.17.1)"`.
  * npm packages use an `@` instead: `dependency:lodash@4.x`.
* **You can mix `dependency:` with the other filters.**
  * For example, `dependency:guava:29.x call:*..ImmutableList.of` finds every call to `ImmutableList.of` - but only where it came from Guava 29.
* **Add `repo:` to narrow the search to some repositories.** It matches any part of a repository's origin and path. For example, `repo:payments` limits the search to repositories with `payments` in their name.
* **Add `select:file` when you only care about which files matched.** It leaves the individual lines out of the results, which keeps things manageable when a query matches thousands of them.
* **Mainframe code has filters of its own.** For example, `ref.copy:CLMREC` finds every `COPY` of a copybook, `ref.pgm:IDCAMS` finds the JCL steps that run a program, and `call:CLMU010` finds the COBOL statements that call one.
* **The [Code Search query reference](../../agent-tools/code-search.md#query-reference) has documentation for additional filters.**

:::warning
You can only use one `call:`, `ref:`, or `sym:` filter per query. If you want to find files that match two of them, search for each with `select:file` and compare the results - or [join the two searches in SQL](../../agent-tools/mcp/remote-server.md#codesearchsql).
:::

## Saving and exporting a search

By default, searches are ephemeral. Once you navigate away from the Code search page, the search results disappear. This is fine if your goal is to explore - but what if you found results (e.g., every call to a deprecated API) that you want to share with other people? That's where the **Save and export** button comes in.

When you click it, Moderne will run your search on every repository in the organization and save the results to a data table (`org.openrewrite.table.SearchResults`). Once the search is finished, this data table will automatically be downloaded to your machine.

Your saved search will also show up in the [activity view](./activity-view.md) alongside recipe runs:

<figure>
  ![The activity view listing a saved code search named sym:StringUtils lang:java with a Finished status](./assets/code-search-activity.png)
  <figcaption></figcaption>
</figure>

If you click on it, you'll be taken to a results page where you can see which repositories matched and download the data table again.

Behind the scenes, a saved search is a [changeset](../references/changesets.md), the same kind of thing a recipe run produces. That means an agent, or anyone using the CLI, can [pull down exactly the repositories that matched](../../moderne-cli/cli-reference.md#mod-git-sync-moderne) and get to work on them.

## Searching from the CLI

If you have the Moderne CLI set up and connected to the Moderne Platform, you can search an organization from your terminal. The search runs against the Platform's index, so nothing gets synced to your machine:

```bash
mod search "moderne://Sample Estate" "dependency:junit:junit:4.x"
```

If you want to save the search so that other people can see it, add the `--save` flag to the end of the command. It'll show up in the activity view just like a search saved from the UI. To give it a name other than the query, add `--name`. Check out the [CLI reference](../../moderne-cli/cli-reference.md#mod-search) for the full set of options for this command.

## Code Search for agents

Agents can also take advantage of Code Search via our [remote MCP server](../../agent-tools/mcp/remote-server.md). The MCP server has access to the LST search index, scoped to whatever organizations and repositories your token can read. Along with `codeSearch`, it has tools for common lookups, like the callers of a method or the classes that implement an interface. Once a search turns something up, the agent can use the [`readFile` tool](../../agent-tools/mcp/remote-server.md#readfile) to pull up more of that file around the match. If it needs to count search results or get a breakdown by repository rather than a list of matches, it can use our [SQL tool](../../agent-tools/mcp/remote-server.md#codesearchsql). An agent can save a search too, which creates the same changeset as **Save and export**.

If your agent can't reach the remote MCP server, it can still run the same searches [through the CLI](#searching-from-the-cli), as long as the CLI is installed and logged in to the Platform.
