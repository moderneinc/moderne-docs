---
title: LST cleanup
sidebar_label: Cleaning up LSTs
description: How to clean up old or outdated LSTs.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# LST cleanup

As your team writes new code, the Moderne CLI publishes new Lossless Semantic Trees (LSTs) to your artifact repository. Over time, many of the older LSTs are no longer used. You should delete them to save storage.

An LST goes stale in four common cases:

* **An ingested branch is merged or deleted.** You can no longer commit recipe results to that branch.
* **A repository is archived or deleted.** Your organization no longer runs recipes against it.
* **New commits land on the ingested branch.** The LST still shows the old code. Recipe results built from it no longer match the branch.
* **You upgrade the Moderne CLI.** The new version has to rebuild every LST.

In every case, the stale LST first has to leave your [`repos-lock.csv` file](../../../user-documentation/moderne-cli/how-to-guides/repos-lock-csv.md). After that, you can delete its file from your artifact repository. In this guide, we will walk you through both steps.

## Cleaning up LSTs

How a stale LST leaves the `repos-lock.csv` file depends on why it went stale.

* For a merged or deleted branch, or an archived or deleted repository, you will need to remove its row from your `repos.csv` file. The next [mass ingest](./mass-ingest.md) run then updates the `repos-lock.csv` file.
* For new commits or a CLI upgrade, you don't need to do anything. The next mass ingest run rebuilds the LST and updates the `repos-lock.csv` file.

Once the `repos-lock.csv` file is updated, the Moderne CLI and the Moderne Platform no longer use the old LST. Its file still uses storage. You can [delete these files automatically](#automating-lst-cleanup-in-your-artifact-repository) with a lifecycle rule or a scheduled job.

How long you should keep LST files depends on how often you upgrade the CLI. A repository that hasn't changed is rebuilt only when the CLI version changes. Its LST can be as old as your last CLI upgrade.

:::warning
Set the maximum age longer than the time between CLI upgrades. The extra time covers the ingestion run that rebuilds each LST after an upgrade. A shorter age deletes LSTs that your `repos-lock.csv` file still lists. For example, if you upgrade the CLI every day, set the maximum age to 2 days, as the examples below do.
:::

## Automating LST cleanup in your artifact repository

Each artifact repository has its own way to delete old files. Select the tab for the one that stores your LSTs.

<Tabs>
<TabItem value="s3" label="Amazon S3">

Four kinds of leftover data can use storage in your S3 LST bucket:

1. **Old LSTs:** An LST is out of date after one CLI update cycle. The rules delete every object under the date-based LST folders.
2. **Old copies of LSTs and CSV files:** With versioning turned on, an overwritten `repos.csv` or `repos-lock.csv` file leaves an old copy behind. An expired LST does too. The rules delete these noncurrent versions after one day.
3. **Failed uploads:** A failed upload leaves an incomplete multipart upload behind. The rules delete it after one day.
4. **Delete markers:** S3 leaves a delete marker when it deletes an object. Delete markers are small, but S3 still bills for them.

The following rules address the leftovers in the same order.

```json
{
  "Rules": [
    {
      "ID": "ExpirePublishedLSTs",
      "Status": "Enabled",
      "Filter": { "Prefix": "20" },
      "Expiration": { "Days": 2 }
    },
    {
      "ID": "DeleteNoncurrentVersions",
      "Status": "Enabled",
      "Filter": {},
      "NoncurrentVersionExpiration": { "NoncurrentDays": 1 }
    },
    {
      "ID": "AbortIncompleteUploads",
      "Status": "Enabled",
      "Filter": {},
      "AbortIncompleteMultipartUpload": { "DaysAfterInitiation": 1 }
    },
    {
      "ID": "RemoveExpiredDeleteMarkers",
      "Status": "Enabled",
      "Filter": {},
      "Expiration": { "ExpiredObjectDeleteMarker": true }
    }
  ]
}
```

S3 lifecycle rules can't filter by file extension. Instead, the `ExpirePublishedLSTs` rule matches keys that start with `20`. These are the `YYYY/MM/DD/HH/` folders that LSTs are published under. The rule doesn't match `repos.csv` or `repos-lock.csv`.

After 2 days, `ExpirePublishedLSTs` deletes each LST, or marks it as noncurrent if versioning is on. The `DeleteNoncurrentVersions` rule then deletes noncurrent LSTs permanently. Old copies of `repos.csv` and `repos-lock.csv` become noncurrent when a new copy overwrites them. The `DeleteNoncurrentVersions` rule deletes those too.

The `RemoveExpiredDeleteMarkers` rule removes the delete markers that S3 leaves for deleted objects.

You can apply it with the AWS CLI:

```bash
aws s3api put-bucket-lifecycle-configuration --bucket my-lst-bucket --lifecycle-configuration file://s3.json
```

:::warning
This command replaces every lifecycle rule your bucket already has. Copy the rules you want to keep into the `s3.json` file before you run it.
:::

</TabItem>
<TabItem value="gcs" label="Google Cloud Storage">

Three kinds of leftover data can use storage in your LST bucket:

1. **Old LSTs:** An LST is out of date after one CLI update cycle. The rules delete every `.jar` file older than 2 days.
2. **Old copies of `repos.csv` and `repos-lock.csv`:** With Object Versioning turned on, each overwrite keeps the old copy as a noncurrent version. The rules delete these copies after one day.
3. **Failed uploads:** A failed upload leaves an incomplete multipart upload behind. The rules delete it after one day.

If soft delete is turned on for your bucket, Cloud Storage keeps each deleted object for the soft delete period. That period is at least seven days. You pay for the storage until it ends. Cloud Storage then removes the objects on its own, and you don't need a rule for them. To get the space back sooner, you can turn off soft delete for your LST bucket.

The following rules address the leftovers in the same order.

```json
{
  "rule": [
    {
      "action": { "type": "Delete" },
      "condition": {
        "age": 2,
        "matchesSuffix": [".jar"]
      }
    },
    {
      "action": { "type": "Delete" },
      "condition": {
        "isLive": false,
        "daysSinceNoncurrentTime": 1,
        "matchesPrefix": ["repos.csv", "repos-lock.csv"]
      }
    },
    {
      "action": { "type": "AbortIncompleteMultipartUpload" },
      "condition": {
        "age": 1
      }
    }
  ]
}
```

You can apply it with the Google Cloud CLI:

```bash
gcloud storage buckets update gs://my-lst-bucket --lifecycle-file=gcs.json
```

:::warning
This command replaces every lifecycle rule your bucket already has. Copy the rules you want to keep into the `gcs.json` file before you run it.
:::

</TabItem>
<TabItem value="azure" label="Azure Blob Storage">

Two kinds of leftover data can use storage in your LST container:

1. **Old LSTs:** An LST is out of date after one CLI update cycle. The rules delete every LST under the date-based folders after 2 days. They also delete any previous versions and snapshots of those LSTs.
2. **Old copies of `repos.csv` and `repos-lock.csv`:** These two files are overwritten whenever they change. With blob versioning turned on, each overwrite keeps the old copy as a previous version. The rules delete these copies after 2 days.

If blob soft delete is turned on, Azure keeps deleted LSTs and old CSV copies until the soft delete period ends. You pay for that storage until then. You can check the period in your storage account settings.

The following rules address the leftovers in the same order.

```json
{
  "rules": [
    {
      "name": "ExpirePublishedLSTs",
      "enabled": true,
      "type": "Lifecycle",
      "definition": {
        "filters": {
          "blobTypes": ["blockBlob"],
          "prefixMatch": ["YOUR-CONTAINER/20"]
        },
        "actions": {
          "baseBlob": {
            "delete": { "daysAfterCreationGreaterThan": 2 }
          },
          "version": {
            "delete": { "daysAfterCreationGreaterThan": 2 }
          },
          "snapshot": {
            "delete": { "daysAfterCreationGreaterThan": 2 }
          }
        }
      }
    },
    {
      "name": "ExpirePreviousCsvVersions",
      "enabled": true,
      "type": "Lifecycle",
      "definition": {
        "filters": {
          "blobTypes": ["blockBlob"],
          "prefixMatch": [
            "YOUR-CONTAINER/repos.csv",
            "YOUR-CONTAINER/repos-lock.csv"
          ]
        },
        "actions": {
          "version": {
            "delete": { "daysAfterCreationGreaterThan": 2 }
          }
        }
      }
    }
  ]
}
```

Before you apply the policy, replace `YOUR-CONTAINER` with the name of your LST container.

You can apply it with the Azure CLI:

```bash
az storage account management-policy create --account-name myaccount --resource-group my-resource-group --policy @azure.json
```

:::warning
A storage account has a single lifecycle policy. This command replaces it. Copy the rules you want to keep into the `azure.json` file before you run it.
:::

</TabItem>
<TabItem value="artifactory" label="Artifactory">

For Artifactory, you can find old LSTs with an Artifactory Query Language (AQL) query. You can then delete them with the JFrog CLI.

The following file spec selects every `.jar` file in the `moderne-ingest` repository that was created more than 2 days ago. Replace `moderne-ingest` with the name of your LST repository. The spec doesn't match `repos.csv` or `repos-lock.csv`.

If the repository also holds `.jar` files that aren't LSTs, you will need to add a `path` filter to the spec. Otherwise, the cleanup deletes those files too.

```json title="artifactory-cleanup.json"
{
  "files": [
    {
      "aql": {
        "items.find": {
          "repo": "moderne-ingest",
          "name": { "$match": "*.jar" },
          "created": { "$before": "2d" }
        }
      }
    }
  ]
}
```

You should do a dry run first. It lists the files the spec matches without deleting them:

```bash
jf rt del --spec artifactory-cleanup.json --dry-run
```

When the list looks right, run the same command without `--dry-run`. To run the cleanup every day, add it to a cron job with the `--quiet` flag. That flag skips the confirmation prompt.

```bash
# Run daily at 2 AM, deleting LSTs older than 2 days
0 2 * * * jf rt del --spec /path/to/artifactory-cleanup.json --quiet >> /var/log/lst-cleanup.log 2>&1
```

:::note
If the Artifactory Trash Can is turned on, deleted LSTs move there first. They still use storage until the Trash Can's retention period ends.
:::

</TabItem>
</Tabs>
