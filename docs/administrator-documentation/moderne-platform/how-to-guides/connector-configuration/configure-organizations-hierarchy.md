---
title: Configure an organizational hierarchy
sidebar_label: Organizational hierarchy configuration
description: How to configure your organizational hierarchy.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# Configure an organizational hierarchy

## What is the organizational hierarchy?

In Moderne, an _organization_ is a collection of related repositories. The organizational hierarchy defines how these
organizations are structured and related to one another.

A pre-configured organization hierarchy streamlines work on the Moderne platform by enabling operations to target
well-defined groups of repositories. For example, if Team 1 wants to run a migration on only their own repositories,
they can select their team’s organization. Meanwhile, a manager overseeing both Team 1 and Team 2 could select the
parent organization to run operations across both teams’ repositories.

```
ALL
├── VP
    └── Director
        └── Manager
           ├── Team 1
           └── Team 2
```

There are no strict requirements for how the organizational hierarchy must be structured. However, customers often model
it after their internal reporting hierarchy.

## Is an organizational hierarchy mandatory?

Yes. The Connector requires that you provide an organizational hierarchy. Defining the hierarchy yourself puts you in
control: you get visibility at every level of the hierarchy (a team, a manager's set of teams, the whole company), and
individual teams can run recipes against just their own set of repositories rather than everything at once.

This is not an all-or-nothing decision, and you don't need to model your entire company up front. A common way to start
is with a single `ALL` organization containing every repository, plus one organization for a single team that is
piloting Moderne. From there, you can expand to more organizations and more levels of hierarchy as adoption grows.

## How is an organizational hierarchy defined?

Organizational structure is configured via a `repos.csv` file, accessible to the Connector via the file system or network.

Please see our [creating a repos.csv guide](../../../../user-documentation/moderne-cli/references/repos-csv.md) for details on how to create and format this file.

## Connector configuration

You can tell the Connector where your `repos.csv` lives by setting a variable in its run command. That variable can point at:

* A local file (`file` source).
* An HTTP(S) URL (`http` source).
* An S3 object URI (`s3` source). See [S3 organization source](./configure-a-connector-with-s3-access.md) for the S3-specific variables.
* A Google Cloud Storage object URI (`gcs` source). See [Google Cloud Storage organization source](./configure-a-connector-with-gcs-access.md) for the Cloud Storage-specific variables.
* An Azure Blob Storage URL (`azure` source). See [Azure Blob Storage organization source](./configure-a-connector-with-azure-blob-access.md) for the Azure-specific variables.

You can configure multiple sources of each type.

:::tip[`repos.csv` vs. `repos-lock.csv`]
If you set up a [Mass Ingest](../mass-ingest.md) pipeline, the `mod publish` step produces a `repos-lock.csv` with a `publishUri` for every repository. Pointing the Connector at this file lets it fetch LSTs directly from the URIs in the CSV, which is faster and more reliable than asking the Connector to discover LSTs at runtime. See [how the Connector finds your repositories and their LSTs](./connector-config.md#step-5-configure-the-connector-to-find-your-repositories-and-their-lsts) for the full picture.
:::

<Tabs groupId="agent-type">
<TabItem value="oci-container" label="OCI Container">

**Environment variables:**

| Variable Name                                           | Required | Default | Description                                                                                                                                                                                                                                                                           |
|---------------------------------------------------------|----------|---------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `MODERNE_ORGANIZATION_SOURCES_FILE_{index}_PATH`        | `false`  |         | The path to a local `repos-lock.csv` file, relative to the Connector's permanent directory (`moderne.storage.permanent-dir`).                                                                                                                                                         |
| `MODERNE_ORGANIZATION_SOURCES_HTTP_{index}_URI`         | `false`  |         | The URL of an HTTP(S) endpoint serving your `repos-lock.csv` file (e.g., `https://<internal-endpoint>/repos-lock.csv`).                                                                                                                                                               |
| `MODERNE_ORGANIZATION_SOURCES_HTTP_{index}_USERNAME`    | `false`  |         | Username for basic auth against the HTTP endpoint. Mutually exclusive with `bearer-token`.                                                                                                                                                                                            |
| `MODERNE_ORGANIZATION_SOURCES_HTTP_{index}_PASSWORD`    | `false`  |         | Password for basic auth against the HTTP endpoint. Mutually exclusive with `bearer-token`.                                                                                                                                                                                            |
| `MODERNE_ORGANIZATION_SOURCES_HTTP_{index}_BEARERTOKEN` | `false`  |         | Bearer token for the HTTP endpoint. Mutually exclusive with `username`/`password`.                                                                                                                                                                                                    |
| `MODERNE_ORGANIZATION_SOURCES_HTTP_{index}_PROXY_HOST`  | `false`  |         | The hostname of a proxy server to use for connections to the HTTP endpoint. If specified, `PROXY_PORT` must also be set.                                                                                                                                                              |
| `MODERNE_ORGANIZATION_SOURCES_HTTP_{index}_PROXY_PORT`  | `false`  |         | The port of the proxy server to use for connections to the HTTP endpoint. If specified, `PROXY_HOST` must also be set.                                                                                                                                                                |
| `MODERNE_ORGANIZATION_SOURCES_S3_{index}_URI`           | `false`  |         | The S3 URI of a CSV object (e.g., `s3://my-bucket/repos-lock.csv`). For the full set of S3 auth/region/endpoint arguments, please see [S3 organization source](./configure-a-connector-with-s3-access.md).                                                                            |
| `MODERNE_ORGANIZATION_SOURCES_GCS_{index}_URI`          | `false`  |         | The Cloud Storage URI of a CSV object (e.g., `gs://my-bucket/repos-lock.csv`). For the full set of Cloud Storage auth/project/endpoint arguments, please see [Google Cloud Storage organization source](./configure-a-connector-with-gcs-access.md).                                  |
| `MODERNE_ORGANIZATION_SOURCES_AZURE_{index}_URI`        | `false`  |         | The URL of a CSV blob in Azure Blob Storage (e.g., `https://myaccount.blob.core.windows.net/mycontainer/repos-lock.csv`). For the full set of Azure authentication arguments, please see [Azure Blob Storage organization source](./configure-a-connector-with-azure-blob-access.md). |

**Example using a local file:**

```bash
docker run \
# ... Existing variables
-e MODERNE_ORGANIZATION_SOURCES_FILE_0_PATH=repos-lock.csv \
# ... Additional variables
```

**Example using an HTTP URL:**

```bash
docker run \
# ... Existing variables
-e MODERNE_ORGANIZATION_SOURCES_HTTP_0_URI=https://internal.example.com/repos-lock.csv \
# ... Additional variables
```

**Example using an S3 object:**

```bash
docker run \
# ... Existing variables
-e MODERNE_ORGANIZATION_SOURCES_S3_0_URI=s3://my-bucket/repos-lock.csv \
# ... Additional variables
```

**Example using a Cloud Storage object:**

```bash
docker run \
# ... Existing variables
-e MODERNE_ORGANIZATION_SOURCES_GCS_0_URI=gs://my-bucket/repos-lock.csv \
# ... Additional variables
```

**Example using an Azure Blob Storage blob:**

```bash
docker run \
# ... Existing variables
-e MODERNE_ORGANIZATION_SOURCES_AZURE_0_URI=https://myaccount.blob.core.windows.net/mycontainer/repos-lock.csv \
# ... Additional variables
```
</TabItem>

<TabItem value="executable-jar" label="Executable JAR">

**Arguments:**

| Argument Name                                               | Required | Default | Description                                                                                                                                                                                                                                                                           |
|-------------------------------------------------------------|----------|---------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `--moderne.organization.sources.file[{index}].path`         | `false`  |         | The path to a local `repos-lock.csv` file, relative to the Connector's permanent directory (`moderne.storage.permanent-dir`).                                                                                                                                                         |
| `--moderne.organization.sources.http[{index}].uri`          | `false`  |         | The URL of an HTTP(S) endpoint serving your `repos-lock.csv` file (e.g., `https://<internal-endpoint>/repos-lock.csv`).                                                                                                                                                               |
| `--moderne.organization.sources.http[{index}].username`     | `false`  |         | Username for basic auth against the HTTP endpoint. Mutually exclusive with `bearer-token`.                                                                                                                                                                                            |
| `--moderne.organization.sources.http[{index}].password`     | `false`  |         | Password for basic auth against the HTTP endpoint. Mutually exclusive with `bearer-token`.                                                                                                                                                                                            |
| `--moderne.organization.sources.http[{index}].bearer-token` | `false`  |         | Bearer token for the HTTP endpoint. Mutually exclusive with `username`/`password`.                                                                                                                                                                                                    |
| `--moderne.organization.sources.http[{index}].proxy.host`   | `false`  |         | The hostname of a proxy server to use for connections to the HTTP endpoint. If specified, `proxy.port` must also be set.                                                                                                                                                              |
| `--moderne.organization.sources.http[{index}].proxy.port`   | `false`  |         | The port of the proxy server to use for connections to the HTTP endpoint. If specified, `proxy.host` must also be set.                                                                                                                                                                |
| `--moderne.organization.sources.s3[{index}].uri`            | `false`  |         | The S3 URI of a CSV object (e.g., `s3://my-bucket/repos-lock.csv`). For the full set of S3 auth/region/endpoint arguments, please see [S3 organization source](./configure-a-connector-with-s3-access.md).                                                                            |
| `--moderne.organization.sources.gcs[{index}].uri`           | `false`  |         | The Cloud Storage URI of a CSV object (e.g., `gs://my-bucket/repos-lock.csv`). For the full set of Cloud Storage auth/project/endpoint arguments, please see [Google Cloud Storage organization source](./configure-a-connector-with-gcs-access.md).                                  |
| `--moderne.organization.sources.azure[{index}].uri`         | `false`  |         | The URL of a CSV blob in Azure Blob Storage (e.g., `https://myaccount.blob.core.windows.net/mycontainer/repos-lock.csv`). For the full set of Azure authentication arguments, please see [Azure Blob Storage organization source](./configure-a-connector-with-azure-blob-access.md). |

**Example using a local file:**

```bash
java -jar connector-{version}.jar \
# ... Existing arguments
--moderne.organization.sources.file[0].path=repos-lock.csv \
# ... Additional arguments
```

**Example using an HTTP URL:**

```bash
java -jar connector-{version}.jar \
# ... Existing arguments
--moderne.organization.sources.http[0].uri=https://internal.example.com/repos-lock.csv \
# ... Additional arguments
```

**Example using an S3 object:**

```bash
java -jar connector-{version}.jar \
# ... Existing arguments
--moderne.organization.sources.s3[0].uri=s3://my-bucket/repos-lock.csv \
# ... Additional arguments
```

**Example using a Cloud Storage object:**

```bash
java -jar connector-{version}.jar \
# ... Existing arguments
--moderne.organization.sources.gcs[0].uri=gs://my-bucket/repos-lock.csv \
# ... Additional arguments
```

**Example using an Azure Blob Storage blob:**

```bash
java -jar connector-{version}.jar \
# ... Existing arguments
--moderne.organization.sources.azure[0].uri=https://myaccount.blob.core.windows.net/mycontainer/repos-lock.csv \
# ... Additional arguments
```
</TabItem>

</Tabs>

## Confirming it works

After starting up the Moderne Connector again, you can now make the following GraphQL query using the embedded GraphiQL IDE found at `https://api.<your-tenant>/graphql`:

```graphql
query orgs {
  organizations {
    id
    repositoriesPages {
      count
      edges {
        node {
          origin
          path
          branch
        }
      }
    }
    parent {
      id
    }
  }
}
```

If you run this immediately after startup, you may get no results. Once your index operation is completed, you will get results similar to the following:

```graphql
{
  "data": {
    "organizations": [
      {
        "id": "Organization 1",
        "repositoriesPages": {
          "count": 2,
          "edges": [
            {
              "node": {
                "origin": "github.com",
                "path": "organization/repository1",
                "branch": "main"
              }
            },
            {
              "node": {
                "origin": "github.com",
                "path": "organization/repository2",
                "branch": "main"
              }
            }
          ]
      },
      {
        "id": "Organization 2",
        "repositoriesPages": {
          "count": 7,
          "edges": [...]
        }
      },
      {
        "id": "Organization 3",
        "repositoriesPages": {
          "count": 25,
          "edges": [...]
        }
      }
    ]
  }
}
```