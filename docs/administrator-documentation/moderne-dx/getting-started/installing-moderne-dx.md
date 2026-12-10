---
sidebar_label: Installing Moderne DX
description: How to install and start Moderne DX on your own machine and connect the Moderne CLI to it.
---

# Installing Moderne DX

If you'd like to try Moderne DX out, the quickest way is to run it on your own machine. You won't need to set up a domain name or a certificate to do that. The Code Genome Project (CGP) will give your DX a host name under `moderne.direct` (such as `https://acme.moderne.direct:8443`) and a certificate for that host name. Browsers and the Moderne CLI will trust that certificate without any extra setup.

In this guide, we will walk you through how to download DX, configure it, start it, and connect the Moderne CLI to it. We will also cover how to build LSTs of your own repositories and how to run recipes with a worker.

Once you're ready to serve DX to your whole organization, check out our guide on [running Moderne DX for your organization](../how-to-guides/running-moderne-dx.md).

## Prerequisites

Before you begin, you will need:

* A machine running Linux or macOS on Apple silicon.
* Java 25 and the [Moderne CLI](../../../user-documentation/moderne-cli/getting-started/cli-intro.md) installed on that machine.
* A license key and a [Code Genome Project](../../../user-documentation/recipes/accessing-the-code-genome-project.md) token from Moderne.
  * This needs to be the token Moderne gave you for DX. A token from a CGP account that you signed in to with GitHub or Google won't work.
* HTTPS access from that machine to `artifacts.codegenomeproject.org` and `api.codegenomeproject.org`.

## Downloading Moderne DX

To download DX, run the following command with your CGP token:

```bash
curl -fLO -u cgp:<cgp-token> https://artifacts.codegenomeproject.org/snapshot/moderne-dx.jar
```

This URL always serves the newest snapshot build.

Once the download finishes, run `init` to create the configuration files DX needs:

```bash
java -jar moderne-dx.jar init
```

## Configuring Moderne DX

Open your `moderne.yml` file. It will contain settings like these:

```yaml title="moderne.yml"
moderne:
  license:
    key: ${MODERNE_LICENSE_KEY}
  recipe:
    marketplace:
      repositories:
        code-genome-project:
          username: cgp
          token: ${CGP_TOKEN}
        # maven:                  # or your own repository that proxies CGP
        #   - uri: https://artifactory.acme.com/artifactory/moderne-recipes
        #     username: moderne
        #     password: ${ARTIFACTORY_PASSWORD}
  dx:
    routes:
      managed:
        token: ${CGP_TOKEN}
        address: 127.0.0.1
        port: 8443
  organization:
    sources:
      http:
        - uri: https://moderne-lsts.s3.us-west-2.amazonaws.com/repos-lock.csv
          organizations: [Netflix]  # public repositories to start with
        # - uri: https://artifactory.acme.com/artifactory/moderne-ingest/repos-lock.csv
        #   username: moderne
        #   password: ${ARTIFACTORY_PASSWORD}
        #   organizations: [Payments]
```

The sections below explain which of these settings you'll need to fill in or change. The [`moderne.yml` reference doc](../references/moderne-yml-reference.md) has more details on each of these settings, along with the others DX supports.

### Your license key and CGP token

If the Moderne CLI on this machine already has your license key and CGP token, `init` will set up `moderne.yml` to read them from the CLI. In that case, you'll see values that look like `${moderne-cli:license.key}`. DX will ask the CLI for these values each time it starts.

If the CLI doesn't have one of these values, you'll need to add it to the `moderne.env` file. You'll find this file in the same folder as your `moderne.yml` file:

```bash title="moderne.env"
MODERNE_LICENSE_KEY=…
CGP_TOKEN=…
```

### How people will reach DX

DX uses your CGP token for two things: downloading recipes from CGP and getting a host name for your DX through the `managed` route.

The `managed` route controls how people reach DX. CGP will give your DX a host name based on the CGP user your token belongs to. For example, a token for the user `acme` will give DX the host name `acme.moderne.direct`. People will then be able to reach DX through these four host names:

| Host name                    | What you'll find there      |
|------------------------------|-----------------------------|
| `acme.moderne.direct`        | The UI                      |
| `api.acme.moderne.direct`    | The API                     |
| `login.acme.moderne.direct`  | The sign-in page (Keycloak) |
| `status.acme.moderne.direct` | The status page             |

The first time DX starts, it will ask CGP for its host name and a certificate. DX will keep both in its permanent directory, and it will renew the certificate before it expires. The certificate's private key never leaves your machine.

:::info
CGP gets that certificate from [Let's Encrypt](https://letsencrypt.org/) (a free certificate authority that browsers and most tools already trust).
:::

### Configuring the managed route

You can control the managed route with three settings in your `moderne.yml` file:

* `token` is your CGP token. You'll need to set it before you start DX for the first time.
* `address` is the IP address the four host names will resolve to.
  * `init` sets this to `127.0.0.1`. If you leave it as that, the host names will only work on the machine running DX. This is what you want if you are trying DX out on a laptop.
  * If you leave the `address` field out, DX will use the machine's own network address. Other people on your network will then be able to reach DX. You can run `doctor` to see the address DX picked.
* `port` is the port DX will listen on. The default is `443`, but `init` sets it to `8443`.

### Which repositories DX will show

When you first start DX, it will show a set of public open-source repositories that Moderne has already built LSTs for. That gives you something to try DX out with before you add your own.

You have two ways to have DX show your own repositories instead:

* You can point DX at the `repos-lock.csv` file that your [mass ingest](../how-to-guides/mass-ingest-dx.md) publishes.
* You can have DX build the LSTs itself with its optional ingest service. You won't need a mass ingest pipeline or an artifact repository for this.

### Building LSTs with the ingest service

The ingest service reads a `repos.csv` file that lists your repositories. For each one, it will clone the repository, build its Lossless Semantic Tree (LST), and serve the LST from DX. The service only runs when your `moderne.yml` file names a `repos.csv` file.

Before you turn it on, you will need:

* A `repos.csv` file that lists the repositories to build. The [repository fetcher scripts](https://github.com/moderneinc/repository-fetchers) can create one from GitHub, GitLab, Bitbucket, or Azure DevOps. The [repos.csv reference](../../../user-documentation/moderne-cli/references/repos-csv.md) describes every column if you'd like to write it by hand.
* Git access from this machine to those repositories. The service clones them with Git, as the user that runs DX. It uses the same credentials that `git clone` uses for that user, such as a `~/.git-credentials` file or an SSH key.
* The build tools your repositories need, such as the JDK versions your Java projects build with.

Once you have the file, open your `moderne.yml` file. Delete the whole `organization` section, and add a `build` section that points at your `repos.csv` file:

```yaml title="moderne.yml"
moderne:
  build:
    repos-csv: /Users/you/moderne/repos.csv
```

You'll need to use the full path to the file (a path that starts with `~` won't work). If you keep the `organization` section, DX will show the sample repositories next to your own.

:::tip
If you haven't run `init` yet, you can run `java -jar moderne-dx.jar init --repos-csv /Users/you/moderne/repos.csv` instead. That will write a `moderne.yml` file with the `build` section in place of the `organization` section.
:::

When DX starts, the ingest service will build every repository in the list. Each repository will show up in DX a few minutes after its LST is built. After that first run, the service will run again each night at 2:00 AM, in the machine's time zone. It will only rebuild the repositories that have changed.

The service keeps the LSTs in the `lsts` folder of DX's permanent directory. The [`moderne.yml` reference doc](../references/moderne-yml-reference.md#ingest-service) lists the settings that change the schedule and where the files go.

Once you've [connected the CLI](#connecting-the-cli) as an administrator, you can start a run at any time, or check on the current one:

```bash
mod graphql 'mutation { startIngest { id state } }'
mod graphql '{ ingest { state total succeeded failed skipped } }'
```

### The first user

The first time DX starts, it will create the user you'll sign in as. By default, that user is `admin` with the password `moderne1001`. If you'd like to use a different name or password, add them to your `moderne.env` file before you start DX for the first time:

```bash title="moderne.env"
KEYCLOAK_USERNAME=…
KEYCLOAK_PASSWORD=…
```

Keep in mind that these only apply the first time DX starts. After that, you'll need to change the password in Keycloak instead.

## Starting Moderne DX

Before you start DX, you'll want to run `doctor`. It will check that DX has what it needs to start. If everything looks good, you can then start DX:

```bash
java -jar moderne-dx.jar doctor
java -jar moderne-dx.jar start
```

:::note
If `doctor` says the host names don't resolve, there are two likely reasons:

* CGP only just gave your DX its host names. It can take up to 15 minutes for them to resolve everywhere, so wait a few minutes and run `doctor` again.
* Your network's DNS server won't pass on answers that point at a private address like `127.0.0.1`. This is likely the reason if the host names still don't resolve after 15 minutes. To fix it, you'll need to add the line that `doctor` prints to your `/etc/hosts` file.
:::

The first start will take longer than later ones, because DX's services need to download the Moderne CLI they run. Once DX is up, `start` will print where to sign in:

```text
Up. Sign in at https://acme.moderne.direct:8443 as admin with the password moderne1001
```

Open that URL and sign in.

### Loading recipes

When you first sign in, the recipe marketplace will be empty. To fill it, you'll need to load recipes from the **Deploy** page:

1. Click **Deploy** in the left sidebar.
2. Click **Load recipes**.

   <figure>
     ![The Deploy page before any recipes are installed, with a Load recipes button in the middle of the page](./assets/dx-deploy-load-recipes.png)
     <figcaption>_The Deploy page before any recipes are installed._</figcaption>
   </figure>

DX will then download and install each recipe bundle, one after another. This will take about 10 minutes. Once the bundles show a status of `Finished`, you'll find their recipes in the **Marketplace**.

## Connecting the CLI

To connect the Moderne CLI to DX, point it at DX's URL and then sign in:

```bash
mod config moderne edit https://acme.moderne.direct:8443
mod login
```

You won't need to do anything to make the CLI trust DX's certificate. It already trusts certificates from Let's Encrypt.

## Running recipes with a worker

DX doesn't run recipes by itself. To run a recipe from the DX UI, you will need at least one worker. A worker is a process that asks DX for recipe runs, runs each one with the Moderne CLI, and sends the results back to DX.

When you're trying DX out, you can run a worker on the same machine as DX. The worker will need the Moderne CLI 4.14.0 or later on the `PATH`. You will also need [`jq`](https://jqlang.org/) to run the commands below.

### Creating the worker's app

A worker signs in to DX as a Moderne App, which is an account for machines that uses a private key instead of a password. Only an administrator can create one.

To create the app, run this command while the CLI is signed in to DX as the [first user](#the-first-user):

```bash
mod graphql 'mutation { createApp(name: "DX Worker", scopes: ["recipe:worker", "changeset:read"]) { app { clientId } key { privateKey } } }' > app.json
```

The `recipe:worker` scope lets the app claim recipe runs and send back their results. The `changeset:read` scope lets it download the LSTs that a run reads.

Next, print the app's client ID:

```bash
jq -r .data.createApp.app.clientId app.json
```

This will print `dx-worker`. If it prints `null` instead, open the `app.json` file to see what went wrong.

Then save the private key to its own file, and delete the `app.json` file:

```bash
jq -r .data.createApp.key.privateKey app.json > worker.pem
chmod 600 worker.pem
rm app.json
```

:::warning
DX will only give you the private key this one time. Keep the `worker.pem` file as safe as you would a password.
:::

### Starting the worker

Start the worker with the same `moderne-dx.jar` file that runs DX. You should start it in its own terminal, since it keeps running until you stop it:

```bash
java -jar moderne-dx.jar worker --url https://acme.moderne.direct:8443 --app dx-worker --key-file worker.pem --directory ~/moderne/worker
```

Replace `https://acme.moderne.direct:8443` with the URL that `start` printed. The worker will keep its workspaces and the LSTs it downloads in the folder that `--directory` names.

To check that the worker is set up, start a recipe from the **Marketplace** in the DX UI. The worker will pick up the run, and its results will show up in DX.

To run workers on other machines, run them as a service, or limit them to some organizations, check out our [self-hosted workers guide](../how-to-guides/self-hosted-workers-dx.md).

## Next steps

* [Serve DX to your organization](../how-to-guides/running-moderne-dx.md#serving-dx-to-your-organization).
* [Serve DX under your own host name](../how-to-guides/configuring-dns-for-dx.md#choosing-a-route), with your own certificate or behind a load balancer.
* [Connect your identity provider](../how-to-guides/running-moderne-dx.md#connecting-your-identity-provider).
* [Show each user only the repositories they can read](../how-to-guides/repository-access-control.md).
* [Connect your developers](../how-to-guides/running-moderne-dx.md#connecting-your-developers).
* [Upgrade](../how-to-guides/running-moderne-dx.md#upgrading) and [back up](../how-to-guides/running-moderne-dx.md#backing-up) DX.
* [Troubleshoot DX](../how-to-guides/running-moderne-dx.md#troubleshooting).
