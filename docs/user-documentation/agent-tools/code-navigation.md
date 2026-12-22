---
sidebar_label: Code navigation
description: Learn how your agents can go from a symbol to its definition, across repositories and into the sources of your dependencies.
---

# Code navigation

Imagine you ask your coding agent why a payment fails on a 4xx response. Your agent would start by using [Code Search](./code-search.md) to find where your payments service sends the request. It may then discover that the method being called comes from an internal library that isn't in the repository it checked out. Your agent knows which method that is, but it has no way to read the method's code.

With code navigation, your agent can go from any symbol to where it's declared, even when that's in another repository or inside a library. From there, it can follow the calls until it has the answer.

In this guide, we will walk you through how your agents navigate code and how you can do the same with the Moderne CLI. You can also [navigate code yourself in the Moderne Platform](../moderne-platform/getting-started/code-navigation.md).

## Connecting your agent

Your agent will be able to navigate code once it's connected to Moderne. To connect it, you can use the [remote MCP server](./mcp/remote-server.md) or start the agent with [`mod <agent> chat`](../moderne-platform/getting-started/agent-chat.md).

## Interacting with your agent

You don't need to do anything special to access code navigation. Talk to your agent as you normally would. It will use code navigation whenever it needs to.

For example, your agent will use code navigation to answer any of these:

* "Find where we call `RestTemplate.exchange` in the payments repositories. Tell me what happens on a 4xx response."
* "Trace what `OwnerController.processFindForm` calls. Let me know which calls hit the database."
* "Our services use the internal `acme-auth` library. Find where it checks token expiry, and tell me how long the grace period is."

When you ask something like this, your agent will usually follow this flow:

1. It will start by using [Code Search](./code-search.md) to find the code you asked about in your organization.
2. It will then look up the definitions of the relevant methods or classes it found there.
3. If those methods or classes depend on code in other repositories or libraries, the agent will keep tracing through them until it arrives at the answer.

All of this happens inside Moderne. Your agent won't need to clone other repositories or download a library's source.

## Code navigation with the Moderne CLI

[`mod navigate`](../moderne-cli/cli-reference.md#mod-navigate) is the command your agent runs to navigate code in a `mod <agent> chat` session. You can run it yourself too. This is useful if you want to check what your agent saw or to use code navigation in a script. 

`mod navigate` has three subcommands:

* If you know a symbol's name, `mod navigate definition` will print where it's declared, along with its source.
* If you know which file you want to read, `mod navigate read` will print its contents, or a range of its lines, with line numbers. The file can be in any repository in your organization or in a dependency's source.
* If you have a file but don't know what's in it, `mod navigate symbols` will list every class, method, and field it declares. Each one comes with its line number and its fully qualified name, which you can pass to `mod navigate definition`.

Each command takes either a local working set or an organization in Moderne, written as `moderne://<organization>`. For example, the following command will look up a Spring method in the **Sample Estate** organization:

```bash
mod navigate definition 'moderne://Sample Estate' 'org.springframework.ui.Model.addAttribute(java.lang.String,java.lang.Object)'
```

The CLI will print where the method is declared, followed by its source:

```text
org.springframework.ui.Model.addAttribute(java.lang.String,java.lang.Object)
declared as method in org.springframework:spring-context:4.3.6.RELEASE (sources from Moderne)
src/main/java/org/springframework/ui/Model.java:37
```

If you point `mod navigate` at a working set, it will check your local repositories first. For anything they don't declare, such as code from a dependency or the SDK, it will ask Moderne.

## Where definitions come from

The same symbol can be declared in more than one place. For example, one of your repositories might use `spring-context` 6 while another uses 7. Each version has its own `Model.addAttribute` method, and you will want to find the one your code actually calls.

To find the right one, Moderne will look in these places in order and stop at the first match:

1. The repository that uses the symbol.
2. The libraries that repository depends on. Moderne will read the source for the exact version the repository builds with.
3. The language's own SDK, such as the JDK.
4. Any other repository in the organization.

:::note
For JavaScript and TypeScript, Moderne will stop after the first three. It won't look in other repositories.
:::

Moderne gets the source of open source libraries from the [Code Genome Project](../recipes/accessing-the-code-genome-project.md). For your internal libraries, Moderne will read the sources published to your Maven repository. If a library was published without sources, Moderne will decompile its JAR instead. Each decompiled file will say so at the top. You can follow code into an internal library even if that library's own repository isn't in Moderne.

:::note
The first time anyone opens a version of an internal library, Moderne may need a few minutes to index it. Until then, a lookup will return the library's repository at its latest commit, if that repository is in your organization.
:::

## Next steps

* [Learn the Code Search query syntax](./code-search.md#query-reference) to find good starting points for navigation.
* [Connect your agent to the remote MCP server](./mcp/remote-server.md) so it can search and navigate your organization.
* [See how often your agents use code navigation](../moderne-cli/references/trace-csv.md#navigate-fields) with the navigate fields in `trace.csv`.
