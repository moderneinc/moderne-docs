---
sidebar_label: Connector releases
description: The current version of the Moderne Connector and where to download it.
---

# Connector releases

| Component | Current version |
| --------- | --------------- |
| Connector | 0.151.733 |

[Download latest](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.733/connector-0.151.733.jar)

## Changelog

## January 2027

### v0.151.733 – 2027-01-01

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.733/connector-0.151.733.jar)

* Let recipes only read repositories through the connector (#3853)
* Speed up CI: cache connector and gateway tests, share one Keycloak, drop RunApiTest's waits (#3748)

## December 2026

### v0.151.674 – 2026-12-25

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.674/connector-0.151.674.jar)

* Run the changelog for every tenant (#3745)
* Read pull requests and commits from a customer's own API (#3731)
* Block connector and DX releases that ship a CVE scoring 5.0 or higher (#3713)

### v0.151.651 – 2026-12-24

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.651/connector-0.151.651.jar)

* Clear Jackson and JJWT CVEs from the connector (#3708)

### v0.151.633 – 2026-12-22

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.633/connector-0.151.633.jar)

* Let a chat's agent be restarted from Moderne (#3661)
* Shorten oversized Javadocs (#3662)
* Let a Moderne App commit and open pull requests as a named SCM app (#3659)
* Follow redirects when the connector downloads LSTs listed in a repos-lock.csv (#3655)
* Say why a self-hosted chat agent did not start (#3632)
* Make self-hosted chat launches async with heartbeat streaming (#3631)
* Drop stale reject of google-auth-library-oauth2-http 1.59.0 (#3627)
* Constrain Guava to its latest release across the build for CVE-2026-102554 (#3628)
* Let a DevPod chat's model be chosen, and start one for security research (#3618)
* Chore(chat): name the Copilot local agent GitHub Copilot (#3612)
* Use the devpod CLI that restarts pooled chats which lost their conversation on dev's connector (#3610)
* Fix DevPod and local chat sessions, and rename Moddy to Moderne (#3591)
* Remove User=1001 from host devpod-pool-warm systemd unit (#3588)
* Make DevPod (Codex) default launcher on dev with pooled bin-packing and chat:worker scope (#3587)
* Serve pre-first-turn chat context and MCP discovery for standalone local chats (#3586)
* Skip converting native V3 encrypted LSTs and read them directly from tenant storage (#3585)
* Chat: clean up GraphQL schema, disentangle ChangesetMetadata, rename :moddy to :chat:broker (#3576)
* Enable DevPod self-hosted chat launchers on dev connector (#3510)
* Add unified changeset conversations, chat launchers, and :chat:worker (#3497)

### v0.151.556 – 2026-12-15

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.556/connector-0.151.556.jar)

* Require Java 25 going forward
* Fix rule violations already on main: a record @ConfigurationProperties, expired suppressions, misplaced javadoc (#3458)
* Move every service and the connector to Spring Boot 4.2 (#3460)
* Let a CodeArtifact HTTP tool with a username and no password start, so the connector mints its token (#3469)
* Build V3 LSTs in mass ingest for app and dev (#3433)
* Navigate into a tenant's private NuGet packages from code search (#3428)
* Replace customer identifiers in connector and changeset tests with synthetic values (#3366)
* Keep google-auth-library off 1.59.0 until Maven Central has the api-common it needs (#3346)
* Answer capabilities and MCP tools for the caller, and settle wave 2's follow-ups (#3240)
* Send Maven Central through the gateway to CGP and block it in tenant networks (#3210)
* Shorten Atlas tag values over 120 characters so measurements are not dropped (#3155)

## November 2026

### v0.151.459 – 2026-11-24

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.459/connector-0.151.459.jar)

* Hold the connector on Spring Cloud 2025.1 so it ships Spring Boot 4.1 (#3186)

### v0.151.458 – 2026-11-24

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.458/connector-0.151.458.jar)

* Stop advertising a connector's S3 organization sources to the services (#3184)
* Serve every LST source through Moderne DX's gateway (#3161)

### v0.151.440 – 2026-11-20

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.440/connector-0.151.440.jar)

* Read LSTs from a file store the Moderne CLI published to (#3128)
* Shorten fully qualified Java type references (#3125)
* Settle what counts as a configured credential, in one place per side (#2963)
* Mirror Maven Central to moderne-cache-3 for dev's recipe workers, which Central answers with 429 (#3095)
* Give dev's connector FINOS OSERA as an httptool, so recipe runs resolve OSERA patches (#3094)
* Refuse to start a connector that lists the Code Genome Project as a recipe repository (#3049)
* Remove the temporary Vertex AI config from dev and devaz connectors (#3070)

### v0.151.415 – 2026-11-13

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.415/connector-0.151.415.jar)

* Read the dev Vertex key from a wrapped secret property (#3071)
* Gauge the connector's disk once per device (#3053)
* Moddy: support Google Vertex AI (Gemini) (#3061)
* Keep google-auth-library off 1.58.0 until Maven Central has the api-common it needs (#3069)
* Connector: summarise artifacts that cannot be described and report progress during long polling cycles (#3045)
* Start the connector's org-source sync once the gateway bootstrap completes (#3039)
* Drop moderne-cache-3 from the app, dev, devaz and local configs (#3020)
* Say how a name is written without 'spelling' (#2985)

### v0.151.379 – 2026-11-06

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.379/connector-0.151.379.jar)

* Publish the DX converter's V3 copies to a Maven repository, and read only an LST's index by range (#2970)
* Log the tunneled requests an upstream is slow to answer (#2886)
* Feat(egress): fail-closed direct access and network-isolated CLI runs (#2360)

## October 2026

### v0.151.324 – 2026-10-26

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.324/connector-0.151.324.jar)

* Accept an Azure Blob Storage container as an organization source (#1883)
* Drop direct commits on dev and app, and default to pull requests (#2778)

### v0.151.314 – 2026-10-23

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.314/connector-0.151.314.jar)

* Let the connector read responses with more than 8 KB of headers (#2764)
* Validate connector configuration at startup instead of one sync interval later (#2722)
* Upgrade to Gradle 9.8.2 (#2727)
* Check LLM tools with the auth the proxy sends, not a hand-built Authorization (#2685)
* Let the gateway turn down an LST build it already holds (#2635)
* Delete a cancelled LST download's temp file, not only a failed one (#2612)
* Stop the disk rules firing on a path that doesn't exist (#2568)
* Take public Maven repositories out of the dev and devaz connectors (#2491)

### v0.151.225 – 2026-10-08

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.225/connector-0.151.225.jar)

* Fix(connector): tag metrics with a persisted instance.id (#2406)

### v0.151.215 – 2026-10-04

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.215/connector-0.151.215.jar)

* Get the OWASP report back to zero (#2382)
* Read devaz mass ingest from S3 instead of Artifactory (#2376)
* Serve a tenant's own CLI distribution repositories from /cli (#2323)
* Drop the retired multitenant Artifactory source (#2292)

## September 2026

### v0.151.151 – 2026-09-21

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.151.151/connector-0.151.151.jar)

* Attribute Moddy LLM requests to the acting user (#2057)
* Publish to the Code Genome Project only (#2115)

### v0.151.129 – 2026-09-10

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.151.129/connector-0.151.129.jar)

* Keep Content-Length on tunneled requests (#2092)
* Feat(connector): publish percentile histograms for connector timers (#2083)
* Consolidate mass ingest here: a Kubernetes Job on EKS, publishing to S3 (#2060)

### v0.151.113 – 2026-09-03

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.151.113/connector-0.151.113.jar)

* Fix(connector): restore logging by moving LOG_JSON onto structured logging (#2049)

### v0.151.111 – 2026-09-03

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.151.111/connector-0.151.111.jar)

* Fix(connector): route the Azure DevOps Entra login through the configured proxy (#2042)
* Infra: retain pentestaws and pentestazure tenant specs (#2008)
* Let operators point recipe dependency resolution at a Maven mirror (#1928)
* Expose connector organization sources in federated GraphQL (#1908)
* Fix(gateway): fragment connector-facing RSocket responses over the 16MB frame limit (#1877)
* Accept a Google Cloud Storage bucket as an organization source (#1873)

## August 2026

### v0.151.45 – 2026-08-12

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.151.45/connector-0.151.45.jar)

* Fix(connector): stop checkpointing past LST artifacts we never read (#1797)
* Bound the recipeworker cgroup, and make container memory observable (#1813)

## July 2026

### v0.151.23 – 2026-07-29

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.151.23/connector-0.151.23.jar)

* Chore: declare Moderne Proprietary License on customer-shipped jars (#1740)

### v0.151.19 – 2026-07-28

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.151.19/connector-0.151.19.jar)

* Preserve %2F encoding for npm tools in scheme filter (#1705)
* Fix(organization): treat enrich-failed rows as LST-unavailable, surface the reason (#1718)
* Fix(connector): set customIntegrations on the proxy-authz ConnectorConfig bean (#1709)
* Feat(custom-integrations): scope org access and rewrite commits via a customer org service (#1659)
* Align every AWS SDK module on the SDK BOM (#1693)
* Connector: mint AWS CodeArtifact tokens for Maven repositories (#1536)
* Publish the Moderne connector to the Code Genome Project (#1662)
* Fix(committer): serve and enforce connector-configured commit options (#1622)

### v0.150.163 – 2026-07-15

[Download](https://artifacts.codegenomeproject.org/maven/io/moderne/connector/0.150.163/connector-0.150.163.jar)

* Withhold unreachable customer publishUri from the in-SaaS CLI (#1591)

### v0.150.155 – 2026-07-14

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.150.155/connector-0.150.155.jar)

* Bound connector metric source tag to Atlas tag-value limit (#1567)
* Perf(connector): abort non-JAR LST downloads early (#1576)

### v0.150.142 – 2026-07-08

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.150.142/connector-0.150.142.jar)

* Fix(connector): name the failing tool on connectivity-check failure (#1549)

### v0.150.141 – 2026-07-08

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.150.141/connector-0.150.141.jar)

* Fix(connector): reject non-JAR payloads on LST download (#1548)
* Make connector Artifactory connectivity failures self-diagnosing (#1497)
* Remove legacy remoting servers and switch to rewrite releases (#1449)
* Fix(connector): stop a null-response WS handshake from wedging gateway reconnect (#1375)

## June 2026

### v0.150.82 – 2026-06-23

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.150.82/connector-0.150.82.jar)

* Fix(connector): stop reactor scheduler-metric cardinality explosion (#1348)
* Disable the expired azure devops pypi integration (#1332)
* Fix(connector): re-validate redirect targets in ProxyController to close SSRF (#1210) (#1232)
* Connector: route org-source fetches and all S3 access through the configured HTTP proxy (#1267)
* Fix(connector): skip client-side DNS resolution on proxied tool clients (#1266)

### v0.150.48 – 2026-06-12

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.150.48/connector-0.150.48.jar)

* Build(connector): add spring-boot-starter-restclient dependency (#1263)
* Redact secrets from connector GET /configuration (#1215)
* Fix(connector): restore TLS on the connector->gateway link (#1167)
* Enforce config validation on remaining tool-bearing trees (#1156)
* Fix(connector): reuse one SslContext to stop connection-pool cardinality explosion (#1152)
* Fix(connector): convey LST changeset to the gateway on enrich rows (#1145)
* Move url validation into connector module (#1164)

### v0.150.21 – 2026-06-05

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.150.21/connector-0.150.21.jar)

* Pin guava to 32.0.1-jre to clear CVE-2023-2976 and CVE-2020-8908 (#1120)
* Fail fast on unresolved `${...}` placeholders in config (#1115)

### v0.150.17 – 2026-06-04

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.150.17/connector-0.150.17.jar)

* Add `software.amazon.awssdk:sts` so IRSA can assume the configured role (#1107)

### v0.150.10 – 2026-06-01

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.150.10/connector-0.150.10.jar)

* Re-ingest LSTs on rebuild by keying freshness on publish time, not changeset (#1039)
* Scope lock-mode LST fetch to the source host, not the CSV's parent path (#1040)
* Gateway+connector: bootstrap repos.csv from gateway, drop EBS persistent volume (#832)
* Scope lock-mode LST fetch to the source's declared repo bases (#994)
* Emit enrichFailedReason on encrypt-mode rows that fail (#979)
* Validate organization source configuration at startup (#1011)
* Fail fast when a file organization source has no path (#1010)
* Gateway: carry sourceUri on per-source push payloads (#976)
* Route legacy agent CLI/UI properties to moderne.ui (#926)
* Spool ciphertext to disk, decouple encrypt from upload (#831)
* Route tmpdir to EBS, drop Maven encrypt-path spool (#830)

## May 2026

### v0.148.107 – 2026-05-14

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.148.107/connector-0.148.107.jar)

* Short-circuit encrypt+upload before opening source when prev already encrypted (#804)

### v0.148.106 – 2026-05-14

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.148.106/connector-0.148.106.jar)

* Require explicit isSkipSsl/isSkipValidateConnectivity on HttpToolConfiguration

### v0.148.102 – 2026-05-12

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.148.102/connector-0.148.102.jar)

* Build(deps): upgrade Netty 4.2.13.Final and plexus-utils 3.6.1 for CVE-2026-42582/3/4
* Log error on 404 handshake from API gateway (#792)
* Don't start enrichment until gateway is connected; aggregate per-row failures into one summary

### v0.148.100 – 2026-05-12

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.148.100/connector-0.148.100.jar)

* Fix: disable private pypi for devaz connector
* Revert "connector: log gateway URI on connect and on channel close (#779)" (#780)
* Log gateway URI on connect and on channel close (#779)
* Fix: disable private pypi for app connector

### v0.148.74 – 2026-05-06

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.148.74/connector-0.148.74.jar)

* Preserve URL path/query encoding for GitLab tools only (#721)
* Revert "connector: preserve URL path/query encoding in scheme filter (#719)" (#720)
* Preserve URL path/query encoding in scheme filter (#719)
* Exclude SecretsManagerAutoConfiguration so non-AWS hosts can start

### v0.148.65 – 2026-05-04

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.148.65/connector-0.148.65.jar)

* Time all three repos.csv routes on push and receipt

### v0.148.59 – 2026-05-04

[Download](https://repo1.maven.org/maven2/io/moderne/connector/0.148.59/connector-0.148.59.jar)

* Initial release
