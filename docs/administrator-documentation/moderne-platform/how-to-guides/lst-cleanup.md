---
title: LST storage cleanup
sidebar_label: Cleaning up LSTs
description: How to delete old LSTs from your artifact repository.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# LST storage cleanup

Each time [mass ingest](./mass-ingest.md) rebuilds a repository, it will publish a new [Lossless Semantic Tree (LST)](../../../user-documentation/recipes/authoring-recipes/concepts/lossless-semantic-trees.md) to your artifact repository. That new LST is saved alongside the old one instead of overwriting it. Over time, these old LSTs will fill up your artifact repository if you don't stay on top of cleaning them up.

But how do you know which LSTs are safe to delete? And how can you automate this cleanup process?

In this guide, we will explain when LSTs are safe to delete and how to automate their cleanup in Amazon S3, Google Cloud Storage, Azure Blob Storage, and Artifactory.

## Choosing a retention period

An LST is safe to delete once a newer one has taken its place. That can take longer than you might expect, though. This is because the CLI [will skip creating a new LST](./mass-ingest.md#how-mass-ingest-works) when a repository has no new commits and the CLI version hasn't changed.

Because of this, a repository that rarely changes won't get a new LST until your CLI version changes. The best way to decide how long to keep your LSTs (your retention period) is to look at how often that happens. Your retention period should be comfortably longer than the longest time you'd expect to go without a version change.

So how often does the CLI version change? That depends on whether you've [pinned the CLI version](./mass-ingest.md#pinning-the-cli-version):

* **If you haven't pinned it**, mass ingest will pick up each new CLI release on its own. Since those releases don't follow a fixed schedule, that could mean daily rebuilds some weeks - but it could also mean a week or two between rebuilds. A retention period of 21 days would cover a gap like that with room to spare.
* **If you have pinned it**, the version will only change when you update the pin. For example, let's say you update the pin every two weeks. A retention period of 21 days would then give you a week to spare for a late update or a slow run.

:::warning
If your retention period is too short, the cleanup will delete LSTs that your `repos-lock.csv` file still points to. Anything that tries to download one of those LSTs will fail until you [publish them again](#recovering-lsts-that-were-deleted-too-early).
:::

## Automating LST cleanup in your artifact repository

Once you've picked a retention period, you should set up an automation in your artifact repository to clean up your older LSTs. For instructions on how to do this, select the tab below that corresponds to the type of artifact repository you use.

:::note
The examples default to 21 days for the retention period. You should replace `21` with your own retention period before you use them.
:::

<Tabs>
<TabItem value="s3" label="Amazon S3">

To clean up an S3 bucket, you should create a [lifecycle configuration](https://docs.aws.amazon.com/AmazonS3/latest/userguide/object-lifecycle-mgmt.html) file and then apply it to the bucket. Your file should look like this:

```json title="s3.json"
{
  "Rules": [
    {
      "ID": "ExpirePublishedLSTs",
      "Status": "Enabled",
      "Filter": { "Prefix": "20" },
      "Expiration": { "Days": 21 }
    },
    {
      "ID": "AbortIncompleteUploads",
      "Status": "Enabled",
      "Filter": {},
      "AbortIncompleteMultipartUpload": { "DaysAfterInitiation": 1 }
    },
    {
      "ID": "DeleteNoncurrentVersions",
      "Status": "Enabled",
      "Filter": {},
      "NoncurrentVersionExpiration": { "NoncurrentDays": 1 }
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

Let's go over what each of these rules does and why you'd want them:

The first rule, `ExpirePublishedLSTs`, will delete every LST that is more than 21 days old. The `20` prefix limits it to paths that start with a year, such as `2026/12/21/`. The CLI publishes every LST under a path like that, whereas the `repos.csv` and `repos-lock.csv` files sit at the root of the bucket.

The second rule, `AbortIncompleteUploads`, will delete the parts of any upload that is still unfinished after one day. S3 will keep those parts, and charge you for them, if a run is interrupted while it's publishing an LST.

The last two rules only do something if [versioning](https://docs.aws.amazon.com/AmazonS3/latest/userguide/Versioning.html) is on for your bucket. With versioning on, S3 doesn't remove an expired LST right away. It will keep the LST as an old version and leave a delete marker in its place.

* `DeleteNoncurrentVersions` will delete that old version a day later. It will also delete the old copies of the `repos.csv` and `repos-lock.csv` files that a versioned bucket keeps each time they are updated.
* `RemoveExpiredDeleteMarkers` will delete the marker.

Once you're happy with the rules, you can save the file and apply it to your bucket with the AWS CLI:

```bash
aws s3api put-bucket-lifecycle-configuration --bucket my-lst-bucket --lifecycle-configuration file://s3.json
```

:::warning
This command will replace every lifecycle rule your bucket already has. Copy the rules you want to keep into the `s3.json` file before you run it.
:::

</TabItem>
<TabItem value="gcs" label="Google Cloud Storage">

To clean up a Cloud Storage bucket, you will need to create a [lifecycle configuration](https://cloud.google.com/storage/docs/lifecycle) file and then apply it to the bucket. Your file should look like this:

```json title="gcs.json"
{
  "rule": [
    {
      "action": { "type": "Delete" },
      "condition": {
        "age": 21,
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
    }
  ]
}
```

The first rule will delete every LST that is more than 21 days old. The `.jar` suffix limits it to LSTs. They are the only `.jar` files the CLI puts in the bucket.

The second rule will delete an old version of the `repos.csv` or `repos-lock.csv` file one day after it was replaced. It only does something if [Object Versioning](https://cloud.google.com/storage/docs/object-versioning) is on for your bucket. With Object Versioning on, a deleted LST also stays behind as an old version. The first rule will remove that version too.

Keep in mind that Cloud Storage has [soft delete](https://cloud.google.com/storage/docs/soft-delete) on by default. It will hold on to each deleted file for another 7 days, unless you've changed that period. You will be charged for the storage until then. If you want the space back sooner, you can shorten the period or turn soft delete off for your LST bucket.

Once you're happy with the rules, you can save the file and apply it to your bucket with the Google Cloud CLI:

```bash
gcloud storage buckets update gs://my-lst-bucket --lifecycle-file=gcs.json
```

:::warning
This command will replace every lifecycle rule your bucket already has. Copy the rules you want to keep into the `gcs.json` file before you run it.
:::

</TabItem>
<TabItem value="azure" label="Azure Blob Storage">

To clean up an Azure Blob Storage container, you will need to create a [lifecycle management policy](https://learn.microsoft.com/en-us/azure/storage/blobs/lifecycle-management-overview) file and then apply it to your storage account. Your file should look like the one below. You will need to replace `YOUR-CONTAINER` with the name of your LST container in all three places.

```json title="azure.json"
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
            "delete": { "daysAfterCreationGreaterThan": 21 }
          },
          "version": {
            "delete": { "daysAfterCreationGreaterThan": 21 }
          },
          "snapshot": {
            "delete": { "daysAfterCreationGreaterThan": 21 }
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
            "delete": { "daysAfterCreationGreaterThan": 1 }
          }
        }
      }
    }
  ]
}
```

The first rule, `ExpirePublishedLSTs`, will delete every LST that is more than 21 days old. The `20` after your container name limits it to paths that start with a year, such as `2026/12/21/`. The CLI publishes every LST under a path like that, whereas the `repos.csv` and `repos-lock.csv` files sit at the root of the container.

The second rule, `ExpirePreviousCsvVersions`, will delete old versions of the `repos.csv` and `repos-lock.csv` files once they are more than a day old. It only does something if [blob versioning](https://learn.microsoft.com/en-us/azure/storage/blobs/versioning-overview) is on for your storage account. With versioning on, a deleted LST also stays behind as a previous version. The `version` action in the first rule will remove it.

If [blob soft delete](https://learn.microsoft.com/en-us/azure/storage/blobs/soft-delete-blob-overview) is on for your storage account, deleted LSTs and CSV versions will stay recoverable for its retention period. You will be charged for them until that period ends.

You don't need a rule for failed uploads. They can leave uncommitted blocks behind, but Azure will remove those on its own after a week.

Once you're happy with the rules, you can save the file and apply it to your storage account with the Azure CLI:

```bash
az storage account management-policy create --account-name myaccount --resource-group my-resource-group --policy @azure.json
```

:::warning
A storage account has a single lifecycle policy. This command will replace it. Copy the rules you want to keep into the `azure.json` file before you run it.
:::

</TabItem>
<TabItem value="artifactory" label="Artifactory">

For Artifactory, you can find old LSTs with an Artifactory Query Language (AQL) query and then delete them with the JFrog CLI.

The following file spec selects every LST in the `moderne-ingest` repository that was created more than 21 days ago. It matches LSTs by name. Every LST the CLI publishes ends in `-ast.jar`. You should replace `moderne-ingest` with the name of your LST repository.

```json title="artifactory-cleanup.json"
{
  "files": [
    {
      "aql": {
        "items.find": {
          "repo": "moderne-ingest",
          "name": { "$match": "*-ast.jar" },
          "created": { "$before": "21d" }
        }
      }
    }
  ]
}
```

You should do a dry run first. It will list the files the spec matches without deleting them:

```bash
jf rt del --spec artifactory-cleanup.json --dry-run
```

When the list looks right, run the same command without `--dry-run`. To run the cleanup every day, you can add it to a cron job with the `--quiet` flag. That flag skips the confirmation prompt.

```bash
# Run daily at 2 AM, deleting LSTs older than 21 days
0 2 * * * jf rt del --spec /path/to/artifactory-cleanup.json --quiet >> /var/log/lst-cleanup.log 2>&1
```

:::note
If the Artifactory Trash Can is turned on, deleted LSTs will move there first. They will still use storage until the Trash Can's retention period ends.
:::

</TabItem>
</Tabs>

## Recovering LSTs that were deleted too early

If you've accidentally deleted LSTs you still need (either via an automation or manually), you can get them back by running `mod publish` with the [`--full` option](../../../user-documentation/moderne-cli/cli-reference.md#mod-publish). This will force the CLI to rebuild every repository and publish a new LST for each one that builds.

If a repository's build is failing, `--full` won't bring its LST back. You will need to [fix the build](./analyzing-build-failures.md) first.

You should also raise your retention period to keep this from happening again.
