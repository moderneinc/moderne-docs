---
title: Using backpatches in your builds
sidebar_label: Using backpatches
description: How to find, apply, check, and upgrade a backpatch in a Maven or Gradle build.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# Using backpatches in your builds

A scanner can report a Common Vulnerabilities and Exposures (CVE) entry in a library version that no longer gets fixes. The upstream fix then only exists in a newer release, and moving to that release may mean a migration you can't do today.

A **backpatch** closes that gap. It is the version you already use, with the upstream fix added. The upstream release it starts from is called the **baseline**. Moderne publishes backpatches through the Backpatch Alliance, and every Moderne customer can download them from the Code Genome Project.

In this guide, we will walk you through how to find a backpatch, add it to your build, check that your build uses it, and upgrade it later. The Code Genome Project serves backpatches for Maven and Gradle only for now.

## Before you begin

You will need:

* The Code Genome Project credentials that Moderne issued to you. An account you created yourself can't download every backpatch.
* A build that resolves from the Code Genome Project, either through your own artifact repository or directly.

You can set up both by following [Accessing the Code Genome Project](./accessing-the-code-genome-project.md). You don't need another account or another repository for backpatches.

## Finding a backpatch

The Backpatch Alliance website lists every backpatch. You don't need to log in to use it.

If you have a scan report, start with the [advisor](https://backpatch.moderne.io/advisor/):

1. Scan your application with Grype or Trivy, and save the report as JSON.
2. Drop the report into the advisor. Your files are read in your browser and never leave your machine.
3. Add your Software Bill of Materials (SBOM) if you have one. The advisor uses it to pick the Bill of Materials (BOM) that fits your application. A BOM sets the versions of a group of libraries.

The advisor then shows the changes to make and the findings that are left. You can copy a summary for a ticket.

Without an SBOM, the advisor may suggest a newer Spring Boot BOM. If your application doesn't use Spring Boot, choose the option next to `Not using Spring Boot?`.

If you already know what you are looking for, you can look it up instead:

* The [search](https://backpatch.moderne.io/search/) finds backpatches by library, version, or CVE.
* The [list of fixes](https://backpatch.moderne.io/fixes/) has a page for each CVE, such as [CVE-2026-113602](https://backpatch.moderne.io/fixes/CVE-2026-113602/).
* The [list of artifacts](https://backpatch.moderne.io/artifacts/) has a page for each group of libraries that is released together, such as [Spring Boot 2.7](https://backpatch.moderne.io/artifacts/spring-boot-2.7/).

You can recognize a backpatch by its version. The backpatch of `2.6.0` is `2.6.0.1-backpatch-00001`. The number at the end goes up with each new backpatch of the same baseline.

:::info
Take the version from these pages, but skip their repository setup. That setup is for accounts on the Backpatch Alliance's own repository. You should keep using the Code Genome Project and your Moderne credentials.
:::

### Reading the notes of a backpatch

A fix can change how a library behaves, just as the upstream fix does. If a change can break your application, the fix has a note that says who is affected and what to do. Read the notes before you add a backpatch:

* The page of a fix shows its note above the snippet.
* The page of a group of libraries, such as [Spring Boot 2.7](https://backpatch.moderne.io/artifacts/spring-boot-2.7/), lists the notes of all its fixes.
* The advisor lists the notes for the libraries in your SBOM.

A fix without a note has no known change to look out for.

## Applying a backpatch to one library

If Spring Boot sets the version of your library, [move Spring Boot to its backpatch](#applying-backpatches-to-spring-boot) instead. Its BOM brings the backpatches of the libraries it manages.

The example below moves `json-smart` from `2.5.2` to its backpatch. It works when another library brings in `json-smart`, so your build doesn't need to declare it.

If your build declares the library itself, change that version too.

Some libraries are released as a group at one version, such as the Jetty libraries. You will need to add an entry for each library of the group that your build uses. Otherwise, part of the group stays on the vulnerable version.

<Tabs groupId="projectType">
<TabItem value="maven" label="Maven">

Add the backpatch to `<dependencyManagement>` in your `pom.xml` file. If your build has more than one module, add it to the parent `pom.xml` file so that every module gets it.

```xml title="pom.xml"
<dependencyManagement>
  <dependencies>
    <dependency>
      <groupId>net.minidev</groupId>
      <artifactId>json-smart</artifactId>
      <version>2.5.2.1-backpatch-00001</version>
    </dependency>
  </dependencies>
</dependencyManagement>
```

</TabItem>
<TabItem value="gradle" label="Gradle">

If your build uses the `io.spring.dependency-management` plugin, [set the version in that plugin](#gradle-builds-with-the-spring-dependency-management-plugin) instead of following these steps.

If your build has a version catalog, add the backpatch to it:

```toml title="gradle/libs.versions.toml"
[versions]
json-smart = "2.5.2.1-backpatch-00001"

[libraries]
json-smart = { module = "net.minidev:json-smart", version.ref = "json-smart" }
```

Then add a constraint that uses the catalog entry. You will need both, because a catalog entry alone doesn't change a library that another library brings in.

```kotlin title="build.gradle.kts"
dependencies {
    constraints {
        implementation(libs.json.smart)
    }
}
```

If your build has no version catalog, put the version in the constraint:

```kotlin title="build.gradle.kts"
dependencies {
    constraints {
        implementation("net.minidev:json-smart:2.5.2.1-backpatch-00001")
    }
}
```

If the version you replace ends in a word or a date, such as `5.6.15.Final`, Gradle can keep that version. This can happen even if you also change the version in your own declaration. You will need to [make the version strict](#fixing-versions-that-gradle-skips).

If your build has more than one project, add the constraint to each project that uses the library. A constraint on `implementation` also doesn't reach separate classpaths, such as `annotationProcessor`. Add one there if the library is on that classpath.

</TabItem>
</Tabs>

### Gradle builds with the Spring dependency management plugin

The `io.spring.dependency-management` plugin overrides constraints, including strict ones, for each library that its BOM manages. Set the version in the plugin:

```kotlin title="build.gradle.kts"
dependencyManagement {
    dependencies {
        dependency("net.minidev:json-smart:2.5.2.1-backpatch-00001")
    }
}
```

This also works for versions that end in a word or a date. If your build declares the library with its own version, change that version too, because it overrides the plugin.

## Applying backpatches to Spring Boot

Spring Boot's BOM sets the versions of Spring Framework, Jackson, and many other libraries. When you move to the backpatched BOM, those libraries move with it.

The examples below move Spring Boot `2.7.18` to its backpatch. Look up the newest version in the [list of artifacts](https://backpatch.moderne.io/artifacts/) before you copy them.

:::warning
Your build can set other versions next to the BOM and stay vulnerable. Remove these versions, or move them to a fixed one:

* The version of the Spring Boot Maven or Gradle plugin. The plugin adds its own code to your jar, and [checking the result](#checking-the-result) doesn't show it. Use the same backpatch as the BOM.
* Version properties, such as `jackson-bom.version`, in a build that inherits the Spring Boot parent or uses the `io.spring.dependency-management` plugin.
* Versions that you set on a single library.
:::

<Tabs groupId="projectType">
<TabItem value="maven" label="Maven">

If your build inherits from `spring-boot-starter-parent`, change the version of the parent:

```xml title="pom.xml"
<parent>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-parent</artifactId>
  <version>2.7.18.1-backpatch-00207</version>
  <relativePath/>
</parent>
```

If your build imports the BOM instead, change the version of the import:

```xml title="pom.xml"
<dependencyManagement>
  <dependencies>
    <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-dependencies</artifactId>
      <version>2.7.18.1-backpatch-00207</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>
  </dependencies>
</dependencyManagement>
```

If you import another BOM as well, such as Jackson's, it can override Spring Boot's:

* A BOM that you import can win over the parent.
* If you import both BOMs, the first one wins.

Only let the other BOM win if its version is fixed.

The parent also moves `spring-boot-maven-plugin` to the backpatch. If you import the BOM, change the version of that plugin yourself.

If your build resolves directly from the Code Genome Project, you will need to declare the repository for plugins too:

```xml title="pom.xml"
<pluginRepositories>
  <pluginRepository>
    <id>codegenome</id>
    <url>https://artifacts.codegenomeproject.org/maven</url>
  </pluginRepository>
</pluginRepositories>
```

</TabItem>
<TabItem value="gradle" label="Gradle">

If your build imports the BOM with `mavenBom`, change its version:

```kotlin title="build.gradle.kts"
dependencyManagement {
    imports {
        mavenBom("org.springframework.boot:spring-boot-dependencies:2.7.18.1-backpatch-00207")
    }
}
```

If you import more than one BOM this way, the last one that names a library wins. Put the Spring Boot BOM last, unless the other BOM has a newer fix.

If your build uses a Gradle platform, change the version of the platform:

```kotlin title="build.gradle.kts"
dependencies {
    implementation(platform("org.springframework.boot:spring-boot-dependencies:2.7.18.1-backpatch-00207"))
}
```

If your build applies the `org.springframework.boot` plugin, change the version of the plugin too. In a build without a `mavenBom` or `platform` line, the plugin also sets the version of the BOM.

Gradle must be able to find the plugin in the Code Genome Project. Add the repository to `pluginManagement` as shown in [Accessing the Code Genome Project](./accessing-the-code-genome-project.md#point-the-cli-or-a-build-directly-at-the-repository).

:::warning
A platform leaves some libraries on their vulnerable version, such as Hibernate in Spring Boot 2.7.18. This includes `platform(SpringBootPlugin.BOM_COORDINATES)`. You will also need to [fix the versions that Gradle skips](#fixing-versions-that-gradle-skips).
:::

</TabItem>
</Tabs>

## Fixing versions that Gradle skips

Gradle can keep the vulnerable version of a library even after you add its backpatch. For example, it picks Hibernate `5.6.15.Final` over `5.6.15.Final-backpatch-00002`. The build passes and shows no error.

This happens when the version of the baseline ends in a word or a date, such as `.Final`, `.RELEASE`, `-jre`, or `.v20250814`. Gradle treats the backpatch of such a version as older than the baseline. Maven builds are not affected, and neither are Gradle builds where the `io.spring.dependency-management` plugin sets the version to the backpatch.

To fix it, add a constraint with a strict version. If your build uses the `io.spring.dependency-management` plugin without the backpatched BOM, [set the version in that plugin](#gradle-builds-with-the-spring-dependency-management-plugin) instead. If your build has a version catalog, set it there:

```toml title="gradle/libs.versions.toml"
[versions]
hibernate = { strictly = "5.6.15.Final-backpatch-00002" }

[libraries]
hibernate-core = { module = "org.hibernate:hibernate-core", version.ref = "hibernate" }
```

```kotlin title="build.gradle.kts"
dependencies {
    constraints {
        implementation(libs.hibernate.core)
    }
}
```

If your build has no version catalog, set it in the constraint:

```kotlin title="build.gradle.kts"
dependencies {
    constraints {
        implementation("org.hibernate:hibernate-core") {
            version { strictly("5.6.15.Final-backpatch-00002") }
        }
    }
}
```

A constraint covers one library, so add one for each affected library in your build. With the Spring Boot 2.7.18 platform, check Hibernate, Jetty, Thymeleaf, and Undertow.

A strict version can affect the rest of your build in two ways:

* If your build declares the baseline itself, change that version too. Otherwise, Gradle fails because the two versions conflict.
* A strict version also holds back a newer version that another library asks for. Remove the constraint when you upgrade.

:::warning
Don't use `enforcedPlatform` to fix this. It also downgrades newer versions that your build asked for. With the Spring Boot 2.7.18 backpatch, it moves Jackson `2.15.4` back to a backpatch of `2.13.5`.
:::

## Checking the result

You should always check which version your build resolves. If the library belongs to a group, check every library in it.

<Tabs groupId="projectType">
<TabItem value="maven" label="Maven">

```bash
mvn dependency:tree -Dincludes=net.minidev:json-smart
```

The output should show the backpatch:

```text
\- com.nimbusds:oauth2-oidc-sdk:jar:11.23.1:compile
   \- net.minidev:json-smart:jar:2.5.2.1-backpatch-00001:compile
```

To check a whole group, leave out the library name, as in `-Dincludes=org.eclipse.jetty`.

</TabItem>
<TabItem value="gradle" label="Gradle">

```bash
./gradlew dependencyInsight --dependency json-smart --configuration runtimeClasspath
```

The output should show that the baseline was replaced by the backpatch:

```text
net.minidev:json-smart:2.5.2 -> 2.5.2.1-backpatch-00001
\--- com.nimbusds:oauth2-oidc-sdk:11.23.1
     \--- runtimeClasspath
```

If your build has more than one project, run the task for each one, as in `./gradlew :app:dependencyInsight`. Use `--configuration` to check other classpaths, such as `annotationProcessor`.

</TabItem>
</Tabs>

If your build resolves to the baseline or another version, it can still be vulnerable. In Gradle, look at the version after the arrow. Check these causes:

* Another place in your build sets the version, such as a version property, a second BOM, another module, or a library that asks for a newer version.
* In Gradle, the version is one that [Gradle skips](#fixing-versions-that-gradle-skips).
* In Gradle, the [`io.spring.dependency-management` plugin](#gradle-builds-with-the-spring-dependency-management-plugin) overrides your constraint.

## Clearing the finding in your scanner

Scanners go by version number, so yours may still report the CVE after you add the backpatch. The Backpatch Alliance publishes feeds that tell your scanner which CVEs each backpatch fixes. Follow the [feed setup for your scanner](https://backpatch.moderne.io/feeds/) to use them with Grype, Trivy, JFrog Xray, Sonatype, or Dependency-Track.

Moderne's [Find and fix vulnerable dependencies](https://codegenomeproject.org/recipes/org.openrewrite.java.dependencies.DependencyVulnerabilityCheck) recipe also goes by version number. It can still list a CVE that your backpatch fixes.

## Upgrading later

A library can get more than one backpatch over time. To take a newer one:

1. [Find the new version](#finding-a-backpatch) and [read its notes](#reading-the-notes-of-a-backpatch).
2. Raise the version in your build, for example from `-backpatch-00001` to `-backpatch-00002`.
3. Run your tests, and [check the result](#checking-the-result) again.

A backpatch gives you time, but it doesn't replace an upgrade. You should move to a supported upstream release when you can, and then remove the backpatch from your build.

## Using version ranges

A build with a version range, such as `[2.5,2.6)` or Gradle's `2.7.+`, can pick up a backpatch without any change from you. This happens when the backpatch is the highest version in the range. Each newer backpatch in the range then moves your build again.

Gradle's `latest.release` and Maven's `RELEASE` and `LATEST` normally give you the newest upstream release instead.

There are two exceptions:

* Gradle doesn't pick a backpatch from a range when the baseline [ends in a word or a date](#fixing-versions-that-gradle-skips).
* Maven needs an exact version for an imported BOM. It doesn't read a range there.

A range can also hide a failed download. Your build then passes with the vulnerable upstream version:

* After a `401` or a `404`, Maven and Gradle both use the upstream version. Only Maven shows a warning, and only for the `401`.
* After a `503`, Maven shows a warning and uses the upstream version. Gradle fails.

To avoid this and stay on one version, use an exact version. In Gradle, you can also keep the range and [lock your dependencies](https://docs.gradle.org/current/userguide/dependency_locking.html).

## Troubleshooting

Look for the status code in the output of your build. If your build uses a version range, it can [pass in spite of these errors](#using-version-ranges).

### `401 Unauthorized`

The Code Genome Project didn't accept your credentials. Check the username and the token by following the [troubleshooting steps for credentials](./accessing-the-code-genome-project.md#troubleshooting).

### `404 Not Found`

Your build tool reports that it could not find the backpatch. Check these causes:

* The version doesn't exist. Compare it with the version in the [search](https://backpatch.moderne.io/search/).
* Your credentials are not the ones that Moderne issued to you. Other accounts can't download every backpatch.
* Your build doesn't resolve from the Code Genome Project.

Maven's `dependency:tree` can list a backpatch that it could not download. Look for a warning that the POM is missing.

Your build tool may remember the error after you fix the cause. Run Maven with `-U`, or Gradle with `--refresh-dependencies`. If you use a repository manager, clear its cache for the backpatch too.

### `503 Service Unavailable`

The Code Genome Project could not reach the Backpatch Alliance. Wait a moment, and run your build again.

Backpatches that you have already downloaded keep working, and so do exact upstream versions. If a Gradle build fails on a range, use an exact version until the service is back.
