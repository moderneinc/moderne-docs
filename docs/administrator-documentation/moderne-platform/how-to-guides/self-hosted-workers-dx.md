---
sidebar_label: Self-hosted workers for DX
description: How to run recipes from the Moderne DX UI on worker machines that you host.
---

# Running recipes on self-hosted workers

By default, Moderne DX doesn't run recipes. Instead, people run them on their own machines with the Moderne CLI. While the CLI running on a laptop can handle a small group of repositories, it doesn't do well if you want to run a recipe across your entire organization.

To address that need, you can set up workers. A worker is a machine you host that runs recipes for DX. When someone starts a recipe from the DX UI, a worker will pick it up. The worker will then run the recipe with the Moderne CLI and send the results back to DX.

In this guide, we will walk you through everything you need to know to create and configure workers.

## Prerequisites

Before you can set up a worker, you will need:

* The Moderne CLI installed on your machine. It should be [pointed at DX](./running-moderne-dx.md#installing-the-cli-from-dx), and you should be [signed in as a DX administrator](../getting-started/installing-moderne-dx.md#the-first-user).
* A machine for each worker. Each one will need Java 25 and the Moderne CLI (version 4.14.0 or later). You can [install the CLI from DX](./running-moderne-dx.md#installing-the-cli-from-dx).
* HTTPS access from each worker's machine to DX.
* [`jq`](https://jqlang.org/) on the machine you run the commands in this guide from.

## Creating the worker's app

A worker doesn't sign in to DX as a person would. Instead, it signs in as a Moderne App. A Moderne App is a special type of account for machines - which uses a private key instead of a password. Only administrators can create one.

To create one, run this command from your machine:

```bash
mod graphql 'mutation { createApp(name: "DX Worker", scopes: ["recipe:worker", "changeset:read"]) { app { clientId } key { privateKey } } }' > app.json
```

The command above creates an app named `DX Worker` and gives it two scopes:

| Scope            | What it lets the worker do                                                                              |
|------------------|---------------------------------------------------------------------------------------------------------|
| `recipe:worker`  | Claim recipe runs and send back their results. Only a Moderne App can have this scope.                  |
| `changeset:read` | Download the Lossless Semantic Trees (LSTs) that a run reads.                                           |

### Saving the client ID and the private key

The command you ran above saved DX's reply to a file named `app.json`. That file has the app's client ID and its private key in it. You will need both of them to start a worker.

To see the client ID, run:

```bash
jq -r .data.createApp.app.clientId app.json
```

For an app named `DX Worker`, this will print `dx-worker`. If it prints `null` instead, open the `app.json` file to see what went wrong.

Next, save the private key to its own file and delete the `app.json` file:

```bash
jq -r .data.createApp.key.privateKey app.json > worker.pem
chmod 600 worker.pem
rm app.json
```

:::warning
DX will only give you the private key this one time. Keep the `worker.pem` file as safe as you would a password.
:::

If you lose the key, you can create a new one and save it to a `worker.pem` file:

```bash
mod graphql 'mutation { generateAppKey(app: "dx-worker") { privateKey } }' | jq -r .data.generateAppKey.privateKey > worker.pem
```

### Limiting the app to some organizations

By default, your workers will claim recipe runs for every organization. If you'd like them to only handle runs for some organizations, you can name those organizations:

```bash
mod graphql 'mutation { setAppGrant(app: "dx-worker", organizations: ["ALL/Engineering/Payments"]) { grant { organizations } } }'
```

Your workers will then only claim runs on those organizations and on the organizations under them.

An organization's ID is its path from the top of your organization tree. To list the IDs of your organizations, run:

```bash
mod graphql '{ organizations { edges { node { id name } } } }'
```

## Starting a worker

On the worker's machine, you will need two files:

* The `worker.pem` file you saved earlier.
* The same `moderne-dx.jar` file that your DX runs. If you don't have a copy, you can [download it again](../getting-started/installing-moderne-dx.md#downloading-moderne-dx).

With both files in place, start the worker:

```bash
java -jar moderne-dx.jar worker --url https://acme.moderne.direct --app dx-worker --key-file worker.pem
```

Replace `https://acme.moderne.direct` with your DX's URL. Include the port if your DX's URL has one.

The worker will keep running until you stop it. It will keep its workspaces and the LSTs it downloads in the directory you started it from. To keep them somewhere else, add `--directory` followed by the path you'd like it to use.

Once a worker is running, start a recipe run from the DX UI to check that the worker picks it up.

### Adding more workers

To run more recipes at the same time, start more workers. They can all use the same app and key.

### When a worker stops in the middle of a run

If a worker stops while it's running a recipe, DX will end that run with an error two minutes later. To finish it, run the recipe again.

### Trusting a private certificate authority

If your DX uses a certificate from a [private certificate authority (CA)](./configuring-dns-for-dx.md#trusting-a-private-certificate-authority), the worker will need to trust that CA. Until it does, the worker won't be able to connect to DX, and its log will show `PKIX path building failed` errors.

To fix that, add the CA to the trust store of the Java that the worker runs on. Then restart the worker:

```bash
sudo keytool -importcert -cacerts -noprompt -alias dx-ca -file ca.pem -storepass changeit
```

Replace `ca.pem` with the path to your CA's PEM file. `changeit` is the default password for Java's trust store. If the worker runs as a service, you can restart it with `sudo systemctl restart moderne-dx-worker`.

## Running a worker as a service

On a server, you'll want the worker to keep running after you log out and to start again after a reboot. The DX JAR comes with a `worker-setup.sh` script that does this for you on Ubuntu 24.04. The script will install Java 25, the Moderne CLI, and the DX JAR. It will then run the worker as a `systemd` service named `moderne-dx-worker`.

To do that, the worker's machine will need HTTPS access to Ubuntu's package servers and to `artifacts.codegenomeproject.org`.

The script reads its settings from a JSON file:

| Setting    | What it is                                                             |
|------------|------------------------------------------------------------------------|
| `url`      | Your DX's URL, such as `https://acme.moderne.direct`.                  |
| `app`      | The client ID of the worker's app.                                     |
| `appKey`   | The app's private key. This is the contents of the `worker.pem` file.  |
| `cgpToken` | Your Code Genome Project (CGP) token. The script downloads DX with it. |

To create that file, run this command on your own machine, in the directory that holds your `worker.pem` file:

```bash
jq -n --arg url https://acme.moderne.direct --arg app dx-worker --rawfile appKey worker.pem --arg cgpToken <cgp-token> '{url: $url, app: $app, appKey: $appKey, cgpToken: $cgpToken}' > settings.json
```

Next, pull the script out of the DX JAR:

```bash
unzip moderne-dx.jar host/worker-setup.sh
```

Then copy the `settings.json` file and the `host/worker-setup.sh` file to the worker's machine. You won't need to copy the DX JAR, because the script will download it. Once both files are there, run the script as root:

```bash
sudo bash worker-setup.sh settings.json
```

The script will save the private key to `/etc/moderne-dx/worker.pem`. After it finishes, delete the `settings.json` file from both machines, since it holds the private key and your CGP token.

The worker will keep its workspaces and the LSTs it downloads in `/var/lib/moderne-dx-worker`.

To see the worker's logs, run `sudo journalctl -u moderne-dx-worker`.

## Next steps

* Learn how developers [run recipes with the CLI and share the changes](./running-moderne-dx.md#running-a-recipe-and-sharing-the-changes) when you don't need a worker.
* [Set up mass ingest](./mass-ingest.md) to keep the LSTs your workers read up to date.
