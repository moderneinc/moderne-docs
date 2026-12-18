---
title: LST storage cleanup
sidebar_label: Cleaning up LSTs
description: How to clean up old or outdated LSTs.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# LST storage cleanup

As your team updates the source code, LSTs are created and added to your LST storage, with fresh LSTs superseding existing artifacts. LSTs are also kept in storage for merged feature branches or repositories removed from ingestion. Over time, these LSTs pile up and consume unnecessary resources.

A new CLI version in your mass-ingestion process requires the recreation of every LST. As a consequence, your CLI update cycle forms a good upper boundary for LST age. If you update your mass-ingestion CLI version every 2 days, you can delete every:

1. LST artifact that is older than 3 days.
2. Incomplete multipart upload older than 1 day.
3. Noncurrent version of the `repos.csv` or `repos-lock.csv` files older than 1 day.

You should use the native lifecycle rules of your storage technology to implement automatic storage cleanup.

## Automating LST cleanup in your artifact repository

LST cleanup will look different depending on your artifact storage solution. Select the appropriate tab below for guidance based on your environment.

<Tabs>
<TabItem value="s3" label="Amazon S3">
Four kinds of leftover data can use storage in your S3 LST bucket:

1. **Old LSTs:** LSTs are outdated after one CLI update cycle, all objects in the expected LST paths can be removed.
2. **Noncurrent LSTs or CSVs:** Overwritten `repos.csv` and `repos-lock.csv` as well as expired LSTs leave noncurrent versions behind which can be removed same day.
3. **Aborted Uploads:** Failed uploads leave incomplete multiparts behind, these can be removed same day.
4. **Delete Markers:** S3 leaves a delete marker when an object is deleted. These are small but are billed and are not needed.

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

`ExpirePublishedLSTs` rule used the `"Prefix": "20"` filter to make sure only LSTs in the `YYYY/MM/DD/HH/` directories are marked as noncurrent after 2 days, `DeleteNoncurrentVersions` rule deletes them permanently.
`repos.csv` and `repos-lock.csv` are marked as noncurrent by updating only, `DeleteNoncurrentVersions` rule deletes them permanently.
`RemoveExpiredDeleteMarkers` rule removes also the delete marker of deleted objects.

You can apply it with the AWS CLI:

```bash
aws s3api put-bucket-lifecycle-configuration --bucket my-lst-bucket --lifecycle-configuration file://s3.json
```

:::warning
This command replaces every lifecycle rule your bucket already has. Copy the rules you want to keep into the `s3.json` file before you run it.
:::

Soft delete applies to everything the script and these rules delete. If soft delete is turned on for your bucket, Cloud Storage keeps each deleted object for the bucket's soft delete period. That period is at least seven days. You are charged for that storage. To get the space back sooner, turn off soft delete for your LST bucket.

</TabItem>
<TabItem value="gcs" label="Google Cloud Storage">

Three kinds of leftover data can use storage in your LST bucket:

1. **Old LSTs:** LSTs are outdated after one CLI update cycle, all `.jar` objects can be removed.
2. **Old copies of `repos.csv` and `repos-lock.csv`:** Overwritten `repos.csv` and `repos-lock.csv` leave noncurrent versions behind which can be removed same day.
3. **Failed uploads:** Failed uploads leave incomplete multiparts behind, these can be removed same day.

The following rules address the leftovers in the same order. GCS automatically purges soft-deleted objects after the recovery window, so you don’t need another cleanup rule but should check the recovery window.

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
<TabItem value="azure" label="Azure Blob Store">
Two kinds of leftover data can use storage in your LST container:

* **Deleted LSTs.** With blob versioning turned on, Azure keeps a deleted LST as a previous version. The lifecycle policy deletes previous versions three days after they were first written. An LST that is already older than three days can be removed soon after the script deletes it.
* **Old copies of `repos.csv` and `repos-lock.csv`.** These two files are overwritten whenever they change. LSTs never are. With blob versioning turned on, each overwrite keeps the previous copy as a previous version. The same policy deletes it.

The following rules address the leftovers in the same order. If Azure blob soft delete is enabled, deleted artifacts and CSV versions remain recoverable and billable for the storage account’s configured recovery period. Check the period in your account settings.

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
</Tabs>
