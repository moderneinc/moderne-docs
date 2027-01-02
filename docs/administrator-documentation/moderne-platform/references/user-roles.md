---
title: User roles and scopes
sidebar_label: User roles and scopes
description: Lists the scopes that users and administrators have in the Moderne Platform, what each scope allows, and how to change them.
---

# User roles and scopes

The Moderne Platform uses scopes to control what you can do. A scope is permission to do one kind of thing. For example, `recipe:run` lets you run recipes and `audit:read` lets you download the audit log.

You get your scopes from your role. There are two roles: **everyone** and **administrator**.

On this page, you will find the scopes each role has by default. If you're an administrator, you will also learn how to change them.

## Default scopes

These tables show the scopes each role has **by default**. Your administrators may have changed them.

### Everyone

Some of these scopes are limited to [the organizations you have access to](#organization-access) or to [the repositories your source control management (SCM) account can read](#scm-access).

| Scope               | Allows you to                                                                                                                                                                                                                                                                                                                                                                                                                     |
|---------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `recipe:run`        | Run recipes in the organizations you have access to. This includes the recipe that builds an organization's DevCenter.                                                                                                                                                                                                                                                                                                            |
| `recipe:upload`     | Upload a recipe. Only you will be able to run it. <br/><br/> To make a recipe available to other people, you will need the [administrator-only](#administrators-only) `recipe:install` scope instead.                                                                                                                                                                                                                             |
| `changeset:read`    | View recipe results, their diffs, [DevCenter](../../../user-documentation/moderne-platform/getting-started/dev-center.md), and coding agent sessions in the organizations you have access to. You will only see diffs for repositories your SCM account can read. You won't see the prompts other people gave their coding agents. The Moderne CLI also needs this scope to download Lossless Semantic Trees (LSTs) from Moderne. |
| `data-table:read`   | Browse, query, and download data tables in the organizations you have access to. Also, lets you run [visualizations](../../../user-documentation/moderne-platform/getting-started/visualizations.md) on them.                                                                                                                                                                                                                     |
| `code-search:query` | Search code with [Code Search](../../../user-documentation/moderne-platform/getting-started/code-search.md), open files, and go to definitions in the organizations you have access to. You will only see results from repositories your SCM account can read.                                                                                                                                                                    |
| `changelog:read`    | Read the [changelog](../../../user-documentation/moderne-platform/getting-started/changelog.md) for the organizations you have access to. You will only see repositories your SCM account can read.                                                                                                                                                                                                                               |
| `scm:commit`        | Commit a changeset. Commits use your own SCM credentials and only work on repositories you can push to.                                                                                                                                                                                                                                                                                                                           |
| `scm:pull-request`  | Open pull requests. You will also need `scm:commit`, since Moderne commits the changeset first.                                                                                                                                                                                                                                                                                                                                   |
| `scm:approve`       | Approve pull requests in bulk                                                                                                                                                                                                                                                                                                                                                                                                     |
| `scm:merge`         | Merge pull requests in bulk                                                                                                                                                                                                                                                                                                                                                                                                       |
| `scm:close`         | Close pull requests in bulk                                                                                                                                                                                                                                                                                                                                                                                                       |
| `scm:reopen`        | Reopen pull requests in bulk                                                                                                                                                                                                                                                                                                                                                                                                      |

### Administrators only

Only administrators have these scopes by default. An administrator can [grant these scopes to everyone](#changing-a-roles-scopes).

| Scope                          | Allows you to                                                                                                                                                                         |
|--------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `audit:read`                   | Download the [audit log](./audit-logging.md)                                                                                                                                          |
| `user:read`                    | List users and see their SCM connections. Without it, other users' email addresses are partly hidden.                                                                                 |
| `user:write`                   | Delete users, and revoke their access tokens and SCM tokens                                                                                                                           |
| `recipe:install`               | Install or remove recipes for one organization or for everyone                                                                                                                        |
| `team:read-user-organizations` | See other users' [user-configured organizations](../../../user-documentation/moderne-platform/how-to-guides/managing-user-configured-organizations.md) and the recipe results in them |

By default, administrators can also view diffs and Code Search results for [repositories their SCM account can't read](#scm-access).

### Not granted by default

| Scope         | Allows you to                                                                      |
|---------------|------------------------------------------------------------------------------------|
| `lst:publish` | Publish LSTs to the LST store of a Moderne DX deployment, and read from that store |

### Moderne Apps only

A [Moderne App](../how-to-guides/moderne-apps.md) is an account that a CI pipeline or a coding agent can use instead of a person's account. An app can have any of the scopes above.

The scopes that start with `scm:` have one extra requirement. An app can only have them after an administrator links it to an SCM app, such as a GitHub App.

Apps can also have three scopes that people can't:

| Scope              | Allows the app to                                                                                                                                             |
|--------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `token:long-lived` | Get tokens that last longer than one hour                                                                                                                     |
| `recipe:worker`    | Act as a [self-hosted worker](../how-to-guides/self-hosted-workers-dx.md). A worker picks up recipe runs and sends back their results.                        |
| `chat:worker`      | Run self-hosted chat sessions for people in the app's organizations. The app can read and write to every chat in those organizations, including private ones. |

### Tasks without a scope

Everyone can use chat, browse the recipe marketplace, build recipes, and create their own access tokens. What an agent can do in a chat still depends on your scopes. For example, it can't run a recipe for you unless you have `recipe:run`.

Only administrators can do these tasks. You can't give other users access to them:

* Change a role's scopes
* Create and manage Moderne Apps
* Use profiling
* Reindex Code Search or the changelog
* Refresh repository access

## Changing a role's scopes

You can change a role's scopes on the **Permissions** page. To get there, click the gear icon in the top-right corner and select **Permissions**.

You will see two roles on the left: **Everyone** and **Admin users**. Below them is the list of your [Moderne Apps](../how-to-guides/moderne-apps.md).

<figure>
  ![The Permissions page with Everyone selected, showing a checkbox for each scope and columns for the SCM access check and the org membership check](./assets/permissions-everyone.png)
  <figcaption>_The scopes everyone has_</figcaption>
</figure>

To change a role's scopes:

1. In the left panel, select **Everyone** or **Admin users**.
2. Check the box next to each scope the role should have, and uncheck the rest.
3. Some scopes have an **SCM access check** box or an **Org membership check** box. Uncheck one to turn off the [SCM access check](#scm-access) or the [organization access check](#organization-access) for that scope.
4. Click **Save changes**.

The change will take effect within a few seconds. Nobody will need to sign in again.

If you would rather script these changes, you can call the `setScopes` mutation in the [Moderne API](../../../user-documentation/moderne-platform/how-to-guides/accessing-the-moderne-api.md).

### How the two roles affect each other

Administrators always have every scope that everyone has. That leads to a few rules:

* A scope you give to **Everyone** will be given to **Admin users** too. Under **Admin users**, that scope will be greyed out and you won't be able to uncheck it.
* Removing a scope from **Everyone** won't remove it from **Admin users**. If administrators shouldn't have it either, you will need to uncheck it there as well.
* If you turn off the **SCM access check** or the **Org membership check** for **Everyone**, it will be off for **Admin users** too. You won't be able to turn it back on for administrators only.

<figure>
  ![The Permissions page with Admin users selected, where the scopes everyone has are greyed out and the SCM access check for data-table:read can't be changed](./assets/permissions-admin-users.png)
  <figcaption>_The scopes administrators have_</figcaption>
</figure>

### Example: turning off approving and merging

You may want people to open pull requests from Moderne, but approve and merge them in your SCM. To set that up:

1. Select **Everyone** and uncheck `scm:approve` and `scm:merge`.
2. Select **Admin users** and uncheck the same two scopes.
3. Leave `scm:commit` and `scm:pull-request` checked for both roles, so people can still commit and open pull requests.
4. Click **Save changes**.

## Organization access

These scopes will only work in the organizations you have access to:

* `recipe:run`
* `changeset:read`
* `data-table:read`
* `code-search:query`
* `changelog:read`

Your administrators [set up the organizations](../how-to-guides/connector-configuration/configure-organizations-hierarchy.md). They can also [limit which users see each organization](../how-to-guides/org-service.md).

An administrator can turn this check off for a role by unchecking **Org membership check** on the [**Permissions** page](#changing-a-roles-scopes).

## SCM access

Some scopes also need your SCM account to be able to read a repository. Moderne will [check your SCM access](./flow.md#integrating-with-scms) for each repository separately. This table shows who is checked by default:

| Action                   | Scope               | Everyone                      | Administrators                |
|--------------------------|---------------------|-------------------------------|-------------------------------|
| View recipe result diffs | `changeset:read`    | Checked                       | Not checked                   |
| See Code Search matches  | `code-search:query` | Checked                       | Not checked                   |
| Read the changelog       | `changelog:read`    | Checked                       | Checked                       |
| Read data tables         | `data-table:read`   | Not checked                   | Not checked                   |
| Commit recipe results    | `scm:commit`        | Uses your own SCM credentials | Uses your own SCM credentials |

If you can't read a repository, recipe results will still show its file and change counts. You won't see its diffs. Code Search and the changelog will leave that repository out.

A commit will only succeed for repositories you can push to. That's true for administrators too.

These checks only apply to repositories in an SCM that has an OAuth app configured. To set one up, follow our guide on [user-level repository access control](../how-to-guides/repository-access-control.md).

An administrator can turn the check on or off for a role with the **SCM access check** box on the [**Permissions** page](#changing-a-roles-scopes).
