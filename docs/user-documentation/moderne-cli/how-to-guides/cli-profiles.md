---
sidebar_label: Using CLI profiles
description: How to keep several complete CLI configurations in moderne.yml and switch between them.
---

# Using CLI profiles

When you work with more than one Moderne tenant, you can keep a CLI profile for each one in your [global `~/.moderne/cli/moderne.yml` file](./layer-config-cli.md#global-configuration). Each profile is a complete configuration of its own. You can also use profiles to work with one tenant in more than one way. For example, you can log in as yourself in one shell and connect as a [Moderne App](../../../administrator-documentation/moderne-platform/how-to-guides/moderne-apps.md) in another.

Profiles are available starting in CLI 4.14.2. Without them, you would have to run `mod config moderne edit` and log in again each time you switched.

In this guide, we will walk you through creating profiles and switching between them. We will also show you how profiles are stored in `moderne.yml`.

## What a profile holds

A profile holds anything that can be set using a `mod config` command. That includes the tenant and how you log in to it, artifact repositories, build settings, [secrets](./cli-secrets.md), and the recipe marketplace. The JDKs, caches, and CLI versions on your machine are shared by every profile.

When you upgrade to CLI 4.14.2, your existing configuration becomes the profile named `default`.

## Creating a profile

To create an empty profile, run:

```bash
mod config profiles create <profile-name>
```

If you prefer, you can also copy another profile with the `--from` option. The copy gets every setting of the other profile, except for its login:

```bash
mod config profiles create <profile-name> --from default
```

To use a new profile that was just created, you need to explicitly switch to it.

## Switching the active profile

All commands use the active profile to determine what tenant to use. To make a different profile active, run:

```bash
mod config profiles use <profile-name>
```

When you switch to an active profile using this command, the change is applied to every terminal window you open. To use a different profile without changing the active one, set the `MODERNE_PROFILE` environment variable:

```bash
# For one command
MODERNE_PROFILE=<profile-name> mod run . --recipe <recipe>

# For the rest of your shell session
export MODERNE_PROFILE=<profile-name>
```

Whenever a command uses a profile other than `default`, the CLI prints that profile's name in the banner at the top. `mod config` commands only change the profile that is currently being used. For example, if `MODERNE_PROFILE` is set to `ci-app`, then `mod config moderne edit` changes the tenant of `ci-app`.

## Listing your profiles

To see a list of all of the profiles you have in your `moderne.yml` file, run:

```bash
mod config profiles list
```

The CLI shows each profile's tenant and whether it's logged in. It also marks which profile is active:

```
● Listing the profiles

▶ default (active)
    https://app.moderne.io
    Logged in via browser or a Moderne personal access token.

▶ dev.moderne.io
    https://dev.moderne.io
    Logged in via browser or a Moderne personal access token.
```

## Renaming and deleting profiles

You can rename a profile with the following command:

```bash
mod config profiles rename <profile-name> <new-name>
```

To delete a profile, run:

```bash
mod config profiles delete <profile-name>
```

Deleting a profile also deletes its secrets and its recipe marketplace.

:::note
You can't rename or delete the `default` profile. To delete the active profile, make another profile active first. If `MODERNE_PROFILE` names a profile in your shell, you will need to unset it before you rename or delete that profile.
:::

## Using one tenant as a person and as a Moderne App

Several profiles can point to the same tenant. For example, you can stay logged in as yourself in the `default` profile and connect as a Moderne App in another. The app can then act with a [different set of scopes](../../../administrator-documentation/moderne-platform/how-to-guides/moderne-apps.md#choosing-scopes-for-a-moderne-app) than your own account. In this case, using the [app's client ID and private key](../../../administrator-documentation/moderne-platform/how-to-guides/moderne-apps.md#creating-a-moderne-app), run:

```bash
mod config profiles create ci-app --from default
mod config profiles use ci-app
mod config moderne edit <tenant-url> --app <client-id> --key-file <path-to-key.pem>
mod config profiles use default
```

Now you can run a command as the app by putting `MODERNE_PROFILE=ci-app` in front of it.

## How profiles appear in moderne.yml

Each profile is a YAML document of its own within `moderne.yml`. When there is more than one profile, the active profile is named in the first document at the top:

```yaml
activeProfile: ci-app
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

A document with no `profile` key is the `default` profile, and each other profile needs a unique name. If you edit the file by hand, be sure to make the change inside the right profile's document.

:::warning
A CLI older than 4.14.2 can't read a `moderne.yml` file that holds more than one profile.
:::

## How the install script sets up a profile

If you run a tenant's [install script](../getting-started/cli-intro.md) while your active profile points to a different tenant, the script creates a new profile named after the new tenant's host and makes it active. Your old tenant stays in its own profile.

## Next steps

* Read the [`mod config profiles` reference](../cli-reference.md#mod-config-profiles) for every option.
* Learn how the CLI [keeps secrets out of `moderne.yml`](./cli-secrets.md).
