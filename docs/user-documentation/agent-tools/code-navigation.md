---
sidebar_label: Code navigation
description: Learn how to follow code from a search result to its definition, across repositories and into the sources of your dependencies, in the Moderne Platform and from your agents.
---

# Code navigation

Finding a method call with [Code Search](./code-search.md) is often only the first step. Next, you want to know what that method does. It might be declared in another repository, or in an open source or internal library. Developers used to follow it in an IDE, one project at a time. Code outside that project meant cloning another repository or downloading a library's source.

Code navigation lets you follow code across your whole organization without leaving Moderne. Pick any symbol, such as a class or a method, and jump to where it's declared. From there, you can find what uses it and keep following the trail. The trail can lead into another repository. It can also lead into the source of a dependency, whether that's an open source library or one of your company's internal libraries.

This page covers how code navigation finds a declaration, and how to use it in the Moderne Platform and from your agents.

## How code navigation finds a declaration

Code navigation takes you to the code your build uses. When you look up a symbol, Moderne looks for where it's declared in this order:

1. The repository that uses the symbol.
2. The source of the dependency version that repository's build uses.
3. The language's own SDK, such as the JDK.
4. Any other repository in the organization.

Versions matter here. If a repository's build uses `spring-context` 7.0.2, you'll see the 7.0.2 source, even if other repositories use a different version.

Moderne gets the source of open source packages from the [Code Genome Project](../recipes/accessing-the-code-genome-project.md). For your internal libraries, Moderne builds the same index from the compiled dependencies your repositories use. You can follow code into an internal library even if that library's own repository isn't in Moderne.

## Navigating in the Moderne Platform

Code navigation is built into the [Code search page](../moderne-platform/getting-started/code-search.md). Start with a search, then click a result to open the file.

In an open file, you can follow any name:

* Hold `Cmd` (or `Ctrl` on Windows and Linux) and click a name to go to its definition. If the name is declared in another repository or a dependency, that file opens, at the version the build uses.
* Hold `Cmd` or `Ctrl` and click a declaration to find its references. Moderne searches the organization for every place that uses it.
* Right-click a name and choose **Go to definition** or **Find references**.
* Middle-click a name to open its definition in a new tab, behind the one you're reading.

{/* TODO screenshot: a file open in a Code search tab, with the Go to definition / Find references menu showing */}

Each tab keeps its own history. Use the tab's back and forward arrows to retrace your steps. To learn how preview tabs and kept tabs work, check out [tabs on the Code search page](../moderne-platform/getting-started/code-search.md#working-with-tabs).

## Navigating with an agent

Agents can follow code the same way you do. A typical agent finds a match with Code Search, jumps to the definition, then follows the calls until it understands the behavior. It doesn't have to clone anything or guess from file names.

How your agent navigates depends on how it connects to Moderne:

* An agent connected to the [remote MCP server](./mcp/remote-server.md) uses the `codeNavigate` tool. It reads more of a file with the `readFile` tool.
* An agent with a shell and the Moderne CLI, such as one started with [`mod <agent> chat`](./agent-chat.md), runs [`mod navigate`](#running-mod-navigate-yourself) to get the same answers.

### What an agent can look up

An agent can look up a definition in three ways:

* **By full name.** Search results show each symbol's full name, such as `org.springframework.ui.Model.addAttribute(java.lang.String,java.lang.Object)`. An agent can pass that name straight in.
* **By where it's used.** The agent gives a name as the code writes it, such as `addAttribute`, plus the file and line number. It gets the `addAttribute` that this file actually calls, at the version the file's build uses.
* **By line number.** The agent gives only a file and a line number. It gets the whole declaration around that line, such as the method that contains a search match.

An agent can also list everything a file declares, with the line and full name of each item.

### Following calls in one step

A definition lookup can also return what a method calls, and what those methods call in turn, up to five levels deep. One lookup can show an agent a whole chain of calls. Without this, the agent would have to look up each method one at a time.

### Asking your agent to navigate

If your agent is connected to the remote MCP server, or you started it with `mod <agent> chat`, you don't need to name the tools. The agent will usually navigate on its own when you ask how code behaves. For example:

* "Find where we call `RestTemplate.exchange` in the payments repositories, and tell me what happens on a 4xx response."
* "Trace what `OwnerController.processFindForm` calls, two levels deep, and tell me which calls hit the database."
* "Our services use the internal `acme-auth` library. Find where it checks token expiry, and tell me how long the grace period is."

Each navigation is recorded in your telemetry. Check out the [navigate fields in the `trace.csv` reference](../moderne-cli/references/trace-csv.md#navigate-fields) to see how often your agents navigate.

## Running `mod navigate` yourself

[`mod navigate`](../moderne-cli/cli-reference.md#mod-navigate) is mostly for agents, but you can run it yourself. For example, you might want to check what an agent saw, or use navigation in a script. It has three subcommands:

* `mod navigate definition` prints where a symbol is declared, along with its source.
* `mod navigate read` prints numbered lines of a file.
* `mod navigate symbols` lists everything a file declares.

You can point each command at an organization with `moderne://<organization>`, or at a local working set. For example, this command looks up a Spring method across an organization:

```bash
mod navigate definition moderne://ALL/Default 'org.springframework.ui.Model.addAttribute(java.lang.String,java.lang.Object)'
```

When you point it at a working set, `mod navigate` checks your local repositories first. For anything they don't declare, such as code from a dependency or the SDK, it asks Moderne.

## Next steps

* [Learn the Code Search query syntax](./code-search.md#query-reference) to find good starting points for navigation.
* [Connect your agent to the remote MCP server](./mcp/remote-server.md) so it can search and navigate your organization.
* [Read the full `mod navigate` reference](../moderne-cli/cli-reference.md#mod-navigate) for every option.
