---
sidebar_label: Using CLI profiles
description: Learn how to set up CLI profiles so you can switch between tenants or logins without reconfiguring the CLI.
---

# Using CLI profiles

The Moderne CLI can only point to one tenant at a time. For most people that's fine - but if you do work with more than one, you'd have to reconfigure the CLI and log in again every time you switched tenants.

To avoid this problem, you can create CLI profiles (available starting in CLI 4.14.2). Each profile has its own tenant, login, and settings. Once you've set some up, you can switch between them with one command.

In this guide, we will walk you through how to create profiles, switch between them, and manage them. We will also show you what they look like in your `moderne.yml` file.

## What's in a CLI profile

A profile has every setting you can change with a `mod config` command. That includes (but isn't limited to):

* The tenant and how you log in to it
* Your artifact repositories
* Your build settings
* Your [secrets](./cli-secrets.md)
* Your recipe marketplace

:::note
The JDKs, caches, and CLI versions on your machine aren't part of a profile. Every profile will use the same ones.
:::

## Creating a profile

The CLI will always have one profile named `default`. If you've set up the CLI previously, that profile will contain all of the configuration you had before you upgraded to CLI 4.14.2. If you are installing the CLI for the first time, anything you set up will go into that profile.

To add more profiles, you can choose whether you want to start from the settings you already have or to create an empty profile.

To create a profile from the settings of one you already have (such as `default`), run the following command:

```bash
mod config profiles create <new-profile-name> --from <existing-profile-name>
```

The new profile will get all of the existing profile's settings except its login.

To create an empty profile, run this instead:

```bash
mod config profiles create <new-profile-name>
```

Creating a profile doesn't switch you to it. You will need to [switch to it](#switching-profiles) before your commands will use it.

## Switching profiles

When you switch profiles, you can choose whether you want to switch in every terminal window or just in the one you're using.

To switch profiles in every terminal window, run:

```bash
mod config profiles use <profile-name>
```

To use a different profile for one command or one terminal window, set the `MODERNE_PROFILE` environment variable. Your other terminal windows won't be affected:

```bash
# For one command
MODERNE_PROFILE=<profile-name> mod run . --recipe <recipe>

# For the rest of your shell session
export MODERNE_PROFILE=<profile-name>
```

Whenever a command uses a profile other than `default`, the CLI will print `Profile <profile-name>` at the top of its output.

## Listing your profiles

To see all of your profiles, run the following command:

```bash
mod config profiles list
```

The CLI will show each profile's tenant and whether you are logged in to it. It will also mark the active profile:

```text
● Listing the profiles

▶ default (active)
    https://app.moderne.io
    Logged in via browser or a Moderne personal access token.

▶ ci-app
    https://app.moderne.io
    No one has logged in.
```

## Renaming and deleting profiles

To rename a profile, run the following command:

```bash
mod config profiles rename <profile-name> <new-name>
```

To delete a profile, run:

```bash
mod config profiles delete <profile-name>
```

Deleting a profile will also delete its secrets and its recipe marketplace.

:::info
The CLI won't let you:

* Rename or delete the `default` profile.
* Delete the profile you're currently using (you will need to switch to another profile first).
* Rename or delete the profile that `MODERNE_PROFILE` is set to (you will need to unset the variable first).
:::

## Creating a profile for a Moderne App

If you've created a [Moderne App](../../../administrator-documentation/moderne-platform/how-to-guides/moderne-apps.md), you may want to try it out on your own machine before you give it to a CI pipeline. You can do that without logging yourself out by giving the app its own profile.

To set this up, you will need the [app's client ID and private key](../../../administrator-documentation/moderne-platform/how-to-guides/moderne-apps.md#creating-a-moderne-app). Once you have them, run:

```bash
mod config profiles create ci-app --from default
MODERNE_PROFILE=ci-app mod config moderne edit <tenant-url> --app <client-id> --key-file <path-to-key.pem>
```

The first command will create a profile named `ci-app` with the same settings as `default`. The second will sign that profile in as the app. You will stay logged in as yourself in the `default` profile.

From then on, you can run any command as the app by putting `MODERNE_PROFILE=ci-app` in front of it.

## What profiles look like in moderne.yml

Profiles are stored in your [global configuration file](./layer-config-cli.md#global-configuration) (`~/.moderne/cli/moderne.yml`). Each profile has its own section in that file. The sections are separated by `---` lines.

At the top of this file is the `activeProfile` setting. It specifies the profile you last switched to with `mod config profiles use`.

Below you can find an example of what this file might look like if you set up the `ci-app` profile as discussed above:

```yaml
activeProfile: default
---
profile: default
tenant:
  host: https://<tenant-host>
  authorization: ${secret:tenant.authorization}
---
profile: ci-app
tenant:
  host: https://<tenant-host>
  app:
    clientId: <client-id>
    keyFile: <path-to-key.pem>
```

If `default` is your only profile, the file won't have the `activeProfile` setting or a `profile` key. It will look the same as it did before profiles existed.

We recommend that you change profiles with `mod config` commands instead of editing this file. If you do edit it by hand, please make sure your change is inside the right profile's section.

:::warning
A CLI older than 4.14.2 can't read a `moderne.yml` file that has more than one profile.
:::

## Next steps

* Read the [`mod config profiles` reference](../cli-reference.md#mod-config-profiles) for every option.
* Learn how the CLI [keeps secrets out of `moderne.yml`](./cli-secrets.md).
