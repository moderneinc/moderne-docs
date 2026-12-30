---
sidebar_label: Moderne Apps
description: Learn how to create, configure, and manage Moderne Apps for your CI pipelines and coding agents.
---

# Moderne Apps

Sometimes you will want a CI pipeline or a coding agent to use Moderne. To do that, it will need an access token. While you could give it your own, that will cause a few problems:

* It can do _everything_ you can do.
* It will break when you leave the company.
* The audit log will show your name on work you didn't do.

To avoid these problems, you should use a **Moderne App** instead. A Moderne App is an account that belongs to an automation instead of a person. It works similarly to a GitHub App: you create the app and pick the scopes it has. It will then sign in with its own private key - and the audit logs will show its work under its own app ID.

In this guide, we will walk you through how to create, configure, and manage Moderne Apps.

## Prerequisites

This guide assumes that you are an administrator in the Moderne Platform.

## Choosing scopes for a Moderne App

The first thing you need to do when creating a Moderne App is decide what [scopes it needs](../references/user-roles.md#default-scopes). For security reasons, you should give the app _only_ the scopes it needs to do its job. If that job changes - or if you want the app to do more in the future - you can always add more scopes at that time.

Moderne Apps can mostly have the same scopes a person can, with two exceptions:

* An app can only have a scope that starts with `scm:`, such as `scm:commit` or `scm:merge`, after an administrator links it to an SCM app, such as a GitHub App.
* Only an app can have `token:long-lived`, `recipe:worker`, or `chat:worker`.

:::note
An app with `scm:pull-request` can only open pull requests. To let it approve, merge, or close them, you will need to give it `scm:approve`, `scm:merge`, or `scm:close` as well.
:::

### When to use `token:long-lived`

By default, an app's token lasts for one hour. Most of the time, that isn't a problem - as automations will typically use the Moderne CLI to run commands, and the CLI will get a new token for the app whenever the old one runs out.

However, this limit becomes a problem if a token needs to live for a long time, such as in agent chats that run for more than an hour. In those situations, you should give your app the `token:long-lived` scope. That will cause its tokens to last up to 30 days. If your tenant sets a [maximum lifetime for access tokens](./connector-configuration/connector-variables.md), that limit will apply instead.

:::note
Unlike other agents, Claude Code does not need this scope, since it gets a fresh token from the CLI as it works.
:::

### Scopes for agent chats

To run [`mod <agent> chat`](../../../user-documentation/moderne-cli/getting-started/agent-chat.md), an app will need these scopes:

* `recipe:run`
* `recipe:upload`
* `changeset:read`
* `data-table:read`
* `code-search:query`

If any are missing, the CLI won't start the chat and you'll see something like this:

```text
A chat needs these authorization scopes:
  ✓ recipe:run
  ✗ recipe:upload
  ✗ changeset:read
  ✗ data-table:read
  ✗ code-search:query
```

### When to use `chat:worker`

If your app runs self-hosted chat sessions that people start in Moderne, it will need the `chat:worker` scope as well as the [scopes for agent chats](#scopes-for-agent-chats).

:::warning
An app with `chat:worker` can read and write to every chat in its organizations, including private ones. You should only give this scope to an app that runs self-hosted chats, and only select the organizations it needs.
:::

## Creating a Moderne App

<figure>
  ![Creating a Moderne App from the Permissions page by naming it, choosing its scopes and organizations, and saving its private key](./assets/create-moderne-app.gif)
  <figcaption>_Creating a Moderne App_</figcaption>
</figure>

1. Click the gear icon in the top-right corner and select **Permissions**.
2. In the left panel, click the **+** button next to **Apps**.
3. In the **Name** field, enter a name that says what the app is for (e.g., `ci-recipe-runs` or `remote-dev-agents`).
4. Select the scopes you want from the **Scopes** section.
5. Scroll down to the bottom and either leave **All organizations** selected or choose **Selected organizations** and pick the ones the app can work in. **Note:** The app will be able to read every repository in the organization as the [SCM access check](../references/user-roles.md#scm-access) doesn't apply to apps.
6. Click **Create app**.
7. A **Save the private key** modal will appear. Click **Copy key** or **Download .pem**. Please ensure you've stored the key somewhere safe.
8. Check **I've saved the private key** and click **Done**.

The new app will now appear under **Apps** in the left panel. Select it to see its client ID. You will need the client ID, along with the private key, to sign in as the app.

## Signing in to the Moderne CLI as a Moderne App

A Moderne App doesn't do anything by itself. To use the app you created, you will need to configure the Moderne CLI to sign in as that app. Your CI job or agent will then run its CLI commands as the app. You should set this up on the machine where the automation runs, such as your CI runner.

:::note
You will need [Moderne CLI](../../../user-documentation/moderne-cli/getting-started/cli-installation.md) version 4.14.0 or later on the machine that runs your automation.
:::

To sign in to the CLI as your app, run the following command:

```bash
mod config moderne edit https://app.moderne.io --app <client-id> --key-file <path-to-private-key.pem>
```

If you stored the private key in your CI system's secret store, your job will usually receive it as an environment variable instead of a file. In that case, you can pass `-` as the key file and pipe the key in:

```bash
echo "$MODERNE_APP_KEY" | mod config moderne edit https://app.moderne.io --app <client-id> --key-file -
```

The CLI will keep its own copy of the key in its configuration folder, so you only need to do this once.

To confirm everything worked, run:

```bash
mod config moderne login
```

From then on, the CLI will act as the app instead of as you. Its commands and agent chats will only be able to do what the app is allowed to do.

Everything the app does will appear in the [audit log](../references/audit-logging.md) under `<client-id>@moderne.internal`.

## Managing a Moderne App

To manage a Moderne App, go to the **Permissions** page and select the app under **Apps**. You will see its client ID at the top, followed by its keys, its organizations, and its scopes.

<figure>
  ![The Permissions page with an app selected, showing its client ID, two keys, one selected organization, and its scopes](./assets/moderne-apps-details.png)
  <figcaption>_An app's keys, organizations, and scopes_</figcaption>
</figure>

There are three ways to cut off an app's access:

* **Revoke tokens** makes the app's current tokens stop working right away. The app can still sign in again with its key to get new ones.
* **Remove** stops one key from signing in. Tokens the app already has will keep working until they expire.
* **Disable** makes the app's tokens stop working and stops it from signing in to get new ones. If you want to let the app sign in again, click **Enable**. Its old tokens won't come back.

An app can have more than one key at a time. To rotate keys without downtime, click **Generate key**, switch your clients to the new key, and then remove the old one.

## Next steps

* [Review the scopes each role has](../references/user-roles.md) and change them for your tenant.
* [Check what your apps did in the audit log](../references/audit-logging.md).
* [Create and manage apps from a script](../../../user-documentation/moderne-platform/how-to-guides/accessing-the-moderne-api.md) with the Moderne API. Look for mutations such as `createApp` and `generateAppKey`.
