---
title: Accessing the Code Genome Project
sidebar_label: Accessing the Code Genome Project
description: How to obtain Code Genome Project credentials and mirror its Maven, npm, PyPI, NuGet, and Go repositories in your artifact repository.
---

{/*
Interim page: this pulls the admin-facing essentials for enabling Code Genome Project access so
customer admins are unblocked now. Move or supersede it once the canonical Code Genome Project
documentation is published.
*/}

# Accessing the Code Genome Project

The Moderne CLI and recipe artifacts are hosted in the Code Genome Project. Java recipes and the CLI live in its Maven repository at `https://artifacts.codegenomeproject.org/maven`. Recipes for other languages live in its npm, PyPI, NuGet, and Go repositories.

The recommended setup is to mirror each repository you need in your own artifact repository. The CLI and recipes then resolve through your internal repository exactly as before. If you don't run an internal mirror, you can also point the CLI or a build directly at a repository with your credentials.

This guide covers what the repositories host, how you get credentials, and how to onboard each one as a remote repository.

## Why now

The Code Genome Project is launching now because the way OpenRewrite's recipes have been distributed is changing. Those recipes have historically been published to the Central Repository (Maven Central), operated by Sonatype. Sonatype is introducing limits on public publishing, including a cap on the number of releases per month and a size cap per release.

Those limits do not fit how OpenRewrite is built and shipped:

* A single release of OpenRewrite's primary repository exceeds both the release-count and size limits on its own.
* OpenRewrite releases frequently, often several times per week.

Aside from publishing limits, there are also rate limits that have negatively impacted us. When trying to build and release OpenRewrite, we often will see [HTTP 429 responses](https://central.sonatype.org/faq/429-error/) as we attempt to resolve artifacts across numerous repositories. This holds up our release train and makes it take longer to get updates out.

Rather than let another party's constraints dictate how these tools reach you, Moderne now hosts OpenRewrite's recipes and the Moderne CLI in the Code Genome Project.

## What the repositories host

The Code Genome Project has one repository per package ecosystem. Each one serves only the packages Moderne publishes there. A request for any other package, such as `lodash` from npm or `requests` from PyPI, returns a `404 Not Found`.

| Ecosystem | URL to configure | Packages it serves |
|-----------|------------------|--------------------|
| Maven | `https://artifacts.codegenomeproject.org/maven` | Group IDs under `org.openrewrite` and `io.moderne` |
| npm | `https://artifacts.codegenomeproject.org/npm/` | Packages in the `@openrewrite` and `@moderneinc` scopes |
| PyPI | `https://artifacts.codegenomeproject.org/pypi/simple/` | Projects named `openrewrite`, `moderne`, or starting with `openrewrite-` or `moderne-` |
| NuGet | `https://artifacts.codegenomeproject.org/nuget/v3/index.json` | Package IDs named `OpenRewrite` or `Moderne`, or starting with `OpenRewrite.` or `Moderne.` |
| Go | `https://artifacts.codegenomeproject.org/go/` | Modules under `github.com/moderneinc` |

:::note
The Go repository is live but does not hold any modules yet. You can set it up now, and it will serve Moderne's Go modules once they are published.
:::

Access to each kind of content depends on your entitlement:

* **OpenRewrite open-source recipes** ([Apache 2.0](https://docs.openrewrite.org/licensing/openrewrite-licensing)), the **Moderne CLI**, and the **Moderne Connector**: available to any authenticated user.
* **[Moderne Source Available License (MSAL)](../../licensing/moderne-source-available-license.md) recipes**: available to customers only.
* **[Moderne proprietary](../../licensing/overview.md) recipes**: available to customers only.

Your entitlement is checked on every request, so access that Moderne grants or revokes takes effect on your next download without needing a new credential.

## Getting credentials

If you're a Moderne customer, you'll receive the following directly from Moderne:

* A **username**.
* A **password**.
* A **download token** to get started immediately.

These credentials carry your customer entitlement, so they can pull MSAL and proprietary recipes in addition to the open-source recipes and the CLI. Use the credentials Moderne provides rather than creating your own account, because the entitlement is attached to the Moderne-provided identity.

## Onboarding the repositories in Artifactory or Nexus

You will need to add one remote (proxy) repository for each ecosystem you use. Every remote repository uses the same Code Genome Project credentials. Authenticate with HTTP Basic auth, using the token as the password and your Moderne-provided username as the username.

A token will only work with the username it was issued to. If you generated the token yourself, that username is the email address you signed in with. Every token will also work with the shared username `cgp`. Any other username will return a `401 Unauthorized`, even when the token is valid.

Each Code Genome Project repository serves only Moderne's packages. You should add it to a virtual (group) repository together with your internal repositories and the public registry for that ecosystem. Place it **below your internal repositories and above the public registry**:

* If it sits above your internal repositories, every internal package first gets a `404` from the Code Genome Project, which adds latency.
* If it sits below the public registry, you may get an older release from the public registry instead of the latest one in the Code Genome Project.

:::info
Use each repository URL exactly as shown. Do not append a storage prefix such as `/oss`. The gateway adds the correct prefix for you, and an extra one causes the request to be rejected.
:::

### Maven

Create a Maven remote repository with the URL `https://artifacts.codegenomeproject.org/maven`.

![Artifactory new remote repository form with the repository key set to code-genome-project, the URL set to the Code Genome Project Maven repository, and a username and access token filled in](./assets/artifactory-remote-repository.png)

Once the remote repository is in place, your developers install and run the CLI and recipes through your internal repository exactly as before, with no per-developer changes. Gradle builds that apply OpenRewrite plugins also need the mirror wherever their plugins resolve from, typically `pluginManagement` in `settings.gradle(.kts)`, since those plugins are distributed through the Code Genome Project. To have the CLI download its own releases through the mirror too, see [air-gapped or restricted environments](../moderne-cli/how-to-guides/cli-wrapper.md#air-gapped-or-restricted-environments).

### npm

Create an npm remote repository with the URL `https://artifacts.codegenomeproject.org/npm`.

The npm repository serves only the `@openrewrite` and `@moderneinc` scopes. You can route both whole scopes through it. Some `@moderneinc` packages, such as `@moderneinc/design-system-tokens`, are published only to the public npm registry, and the Code Genome Project fetches those from the public registry for you.

To check the remote repository, request a package through your repository manager:

```bash
curl -u USERNAME:PASSWORD https://YOUR_ARTIFACTORY_HOST/artifactory/api/npm/YOUR_REPOSITORY_KEY/@openrewrite%2frewrite
```

A `200` response with a JSON body that lists the package's versions means the remote repository works.

### PyPI

Create a PyPI remote repository. The fields you will need to set depend on your repository manager:

* In Artifactory, set both the **URL** and the **Registry URL** to `https://artifacts.codegenomeproject.org/pypi`. Leave the **Registry Suffix** as `simple`.
* In Nexus, set the **Remote storage** URL to `https://artifacts.codegenomeproject.org/pypi/`.

To check the remote repository, request a project page through your repository manager:

```bash
curl -u USERNAME:PASSWORD https://YOUR_ARTIFACTORY_HOST/artifactory/api/pypi/YOUR_REPOSITORY_KEY/simple/openrewrite/
```

A `200` response with an HTML page that links to `openrewrite` wheels means the remote repository works.

### NuGet

Create a NuGet remote repository that uses the NuGet v3 protocol. The fields you will need to set depend on your repository manager:

* In Artifactory, set the **URL** to `https://artifacts.codegenomeproject.org/nuget`. Turn on **NuGet V3 Protocol** and set the **V3 Feed URL** to `https://artifacts.codegenomeproject.org/nuget/v3/index.json`.
* In Nexus, choose **NuGet V3** as the **Protocol version** and set the **Remote storage** URL to `https://artifacts.codegenomeproject.org/nuget/v3/index.json`.

To check the remote repository, add an OpenRewrite package to a test project from it. `OpenRewrite.CSharp` targets .NET 10, so the test project will need to target .NET 10 too:

```bash
dotnet add package OpenRewrite.CSharp --source YOUR_NUGET_SOURCE_URL
```

The command succeeds when the remote repository works. The Code Genome Project does not support NuGet's package search, so `dotnet package search` and the search box in Visual Studio will not find its packages.

### Go

Create a Go remote repository with the URL `https://artifacts.codegenomeproject.org/go`.

Moderne's Go modules live under `github.com/moderneinc`, and the public Go checksum database cannot check them. You will need to tell the Go toolchain to skip the checksum database for those modules, while still downloading them through your proxy:

```bash
go env -w GONOSUMDB=github.com/moderneinc/*
```

Do not add `github.com/moderneinc/*` to `GOPRIVATE`. Go downloads a `GOPRIVATE` module straight from its source repository and never asks your proxy for it.

### The connection test returns a 404

Artifactory's **Test** button, and the equivalent check in Nexus, requests the repository root, such as `https://artifacts.codegenomeproject.org/maven/`. The Code Genome Project answers a directory request from a build tool with a `404 Not Found`, because directory listings are not part of the Maven, npm, PyPI, NuGet, or Go protocols. A browser asks for HTML at that same URL and gets a browsable index, but a repository manager does not, so it reports `Connection failed: Target remote URL returned error 404: Not Found`.

![Artifactory error banner reading Connection failed: Target remote URL returned error 404: Not Found](./assets/artifactory-test-404.png)

:::info
This 404 is expected, and it does not mean the remote repository is misconfigured. Save the repository and verify it by requesting a real package through it.
:::

### Verifying the remote repository

Request an artifact that the Code Genome Project hosts, through your own repository manager. For Maven, request this URL:

```
https://YOUR_ARTIFACTORY_HOST/artifactory/YOUR_REPOSITORY_KEY/org/openrewrite/rewrite-core/maven-metadata.xml
```

Replace `YOUR_ARTIFACTORY_HOST` with your host and `YOUR_REPOSITORY_KEY` with the repository key you chose. A `200` response whose body is `<metadata>` XML means the proxy and the credentials are both working. The npm and PyPI sections above have the matching checks for those repositories.

If that request fails, check the Code Genome Project directly to find out which side is at fault. Each of these requests should return a `200` or a `302`:

```bash
curl -u USERNAME:TOKEN https://artifacts.codegenomeproject.org/maven/org/openrewrite/rewrite-core/maven-metadata.xml
curl -u USERNAME:TOKEN https://artifacts.codegenomeproject.org/npm/@openrewrite%2frewrite
curl -u USERNAME:TOKEN https://artifacts.codegenomeproject.org/pypi/simple/openrewrite/
curl -u USERNAME:TOKEN https://artifacts.codegenomeproject.org/nuget/v3/flatcontainer/openrewrite.csharp/index.json
```

A `302` redirect to a signed CloudFront URL is success, since artifact bytes are served from the CDN rather than the gateway. Add `-L` to follow the redirect and see the file itself. If a direct request succeeds but the one through your repository manager fails, the credentials stored on the remote repository are the problem.

## Pointing the CLI or a build directly at a repository

If you don't run an internal mirror, you can point the Moderne CLI or your build directly at a repository, authenticating with your token.

For the **Moderne CLI**, add it as a recipe artifact repository. See [pointing the CLI at the Code Genome Project for recipes](../moderne-cli/getting-started/cli-internal-tools.md#pointing-the-cli-at-the-code-genome-project-for-recipes).

For a **Maven build**, put your credentials (the token is the password) in `settings.xml`:

```xml
<settings>
  <servers>
    <server>
      <id>codegenome</id>
      <username>USERNAME</username>
      <password>TOKEN</password>
    </server>
  </servers>
</settings>
```

and declare the repository in `pom.xml`:

```xml
<repositories>
  <repository>
    <id>codegenome</id>
    <url>https://artifacts.codegenomeproject.org/maven</url>
  </repository>
</repositories>
```

For a **Gradle build**, put your credentials (the token is the password) in `~/.gradle/gradle.properties`:

```properties
codegenomeUsername=USERNAME
codegenomePassword=TOKEN
```

and add the repository to your `build.gradle.kts`:

```kotlin
repositories {
    maven {
        url = uri("https://artifacts.codegenomeproject.org/maven")
        credentials {
            username = providers.gradleProperty("codegenomeUsername").get()
            password = providers.gradleProperty("codegenomePassword").get()
        }
    }
}
```

Gradle plugins are resolved separately, from `pluginManagement` in `settings.gradle.kts`, before any project is evaluated. The `org.openrewrite.rewrite` plugin and the `org.openrewrite.build.*` plugins are distributed through the Code Genome Project, so declare it there too when your build applies them:

```kotlin title="settings.gradle.kts"
pluginManagement {
    repositories {
        maven {
            url = uri("https://artifacts.codegenomeproject.org/maven")
            credentials {
                username = providers.gradleProperty("codegenomeUsername").get()
                password = providers.gradleProperty("codegenomePassword").get()
            }
        }
        gradlePluginPortal()
    }
}
```

For **npm**, send the `@openrewrite` and `@moderneinc` scopes to the Code Genome Project in your `.npmrc` file. Every other package keeps coming from your default registry. The token goes in `_authToken`, with no username:

```properties title=".npmrc"
@openrewrite:registry=https://artifacts.codegenomeproject.org/npm/
@moderneinc:registry=https://artifacts.codegenomeproject.org/npm/
//artifacts.codegenomeproject.org/npm/:_authToken=${CODEGENOME_TOKEN}
```

For **pip**, add the repository as an extra index, with your username and token in the URL:

```bash
pip install openrewrite \
  --extra-index-url "https://USERNAME:TOKEN@artifacts.codegenomeproject.org/pypi/simple/"
```

You can set the same URL in the `PIP_EXTRA_INDEX_URL` environment variable instead. If your username is an email address, write its `@` as `%40` in the URL. Tools such as uv and Poetry take the same index URL.

For **NuGet**, add the repository as a package source in your `nuget.config` file:

```xml title="nuget.config"
<configuration>
  <packageSources>
    <add key="codegenome" value="https://artifacts.codegenomeproject.org/nuget/v3/index.json" />
  </packageSources>
  <packageSourceCredentials>
    <codegenome>
      <add key="Username" value="USERNAME" />
      <add key="ClearTextPassword" value="TOKEN" />
    </codegenome>
  </packageSourceCredentials>
</configuration>
```

Keep `nuget.org` as a source too, since the Code Genome Project serves only OpenRewrite and Moderne packages.

For **Go**, put the Code Genome Project first in `GOPROXY`, with your username and token in the URL. Go moves on to the next proxy when the Code Genome Project does not have a module. As with your own proxy, skip the checksum database for Moderne's modules:

```bash
go env -w GOPROXY="https://USERNAME:TOKEN@artifacts.codegenomeproject.org/go,https://proxy.golang.org,direct"
go env -w GONOSUMDB="github.com/moderneinc/*"
```

If your username is an email address, write its `@` as `%40` in the URL.

## Troubleshooting

* **`404 Not Found` from a connection test**: expected. See [The connection test returns a 404](#the-connection-test-returns-a-404).
* **`401 Unauthorized`**: your request had no credentials, the token is invalid or revoked, or the username does not match the token. Confirm your mirror is sending the token with your Moderne-provided username. If you are not sure which username the token was issued to, try `cgp`. Generate a new token if the request still fails.
* **`403 Forbidden`**: your request is authenticated, but your identity is not entitled to that artifact. Open-source recipes and the CLI are available to any authenticated user. MSAL and proprietary recipes require a customer entitlement. Confirm your mirror is configured with your Moderne-provided credentials rather than a personal account.
