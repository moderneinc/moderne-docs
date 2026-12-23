---
sidebar_label: Code Genome MCP server
description: Connect AI coding agents to the Code Genome Project's MCP server so they can search and read the source of open source packages.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# Code Genome MCP server

Coding agents often guess how a library works. They may remember an older version, or call a method that doesn't exist. To check, an agent would need to download the library's source and search through it.

The [Code Genome Project](https://codegenomeproject.org/) hosts a remote [Model Context Protocol (MCP)](https://modelcontextprotocol.io/) server that solves this. It lets your agent search and read the source of open source packages from Maven Central, npm, PyPI, NuGet, Go modules, RubyGems, and ForgeBox.

In this guide, we will walk you through how to connect your agent, what to ask it, and which tools the server provides.

## Choosing between the MCP servers

The Code Genome MCP server and the [remote Moderne MCP server](./remote-server.md) search different code:

| Server | What it searches | What you need |
|--------|------------------|---------------|
| Code Genome MCP server | Open source packages | A Code Genome Project sign-in |
| Remote Moderne MCP server | The repositories in your Moderne organizations | A Moderne account |

Only the Moderne server can run recipes. You can connect your agent to both. It can then find where your code uses a library and read how that library works.

## Connecting your agent

Your agent connects to `https://api.codegenomeproject.org/mcp`. You don't need to create a token. The first time your agent uses the server, your browser will open so you can sign in.

If Moderne gave you a username and password for the Code Genome Project, sign in with those. Otherwise, you can continue with GitHub or Google.

<Tabs groupId="agent">
<TabItem value="claude-code" label="Claude Code">

Add the server:

```bash
claude mcp add --scope user --transport http codegenome https://api.codegenomeproject.org/mcp
```

Then run `/mcp` inside a session, select `codegenome`, and choose **Authenticate**.

</TabItem>
<TabItem value="cursor" label="Cursor">

Add the server to your `~/.cursor/mcp.json` file:

```json title="~/.cursor/mcp.json"
{
  "mcpServers": {
    "codegenome": {
      "type": "http",
      "url": "https://api.codegenomeproject.org/mcp"
    }
  }
}
```

</TabItem>
<TabItem value="other" label="Other agents">

The Code Genome Project has [setup steps for more agents](https://codegenomeproject.org/mcp#connect), including one-click installs for Cursor and VS Code.

Any agent that supports remote MCP servers over streamable HTTP can use the same URL. If your agent only supports local servers, you can connect it through `mcp-remote`:

```bash
npx mcp-remote https://api.codegenomeproject.org/mcp
```

</TabItem>
</Tabs>

## Example prompts

You don't need to name the tools. Describe what you want to know, and mention the Code Genome Project if your agent doesn't use the server on its own:

* "How do other projects usually call `RestTemplate.exchange`?"
* "What changed in the public API between `commons-codec` 1.10 and 1.11?"
* "Find the classes in `spring-context` that implement `ApplicationListener`."
* "Read the source of `LoggerFactory.getLogger` in `slf4j-api` 2.0.17 and explain how it picks a provider."

## Available tools

| Tool                  | Description                                                                                       |
|-----------------------|---------------------------------------------------------------------------------------------------|
| `codeSearch`          | Searches package source for text, regular expressions, code shapes, and types.                    |
| `codeSearchSql`       | Counts, groups, or joins search results with SQL.                                                 |
| `findMethods`         | Finds the places that call a method.                                                              |
| `findTypes`           | Finds the places that use a type.                                                                 |
| `findImplementations` | Finds the classes and interfaces that implement or extend a type.                                 |
| `usageExamples`       | Shows the most common ways a method is called or a type is created.                               |
| `readFile`            | Reads a file from a package version.                                                              |
| `codeNavigate`        | Finds where a symbol is declared, or lists what a file declares.                                  |
| `compareVersions`     | Compares the public API of two versions of a Maven package.                                       |
| `requestIndexing`     | Asks for a package version to be added, or checks on one you already asked for.                   |

Most of the search tools can look through every package or only the one you name. The queries use many of the same filters as [Code Search](../code-search.md#query-reference), such as `call:`, `ref:`, and `dependency:`.

You can [try each tool in your browser](https://codegenomeproject.org/mcp) before you connect an agent.

:::note
Type information is most complete for Java. Searches by type may find less in other languages.
:::

## Adding a missing package

If a package version isn't in the Code Genome Project yet, your agent can ask for it with `requestIndexing`. The version goes into a queue. Your agent can call the tool again to see whether it's ready.

## Next steps

* [Connect your agent to the remote Moderne MCP server](./remote-server.md) so it can search your own repositories and run recipes.
* [Learn the Code Search query syntax](../code-search.md#query-reference).
