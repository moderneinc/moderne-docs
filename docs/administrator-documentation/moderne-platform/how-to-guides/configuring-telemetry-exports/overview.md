---
sidebar_label: Overview
description: What telemetry Moderne collects, where it is stored by default, and how to receive a copy in your own cloud account.
---

# Configuring telemetry exports and reports

Moderne emits structured usage telemetry for every recipe run, build, and commit produced through the platform or the CLI. This set of guides covers:

1. What telemetry Moderne collects and where it is stored by default.
2. How to receive a continuous copy of *your tenant's* telemetry in a bucket or storage account you own, with separate setup paths for [AWS](./aws-replication.md) and [Azure](./azure-replication.md).
3. How to [query that data and build reports](./querying-and-bi.md).

:::info
If you run Moderne DX, your telemetry goes to DX instead of to Moderne. You will need to follow the guide on [configuring telemetry for Moderne DX](./configure-telemetry-dx.md) to choose where it's stored.
:::

## What gets collected

Moderne produces a single, uniform trace schema regardless of where the command ran. Each completed command writes one row to a `trace.csv`. Rows include only command metadata: repository identifiers, timings, tool versions, outcomes, and the user's git email. No source code, no recipe output, and no LST contents are emitted.

A few commands record values that could contain sensitive data:

* `mod exec` records the command line it ran (`execCommand`) and the directory it ran in (`execExecutionDirectory`). Pass credentials to `mod exec` through environment variables instead of as command arguments. Otherwise, they'll be captured in telemetry.
* `mod <agent> chat` records the session's initial prompt (`agentPrompt`).
* Both `mod search` and code search in Moderne record the query (`searchQuery`).

There are two **sources** that produce this telemetry:

| Source        | What it represents                                                                                                                                                                                                                                                                                                              | When you'll see rows                                                                                      |
|---------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------|
| `source=saas` | Recipe runs, builds, and commits originated from the Moderne web UI. The recipe worker fleet invokes the same CLI server-side and uploads the resulting `trace.csv`. Searching or navigating code in Moderne (whether from the web UI, the CLI, or the remote MCP server) will also add `type=search` and `type=navigate` rows. | Any user clicking "Run recipe" or "Commit changes" in the UI, or searching or navigating code in Moderne. |
| `source=cli`  | Everything run with `mod` outside the web UI, signed into your tenant. That covers developer machines and any automation you run, including [mass ingest](../mass-ingest.md). The CLI queues each trace locally and uploads it to your tenant gateway at the end of each command.                                               | Anyone running `mod build`, `mod run`, `mod git commit`, etc., and every mass-ingest run.                 |

Both sources are written to the same place, with the same partition layout, so queries can analyze them together or filter to one source as needed.

### How and when CLI telemetry is pushed

A signed-in CLI queues each trace locally and uploads queued telemetry to your tenant gateway in the background at the end of every command. Anything a command doesn't finish uploading stays queued for the next one.

On developer machines, that's fine as there you can always run another command. On CI runners and containers, though, that poses a problem. Filesystems disappear with the command - so any telemetry that wasn't uploaded is lost. On those hosts, you'll want to run [`mod config telemetry wait-for-upload`](../../../../user-documentation/moderne-cli/how-to-guides/cli-telemetry.md#how-the-cli-uploads-telemetry-to-your-tenant) so each command waits for the upload before it exits.

### Schema reference

The CSV schema is hierarchical: each command embeds rows from prior stages of the workflow it belongs to.

* **Recipe workflow**: sync → *build (optional)* → run → apply → add → commit → push.
* **Publish workflow**: sync → build → publish (the LST publication path used by [mass ingest](../mass-ingest.md)).

Build is optional because `mod git sync` can download a prebuilt LST instead of source, in which case `mod run` follows sync directly without a local build. Expect this wherever a central team runs [mass ingest](../mass-ingest.md) and everyone else runs recipes against the published LSTs. You will still see local builds alongside it, since developers build branches the central team doesn't ingest.

The build columns are populated either way. Each LST carries a record of the build that produced it, so a downloaded LST contributes that original build's values to the trace. See [build columns and prebuilt LSTs](../../../../user-documentation/moderne-cli/references/trace-csv.md#build-columns-and-prebuilt-lsts).

These commands emit standalone traces that are not part of either workflow chain:

* `mod exec` (`type=exec`)
* MCP server tool calls (`type=mcp`)
* `mod <agent> chat` (`type=agent`)
* `mod search` over a working set, and code search in Moderne (`type=search`)
* `mod navigate` over a working set, and code navigation in Moderne (`type=navigate`)

The full column-by-column reference is the [trace.csv reference](../../../../user-documentation/moderne-cli/references/trace-csv.md).

A quick orientation:

| Stage                       | Representative columns                                                            | Populated after                                                |
|-----------------------------|-----------------------------------------------------------------------------------|----------------------------------------------------------------|
| Common                      | `origin`, `path`, `branch`, `developer`                                           | always                                                         |
| Sync                        | `syncOutcome`, `syncChangeset`, `syncElapsedTimeMs`                               | `mod git sync`                                                 |
| Build                       | `buildOutcome`, `buildCliVersion`, `buildLineCount`, build-tool versions          | `mod build`, or carried from a downloaded LST's own record     |
| Run                         | `runRecipeId`, `runOutcome`, `runFilesWithFixResults`, `runElapsedTimeMs`         | `mod run`                                                      |
| Apply / Add / Commit / Push | per-stage outcomes and identifiers                                                | corresponding `mod git ...`                                    |
| Publish                     | `publishOutcome`, `publishStartTime`, `publishEndTime`, `publishId`, `publishUri` | `mod publish` (LST publication; used by mass-ingest pipelines) |
| Exec                        | `execCommand`, `execExitCode`, `execExecutionDirectory`, `execElapsedTimeMs`      | `mod exec`                                                     |
| MCP                         | `mcpToolName`, `mcpOutcome`, `mcpMatchCount`, `mcpElapsedTimeMs`                  | MCP server tool calls                                          |
| Search                      | `searchSyntax`, `searchQuery`, `searchFileCount`, `searchElapsedTimeMs`           | `mod search`, and code search in Moderne                       |
| Navigate                    | `navigateOperation`, `navigateSource`, `navigateElapsedTimeMs`                    | `mod navigate`, and code navigation in Moderne                 |
| Organization                | `organization`                                                                    | when run within a Moderne organization context                 |

## How telemetry flows into your environment

```mermaid
flowchart LR
    UI["Moderne UI<br/>(recipe worker invokes<br/>mod server-side)<br/><b>source=saas</b>"]
    CLI["mod CLI on developer<br/>machines and automation<br/>such as mass ingest<br/><b>source=cli</b>"]
    Store["Moderne-managed store,<br/>one per tenant<br/><br/>AWS: s3://moderne-bi-telemetry-&lt;you&gt;<br/>Azure: az://modbi&lt;you&gt;v2/bi-telemetry<br/><br/>Partitioned by:<br/>tenant=&lt;you&gt;/source={saas,cli}/<br/>type=.../year=.../month=.../day=..."]
    Dest["YOUR destination<br/><br/>AWS tenants: S3 bucket<br/>in your account<br/>Azure tenants: storage you<br/>own, in any cloud"]
    BI["Your BI stack<br/><br/>Athena, Snowflake, BigQuery,<br/>Databricks, Fabric, DuckDB, ..."]

    UI --> Store
    CLI --> Store
    Store -- "AWS: replication<br/>Azure: a copy job you run<br/>(these guides<br/>set it up)" --> Dest
    Dest --> BI
```

### Object key layout

Every trace is written to:

```
tenant=<your-tenant>/source={saas|cli}/type=<command>/year=YYYY/month=MM/day=DD/<command-id>.csv
```

The Hive-style partition keys (`tenant=`, `source=`, `type=`, `year=`, `month=`, `day=`) are recognized by every major query engine for partition pruning. A query that filters on, say, `day = '15' AND month = '03'` will read only those keys, not the full bucket.

The `tenant=` key is part of that layout everywhere the data is stored, but it is not what isolates you. Each tenant writes to its own Moderne-managed bucket or container, and the delivery described in the cloud-specific guides reads from that one, so no tenant's data passes through a store another tenant can reach.

## Retention

Moderne retains telemetry in the Moderne-managed store **indefinitely**. Customers are responsible for applying their own lifecycle or expiration rules to the destination bucket or container to meet their retention or compliance requirements.

## Customer checklist

The cloud-specific guides below walk through each step in detail. At a glance, you'll need to:

* Pick your destination cloud and region.
* Create the destination you'll receive the data in. For AWS tenants, this is an S3 bucket with versioning enabled. For Azure tenants, it can be any storage you own.
* Contact your CSM. For AWS tenants, send your tenant name, destination bucket ARN, account ID, and region. For Azure tenants, ask for read access to your telemetry.
* Finish the setup from the cloud-specific guide. For AWS tenants, apply the Moderne-provided bucket policy and wait for Moderne to confirm replication is live (~1 business day). For Azure tenants, set up a job that copies the data into your destination on a schedule.
* Register the schema in your BI / query engine and start querying.

## Continue

Pick the next page based on your environment:

* **AWS tenant or destination** → [AWS replication setup](./aws-replication.md)
* **Azure tenant or destination** → [Azure replication setup](./azure-replication.md)
* **Moderne DX** → [Configuring telemetry for Moderne DX](./configure-telemetry-dx.md)
* **Already replicating** → [Querying and BI](./querying-and-bi.md)

For questions or to kick off replication setup, contact your CSM or [support@moderne.io](mailto:support@moderne.io).
