---
title: User roles and scopes
sidebar_label: User roles and scopes
description: Outlines the scopes that users, administrators, and Moderne Apps hold in the Moderne Platform, and what each scope allows.
---

# User roles and scopes

Every user in the Moderne Platform has one of two roles: administrator or non-admin user. The scopes a role holds decide what it can do. A scope is a single permission, such as `recipe:run` to run recipes or `audit:read` to read the audit log.

Both roles start with a default set of scopes. Administrators can add or remove scopes for either role. A change applies to everyone with that role, not to one person.

[Moderne Apps](../how-to-guides/moderne-apps.md) hold scopes too. An administrator chooses each app's scopes when creating it.

## Scopes

| Scope                          | What it allows                                                    | Non-admin users    | Administrators     |
|--------------------------------|-------------------------------------------------------------------|:------------------:|:------------------:|
| `recipe:run`                   | Run recipes and visualizations                                    | :white_check_mark: | :white_check_mark: |
| `recipe:upload`                | Upload recipes                                                    | :white_check_mark: | :white_check_mark: |
| `changeset:read`               | View recipe results and saved searches                            | :white_check_mark: | :white_check_mark: |
| `data-table:read`              | Read and download data tables                                     | :white_check_mark: | :white_check_mark: |
| `code-search:query`            | Search code with [Code Search](../../../user-documentation/agent-tools/code-search.md) | :white_check_mark: | :white_check_mark: |
| `changelog:read`               | Read the changelog of recipe runs and commits                     | :white_check_mark: | :white_check_mark: |
| `scm:commit`                   | Commit recipe results                                             | :white_check_mark: | :white_check_mark: |
| `scm:pull-request`             | Open pull requests with recipe results                            | :white_check_mark: | :white_check_mark: |
| `moddy:chat`                   | Chat with [Moddy](../../../user-documentation/moddy/moddy-platform.md) | :x:          | :white_check_mark: |
| `audit:read`                   | Read the audit log                                                | :x:                | :white_check_mark: |
| `user:read`                    | View users and their access tokens                                | :x:                | :white_check_mark: |
| `user:write`                   | Change users and revoke their tokens                              | :x:                | :white_check_mark: |
| `recipe:install`               | Deploy recipe and visualization artifacts                         | :x:                | :white_check_mark: |
| `team:read-chats`              | Read other users' agent chats                                     | :x:                | :white_check_mark: |
| `team:write-chats`             | Write to other users' agent chats                                 | :x:                | :white_check_mark: |
| `team:read-prompts`            | Read other users' prompts                                         | :x:                | :white_check_mark: |
| `team:read-user-organizations` | Read other users' user organizations                              | :x:                | :white_check_mark: |
| `lst:publish`                  | Publish LSTs                                                      | :x:                | :x:                |
| `token:long-lived`             | Mint tokens that last longer than one hour (Moderne Apps only)    | :x:                | :x:                |

You don't need a scope to browse the recipe marketplace, build recipes, or create your own access tokens. Every user can do those.

The checkmarks show the defaults. Your administrators may have changed them for your tenant.

`lst:publish` isn't held by either role by default. An administrator can add it to a role or give it to a Moderne App.

`token:long-lived` is only for [Moderne Apps](../how-to-guides/moderne-apps.md#choosing-scopes-for-an-app). It lets an app's tokens last longer than one hour.

## Changing the scopes a role holds

You will need to use the [Moderne API](../../../user-documentation/moderne-platform/how-to-guides/accessing-the-moderne-api.md) to change a role's scopes, for example with `mod graphql`. The `setScopes` mutation replaces the scopes of the role you name.

You can also use `setScopes` to change which scopes a [Moderne App](../how-to-guides/moderne-apps.md#managing-apps-with-the-moderne-api) holds. Anything you can do on the admin pages for scopes and apps, you can also do from the CLI with `mod graphql`.

{/* TODO: a UI for editing role scopes is in progress. When it ships, add the steps here (where to find it, the Edit scopes dialog, Save) and a screenshot, and keep the API as the alternative. Also update the Next steps link in moderne-apps.md. */}

:::note
Some administrator tasks have no scope and can't be given to other users. Profiling, reindexing, and mass ingest always require the administrator role.
:::

## Organization access

A scope doesn't give you access to every repository. These scopes only work in the organizations you can see:

* `recipe:run`
* `changeset:read`
* `data-table:read`
* `code-search:query`
* `changelog:read`

For example, `recipe:run` lets you run recipes on the organizations you can see, but not on any others.

Your administrators [set up the organizations](../how-to-guides/connector-configuration/configure-organizations-hierarchy.md). They can also [limit which users see each organization](../how-to-guides/org-service.md). A Moderne App only sees the organizations an administrator picked for it on the **Apps** page.

## SCM access

Some actions also check your access to each repository in your source control management (SCM) system. Moderne checks [SCM access to the repositories](./flow.md#integrating-with-scms) one repository at a time:

* Viewing recipe results needs SCM access to the repository. If you lack access to a repository, you'll see its file and change counts but not the diffs.
* Code Search only returns matches from repositories you can read.
* Committing recipe results uses your own SCM credentials. A commit only succeeds for repositories you can push to.

Data tables skip this check for everyone by default. You can read a data table for any repository in your organizations.

Administrators also skip the check for recipe results and Code Search. They can see the diffs and search matches for any repository in their organizations, even if their own SCM account can't open it.

:::note
Committing still uses each person's own SCM credentials. Administrators can only commit to repositories they can push to.
:::

## Moddy prompts

Administrators can set the system prompt that steers [Moddy](../../../user-documentation/moddy/moddy-platform.md) for an entire organization, as well as the universal prompt that applies across the tenant. Any user can set their own personal prompt, which overrides the organization and universal prompts for that user.
