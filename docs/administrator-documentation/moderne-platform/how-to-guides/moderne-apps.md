---
sidebar_label: Moderne Apps
description: Learn how to create Moderne Apps, the non-human accounts that let CI pipelines and agents use Moderne with only the scopes and organizations they need.
---

# Moderne Apps

CI pipelines and coding agents often use Moderne with no person at the keyboard. For example, a pipeline might run recipes on every build. You could give the pipeline a person's access token, but that causes three problems:

* The pipeline can do everything that person can do.
* The pipeline breaks when that person leaves the company.
* The audit log lists that person for work they didn't do.

A Moderne App fixes this by giving automation an account of its own. It works much like a GitHub App. An administrator creates the app and picks what it can do. The app signs in with its own private key, and the audit log lists its work under the app's name.

In this guide, we will walk you through how to choose an app's scopes, create the app, connect the Moderne CLI to it, and manage it over time.

## Prerequisites

* You will need to be an administrator in the Moderne Platform.
* To connect the CLI as an app, you will need Moderne CLI 4.14.0 or later.

## Choosing scopes for an app

Before you create an app, decide which [scopes](../references/user-roles.md#scopes) it needs. Give it only the ones its job requires. You can change them later.

An app can hold most of the scopes a person can, with two differences:

* An app can't hold `scm:commit` or `scm:pull-request`, so it can't commit code or open pull requests.
* An app can hold `token:long-lived`, which people can't. Without it, each token the app gets lasts one hour. The Moderne CLI gets a new one on its own when that happens, so most apps don't need this scope. Give it to an app only when the client is handed one token and has to keep using it. With `token:long-lived`, a token lasts as long as the longest token your tenant allows.

If the app will run agent sessions with [`mod <agent> chat`](../../../user-documentation/agent-tools/agent-chat.md), it needs these five scopes:

* `recipe:run`
* `recipe:upload`
* `changeset:read`
* `data-table:read`
* `code-search:query`

The CLI checks for them before a chat starts. If any are missing, it doesn't start the chat. Instead, it lists the five scopes, marks the missing ones, and tells you to ask an administrator to add them to the app.

## Creating an app

1. Click the gear icon in the top right and select **Apps**. You can also open any admin page and select the **Apps** tab, next to **Users**.
2. Click **New app**.
3. In the **Name** field, enter a name that says what the app is for, such as `ci-recipe-runs` or `remote-dev-agents`.
4. Under **Scopes**, check the scopes you chose.
5. Under **Organizations**, choose **All organizations**, or choose **Selected** and search for the organizations the app can work in.
6. Click **Create**.

{/* TODO screenshot: the New app dialog with a name, a few scopes checked, and Selected organizations */}

Moderne then shows the app's private key in the **Save the private key** dialog. You won't see this key again. Click **Copy** or **Download .pem**, and store the key somewhere safe, such as your CI system's secret store. Then check **I saved the key** and click **Done**.

{/* TODO screenshot: the Save the private key dialog */}

The new app now appears in the list on the **Apps** tab. Its **Client ID** column shows the ID you'll use, along with the private key, to sign in as the app.

## Connecting the Moderne CLI as an app

Run this command with the app's client ID and the path to its private key:

```bash
mod config moderne edit https://app.moderne.io --app <client-id> --key-file <path-to-private-key.pem>
```

To read the key from standard input instead, pass `-` as the key file. The CLI saves its own copy of the key, which only your user account can read.

Then log in to check that the key works:

```bash
mod config moderne login
```

After that, the CLI acts as the app instead of as you. Every command it runs, including agent chats, can only do what the app is allowed to do.

## Managing an app

Click an app on the **Apps** tab to open its details page. The top of the page shows the app's client ID, whether it's enabled, and when its tokens were last revoked.

{/* TODO screenshot: an app's details page with its Scopes, Organizations, and Keys sections */}

From the details page, you can:

* Click **Edit** next to **Scopes** to add or remove scopes, then click **Save**.
* Click **Edit** next to **Organizations** to choose **All organizations** or pick organizations, then click **Save**.
* Click **Generate key** to add a key, or click **Remove** next to a key to remove it. To rotate keys without downtime, generate the new key and switch your clients to it before you remove the old one. An app with no keys can't sign in.
* Click **Revoke tokens** to end every token the app holds right away. The app has to sign in again with its key.
* Click **Disable** to stop the app from signing in. Click **Enable** to let it sign in again.
* Click **Delete** to remove the app.

:::tip
If you think a key has leaked, remove that key and revoke the app's tokens. Removing the key only stops new sign-ins. Tokens the app already has keep working until they expire.
:::

## Managing apps with the Moderne API

You can do everything on the **Apps** page from the CLI as well. Run `mod graphql` to call the [Moderne API](../../../user-documentation/moderne-platform/how-to-guides/accessing-the-moderne-api.md). Each action on the page has a matching mutation:

| Mutation           | What it does                                                    |
|--------------------|-----------------------------------------------------------------|
| `createApp`        | Creates an app with a name and scopes, and returns its first key. |
| `setScopes`        | Replaces an app's scopes, with `principal: { app: <client-id> }`. |
| `setAppGrant`      | Sets the organizations an app can work in.                      |
| `generateAppKey`   | Adds a key and returns its private key.                         |
| `removeAppKey`     | Removes a key.                                                  |
| `revokeAppTokens`  | Revokes every token the app holds.                              |
| `disableApp`       | Stops the app from signing in.                                  |
| `enableApp`        | Lets a disabled app sign in again.                              |
| `deleteApp`        | Deletes the app.                                                |

For example, this command creates an app that can search code and run recipes, and prints its client ID and private key:

```bash
mod graphql -f name=ci-recipe-runs -F 'scopes=["code-search:query","recipe:run"]' \
  'mutation($name: String!, $scopes: [String!]!) { createApp(name: $name, scopes: $scopes) { app { clientId } key { kid privateKey } } }'
```

The `setScopes` mutation takes a list of `PrincipalScopeInput` values rather than plain scope names. To see the fields it expects, run `mod graphql '{ __type(name: "PrincipalScopeInput") { inputFields { name } } }'`.

## Next steps

* [Review the scopes each role holds](../references/user-roles.md) and change them for your tenant.
* [Check what your apps did in the audit log](../references/audit-logging.md).
