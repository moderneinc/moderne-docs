---
title: LST cleanup
sidebar_label: Cleaning up LSTs
description: How to clean up old or outdated LSTs.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# LST cleanup

As your team develops new code, ingestion publishes new Lossless Semantic Trees (LSTs) to your artifact repository. Over time, many of these LSTs stop being useful. You should delete them to save space.

LSTs stop being useful in three situations:

* A feature branch was merged or deleted. Its LSTs are no longer needed, because you can't merge recipe changes into a branch that is gone.
* A repository received new commits. Moderne only uses the latest LST for each branch of a repository. The older LSTs take up space for nothing.
* A repository was archived or removed from Moderne. Its LSTs keep showing up in Moderne. Recipes run against them can fail.

`mod publish` uploads each LST to your artifact repository. It also keeps a central `repos-lock.csv` file there. That file lists every LST that Moderne and the Moderne CLI can use. Any LST that isn't in that file is unreferenced. You can safely delete it.

In this guide, you will remove merged branches and archived repositories from your ingestion, and then run a script that deletes the unreferenced LSTs.

## Removing merged branches and archived repositories

LSTs stay listed in `repos-lock.csv` as long as their repository and branch have a row in your `repos.csv` file. The cleanup script will not delete them until you remove that row.

To clean up the LSTs of a merged branch or an archived repository, you will need to:

1. Remove the row for that repository and branch from your `repos.csv` file.
2. Let the next ingestion finish. It writes a new `repos-lock.csv` file without that row.
3. [Run the cleanup script for your storage](#deleting-unreferenced-lsts).

You can skip these steps for LSTs that were replaced by newer ones. Those are already missing from `repos-lock.csv`.

## Deleting unreferenced LSTs

There is one script for each storage service. Select the tab for yours below. Every script needs Python 3.9 or later.

:::warning
Do not run the script while an ingestion is in progress. An ingestion can upload new LSTs before it adds them to `repos-lock.csv`. The script would treat those new LSTs as unreferenced and delete them.
:::

Each script runs as a dry run by default. It prints every file it would delete, marked `WOULD DELETE`, and deletes nothing. Check that list first. Then run the script again with `--execute` to delete the files.

If the script can't read `repos-lock.csv`, or the file lists no LSTs in your storage, it stops without deleting anything.

<Tabs>
<TabItem value="s3" label="Amazon S3">

You will need to install the `boto3` library:

```bash
pip install 'boto3>=1.36.0,<2'
```

The script uses your default AWS credentials. These can come from environment variables, the `~/.aws/credentials` file, or an AWS Identity and Access Management (IAM) role. The credentials need the `s3:GetObject`, `s3:ListBucket`, and `s3:DeleteObject` permissions on your LST bucket.

The script only checks LSTs stored under the date-based `YYYY/MM/DD/HH/<id>.jar` keys that `mod publish` writes. It leaves every other file in the bucket alone, including `repos.csv` and `repos-lock.csv`.

```python title="s3-lst-cleanup.py"
#!/usr/bin/env python3
"""Find unreferenced Moderne LST archives in an object storage bucket/container."""
import argparse
import csv
import io
import re
import sys
from urllib.parse import unquote, urlsplit


def location(uri):
    p = urlsplit(uri)
    if p.query or p.fragment or p.username or p.password or p.port:
        raise ValueError(f'URI must not contain credentials, query, or fragment: {uri!r}')
    if p.scheme == 's3' and p.netloc:
        return p.netloc, unquote(p.path.removeprefix('/'))
    if p.scheme == 'https' and p.hostname:
        host = p.hostname.lower()
        match = re.fullmatch(r'(.+)\.s3(?:[.-][a-z0-9-]+)?\.amazonaws\.com(?:\.cn)?', host)
        if match:
            return match.group(1), unquote(p.path.removeprefix('/'))
        if re.fullmatch(r's3(?:[.-][a-z0-9-]+)?\.amazonaws\.com(?:\.cn)?', host):
            bucket, sep, key = p.path.removeprefix('/').partition('/')
            if sep:
                return bucket, unquote(key)
    raise ValueError(f'Unsupported S3 URI: {uri!r}')


def references(data, target):
    reader = csv.DictReader(io.StringIO(data.decode('utf-8-sig'), newline=''), strict=True)
    fields = reader.fieldnames or []
    if len(fields) != len(set(fields)) or 'publishUri' not in fields:
        raise ValueError('CSV must have a unique publishUri column and unique headers')
    columns = [f for f in fields if f == 'publishUri' or re.fullmatch(r'alternatePublishUri\d+', f)]
    refs = set()
    for row in reader:
        if None in row or any(v is None for v in row.values()):
            raise ValueError(f'Malformed CSV row near line {reader.line_num}')
        for column in columns:
            uri = row[column].strip()
            if uri:
                bucket, key = location(uri)
                if bucket == target:
                    refs.add(key)
    if not refs:
        raise ValueError('CSV has no rows or no references to this bucket; refusing cleanup')
    return refs


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('lock_uri', help='Root repos-lock.csv URI')
    parser.add_argument('--execute', action='store_true', help='Delete candidates; default is dry run')
    args = parser.parse_args()

    try:
        bucket, key = location(args.lock_uri)
        if key != 'repos-lock.csv':
            raise ValueError('lock URI must point to repos-lock.csv at the bucket/container root')
        import boto3
        client = boto3.client('s3')
        data = client.get_object(Bucket=bucket, Key='repos-lock.csv')['Body'].read()
        refs = references(data, bucket)
        pages = client.get_paginator('list_objects_v2').paginate(Bucket=bucket)
        objects = ((obj['Key'], obj['ETag']) for page in pages for obj in page.get('Contents', []))

        candidates = [(key, version) for key, version in objects
                      if re.fullmatch(r'\d{4}/\d{2}/\d{2}/\d{2}/[0-7][0-9A-HJKMNP-TV-Z]{25}\.jar', key, re.IGNORECASE)
                      and key not in refs]
        for key, _ in candidates:
            print(('CANDIDATE' if args.execute else 'WOULD DELETE') + ' ' + repr(key), flush=True)
        print(f'{len(refs)} referenced objects; {len(candidates)} candidates', flush=True)
        if args.execute:
            for key, version in candidates:
                client.delete_object(Bucket=bucket, Key=key, IfMatch=version)
                print('DELETED ' + repr(key), flush=True)
            print(f'Deleted {len(candidates)} objects', flush=True)
    except Exception as exc:
        print(f'Error: {exc}', file=sys.stderr)
        return 1
    return 0


if __name__ == '__main__':
    sys.exit(main())
```

To do a dry run, pass the URI of the `repos-lock.csv` file at the root of your bucket:

```bash
python3 s3-lst-cleanup.py s3://my-lst-bucket/repos-lock.csv
```

Once the list looks right, add `--execute` to delete the files:

```bash
python3 s3-lst-cleanup.py s3://my-lst-bucket/repos-lock.csv --execute
```

#### Freeing up storage

With versioning turned on for your bucket, S3 keeps each deleted LST as a noncurrent version. It also keeps the old copy of `repos.csv` and `repos-lock.csv` every time one of them is overwritten. These old versions use storage until a lifecycle rule removes them.

The lifecycle configuration in the `s3.json` file applies to the whole bucket. It will:

* Delete noncurrent versions three days after they become noncurrent.
* Remove delete markers once no versions of their object are left.
* Cancel multipart uploads that are still unfinished three days after they started.

```json
{
  "Rules": [
    {
      "ID": "expire-noncurrent-lst-versions-example",
      "Status": "Disabled",
      "Filter": {},
      "NoncurrentVersionExpiration": {"NoncurrentDays": 3},
      "Expiration": {"ExpiredObjectDeleteMarker": true},
      "AbortIncompleteMultipartUpload": {"DaysAfterInitiation": 3}
    }
  ]
}
```

You can apply it with the AWS CLI:

```bash
aws s3api put-bucket-lifecycle-configuration --bucket my-lst-bucket --lifecycle-configuration file://s3.json
```

:::warning
This command replaces every lifecycle rule your bucket already has. Copy the rules you want to keep into the `s3.json` file before you run it.
:::

S3 has no soft delete period on top of these rules. Once a rule removes a version, it stops using storage. With versioning turned off, a deleted LST stops using storage right away.

</TabItem>

<TabItem value="gcs" label="Google Cloud Storage">

You will need to install the `google-cloud-storage` library:

```bash
pip install 'google-cloud-storage>=2.18.0,<4'
```

The script uses Application Default Credentials. You can set them up with `gcloud auth application-default login` or with a service account. The credentials need the `storage.objects.get`, `storage.objects.list`, and `storage.objects.delete` permissions on your LST bucket.

The script only checks LSTs stored under the date-based `YYYY/MM/DD/HH/<id>.jar` keys that `mod publish` writes. It leaves every other file in the bucket alone, including `repos.csv` and `repos-lock.csv`.

```python title="gcs-lst-cleanup.py"
#!/usr/bin/env python3
"""Find unreferenced Moderne LST archives in an object storage bucket/container."""
import argparse
import csv
import io
import re
import sys
from urllib.parse import unquote, urlsplit


def location(uri):
    p = urlsplit(uri)
    if p.query or p.fragment or p.username or p.password or p.port:
        raise ValueError(f'URI must not contain credentials, query, or fragment: {uri!r}')
    if p.scheme == 'gs' and p.netloc:
        return p.netloc, unquote(p.path.removeprefix('/'))
    if p.scheme == 'https' and p.hostname:
        host = p.hostname.lower()
        if host == 'storage.googleapis.com':
            bucket, sep, key = p.path.removeprefix('/').partition('/')
            if sep:
                return bucket, unquote(key)
        if host.endswith('.storage.googleapis.com'):
            return host[:-len('.storage.googleapis.com')], unquote(p.path.removeprefix('/'))
    raise ValueError(f'Unsupported GCS URI: {uri!r}')


def references(data, target):
    reader = csv.DictReader(io.StringIO(data.decode('utf-8-sig'), newline=''), strict=True)
    fields = reader.fieldnames or []
    if len(fields) != len(set(fields)) or 'publishUri' not in fields:
        raise ValueError('CSV must have a unique publishUri column and unique headers')
    columns = [f for f in fields if f == 'publishUri' or re.fullmatch(r'alternatePublishUri\d+', f)]
    refs = set()
    for row in reader:
        if None in row or any(v is None for v in row.values()):
            raise ValueError(f'Malformed CSV row near line {reader.line_num}')
        for column in columns:
            uri = row[column].strip()
            if uri:
                bucket, key = location(uri)
                if bucket == target:
                    refs.add(key)
    if not refs:
        raise ValueError('CSV has no rows or no references to this bucket; refusing cleanup')
    return refs


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('lock_uri', help='Root repos-lock.csv URI')
    parser.add_argument('--execute', action='store_true', help='Delete candidates; default is dry run')
    args = parser.parse_args()

    try:
        bucket, key = location(args.lock_uri)
        if key != 'repos-lock.csv':
            raise ValueError('lock URI must point to repos-lock.csv at the bucket/container root')
        from google.cloud import storage
        client = storage.Client().bucket(bucket)
        lock = client.blob('repos-lock.csv')
        lock.reload()
        data = lock.download_as_bytes(if_generation_match=lock.generation)
        refs = references(data, bucket)
        objects = ((blob.name, blob.generation) for blob in client.list_blobs())

        candidates = [(key, version) for key, version in objects
                      if re.fullmatch(r'\d{4}/\d{2}/\d{2}/\d{2}/[0-7][0-9A-HJKMNP-TV-Z]{25}\.jar', key, re.IGNORECASE)
                      and key not in refs]
        for key, _ in candidates:
            print(('CANDIDATE' if args.execute else 'WOULD DELETE') + ' ' + repr(key), flush=True)
        print(f'{len(refs)} referenced objects; {len(candidates)} candidates', flush=True)
        if args.execute:
            for key, version in candidates:
                client.blob(key).delete(if_generation_match=version)
                print('DELETED ' + repr(key), flush=True)
            print(f'Deleted {len(candidates)} objects', flush=True)
    except Exception as exc:
        print(f'Error: {exc}', file=sys.stderr)
        return 1
    return 0


if __name__ == '__main__':
    sys.exit(main())
```

To do a dry run, pass the URI of the `repos-lock.csv` file at the root of your bucket:

```bash
python3 gcs-lst-cleanup.py gs://my-lst-bucket/repos-lock.csv
```

Once the list looks right, add `--execute` to delete the files:

```bash
python3 gcs-lst-cleanup.py gs://my-lst-bucket/repos-lock.csv --execute
```

#### Freeing up storage

With Object Versioning turned on for your bucket, Cloud Storage keeps each deleted LST as a noncurrent version. It also keeps the old copy of `repos.csv` and `repos-lock.csv` every time one of them is overwritten. These old versions use storage until a lifecycle rule removes them.

The lifecycle configuration in the `gcs.json` file will:

* Delete noncurrent versions three days after they become noncurrent.
* Cancel multipart uploads made through the XML API that are still unfinished three days after they started.

```json
{
  "rule": [
    {
      "action": {"type": "Delete"},
      "condition": {
        "isLive": false,
        "daysSinceNoncurrentTime": 3
      }
    },
    {
      "action": {"type": "AbortIncompleteMultipartUpload"},
      "condition": {"age": 3}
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

Deleted LSTs can stay on your bill after these rules run. If soft delete is turned on for your bucket, Cloud Storage keeps every deleted object for the bucket's soft delete period. You are charged for soft-deleted objects like any other stored object.

With Object Versioning turned on, a deleted LST goes through both periods. It stays a noncurrent version for three days. After that, it stays soft-deleted for the full soft delete period. With Object Versioning turned off, a deleted LST goes straight into soft delete.

If you need deleted LSTs off your bill within a few days, you will need to add both periods together. Soft delete keeps objects for at least seven days whenever it is turned on.

</TabItem>

<TabItem value="azure_blob_store" label="Azure Blob Storage">

You will need to install the `azure-identity` and `azure-storage-blob` libraries:

```bash
pip install 'azure-identity>=1.19.0,<2' 'azure-storage-blob>=12.23.0,<13'
```

The script signs in with `DefaultAzureCredential`. It picks up environment variables, a managed identity, or your Azure CLI login from `az login`. The identity needs the **Storage Blob Data Contributor** role on your LST container.

The script only checks LSTs stored under the date-based `YYYY/MM/DD/HH/<id>.jar` blob names that `mod publish` writes. It leaves every other blob in the container alone, including `repos.csv` and `repos-lock.csv`.

```python title="azure-lst-cleanup.py"
#!/usr/bin/env python3
"""Find unreferenced Moderne LST archives in an object storage bucket/container."""
import argparse
import csv
import io
import re
import sys
from urllib.parse import unquote, urlsplit


def location(uri):
    p = urlsplit(uri)
    if p.query or p.fragment or p.username or p.password or p.port:
        raise ValueError(f'URI must not contain credentials, query, or fragment: {uri!r}')
    if p.scheme == 'https' and p.hostname and p.hostname.lower().endswith('.blob.core.windows.net'):
        container, sep, key = p.path.removeprefix('/').partition('/')
        if sep:
            return p.hostname.lower() + '/' + container, unquote(key)
    raise ValueError(f'Unsupported Azure Blob URI: {uri!r}')


def references(data, target):
    reader = csv.DictReader(io.StringIO(data.decode('utf-8-sig'), newline=''), strict=True)
    fields = reader.fieldnames or []
    if len(fields) != len(set(fields)) or 'publishUri' not in fields:
        raise ValueError('CSV must have a unique publishUri column and unique headers')
    columns = [f for f in fields if f == 'publishUri' or re.fullmatch(r'alternatePublishUri\d+', f)]
    refs = set()
    for row in reader:
        if None in row or any(v is None for v in row.values()):
            raise ValueError(f'Malformed CSV row near line {reader.line_num}')
        for column in columns:
            uri = row[column].strip()
            if uri:
                bucket, key = location(uri)
                if bucket == target:
                    refs.add(key)
    if not refs:
        raise ValueError('CSV has no rows or no references to this bucket; refusing cleanup')
    return refs


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('lock_uri', help='Root repos-lock.csv URI')
    parser.add_argument('--execute', action='store_true', help='Delete candidates; default is dry run')
    args = parser.parse_args()

    try:
        bucket, key = location(args.lock_uri)
        if key != 'repos-lock.csv':
            raise ValueError('lock URI must point to repos-lock.csv at the bucket/container root')
        from azure.core import MatchConditions
        from azure.identity import DefaultAzureCredential
        from azure.storage.blob import BlobServiceClient
        host, container = bucket.split('/', 1)
        client = BlobServiceClient('https://' + host, credential=DefaultAzureCredential()).get_container_client(container)
        lock = client.get_blob_client('repos-lock.csv')
        properties = lock.get_blob_properties()
        data = lock.download_blob(etag=properties.etag, match_condition=MatchConditions.IfNotModified).readall()
        refs = references(data, bucket)
        objects = ((blob.name, blob.etag) for blob in client.list_blobs())

        candidates = [(key, version) for key, version in objects
                      if re.fullmatch(r'\d{4}/\d{2}/\d{2}/\d{2}/[0-7][0-9A-HJKMNP-TV-Z]{25}\.jar', key, re.IGNORECASE)
                      and key not in refs]
        for key, _ in candidates:
            print(('CANDIDATE' if args.execute else 'WOULD DELETE') + ' ' + repr(key), flush=True)
        print(f'{len(refs)} referenced objects; {len(candidates)} candidates', flush=True)
        if args.execute:
            for key, version in candidates:
                client.delete_blob(key, etag=version, match_condition=MatchConditions.IfNotModified)
                print('DELETED ' + repr(key), flush=True)
            print(f'Deleted {len(candidates)} objects', flush=True)
    except Exception as exc:
        print(f'Error: {exc}', file=sys.stderr)
        return 1
    return 0


if __name__ == '__main__':
    sys.exit(main())
```

To do a dry run, pass the URI of the `repos-lock.csv` file at the root of your container:

```bash
python3 azure-lst-cleanup.py https://myaccount.blob.core.windows.net/my-container/repos-lock.csv
```

Once the list looks right, add `--execute` to delete the files:

```bash
python3 azure-lst-cleanup.py https://myaccount.blob.core.windows.net/my-container/repos-lock.csv --execute
```

#### Freeing up storage

With blob versioning turned on for your storage account, Azure keeps each deleted LST as a previous version. It also keeps the old copy of `repos.csv` and `repos-lock.csv` every time one of them is overwritten. These previous versions use storage until a lifecycle policy removes them.

The lifecycle policy in the `azure.json` file will delete previous versions of block blobs in your LST container. It deletes each version three days after the version was created. Those three days count from when the LST was first written, not from when it became a previous version. An LST that is already older than three days can be removed soon after the script deletes it.

```json
{
  "rules": [
    {
      "enabled": false,
      "name": "expire-previous-lst-versions-example",
      "type": "Lifecycle",
      "definition": {
        "filters": {"blobTypes": ["blockBlob"], "prefixMatch": ["YOUR_CONTAINER/"]},
        "actions": {"version": {"delete": {"daysAfterCreationGreaterThan": 3}}}
      }
    }
  ]
}
```

Before you apply the policy, replace `YOUR_CONTAINER` with the name of your LST container. The policy only covers block blobs. Check that your LSTs are stored as block blobs.

You can apply it with the Azure CLI:

```bash
az storage account management-policy create --account-name myaccount --resource-group my-resource-group --policy @azure.json
```

:::warning
A storage account has a single lifecycle policy. This command replaces it. Copy the rules you want to keep into the `azure.json` file before you run it.
:::

Deleted LSTs can stay on your bill after the policy runs. If blob soft delete is turned on for your storage account, Azure keeps every version the policy deletes for the account's soft delete period. You are charged for soft-deleted blobs like any other stored blob. The policy doesn't change the account's soft delete period.

With blob versioning turned off, a deleted LST goes straight into soft delete.

</TabItem>

<TabItem value="artifactory" label="Artifactory">

You will need to install the `requests` library:

```bash
pip install 'requests>=2.31.0,<3'
```

You will also need an Artifactory access token with read and delete permissions on your LST repository. The script reads the token from the `ARTIFACTORY_TOKEN` environment variable.

The script only checks LSTs whose file names end in `-ast.jar`. It leaves every other file in the repository alone, including `repos.csv` and `repos-lock.csv`.

```python title="artifactory-lst-cleanup.py"
#!/usr/bin/env python3
"""Find unreferenced LST archives in an Artifactory repository."""
import argparse
import csv
import io
import json
import os
import re
import sys
from urllib.parse import quote, unquote, urlsplit

import requests


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('lock_url', help='HTTPS URL to the root or Maven-layout repos-lock CSV')
    parser.add_argument('--execute', action='store_true', help='Delete candidates; default is dry run')
    args = parser.parse_args()

    try:
        url = urlsplit(args.lock_url)
        if url.scheme != 'https' or not url.netloc or url.username or url.password or url.query or url.fragment:
            raise ValueError('lock URL must be HTTPS without credentials, query, or fragment')
        root_lock = '/repos-lock.csv'
        maven_lock = '/io/moderne/organization/sources/repos-lock/1.0.0/repos-lock-1.0.0.csv'
        if url.path.endswith(maven_lock):
            repo_path = url.path.removesuffix(maven_lock)
        elif url.path.endswith(root_lock):
            repo_path = url.path.removesuffix(root_lock)
        else:
            raise ValueError('lock URL must use the root or Maven-layout repos-lock path')
        base_path, separator, repo_key = repo_path.rpartition('/')
        if not separator or not repo_key:
            raise ValueError('lock URL must include an Artifactory repository key')
        repo = unquote(repo_key)
        if '/' in repo or repo in ('.', '..'):
            raise ValueError('invalid repository key')
        base = f'{url.scheme}://{url.netloc}' + base_path
        repo_url = base + '/' + quote(repo, safe='') + '/'
        token = os.environ.get('ARTIFACTORY_TOKEN')
        if not token:
            raise ValueError('set ARTIFACTORY_TOKEN to an Artifactory access token')
        session = requests.Session()
        session.headers.update({'Authorization': 'Bearer ' + token})

        response = session.get(args.lock_url, timeout=60, allow_redirects=False)
        if response.status_code != 200:
            raise ValueError(f'lock file request returned HTTP {response.status_code}')
        reader = csv.DictReader(io.StringIO(response.content.decode('utf-8-sig'), newline=''), strict=True)
        fields = reader.fieldnames or []
        if len(fields) != len(set(fields)) or 'publishUri' not in fields:
            raise ValueError('CSV must have a unique publishUri column and unique headers')
        columns = [f for f in fields if f == 'publishUri' or re.fullmatch(r'alternatePublishUri\d+', f)]
        refs = set()
        for row in reader:
            if None in row or any(value is None for value in row.values()):
                raise ValueError(f'Malformed CSV row near line {reader.line_num}')
            for column in columns:
                uri = row[column].strip()
                if uri:
                    parsed = urlsplit(uri)
                    if (parsed.scheme, parsed.netloc) != (url.scheme, url.netloc) or parsed.query or parsed.fragment:
                        raise ValueError(f'Unsupported reference URI: {uri!r}')
                    if uri.startswith(repo_url):
                        refs.add(unquote(uri[len(repo_url):]))
        if not refs:
            raise ValueError('CSV has no references to this repository; refusing cleanup')

        criteria = json.dumps({'repo': repo, 'type': 'file', 'name': {'$match': '*-ast.jar'}})
        query = f'items.find({criteria}).include("repo","path","name")'
        response = session.post(base + '/api/search/aql', data=query,
                                headers={'Content-Type': 'text/plain'}, timeout=300, allow_redirects=False)
        if response.status_code != 200:
            raise ValueError(f'AQL request returned HTTP {response.status_code}')
        result = response.json()
        result_range = result['range']
        if (result_range.get('notification') or result_range['start_pos'] != 0 or
                result_range['total'] > len(result['results'])):
            raise ValueError('AQL results were truncated or incomplete; refusing cleanup')
        candidates = []
        for item in result['results']:
            path, name = item['path'], item['name']
            if (item['repo'] != repo or not name.endswith('-ast.jar') or '/' in name or
                    any(part in ('', '.', '..') for part in path.split('/')) and path != '.'):
                raise ValueError('Unexpected item in AQL results')
            key = name if path == '.' else path + '/' + name
            if key not in refs:
                candidates.append(key)
        for key in candidates:
            print(('CANDIDATE' if args.execute else 'WOULD DELETE') + ' ' + repr(key), flush=True)
        print(f'{len(refs)} referenced objects; {len(candidates)} candidates', flush=True)
        if args.execute:
            for key in candidates:
                response = session.delete(repo_url + quote(key, safe='/'), timeout=60, allow_redirects=False)
                if response.status_code not in (200, 202, 204):
                    raise ValueError(f'delete of {key!r} returned HTTP {response.status_code}')
                print('DELETED ' + repr(key), flush=True)
            print(f'Deleted {len(candidates)} objects', flush=True)
    except (ValueError, KeyError, requests.RequestException) as exc:
        print(f'Error: {exc}', file=sys.stderr)
        return 1
    return 0


if __name__ == '__main__':
    sys.exit(main())
```

To do a dry run, set the token and pass the URL of the `repos-lock.csv` file at the root of your repository:

```bash
export ARTIFACTORY_TOKEN='<your access token>'
python3 artifactory-lst-cleanup.py https://artifactory.company.com/artifactory/moderne-ingest/repos-lock.csv
```

If you publish to a Maven-layout repository, `mod publish` [stores the file under a Maven coordinate](../../../user-documentation/moderne-cli/how-to-guides/repos-lock-csv.md#4-configure-an-artifact-repository-and-run-mod-publish) instead. Pass that URL, which ends in `io/moderne/organization/sources/repos-lock/1.0.0/repos-lock-1.0.0.csv`.

Once the list looks right, add `--execute` to delete the files:

```bash
python3 artifactory-lst-cleanup.py https://artifactory.company.com/artifactory/moderne-ingest/repos-lock.csv --execute
```

</TabItem>
</Tabs>
