---
sidebar_label: User-level repository access control
description: How to show each user only the repositories they can read in your SCM by configuring its OAuth app, on the Moderne Platform or in Moderne DX.
---

# User-level repository access control

You may have repositories that not everyone who signs in to Moderne should be able to read. With user-level access control, Moderne will only show each user the repositories they can already read in your source control management (SCM) system.

To make this work, you'll need to configure an OAuth app for your SCM. Each user will then connect their SCM account in Moderne once. Moderne will use that connection to check what they can read.

Whether you need to turn it on depends on how you run Moderne:

* On the Moderne Platform, access control comes with your Connector's SCM configuration. The Connector requires an OAuth app for every SCM you configure in it.
* In Moderne DX, access control is off until you add an OAuth app. Until then, every user who signs in can read every repository in DX's organizations.

In this guide, we will walk you through what access control restricts, which repositories it applies to, and how to set it up.

## What access control restricts

Before Moderne shows a user what's inside of a repository, it will check that they have read access to it. Here are the places where that check will limit what a user can see or do:

* Code search (and its SQL queries) will only show results from repositories the user can read.
* A changeset will only show its changes to users who can read the affected repository. This applies whether they open the changeset in the UI, download it, or read it through the Model Context Protocol (MCP).
* The CLI will only let a user fetch a repository from a changeset if they can read that repository. The same goes for pushing changes to it.

On the Moderne Platform, access control also protects the Lossless Semantic Trees (LSTs) that the CLI downloads through Moderne. It protects the changelog of each pull request that Moderne opened, too.

Keep in mind that access control doesn't hide the names of repositories. Every user will still be able to see which repositories each organization contains.

:::note
Administrators skip some of these checks by default. You can see [which actions are checked for each role](../references/user-roles.md#scm-access) and change them on the **Permissions** page.
:::

## Which repositories Moderne checks access for

Moderne will only check access for repositories that live in an SCM you've configured an OAuth app for. Repositories on any other host will stay readable by everyone.

For example, let's say you only configure the OAuth app for your GitHub Enterprise server. Any public github.com repositories in your organizations will stay open to every user.

## Setting up access control on the Moderne Platform

If you've already configured your SCM in the Moderne Connector, access control is on and there's nothing more to do. If you haven't, the guide for your SCM will walk you through creating the OAuth app and adding it to the Connector:

* [GitHub](./connector-configuration/configure-a-connector-with-github.md)
* [GitLab](./connector-configuration/configure-a-connector-with-gitlab.md)
* [Bitbucket Data Center](./connector-configuration/configure-bitbucket-to-connector.md)
* [Bitbucket Cloud](./connector-configuration/configure-bitbucket-cloud-to-connector.md)
* [Azure DevOps](./connector-configuration/configure-a-connector-with-azure-devops-services.md)

## Turning on access control in Moderne DX

The first thing you'll need to do is create an OAuth app in your SCM. When you create it, set its callback URL to DX's public URL (e.g., `https://acme.moderne.direct:8443`).

The steps for creating this app are the same as they are for the Moderne Connector, so you can follow the [guide for your SCM](#setting-up-access-control-on-the-moderne-platform). One difference to be aware of is that those guides grant write permissions (so that people can commit from the Platform UI). DX only needs read permissions.

Once you've created the app, add it to your `moderne.yml` file. You'll also need to include the `scm-token-key` setting. DX uses this key to encrypt each user's SCM token on disk. You don't need to come up with a key yourself. `init` already wrote one to your `moderne.env` file as `SCM_TOKEN_KEY`:

```yaml title="moderne.yml"
moderne:
  scm:
    github:
      - uri: https://github.acme.com
        oauth:
          client-id: <client-id>
          client-secret: ${GITHUB_OAUTH_SECRET}
  authorization:
    scm-token-key: ${SCM_TOKEN_KEY}
```

Next, add the client secret for your OAuth app to your `moderne.env` file:

```bash title="moderne.env"
GITHUB_OAUTH_SECRET=…
```

Once that's done, restart DX so the change takes effect.

From there, each user will need to connect their SCM account in DX by going to **Settings** > **SCM connections**. Until they do, code search won't show them any repositories from that SCM.

If a user later loses access to a repository in your SCM, they'll lose access to it in DX within a day.

### Settings for each SCM

DX only asks each SCM for read access. The table below shows the settings each SCM needs and the access DX will ask for:

| Setting                               | One entry per | OAuth credentials                                           | Access DX asks for                 |
|---------------------------------------|---------------|-------------------------------------------------------------|------------------------------------|
| `moderne.scm.github`                  | Server        | `oauth.client-id`, `oauth.client-secret`                    | `repo read:org`                    |
| `moderne.scm.gitlab`                  | Server        | `oauth.client-id`, `oauth.client-secret`                    | `read_api read_user profile email` |
| `moderne.scm.bitbucket-datacenter`    | Server        | `oauth.key`, `oauth.secret`                                 | `REPO_READ PUBLIC_REPOS`           |
| `moderne.scm.bitbucket-cloud`         | Not a list    | `oauth.key`, `oauth.secret`                                 | `repository`                       |
| `moderne.scm.azure-devops`            | Organization  | `oauth.client-id`, `oauth.client-secret`, `oauth.tenant-id` | What your app registration grants  |

There are a few more things to know about these settings:

* GitHub, GitLab, and Bitbucket Data Center entries also need the server's `uri`.
* If your Bitbucket Data Center server uses a self-signed certificate, you can add `skip-ssl: true` to its entry.
* DX asks GitHub for the `repo` scope because GitHub's OAuth apps don't have a read-only scope for private repositories.

You'll also need the SCM token key setting, which applies no matter which SCM you use:

| Setting                                | Default                           | Description                                                                                  |
|----------------------------------------|-----------------------------------|----------------------------------------------------------------------------------------------|
| `moderne.authorization.scm-token-key`  | A new key each time DX starts     | A base64 AES key of 32 bytes that encrypts users' SCM tokens on disk. Without one, users will need to connect their SCM accounts again after every restart. `init` writes one to `moderne.env`. |
