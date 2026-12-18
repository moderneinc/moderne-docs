---
title: Using backpatches in your builds
sidebar_label: Using backpatches
description: How to find, apply, check, and upgrade a backpatch in a Maven or Gradle build.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# Using backpatches in your builds

Imagine your scanner has flagged a Common Vulnerabilities and Exposures (CVE) entry in a library you depend on. You spend some time looking for a fix - but, unfortunately, the only fix you find is for a newer version of the library. Getting to that version would mean doing a migration that you don't have time for right now. What do you do about the CVE until then?

For situations like this, you can use a backpatch. A **backpatch** is a new release of an older library version. To make one, the [Moderne Backpatch Alliance](https://backpatch.moderne.io/) takes the fix from the newer version and applies it to the older one. You can then pick up the fix without doing the migration.

As a Moderne customer, you can download backpatches from the [Code Genome Project](./accessing-the-code-genome-project.md). In this guide, we will walk you through how to find a backpatch, add it to your build, check that your build uses it, and upgrade it later.

## Before you begin

You will need:

* The Code Genome Project credentials that Moderne gave you. You should use these even if you've created your own account, as your own account won't be able to download every backpatch.
* A Maven or Gradle build that can download dependencies from the Code Genome Project. It can do this directly or through your own artifact repository.

You can set up both by following [Accessing the Code Genome Project](./accessing-the-code-genome-project.md). You don't need another account or another repository for backpatches.

For now, the Code Genome Project only has backpatches for Maven and Gradle builds.

## Finding a backpatch

Before you change anything in your build, you'll need to find out whether there's a backpatch for your CVE. One may not exist for the library or the version you're on. You can check with the advisor (**recommended**), or you can manually search for one on the Backpatch Alliance website yourself.

### Checking a scan report with the advisor

The easiest way to check is to run a Grype or Trivy scan report through the [Backpatch Alliance advisor](https://backpatch.moderne.io/advisor/):

1. Open the advisor and pick your scanner.
2. Run the commands the advisor gives you. When they finish, you will have two JSON files. One is a Software Bill of Materials (SBOM), which lists the libraries in your application. The other is the scan report.
3. Supply both files by dragging them onto the page or by clicking **browse files**. The advisor only needs the report, but it uses the SBOM to pick the right Bill of Materials (BOM) for your application. A BOM sets the versions of a group of libraries.

:::info
The advisor reads these files in your browser. Your report and SBOM never leave your machine.
:::

Once you've added the files, click **Check scan**. The advisor will take you to a results page. There, you will see each change to make, the backpatch version to use, and a snippet you can copy into your Maven or Gradle build. The page will also tell you how many findings will be left once you've made those changes.

Without an SBOM, the advisor may assume that your application uses a framework, such as Spring Boot, and suggest upgrading that framework's BOM. If your application doesn't use that framework, click the **Not using …?** link under that change.

### Searching the Backpatch Alliance website

If you only want to check one CVE or library (or you don't use Grype or Trivy), you can head over to the Backpatch Alliance website and [search for it](https://backpatch.moderne.io/search/) instead. You can search by CVE, library, or version.

If a backpatch exists, the result will show a row of version buttons, such as `2.5.x` and `2.6.x`. The site labels this row **Your line**. Each button stands for one minor version of the library that has a backpatch. Click the one that matches the version you're on, and the page will show you the backpatch version to use along with a snippet for Maven or Gradle.

A CVE can affect more than one library. Before you copy the snippet, check that it names the library you use. If it doesn't, open **All releases** below the snippet to find yours.

If a backpatch doesn't exist for a CVE, the result will say `No backpatch yet`. If you search for a library that has no backpatches, the result will say that nothing is published for it.

Make a note of the backpatch version, such as `2.5.2.1-backpatch-00001`. You'll need it when you add the backpatch to your build.

### Reading a backpatch's notes

Just like the original fix, a backpatch can change how a library behaves. When one of those changes could break your application, the fix will come with a note. A note starts with "Affects you if" and tells you who is affected and what to do about it. For example, the [fix for CVE-2024-12798](https://backpatch.moderne.io/fixes/CVE-2024-12798/) has a note for anyone whose Logback configuration uses a Java expression.

Most fixes don't have a note. If you don't see one, there are no known behavior changes for you to watch out for.

You should read any notes before you add a backpatch. You can find them in a few places:

* In a search result or on a fix's page, the note will appear under a `Note` heading, just above the snippet.
* On the page for a group of libraries, such as [Spring Boot 2.7](https://backpatch.moderne.io/artifacts/spring-boot-2.7/), you will need to click **Notes on … fixes** to open the list.
* In the advisor, the results page will list the notes for the libraries in your SBOM.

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

This happens when the original version ends in a word or a date, such as `.Final`, `.RELEASE`, `-jre`, or `.v20250814`. Gradle treats the backpatch of such a version as older than the original version. Maven builds are not affected, and neither are Gradle builds where the `io.spring.dependency-management` plugin sets the version to the backpatch.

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

* If your build declares the original version itself, change that version too. Otherwise, Gradle fails because the two versions conflict.
* A strict version also holds back a newer version that another library asks for. Remove the constraint when you upgrade.

:::warning
Don't use `enforcedPlatform` to fix this. It also downgrades newer versions that your build asked for. With the Spring Boot 2.7.18 backpatch, it moves Jackson `2.15.4` back to a backpatch of `2.13.5`.
:::

## Checking the result

The easiest way to check that you fixed every finding is to scan again. Rebuild your application, run the advisor's commands again, and supply the new report. Findings that a backpatch fixes drop out of the report, because the commands use the Backpatch Alliance feed. The advisor then lists only what is left.

To check one library, or to find out why a finding is still there, look at which version your build resolves. If the library belongs to a group, check every library in it.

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

The output should show that the original version was replaced by the backpatch:

```text
net.minidev:json-smart:2.5.2 -> 2.5.2.1-backpatch-00001
\--- com.nimbusds:oauth2-oidc-sdk:11.23.1
     \--- runtimeClasspath
```

If your build has more than one project, run the task for each one, as in `./gradlew :app:dependencyInsight`. Use `--configuration` to check other classpaths, such as `annotationProcessor`.

</TabItem>
</Tabs>

If your build resolves to the original version or another version, it can still be vulnerable. In Gradle, look at the version after the arrow. Check these causes:

* Another place in your build sets the version, such as a version property, a second BOM, another module, or a library that asks for a newer version.
* In Gradle, the version is one that [Gradle skips](#fixing-versions-that-gradle-skips).
* In Gradle, the [`io.spring.dependency-management` plugin](#gradle-builds-with-the-spring-dependency-management-plugin) overrides your constraint.

## Clearing the finding in your scanner

Scanners go by version number, so yours may still report the CVE after you add the backpatch. The Backpatch Alliance publishes feeds that tell your scanner which CVEs each backpatch fixes. Follow the [feed setup for your scanner](https://backpatch.moderne.io/feeds/) to use them with Grype, Trivy, JFrog Xray, Sonatype, or Dependency-Track.

Moderne's [Find and fix vulnerable dependencies](https://codegenomeproject.org/recipes/org.openrewrite.java.dependencies.DependencyVulnerabilityCheck) recipe also goes by version number. It can still list a CVE that your backpatch fixes.

## Upgrading later

A library can get more than one backpatch over time. To take a newer one:

1. [Find the new version](#finding-a-backpatch) and [read its notes](#reading-a-backpatchs-notes).
2. Raise the version in your build, for example from `-backpatch-00001` to `-backpatch-00002`.
3. Run your tests, and [check the result](#checking-the-result) again.

A backpatch gives you time, but it doesn't replace an upgrade. You should move to a supported upstream release when you can, and then remove the backpatch from your build.

## Using version ranges

A build with a version range, such as `[2.5,2.6)` or Gradle's `2.7.+`, can pick up a backpatch without any change from you. This happens when the backpatch is the highest version in the range. Each newer backpatch in the range then moves your build again.

Gradle's `latest.release` and Maven's `RELEASE` and `LATEST` normally give you the newest upstream release instead.

There are two exceptions:

* Gradle doesn't pick a backpatch from a range when the original version [ends in a word or a date](#fixing-versions-that-gradle-skips).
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
