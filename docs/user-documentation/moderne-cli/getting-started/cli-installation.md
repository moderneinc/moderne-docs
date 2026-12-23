---
description: How to install the Moderne CLI, log in to Moderne, and connect the CLI to your internal tools.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# Installing the Moderne CLI

Before you can run recipes or start an agent chat from your terminal, you will need to install the Moderne CLI and log in to Moderne.

In this guide, we will walk you through installing the CLI, logging in, and connecting the CLI to any internal tools your company uses.

## Installation and configuration

Choose the installation path that matches your setup:

<Tabs groupId="moderne-edition" queryString="edition">
<TabItem value="standard" label="app.moderne.io" default>

> These instructions apply to users of the public [app.moderne.io](https://app.moderne.io/marketplace) instance.

#### Install the CLI and log in

Run the install script for your operating system:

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

:::warning
You must use PowerShell for Windows installation. Git Bash, MSYS2, and Cygwin are not supported. The `curl ... | bash` command from the Linux / macOS tab will not work correctly in these environments.
:::

</TabItem>
</Tabs>

The script installs a lightweight wrapper called `modw`, with `mod` as a symlink to it. It makes `mod` available in your terminal, points the CLI to app.moderne.io, and then opens your browser so you can authorize it. Sign in if you aren't already, then click **Yes** when asked whether the CLI can create a personal access token on your behalf.

Once you've confirmed, the CLI stores the token on your machine and then syncs the recipe marketplace so you can search and run recipes locally. The sync takes a few minutes.

:::info
By default, the token is valid for 365 days. When it expires, run `mod login` again to renew it. If you need a different expiration period, you can use the `--expiration` option (e.g., `mod login --expiration P180D` for 180 days).
:::

On its first run, the wrapper [downloads the CLI distribution for your platform and keeps it up to date](../how-to-guides/cli-wrapper.md). Verify the installation by running `mod` in your terminal:

<details>

<summary>mod command results</summary>

```bash
➜ mod

Moderne CLI 4.16.3

Usage:

mod [-h] [--version] [COMMAND]

Description:

Automated code remediation.

Options:

  -h, --help      Display this help message.
      --version   Display version info.
Commands:

  audit        (INCUBATING) Perform an audit of recent activity.
  build        Generates LST artifacts for one or more repositories.
  clean        Clean build and run artifacts produced by the CLI.
  config       Global configuration options that are required by some CLI
                 commands.
  doctor       Checks that this machine and the CLI's configuration can build
                 and publish LSTs.
  devcenter    Generate DevCenter dashboards.
  exec         Execute an arbitrary shell command on selected repositories and
                 partitions.
  git          Multi-repository git operations.
  log          Manages a log aggregate.
  list         Lists the repositories that can be built and published.
  login        Logs the CLI into Moderne
  monitor      (INCUBATING) Launches an HTTP server used to monitor the CLI.
  prebuild     Extracts build metadata without parsing source files.
  publish      Publishes the LST artifacts for one or more projects.
  run          Runs an OpenRewrite recipe locally on pre-built LSTs.
  run-history  Get information about the most recent recipe runs. This will be
                 transitioning to mod audit runs list eventually. A deprecation
                 notice will be added here when we suggest adopting the
                 alternative.
  search       Search repositories using trigram indexes.
  study        Produces studies from OpenRewrite recipe data tables locally.
  telemetry    Manage CLI telemetry pushed to the configured Moderne tenant.
  trace        Manages trace analysis tools.
  wrapper      Create or configure a Moderne wrapper.

Agent Commands:

  amp          (INCUBATING) Launches an Amp session configured to use mod for
                 deterministic multi-repository work.
  claude       (INCUBATING) Launches a Claude Code session configured to use
                 mod for deterministic multi-repository work.
  codex        (INCUBATING) Launches a Codex session configured to use mod for
                 deterministic multi-repository work.
  copilot      (INCUBATING) Launches a GitHub Copilot session configured to use
                 mod for deterministic multi-repository work.
  cursor       (INCUBATING) Launches a Cursor session configured to use mod for
                 deterministic multi-repository work.
  devin        (INCUBATING) Launches a Devin CLI session configured to use mod
                 for deterministic multi-repository work.
  grok         (INCUBATING) Launches a Grok Build session configured to use
                 mod for deterministic multi-repository work.
  kilo         (INCUBATING) Launches a Kilo session configured to use mod for
                 deterministic multi-repository work.
  kiro         (INCUBATING) Launches a Kiro session configured to use mod for
                 deterministic multi-repository work.
  opencode     (INCUBATING) Launches an opencode session configured to use mod
                 for deterministic multi-repository work.
  pi           (INCUBATING) Launches a Pi session configured to use mod for
                 deterministic multi-repository work.
  vscode       (INCUBATING) Launches a Visual Studio Code Chat session
                 configured to use mod for deterministic multi-repository work.
```

</details>

The script also sets up tab completion for bash, zsh, and PowerShell. This means that if you open a new terminal and type `mod` and then press tab, you can see the list of available commands.

#### Refreshing the recipe marketplace

Authorizing the CLI syncs the recipe marketplace once. When Moderne publishes new recipes, you can sync it again:

```bash
mod config recipes moderne sync -y
```

Without `-y`, the command asks for confirmation before replacing the recipes you already have.

:::info
Occasionally, a few of the recipes may fail to sync properly and return the message `! Failed to install`. If the majority of the recipes installed successfully, however, you will see the `MOD PARTIALLY SUCCEEDED` message when the command completes. Feel free to ignore that and continue.
:::

</TabItem>
<TabItem value="platform" label="Platform">

> These instructions apply if your organization has its own Moderne tenant, whether Moderne hosts it (e.g., `https://yourcompany.moderne.io`) or your organization runs it with Moderne DX (e.g., `https://yourcompany.moderne.direct`).

#### Install the CLI and log in

Run the install script for your operating system. Replace `<TENANT_HOST>` with the host you use to open Moderne in your browser (e.g., `yourcompany.moderne.io`). If that address includes a port, include it too:

<Tabs groupId="cli-install-os" queryString="os">
<TabItem value="linux-macos" label="Linux / macOS" default>

```bash
curl https://<TENANT_HOST>/cli | bash
```

</TabItem>
<TabItem value="windows" label="Windows">

```powershell
irm https://<TENANT_HOST>/cli/windows | iex
```

:::warning
You must use PowerShell for Windows installation. Git Bash, MSYS2, and Cygwin are not supported. The `curl ... | bash` command from the Linux / macOS tab will not work correctly in these environments.
:::

</TabItem>
</Tabs>

The script installs a lightweight wrapper called `modw`, with `mod` as a symlink to it. It makes `mod` available in your terminal, points the CLI to your tenant, and then opens your browser so you can authorize it. Sign in if you aren't already, then click **Yes** when asked whether the CLI can create a personal access token on your behalf.

Once you've confirmed, the CLI stores the token on your machine and then syncs the recipe marketplace from your tenant so you can search and run recipes locally. The sync takes a few minutes.

:::info
By default, the token is valid for 365 days. When it expires, run `mod login` again to renew it. If you need a different expiration period, you can use the `--expiration` option (e.g., `mod login --expiration P180D` for 180 days).
:::

On its first run, the wrapper [downloads the CLI distribution for your platform and keeps it up to date](../how-to-guides/cli-wrapper.md). Verify the installation by running `mod --version` in your terminal.

The script also sets up tab completion for bash, zsh, and PowerShell. This means that, if you open a new terminal, type `mod`, and then press Tab - you should see a list of available commands that you can auto-complete.

:::note
If your CLI already points to a different tenant, the script won't replace it. Instead, it will create a new [CLI profile](../how-to-guides/cli-profiles.md) for this tenant and make that profile active. The profile will be named after the tenant's host.
:::

:::note
If your organization serves Moderne DX with a certificate from a private certificate authority (CA), the script may not be able to log you in. You will need to [add that CA to the CLI](../../../administrator-documentation/moderne-platform/how-to-guides/running-moderne-dx.md#connecting-your-developers) and then log in again.
:::

In a CI job or a container, there is no browser for the script to open. You can install and authorize the CLI unattended instead.

<details>
<summary>Unattended installation instructions</summary>

1. Navigate to `https://<TENANT_HOST>/settings/access-token` (replace `<TENANT_HOST>` with your tenant's host)
2. Enter a human-readable name for the token (e.g., cli-token)
3. Press **Generate**
4. Copy the generated token and set it as the `MOD_TENANT_AUTHORIZATION` environment variable when you run the install script:

```bash
curl https://<TENANT_HOST>/cli | MOD_TENANT_AUTHORIZATION=mat-YOUR_TOKEN_HERE bash
```

If the CLI is already installed, you can log in with the token directly. The command reads the token from standard input:

```bash
echo mat-YOUR_TOKEN_HERE | mod login --with-token
```
</details>

#### Refreshing the recipe marketplace

Authorizing the CLI syncs the recipe marketplace once. When your tenant publishes new recipes, you can sync it again:

```bash
mod config recipes moderne sync -y
```

Without `-y`, the command asks for confirmation before replacing the recipes you already have.

:::info
Occasionally, a few of the recipes may fail to sync properly and return the message `! Failed to install`. If the majority of the recipes installed successfully, however, you will see the `MOD PARTIALLY SUCCEEDED` message when the command completes. Feel free to ignore that and continue.
:::

</TabItem>
<TabItem value="cgp" label="Code Genome Project (CGP)">

> These instructions apply if you don't have access to app.moderne.io or a Moderne tenant. You'll download the CLI directly from the [Code Genome Project](https://codegenomeproject.org).

#### Download and install the CLI

1. Go to the [Code Genome Project's CLI page](https://codegenomeproject.org/cli#direct-downloads) and download the latest version for your platform. You don't need to sign in to download it.
2. From the folder you downloaded it to, [run the installer](https://codegenomeproject.org/cli#install):

<Tabs groupId="cli-install-os" queryString="os">
<TabItem value="linux-macos" label="Linux / macOS" default>

```bash
bash moderne-cli-*.sh
```

</TabItem>
<TabItem value="windows" label="Windows">

```powershell
Expand-Archive moderne-cli-windows-*.zip -DestinationPath moderne-cli
.\moderne-cli\install.cmd
```

</TabItem>
</Tabs>

3. Open a new terminal and verify the installation by running `mod --version`.

#### Set up recipes

A CLI you download directly isn't connected to any recipes. To run them, you'll need to point the CLI at the Code Genome Project with a repository token. The CLI page's [recipe setup section](https://codegenomeproject.org/cli#set-up-recipes) links to where you can generate one and has the commands to run.

:::note
You'll also need a [Moderne CLI license](./moderne-cli-license.md) to run recipes against private repositories.
:::

</TabItem>
</Tabs>

## Connecting to internal tools

If you need to point the CLI at internal tooling (a non-default Maven settings file, an internal Artifactory for recipes, etc.), see our [guide to configuring the CLI to work with internal tools](./cli-internal-tools.md).

Once you log in, the CLI gets recipes through app.moderne.io or your tenant. If you don't use either, [point the CLI at the Code Genome Project](./cli-internal-tools.md#pointing-the-cli-at-the-code-genome-project-for-recipes) so you don't install stale releases.
