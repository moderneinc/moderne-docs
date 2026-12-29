---
sidebar_label: CLI releases
description: Release notes for every version of the Moderne CLI, newest first.
---

# CLI releases

For CLI command documentation, see the [CLI reference](../user-documentation/moderne-cli/cli-reference.md).

:::info
The Moderne CLI previously followed a two-track release model with separate "stable" and "staging" versions. Due to improvements in our testing and release process, we no longer need to maintain a separate staging release. All CLI releases are now fully tested and ready for production use.
:::

## Changelog

## December 2026

### CLI v4.16.7 (2026-12-28) {/* #v4.16.7 */}

_Based on [OpenRewrite 8.146.1](https://github.com/openrewrite/rewrite/releases/tag/v8.146.1)_

#### What's Changed
* Skip the tree-sitter native build when generating the CLI reference

### CLI v4.16.6 (2026-12-28) {/* #v4.16.6 */}

_Based on [OpenRewrite 8.146.0](https://github.com/openrewrite/rewrite/releases/tag/v8.146.0)_

#### What's Changed
* Keep line breaks and list levels in the terminal diff's descriptions
* Add incubating mod agent changeset import/link commands and remove mod agent record
* Find a snapshot dependency's version without waiting for HTTPS on an HTTP-only repository
* Spend less of the build waiting: packaging, one long test class and idle processors
* Keep AgentChangeset import records in ProGuard rules
* Download the Python RPC's wheels once per platform, and drop the slow pip recipe tests
* Move log4j-api to 2.25.6 for sonatype-2026-006746

### CLI v4.16.5 (2026-12-26) {/* #v4.16.5 */}

_Based on [OpenRewrite 8.144.0](https://github.com/openrewrite/rewrite/releases/tag/v8.144.0)_

#### What's Changed
* Add PreReview to emit ZSTD Parquet (results.parquet) during mod run
* Upgrade sqlite-jdbc to 3.55.0.0
* Add LST-native GumTree semantic diff engine (:core:diff) and wire into mod run
* Add self-hosted 24-language Tree-sitter native library (:core:tree-sitter) and semantic diff refinements
* Show every changed line of a semantic diff, and describe an edit the same way everywhere
* Describe a dependency update by its package and versions
* Know the scopes to approve, merge and close pull requests
* Prepend enclosing declaration headers on formatting-only and search-only diffs
* Upgrade GumTree matcher (TSE '23 / ICSE '24 / symbolFqn) and fix formatting diff alignment
* Let the Windows tests run on Wine, and run them on Windows itself nightly
* Skip the tree-sitter tests on Windows on Arm
* Mark only what changed in semantic diffs of moved, wrapped and replaced code
* Recognize searchPullRequestsAndCommits, the new name of searchChangelog

### CLI v4.16.4 (2026-12-25) {/* #v4.16.4 */}

_Based on [OpenRewrite 8.142.2](https://github.com/openrewrite/rewrite/releases/tag/v8.142.2)_

#### What's Changed
* Let idle remote chat sessions exit cleanly after --idle-timeout
* Keep configuration exclusions and plugin-declared dependencies in Gradle LSTs
* Suggest the right group when installing recipe JARs
* Emit per-file verification diagnostics and persist changeset review fields
* Simplify hunk features and fix tokenizer/search-span edge cases
* Download the C# language server from the Code Genome Project
* Keep Gradle module files in the on-disk Maven cache
* Record the coordinate a module is published under in LSTs
* Build Gradle repositories when the local Maven repository lacks some of a module's files
* Remember why a pom is missing, and refused jars, for a whole mod run
* Update Gradle wrapper to 9.9.4
* Match the release gate's packages against NVD too
* Let a repository name the generic JVM build step

### CLI v4.16.3 (2026-12-23) {/* #v4.16.3 */}

_Based on [OpenRewrite 8.141.1](https://github.com/openrewrite/rewrite/releases/tag/v8.141.1)_

#### What's Changed
* Build the JCL expander from a LibraryMapping in the search indexing test
* Resolve Backpatch Alliance releases from Code Genome
* Check only the modules that can see what an edit changed

### CLI v4.16.2 (2026-12-23) {/* #v4.16.2 */}

_Based on [OpenRewrite 8.141.0](https://github.com/openrewrite/rewrite/releases/tag/v8.141.0)_

#### What's Changed
* Take the company's organization over a user organization of the same name
* Start a changeset from an agent's own clones, and sync named repositories of an organization
* Start remote chats without a terminal, and without a local MCP server
* Receive a push to a changeset without an LST of its base commit
* Renew the token of a running Copilot chat instead of ending it
* Keep a CLI version for as long as a CLI runs from it
* Work on a remote chat's own organization when --org is not given
* Retry reading a remote chat, and say so when it cannot be read
* Add repository conventions to CLAUDE.md
* Fix `mod review` failing on every command after `start`
* Cap the build JDK at what the repository's Scala version can compile on
* CLI CVE gate
* Show the titles Claude Code and Copilot give chats in Moderne
* Keep a push from overwriting another instance's change, and make a changeset's first push faster
* Search files as someone has edited them, in front of the index
* Tell an unattended agent that no message brings its session back
* Locate runes in assembled trigrep shards without walking from the file start
* Unpack a zstd-compressed trigram index from LST jars
* Python: pass a wheel's dependency roots to the engine as `searchPaths` in Bazel builds
* Speed up walks and syncs of large organizations
* Keep the right clones when a repository's branches change between syncs
* Verify trigrep literal candidates in the mapped shard, deciding ASCII by counts
* Relay Copilot's questions to the Moderne chat
* Say so when Moderne refuses to let a session join a remote chat
* Deliver a message to a resumed Codex that has taken no turn yet
* Remove unused Gradle symlink helper
* Preserve Maven compiler JDK requirements when configuration mapping fails
* Detect Java requirements in Maven compiler executions
* Retry Maven with a compatible JDK for unsupported compiler releases
* Find the compile errors an edit introduces, from the LST alone
* Fix the `mod` command failures agents hit in chats

### CLI v4.16.1 (2026-12-22) {/* #v4.16.1 */}

_Based on [OpenRewrite 8.140.0](https://github.com/openrewrite/rewrite/releases/tag/v8.140.0)_

#### What's Changed
* Support effort selection and mid-session SET_EFFORT instructions in chat agents
* Default git sync to blobless depth-1000 clones and index per-file commit history
* Require path on remote chat and wire standalone chats to tenant context and MCP
* Handle chat session handoff, MCP session fencing, and handoff recaps
* Queue messages to Codex past cmux's codex wrapper
* Isolate CLI briefing reader sessions across concurrent review threads
* Hand Codex a message cmd would alter as the file it is written to
* Attach workspace CSV files for table and dots briefing figures in ChatMcpProxy
* Point a session at what was said in the chat, and relay only what the person wrote
* Stream local chat turn interruptions to Moderne and expand ~ for desktop redirects
* Keep the trace row of a repository the stall supervisor gives up on
* Preserve declaration annotations in V3 dependency type tables
* devcenter-workbench: move to Vite 8 and patched Vitest/Terser
* Upgrade commons-codec to 1.23.0
* Keep chats apart from changesets, and add mod review
* Prompt from Moderne SaaS not pulling into Claude or Codex
* Show a Codex chat's title and the calls its scripts make in Moderne
* Turn Daybreak on for every Codex session started with --security
* Bazel: bump requests to 2.33.0 in the bazel-python-project test fixture
* modtraceanalysis: override nodemon's vulnerable minimatch with patched 11.x
* Read V3 LSTs in BuildIntegTest type-coverage assertions

### CLI v4.16.0 (2026-12-20) {/* #v4.16.0 */}

_Based on [OpenRewrite 8.138.0](https://github.com/openrewrite/rewrite/releases/tag/v8.138.0)_

#### What's Changed
* Compose web-conversation AGENTS.md addendum and skills for --changeset chat sessions
* Hold the wrapper's install lock by its pid file, not by mkdir
* Chat: --remote flag, unified RemoteChat & BriefingReader abstractions, retire --bridge
* support --remote, --resume, and --model on OpenCode
* Bound the type table cache's path index
* Read the XML, YAML and properties files a UsesType matches by reference
* Keep incrementally rewritten files findable by symbol
* Cache bundled type table materialization per target
* Give the stall supervisor a progress signal under V3
* Default builds to V3 LSTs, capture agent commits/PRs, and add Trigrep blame sweeps

### CLI v4.15.3 (2026-12-18) {/* #v4.15.3 */}

_Based on [OpenRewrite 8.137.1](https://github.com/openrewrite/rewrite/releases/tag/v8.137.1)_

#### What's Changed
* Fix stale text in agent instruction files
* Open Claude, Codex and Copilot chats in their desktop apps

### CLI v4.15.2 (2026-12-18) {/* #v4.15.2 */}

_Based on [OpenRewrite 8.137.0](https://github.com/openrewrite/rewrite/releases/tag/v8.137.0)_

#### What's Changed
* Hydrate shown briefings in changeset recap and label getBriefing calls
* Close the C# gaps in the code navigation index and rules
* Bump Jackson to 2.21.10 for four jackson-core and jackson-databind CVEs
* `mod run`: report repositories stopped by a cancel or timeout as canceled, not failed
* Give the XML of war and ear directories their module's JavaProject
* Wire blind cold-reader briefing auto-review into changeset chat sessions
* Emit compaction_update events from Claude, Codex, and Copilot chat tailers
* mod run: fail every repository at once when a recipe's options don't fit
* List weaknesses of logic in the security guide
* List the second round of logic weaknesses in the security guide
* List the access-control, trust and secrets weaknesses in the security guide
* Stop wrappers starting together from installing the CLI at the same time
* Avoid `There are $count more failures with identical causes` as the build failure
* Gradle: read Kotlin source directories of Android modules on AGP older than 7

### CLI v4.15.1 (2026-12-17) {/* #v4.15.1 */}

_Based on [OpenRewrite 8.136.1](https://github.com/openrewrite/rewrite/releases/tag/v8.136.1)_

#### What's Changed
* Sign commits with SSH keys when gpg.format is ssh
* Support Kilo in `mod kilo chat`
* Stream mod agent chat sessions to changeset conversations and support --model
* Keep a run over many repositories under the memory mapping limit
* Share one reader across identical type table copies and read small tables onto the heap
* Suppress CVE-2026-109461 on msal4j, an MSAL Node.js advisory
* Rename MODDY_MCP_URL to MODERNE_MCP_URL
* Emit session_info_update from Claude Code transcript titles
* Copilot: fix reading files the extension has just renamed on Windows

### CLI v4.15.0 (2026-12-16) {/* #v4.15.0 */}

_Based on [OpenRewrite 8.135.0](https://github.com/openrewrite/rewrite/releases/tag/v8.135.0)_

#### What's Changed
* Indent progress messages in plain output like the lines around them
* Key V2 JavaSourceSet gavToTypes by prebuild-resolved coordinates
* Inline calls to deprecated OpenRewrite methods
* sync the review workflow with moderne-ui
* drop the apostrophe that broke the review schema
* Accept rewrite 8.131.1's structured Scala type alias in the V3 tag registry
* Release a finished run's results held by the Go RPC factory
* Bundle an npm recipe project as the package npm pack makes
* take the footer effort level from the session
* Keep a worker's prebuilt type tables across requests, and drop only what it does not declare
* Fix three V3 type and marker bugs that surface in recipe edits
* Give coding agents a security guide, record their answers to recipe questions, and add --daybreak to mod codex chat
* Start agents on security work with --security, and read their verdicts from git notes
* Say the LST is what to rebuild, and tell agents what to do with a repository a changeset can't serve
* Have a security session leave its verdicts, remediations and fixes in its changeset
* Record the NuGet package a .NET project packs as its repository's artifact
* Tell security sessions how to count findings, build after upgrades and answer new questions
* Leave symlinked files out of the LST and fix.patch
* Store POM XML in the SQLite POM cache and parse with the project's Maven version
* Have security sessions find and fix every kind of weakness in one loop
* Let pattern_replace use the Kotlin compiler's default language version
* Accept the C# `DirectiveComment` in the V3 tag registry
* Write each marker of a V3 edit page once
* Keep a V3 edit page's types consistent with the chain it was written over
* Write V3 edit pages in generations and carry prior edits forward unread
* Fix the V3 classpath bug and write markers-only edits by reference
* Write an invisible V3 result without printing it
* Let a Bazel build cap its type-table workers on their own, and any worker cap by the CPUs Bazel detects
* Wake a Claude Code session only from its newest waiter after a relaunch
* Record why a sync failed in its trace
* Preserve inherited type changes across V3 edit pages
* Bundle the Python RPC for Python 3.12 through 3.14
* Fix ColdFusion lost-tree regression test for OpenRewrite 8.134
* Keep a developer's MOD_TENANT_AUTHORIZATION out of the CLI's tests
* Bazel: Build each first-party sibling's type table once, at its own target
* Remove the unused picocli-codegen annotation processor from mod
* Give JDK type tables javac's method flags and retire stored ones
* Record git history about 40% faster on a large repository
* Keep CallerScopesTest from reading scopes another test cached for its port
* Run MODERNE_BUILD_TOOL_CHECK in Go repositories
* Store each source set's compiled class files in its type table, and stop building fact tables
* Pick a JDK for a Gradle 9 build that compiles Java 6 source through a toolchain

### CLI v4.14.9 (2026-12-09) {/* #v4.14.9 */}

_Based on [OpenRewrite 8.130.1](https://github.com/openrewrite/rewrite/releases/tag/v8.130.1)_

#### What's Changed
* Stop Claude Code Review from allowing every Bash command
* Review pull requests with a pr-review skill that reads its earlier threads
* Read a wheel in place when building its pip type table
* Find a Python target's import roots by binary search
* Find .NET's built-in types, indexer uses through ancestors, and a remote file's anchor
* Relay the Agent Client Protocol from `mod opencode chat --detached`, on OpenCode 2
* Look up a name segment of stars alone as written, not as a glob
* Prefer a lower JDK for classpath-only Lombok builds (JDK 23+ fix)
* Leave a Unity package's package.json out of the npm install
* Run Bazel 7 for an unpinned workspace with a WORKSPACE file and no MODULE.bazel
* Replace whitespace in organization directory names with underscores
* Bundle a pip recipe project as its sdist
* Say what each agent tool call did in Moderne, and send Copilot's spans as the session runs
* Sync the pr-review skill with moderne-saas
* Stop recipe resolution failing when a file: artifact store is configured with a tenant
* Keep the definition lookup's type parameters field whole when the lookup also names a kind or dependencies
* Record a nested type named by its own name as a use of the type, as Mode in Mode.FAST
* Make each C# project a source set of its own, with the first framework it targets that names a runtime
* Tell Moderne when an agent's next self-scheduled pass is due, and read whether agents work from Moderne
* Build large Bazel monorepos whose classpaths use per-project version overrides
* Ignore a USE_BAZEL_FALLBACK_VERSION naming no version
* Leave git submodules out of mod build
* Add `--recurse-submodules` to `mod git sync`
* Store the C# calls of one method as one marker table entry, not one each
* Record a C# attribute as a call of the constructor its arguments choose
* Record C# uses of using aliases and of built-in types' .NET names, and the types qualifying a using's target
* Navigate: keep a multi-line annotation or decorator in a declaration's header
* Do not navigate a JVM member named ts, js or json as a JavaScript file
* Answer a name on a line by what it names there, and say what else it names
* ci: upload the Claude review execution log
* Drop --token and --api from the mod config moderne edit examples
* Trust the Windows root CA store, not the Personal store
* Route lock regeneration requests through the proxy rewrite selects
* Answer .NET 11 code's .NET names at .NET 11
* Build Gradle builds nested below another build without listing their projects first
* Keep the publish overrun check alive through an OutOfMemoryError, and always halt once it decides to
* Give every file of a source set one proxy for its stored JavaSourceSet
* Look for a .NET Framework project's .NET names in .NET Framework 4.8
* Release what a recipe run holds for its results while they are written
* Build a Bazel workspace that has no root BUILD file
* Keep generated V3 tag dispatch methods under HotSpot's huge-method limit
* Store no file times for the files a Bazel build writes beside its targets
* Keep an unchanged incremental build from walking all of git history
* Build each JVM type table once across a Bazel worker's requests and workers
* Narrow V3 reads for UsesType preconditions on a package
* Let a Bazel worker's heap shrink toward its live set
* Fix main's cgp-windows: skip a file whose types-in-use walk overflows, and keep the wake message clean

### CLI v4.14.8 (2026-12-04) {/* #v4.14.8 */}

_Based on [OpenRewrite 8.125.2](https://github.com/openrewrite/rewrite/releases/tag/v8.125.2)_

#### What's Changed
* Take a class from the compiler when a file the source set writes declares it

### CLI v4.14.7 (2026-12-04) {/* #v4.14.7 */}

_Based on [OpenRewrite 8.125.1](https://github.com/openrewrite/rewrite/releases/tag/v8.125.1)_

#### What's Changed
* Run Claude PR review with pr-review-toolkit on Sonnet 5.5
* Keep the classes a JVM source set declares, though a dependency has their names
* Find and show C# generic types by names that carry their arity
* Show C# generic types with the type parameters the index records for them
* Keep Claude Code Review from ending before its agents finish
* Use `getBuildscript().getMavenRepositories()` instead of the deprecated `getMavenPluginRepositories()`
* Don't read directories named like LST or style files as such files

### CLI v4.14.6 (2026-12-03) {/* #v4.14.6 */}

_Based on [OpenRewrite 8.124.3](https://github.com/openrewrite/rewrite/releases/tag/v8.124.3)_

#### What's Changed
* Support fast recursive path globs in Trigrep
* Bundle the .NET runtime's type tables and leave them out of published LSTs
* Write each C# file as it is parsed instead of after a directory's whole solution
* Print the `extends` clause in the ColdFusion corpus census through its cursor
* Keep one npm recipe registry entry per URL and scope

### CLI v4.14.5 (2026-12-03) {/* #v4.14.5 */}

_Based on [OpenRewrite 8.124.2](https://github.com/openrewrite/rewrite/releases/tag/v8.124.2)_

#### What's Changed
* Reach Claude Code and Copilot chats that run in a sandbox
* Index C# declarations under the kinds code search already has
* Navigate C# names to the dependency that declares them
* Index a field or property used by its name alone as a field access
* Index a member or module variable used by its name alone in Scala, Python and ColdFusion
* Let Liquibase drop a primary key without its name on pglite
* Navigate a .NET runtime name to the runtime's own sources
* Give Bazel-built Python targets the pip type tables PythonBuildStep writes
* Index the C# uses rewrite now attributes: operators, indexers, queries, base calls and crefs
* Resolve every navigation hop in the source set it started from
* Look up a doc comment's reference as any declaration of its name
* Upgrade mutative to 2.0.2
* Navigate with the anchor Moderne names, print its refusal alone, and read a package's file at the version given
* Keep a null @Nullable list apart from an empty one in V3 trees
* Narrow wildcard name segments through the segment postings
* Let an npm recipe registry serve several scopes

### CLI v4.14.4 (2026-12-03) {/* #v4.14.4 */}

_Based on [OpenRewrite 8.123.0](https://github.com/openrewrite/rewrite/releases/tag/v8.123.0)_

#### What's Changed
* Let --non-proxy-hosts be separated by commas so Windows shells don't pipe it
* Link the CLI's runtime from Zulu 25.0.5.1 to pick up the fix for CVE-2026-114938
* Add Claude Code GitHub Workflow

### CLI v4.14.3 (2026-12-02) {/* #v4.14.3 */}

_Based on [OpenRewrite 8.123.0](https://github.com/openrewrite/rewrite/releases/tag/v8.123.0)_

#### What's Changed
* Honor the tenant's --skip-ssl when logging in to its auth server
* Expect the tenant's skipSsl on its own npm registry
* Pin the Gradle build root so test fixtures are not built as independent subprojects
* Start new Copilot chats on Copilot Fusion

### CLI v4.14.2 (2026-12-01) {/* #v4.14.2 */}

_Based on [OpenRewrite 8.122.0](https://github.com/openrewrite/rewrite/releases/tag/v8.122.0)_

#### What's Changed
* Name the token a login makes after the machine
* Keep several profiles in moderne.yml, each a complete configuration
* Sign in through the browser without a terminal when the CLI can open one
* Ask a tenant's API for its auth server before naming one by rule
* Keep the JDK within what the build's Groovy can read
* Keep git's credential helper working when Windows wrappers start together
* Write trace tags as a single tags JSON column

### CLI v4.14.1 (2026-12-01) {/* #v4.14.1 */}

_Based on [OpenRewrite 8.122.0](https://github.com/openrewrite/rewrite/releases/tag/v8.122.0)_

#### What's Changed
* Support Grok Build in `mod grok chat`
* LST V3 conversion to support empty LSTs
* Record each JVM source set's class path when converting a V2 LST to V3
* List agent commands last in the CLI reference, as mod --help does
* Sign in to a Moderne DX's LST store with the tenant's token, and set it up from the installer

## November 2026

### CLI v4.14.0 (2026-11-30) {/* #v4.14.0 */}

_Based on [OpenRewrite 8.121.0](https://github.com/openrewrite/rewrite/releases/tag/v8.121.0)_

#### What's Changed
* Speak for Moderne in mod navigate, not for the Code Genome Project behind it
* Let a build's compiler level outrank the JAXB plugin's Java 8 cap
* Act as a Moderne App, and refuse a chat that lacks the scopes it needs
* Fix `PythonBuildStepIntegTest`

### CLI v4.13.3 (2026-11-29) {/* #v4.13.3 */}

_Based on [OpenRewrite 8.120.0](https://github.com/openrewrite/rewrite/releases/tag/v8.120.0)_

#### What's Changed
* Report latest .NET SDK version in mod doctor instead of host version
* Build fact tables of the repository's own source sets only, record each source set's class path, and remove the bundled JDK fact tables
* Read a source set's fact class path back from a V3 LST, for the fact source client
* Index data files over 2 MiB by name only
* Suggest artifactory/maven add instead of deprecated edit in error hints
* Resolve .NET build and test commands for `mod exec` by asking MSBuild
* Resolve a CICS program's map COPY against the repository's BMS map sets
* Keep the value types of JSON, TOML, HCL and Protobuf literals in V3 LSTs
* Generate class files from dependency type tables
* Chain a reactor sibling's test-jar against its test source set
* Record the code a build parses as a graph, behind a hidden --code-graph
* Record the dated build of each snapshot dependency, so navigation opens the version a build used
* Make the traces `copyToGlobal` operation atomic
* Stop sending `X-Moderne-Platform-Version` to the tenant MCP server
* Read class-file constructors as \<constructor>, and look up either name
* Add a hidden, experimental mod verify
* Answer CORRUPT for a class data section with a corrupt length or count
* Correct a dependency table's entries whatever the free heap
* Parse leftover Kotlin and Scala sources through the shared type factory
* Clean up mod verify's method list, verdict lines and help
* Keep the class path known when a recipe changes a Groovy, Kotlin or Scala source
* Write a source set's type table in the class-file form, with class data for its compiled classes
* Read legacy attributes as javac does, and refuse classes whose encoding javac reads differently
* Give each source set a time limit in mod verify
* Compile apart a source set that redeclares a class of one on its class path
* Read a source set's generated classes from its own type table in mod verify
* Name the declaration that holds a source set back in mod verify
* Give a multi-release jar's classes as javac reads them at each release
* Keep mod verify's report records and every JDK module in view of ProGuard
* Test what class data relies on that no fixture exercised
* Download a pinned Z3 for mod verify, and find its library facts without environment variables
* Key a classified jar's type table by its classifier
* Keep diffs readable on any terminal background, and show mod verify's verdicts as badges
* Keep JavaScript module names, placeholders and class flags intact in V3 type tables
* Let Codex read the whole AGENTS.md, not only its first 32 KiB

### CLI v4.13.2 (2026-11-25) {/* #v4.13.2 */}

_Based on [OpenRewrite 8.117.0](https://github.com/openrewrite/rewrite/releases/tag/v8.117.0)_

#### What's Changed
* Fix backward compatibility towards `modw` after recent changes
* Leave repositories whose clone failed out of repos-lock.csv
* Keep a repository with a downloaded LST in repos-lock.csv when its clone fails
* Build library fact tables in every V3 JVM build, as type tables are built
* Cap the build JDK by the Kotlin Maven plugin version
* Install JavaScript dependencies on the Node a configured build environment PATH names

### CLI v4.13.1 (2026-11-24) {/* #v4.13.1 */}

_Based on [OpenRewrite 8.116.0](https://github.com/openrewrite/rewrite/releases/tag/v8.116.0)_

#### What's Changed
* Keep the characters Windows' code page lacks in mod's arguments
* Load parsers from the CLI even when a recipe bundle ships its own
* Give Claude Code absolute paths to its settings and system prompt when the working set is relative

### CLI v4.13.0 (2026-11-23) {/* #v4.13.0 */}

_Based on [OpenRewrite 8.115.1](https://github.com/openrewrite/rewrite/releases/tag/v8.115.1)_

#### What's Changed
* Provision the Python deps env through rewrite-python's installer
* Write PyPI and NuGet dependency coordinates as navigation reads them
* Shorten qualified Java type references
* Stop cutting query_datatable rows short at a #
* Link the version in the banner to its release notes
* Say why the Code Genome Project could not build a package
* Read a package's code before the declaration files that say what it does
* Bound the publish watchdog central lock flush
* Pass quoted cmd.exe metacharacters through modw.cmd verbatim
* Preserve `!` in modw.cmd arguments when `--debug` is passed
* List what a declaration refers to below a doc comment of any length
* Skip a patch Moderne refuses instead of aborting mod study --patches, and list it
* Give Android modules their sources and the SDK platform jar
* Read JDK versions from `release` files when checking that an agent session can work
* Generate the bundled LTS JDK type tables from pinned Zulu archives, and require all five
* Trail window zoom and step sources, and navigation guidance for agents
* Hoist edit filters of recipes under declarative preconditions and decide uses per file from the V3 search index
* Check out a changeset's repositories in parallel
* Sync only named repositories with --repository
* Remove three fixed costs from every mod build
* Say why mod git compare skipped each repository
* Name a sibling module's type table for its outputs, not its module path
* Give chat's readiness check one time limit
* Install the prebuild plugin jars so another build never sees one half written
* Retry a clone without the credentials written into its URL
* Let a launcher name itself in the git credential helper
* Keep the Gradle prebuild jars the CLI bundles at another version
* Say why chat starts an agent without Moderne's MCP server
* Sync and publish a GitHub organization in place of a repos.csv
* Download a JDK when no installed one satisfies a repository
* Fail a prebuild plugin install that cannot replace a changed jar
* Stop concurrent Python builds from failing or losing stdlib types
* Resolve a conversion's jars from the repositories its LST declares
* Steer Claude Code chats through Moderne, and resume Claude Code, Codex and Copilot chats
* Run each prebuild again on mod build --full
* Let --repository name a repository a changeset holds no change for
* Say what to do when a changeset sync cannot read repos.csv
* Skip the plugin descriptor in a Maven plugin module's prebuild
* Keep a running CLI's jars when the next build of its version is extracted
* Suggest git compare after a run on a changeset, and teach the agent guide what agents missed
* Stop installing the create-recipe skill, and remove the copies earlier installs left
* Convert assigning switch statements to switch expressions
* Give V2 Ruby LSTs only the repository's own types, as the JVM steps do
* Let a guarded ADD CONSTRAINT in a DO block redefine an existing foreign key on pglite
* Type the resource scope against a bundled LTS JDK, and record none when nothing typed was parsed
* Leave the JDK type tables the CLI bundles out of published LSTs
* Run on the artifact store's repos-lock.csv with a bare --sync-csv, and select an organization from it with --organization
* Hoist DDL a DO block runs through EXECUTE of a constant string on pglite
* Don't count a Maven reactor's own SNAPSHOT modules as dynamic versions
* Leave repositories out of a GitHub organization's listing with --exclude
* Match a quoted EXECUTE constant without an alternation per character
* Stop a wrapper that can't record itself in the install lock
* Name the recipe template's Gradle scripts *.template so builds don't run it
* Build on Windows on CGP, and drop the Actions Windows job
* Run mod's tests in several JVMs at once
* Trace an agent session on the organization its working set was synced from
* Drop the Build and Release workflow, since CGP checks the distributions when it publishes main

### CLI v4.12.13 (2026-11-20) {/* #v4.12.13 */}

_Based on [OpenRewrite 8.112.4](https://github.com/openrewrite/rewrite/releases/tag/v8.112.4)_

#### What's Changed
* Record effective Maven compiler source levels
* Record each Gradle source set compiler runtime
* Select the Java 8 parser platform from the build runtime

### CLI v4.12.12 (2026-11-19) {/* #v4.12.12 */}

_Based on [OpenRewrite 8.112.3](https://github.com/openrewrite/rewrite/releases/tag/v8.112.3)_

#### What's Changed
* Keep installed Gradle when automatic era selection is unavailable

### CLI v4.12.11 (2026-11-19) {/* #v4.12.11 */}

_Based on [OpenRewrite 8.112.3](https://github.com/openrewrite/rewrite/releases/tag/v8.112.3)_

#### What's Changed
* Speak Bazel's protobuf worker protocol, so workers run under remote execution
* Keep a file shared by two Bazel targets of one package in the LST once
* Build Bazel Python workspaces that failed or mis-parsed in the wild
* Harvest only the Bazel outputs this build produced
* Pass unquoted arguments when the shell is the executable, and expect #5195's partition failures
* Test that an incremental Bazel Python build only rebuilds the changed targets
* Build Bazel 8+ Bzlmod roots that do not declare rules_java
* Copilot sessions take messages, and attach to, resume and close sessions on changesets
* Harvest each Bazel label's source set from one output, preferring the build's own configuration
* Bazel: type a mixed Java+Kotlin target's languages against each other
* Keep Bazel-generated sources out of the LST, without losing their types
* Keep a negated repo:/branch: filter from emptying trigrep results
* Clear ANDROID_HOME after the nightly deletes the Android SDK
* Test that removing rows from a repos.csv deletes only their repositories
* Restore Gradle build-script types on rewrite 8.110.0
* Build the Go indexing test against rewrite-go 8.110.1
* Record the organization an agent session works on in its trace
* Read the launcher's version from its own jar, not the classloader
* Keep existing settings when mod wrapper rewrites moderne-wrapper.properties
* Keep Spring dependency management and build file data in Gradle LSTs
* Cascade drops in migrations replayed on the embedded Postgres
* Expand brace and ';'-separated globs in the MCP grep tool
* Use HTTPS when upgrading legacy Gradle wrappers
* Mask secret recipe options wherever a run displays, stores or exports them
* Build legacy Maven projects with a supported installed Maven
* Handle other official Gradle distribution hosts when upgrading old wrappers
* Restore old Gradle wrappers after LST prebuilds
* Package shaded reactor dependencies before Java compilation
* Preserve Java enum types in mixed Java and Groovy builds
* Retry old plugins missing Plexus utilities with Maven 3.8.9
* Select wrapperless Gradle by the project Java generation
* Resolve compatibility Maven distributions through configured repositories
* Use non-deprecated J.MethodDeclaration constructor in JavaScript symbol test
* Upgrade Gradle wrapper to 9.9.1
* Prune Gradle feature scans and preserve the first failed promotion

### CLI v4.12.10 (2026-11-15) {/* #v4.12.10 */}

_Based on [OpenRewrite 8.108.1](https://github.com/openrewrite/rewrite/releases/tag/v8.108.1)_

#### What's Changed
* Pin google-auth-library-oauth2-http to 1.57.0
* Don't fail a JVM build over module-info.java
* Drop removed `dimensionsBeforeName` argument in `SearchIndexingGoTest`
* Bazel-built LSTs carry the repository's Java, Kotlin, and Scala autodetected styles

### CLI v4.12.9 (2026-11-13) {/* #v4.12.9 */}

_Based on [OpenRewrite 8.107.3](https://github.com/openrewrite/rewrite/releases/tag/v8.107.3)_

#### What's Changed
* Rewrite Flyway and Liquibase SQL for pglite in one place, and handle plpgsql
* Detect a single-project Gradle build that has no settings file
* Detect styles for Gradle build scripts, Groovy sources, and POMs
* Read back LSTs containing HCL or Python comments
* Keep inline HCL comments inline when reading LSTs from older CLIs
* Add an environment column to repos.csv and apply the build environment to every build tool
* Fail a JVM build that parsed its own source without types, and add --clean to sync-csv
* Fail only the repository whose moderne.yml won't parse, not the whole build or publish
* Serve Bazel mini-builds from a persistent worker
* Add --window to agent chat to show what the agent reads, and remove mod tray
* Fail a modw.cmd version lookup that returns nothing, and report its URL and status
* Drop the unused Apache MINA SSHD dependency
* Speed up git line history on monorepos with many merges
* Ignore .moderne in a linked git worktree
* Build Bazel py_* targets into Python LSTs
* Record local searches and navigations as telemetry
* Keep a clone when git cannot store a case-colliding remote ref on a case-insensitive filesystem

### CLI v4.12.8 (2026-11-11) {/* #v4.12.8 */}

_Based on [OpenRewrite 8.104.0](https://github.com/openrewrite/rewrite/releases/tag/v8.104.0)_

#### What's Changed
* Read the declaration that holds a line, follow calls down several levels, and say which package each declaration of a simple name is in
* Show each declaration of a name with its line, read a type's header whatever --lines prints, and print the code along a chain
* Read Maven Central and the plugin portal through CGP's caches in build-windows
* Look a member up by its type's simple name
* Apply recipe results to files whose names hold a backslash
* Expand a leading ~ in every path argument, not just the few that handled it
* Strip database qualifiers and LOCK statements from Flyway DDL for pglite
* Find a member of a nested type by the names a developer writes
* Upgrade sqlite-jdbc to 3.54.1.0
* Name the repositories a search did not go through, keep references with --lines 0, and answer a working set's --in from the dependency it records
* Resolve exported types in Bazel targets and name real GAVs in their search index

### CLI v4.12.7 (2026-11-09) {/* #v4.12.7 */}

_Based on [OpenRewrite 8.101.6](https://github.com/openrewrite/rewrite/releases/tag/v8.101.6)_

#### What's Changed
* Know JavaScript's runtime globals and Go's standard library by name
* Navigate past the traps agents fell into
* Give Node.js the heap a container leaves the CLI's children
* Read Maven Central through the Code Genome Project's Maven cache instead of Artifactory
* Collect complete Gradle composite metadata without task cycles
* Resolve a Ruby project's gems from its gemspecs and Gemfile when it has no lockfile
* Print a declaration from its doc comment to its end, and what it refers to
* Rank the artifacts a repository uses for a name it never references
* Name a primitive or array parameter by its type when the index is assembled
* Declare the artifact a pom or Gradle build publishes in its build file
* Find a constructor's end by the name its extent is recorded under, and write a constructor as \<init>
* Read a package's file through Moderne when --in names one in a working set
* Say how many of the repositories searched a search matched in, and what matches counts
* Print a constructor as \<init> in the CLI's own symbol listing too
* Answer a name written twice on a line with the constructor the line calls
* Match repo: in a working set by the origin and path the search prints
* Give a name on a line to a later constructor call only in place of a reference
* Stop writing the CLI changelog from the docs workflow
* Skip role and grant statements Liquibase sends the embedded Postgres
* Say where each name a declaration refers to is declared
* List the repositories a search matched in with --output=repositories, and say when a count is a lower bound
* Name the files a count could not finish, label a reference by the package that declares it, and say when Moderne is being replaced
* Find the declaration that holds a line of a file
* Say what a type extends and implements, each with where it is declared
* Look a name written without its package up in every package
* Find the constructor that holds a line
* Find the declaration that holds any line of a file, and the handler an annotation belongs to
* List the organizations flat with organizations show --json --depth 0
* Resolve the login callback URI before parsing the authorization response

### CLI / DX v4.12.6 (2026-11-08) {/* #v4.12.6 */}

_Based on OpenRewrite 8.101.3_

#### What's Changed
* Attribute ColdFusion names to the ForgeBox packages they come from
* Keep a select:file file's notes when a search attributes it to its repository
* Give each build step its own LST directory when two open the same source set
* Let mod \<agent> chat start in a git repository, as list, build and run do
* Remove Windsurf, which is retired, from chat, agent config and agent tools
* Publish LSTs to a directory
* Keep V3 edits distinct when destination paths collide
* Preserve V3 generated files across recipe cycles
* Preserve captured dependency types during V3 conversion
* Say how a name is written without 'spelling'
* Navigate code by its symbols: mod navigate definition, read and symbols
* Restore template attribution for captured classes without a hierarchy
* Preserve converted JavaSourceSet classpath membership and GAV coordinates
* Navigate a working set from its own LSTs

### CLI v4.12.5 (2026-11-07) {/* #v4.12.5 */}

_Based on OpenRewrite 8.101.2_

#### What's Changed
* Index JavaScript and TypeScript for code navigation

### CLI v4.12.4 (2026-11-07) {/* #v4.12.4 */}

_Based on [OpenRewrite 8.101.1](https://github.com/openrewrite/rewrite/releases/tag/v8.101.1)_

#### What's Changed
* Give a source set built on Java 8 its JDK's class library
* Drop jars the JDK can't open from the parser classpath
* Put a Gradle source set's own compiled classes on its parser classpath
* Fall back past recipe versions a repository lists but refuses to serve
* Detect a lockfile-less JavaScript project's package manager from packageManager or configuration files
* Match Node.js installations against full engines.node ranges, not just major versions
* Skip Flyway and Liquibase migrations that only set up test databases
* Name a symbol's own dependencies in its match note
* Bound the Eclipse build step and read WEB-INF/lib for web projects
* Retry a Maven build on the plugin versions Maven 3.8 chose
* Discover Bazel workspaces from workspace markers, not orphan BUILD files
* Unblock complete Gradle prebuilds across daemon and JVM requirements
* Apply recipe-run patches to repositories that are linked git worktrees
* Recover Maven JDK mismatches and package reactor artifacts needed by copy/unpack
* Pass the options after -- through to the agent a chat launches
* Stop writing apply.whitespace=fix into the repository's git config in mod git apply
* Skip Clover in Maven prebuilds and log the plugin retry into build.log
* Match code search queries in any case by default
* Support the Devin CLI in mod devin chat
* Build and index ColdFusion LSTs
* Make code search that ignores case about as fast as case:yes
* File what a chat's agent creates under one revision in Moderne
* Index Go, Ruby and ColdFusion for code navigation

### CLI v4.12.3 (2026-11-04) {/* #v4.12.3 */}

_Based on [OpenRewrite 8.99.0](https://github.com/openrewrite/rewrite/releases/tag/v8.99.0)_

#### What's Changed
* Suppress CVE-2026-33117 on non-keyvault Azure jars permanently
* Add mod config get to print a configuration value
* Search one file of a repository on its own
* Ask sym: for one overload, and say which overload a symbol is
* Test a sym: name against a file's symbol heads, not its every reference
* Add mod definition to read the declaration of a name in a file
* Let modw.cmd reach the repository through a TLS-inspecting proxy
* Index a Java file the parser failed on by parsing it again without its javadoc
* Ship only the Java 25 parser in the fat jar
* Index a method reference as a call of the method it resolved to

### CLI v4.12.2 (2026-11-03) {/* #v4.12.2 */}

_Based on [OpenRewrite 8.97.1](https://github.com/openrewrite/rewrite/releases/tag/v8.97.1)_

#### What's Changed
* Let another program read the license key and the Code Genome Project token, with --reveal
* Link the distributions' runtime from Zulu 25.38.109
* Regenerate the V3 tag registry for the COBOL trees rewrite-mainframe 3.7 changed
* Replace deprecated Kotlin DSL container delegates
* Take the rerun of every recipe fix and the shipping steps out of AGENTS.md
* Skip Maven formatters, Modernizer and a project's own rewrite plugin in mod's builds and checks
* Tell a session that the sessions it starts join the changeset by syncing it, reviewers too
* Have a reviewer the recipes guide asks for join the changeset with a part of its own
* Name a changeset's repository in its remote the way Moderne does when the changeset holds it at more than one branch
* Check out what a repos.csv names when re-syncing an existing clone
* Point HttpClientSenderTest's stalled-handshake test at the address its black hole listens on
* Run JS recipes on a CLI-chosen Node.js 22.15 or newer
* Mark a cloneless git directory seeded once its seed is done, and seed again one marked without its base
* Wait on a changeset's fetch for as long as Moderne keeps answering it

### CLI v4.12.1 (2026-11-01) {/* #v4.12.1 */}

_Based on [OpenRewrite 8.96.5](https://github.com/openrewrite/rewrite/releases/tag/v8.96.5)_

#### What's Changed
* Make ChangesetPushTest's landed-without-an-answer case pass on git 2.51 and later
* Add --device-code to mod config moderne login
* Device code login follow-ups: transient polls, single-statement errors, PAT tag
* Tell a self-hosted Moderne DX which auth server URL to configure
* Resolve Backpatch Alliance releases in the build
* Read --prompt from a file and hand agents prompts too long for the command line
* Take --model and --effort on Claude, Copilot and Kiro chats
* Accept any Azure Blob endpoint and route by configuration
* Learn a self-hosted Moderne DX's auth server from its /cli/config
* Skip statements pglite cannot run during offline jOOQ codegen
* Generate QueryDSL code from Liquibase on the embedded Postgres
* Take the Backpatch Alliance's json-smart and picomatch backpatches
* Move the Cloud Storage client to google-api-client 2.9.2
* Trust the macOS keychains by default, alongside Java's certificate authorities
* Resolve recipes from the Code Genome Project with one username and token

## October 2026

### CLI v4.12.0 (2026-10-28) {/* #v4.12.0 */}

_Based on [OpenRewrite 8.95.0](https://github.com/openrewrite/rewrite/releases/tag/v8.95.0)_

#### What's Changed
* Push the Chocolatey package with a deploy key instead of a personal access token
* Name recipe() among what --syntax=sql reads, in mod search's help and the factory guide
* Assert jmods on the obfuscate task instead of at configuration time
* Write a canceled run's Canceled trace rows in batches
* Bound the V2 LST fragments mod run holds in memory to the heap it was given
* Remove incubation notes
* Revert "Bound the V2 LST fragments mod run holds in memory to the heap it was given (#4929)"
* Link changesets under their organization's id
* Rename the recipe project template `package.json` file
* Match DuckDB 2.x macOS native name when stripping platform natives
* Fold mod \<agent> factory and team join into mod \<agent> chat
* Compile and check Gradle platforms and composite roots instead of failing on a missing task
* Give the JavaScript and C# RPC servers their own logs, and bundle RPC logs
* Run a recipe in Moderne over the repositories a changeset found
* Ignore engines.node in the JavaScript dependency install
* Rejoin a run in Moderne that the same mod run already queued
* Normalize line endings in RemoteRunTest rejoin assertion for Windows
* Keep Gradle 9's JDK 17 floor when the build declares a Java toolchain
* Support the Pi coding agent in mod pi chat and mod config agent-tools
* Size an agent's builds and sessions to the machine it runs on
* Record the failing build step, and read a crashed process's cause into the failure reason
* Give each CLI changelog release a stable anchor and replace it on re-runs
* Fail the build when a default JavaScript, Python or .NET build step fails
* Preserve complete CSV records when copying and aggregating data tables
* Let call: name a type alone, and suggest ..* when a .* glob finds nothing
* Keep mod build from stalling and running out of heap while recording git line history on large monorepos
* Look for error markers only in files the edit pass writes
* Resolve Maven Central as Maven does and make no-maven-central a no-op
* Remove the LST download sync trace test, which races its stub server
* Find a call to an inherited method by its receiver's type with ref.call:
* Let mod's Maven tests pass on a machine whose settings.xml mirrors Central
* Keep a V3 file whose negated precondition its header can't decide
* Keep V3 files that reach a precondition's type through an import or a subtype
* Stop deeply nested expressions from failing Bazel LST builds
* Send the encrypted password doctor test's Maven Central probe to its own server
* Count every call through an ancestor's method, and note the method it resolved to
* Tell overloads apart with an argument list in call:
* Suggest mod login, and separate its bullet lines from the text above them
* Honor a Maven resource's includes, and emit a file two source sets share once
* Record the LST each shard holds a repository from, and digest an index by what it holds
* Build every CLI distribution in Gradle, so CGP publishes the snapshots
* Cap a V2 LST fragment by estimated heap when it is written
* Take the tag trigger and the steps that released a tag out of release.yml, so that CGP releases the CLI
* Keep each Bazel mini-build to its own target when actions share an exec root, as on Windows
* Skip the build of a step whose validation failed, rather than failing it with an NPE
* Bind JVM and system metrics off the main thread
* Load sqlite-jdbc's native library from the CLI home
* Resolve a source-type filter's root classes on first lookup
* Read each V3 source set's trees from the names discovery listed
* Release type-table readers that finished writes and index parts still hold
* Convert a V2 LST to V3 a source file at a time
* Read CSV on the calling thread with an 8K buffer
* Prefer the JDK a repository's GitHub Actions build workflow sets up
* Stop rewriting a repository's global.json during mod build
* Bump Jackson to 2.21.8 for CVE-2026-110879
* Put the Android Gradle Plugin DSL jars on Android modules' buildscript classpath
* Say what each repository's push to a changeset came to, ref by ref
* Say what a run in Moderne and a sync came to in counts that carry their units
* Document releasing the CLI from CGP instead of a tag
* Expose full code search and recipe guidance in CLI help
* Time Maven repositories, recipe metadata and the artifact store in doctor
* Add CLI option to allow starting coding agents through a launcher script
* Check a session can work before the agent starts, and keep startup out of the way
* Let a parent see, steer and stop agent sessions through Moderne
* Write the CLI reference with \n line endings on Windows too
* Escape the working set's path in CodexRolloutTest's rollouts so they parse on Windows
* Verify with mod exec's commands, and bundle any recipe project with errors that say why
* Tell a session that starts others how to drive them
* Remove `mod git clone`, which has been broken since v4.2.2, in favor of `mod git sync`
* Keep the push receipt's field names through obfuscation
* Ask for no telemetry flush once the JVM is shutting down
* Keep tests from saving the CLI's configuration in the developer's own CLI home
* Read a file's body only when a recipe needs it
* Generate the lazy tree proxies' overrides in a fixed order, the same on every platform
* Let a fresh checkout take the generated V3 tree code from the build cache
* Ship the bundled JDK type tables in a jar of their own, so no test waits on generating them
* Check pull requests with build-windows and cgp alone, and run the integration tests in a nightly workflow
* Read and write CGP's build cache from build-windows, with the OS in each test task's cache key
* Keep only the stretch of a very long line around each search match
* Request Intel macOS 10.15 wheels so the Python engine bundle resolves orjson
* Run the CLI reference push only when dispatched, as CGP's release does at its tag
* Find the installed CLI's AOT cache in the wrapper's slot

### CLI v4.11.0 (2026-10-18) {/* #v4.11.0 */}

_Based on [OpenRewrite 8.93.11](https://github.com/openrewrite/rewrite/releases/tag/v8.93.11)_

#### What's Changed
* Add `mod <agent> factory`, with `mod graphql` and one-off recipe bundles
* Tell agents the diff, not SourcesFileResults, is what a run changed
* Fix total count for `mod git sync csv`
* Fix help messages not to render `null`
* Avoid ε in title when generating dev center dashboards
* Reject a missing Maven settings file, and share one ~ expansion helper
* Join a changeset with `--changeset` on `sync moderne`, put a team on it with `mod <agent> team join`, and search or run on Moderne with `moderne://`
* Start a factory without an objective, approve its tool use without asking, and have Codex wait for Moderne's tools
* Write the types a marker holds as slots in the scope's type table
* Hint a factory to spend teams sparingly: a piece at a time, a sample before the herd, a shard per session
* Support the `repo:` filter in trigrep search
* Escaping/input sanitization fixes for GenerateDevcenter when embedding content
* Print progress during the wrapper's first-run setup
* Record commit history on V3 LSTs, and search code by who last changed it
* Add Scala source sets to Maven, Gradle builds
* Fix `mod config moderne login --with-token` using stdin
* Look up fetched NuGet packages under their lowercase version folder
* Read `types.bin` without memory-mapping in `SourceSetStoreMarkerTypesTest`
* Remove what remained of the Pi-based `mod factory`
* Don't rebuild the MCP LST when a watcher event fires for an unmodifie…
* Make doctor's proxy fix a command that actually parses
* Suggest a proxy when an established connection is reset
* Make every mainframe kind a path in one kind tree
* Note on each match what the filter that matched it knew
* Show match notes in mod search, trigrep_search and remote searches
* Name the declarations holding a match when a search asks
* Let type: mainframe read only mainframe repositories, as the default pipeline does
* Keep a search's view of which shard answers for a repository
* Look up only the jars a source set's build compiled against when converting to V3
* Let mod publish --sync-csv --full build every repository, whatever its lock row records
* Give up on an LST's conversion to V3 after a timeout, and note in convert.log why one failed
* Keep a conversion given up on to its share of the sync until it stops, and stop it at its next file
* Stop a --sync-csv build step stuck past its budget, and let a child, not the CLI, die out of memory
* Record the id rewrite-mainframe 3.3.0 gives a COBOL preprocessor word
* Print a search or run in Moderne as a search or run of a working set prints it
* Let agent sessions work through mod where MCP is not approved
* Name an organization by its name or part of one in moderne:// and --org
* Sum up --output=summary over the whole search instead of a repository at a time
* Give each mainframe extractor a file of its own, and let one place a name exactly
* Keep every mainframe name upper case in the index, however a member writes it
* Expect a summary's last line without the line break after it, which is CRLF on Windows
* Find a Control-M job, its folder, calendars and conditions by name, and what it runs
* Find a load module by name, from the deck that links it and the listing of what it holds
* Count any use of a level-88 condition name as a use of the item it is declared under
* Search the text a phrase spans across lines, where a shard keeps one
* Let a copybook declare its own member name, so sym: finds it
* Find a data set by the name a job writes and the name it resolves to, and every name an IDCAMS deck defines
* Let a COBOL program, section and paragraph hold their lines, so a match shows them
* Find an IMS database, segment, field, PSB, transaction or screen by name, and every deck that uses it
* Print a search match's notes below its line, after the info icon, as rich output prints a search result's description
* Find a COBOL phrase across the lines it is written on
* Find the DB2 tables and cursors a COBOL program's EXEC SQL names, and what it does to each table
* Read a link-edit deck a job writes in its stream as a link-edit deck
* Find an assembler program, its sections, data and macros by name, and what it calls
* Find the DB2 objects DDL and bind decks declare, and what each statement names
* Find the CICS files, queues, transactions and maps a COBOL program names, and the IMS segments, MODs and PSBs
* Grow a write buffer past 1 GiB by doubling, and name the file whose tree is too large to write
* Read Db2 utility decks and the DB2 decks a job writes in its own stream, and find what they name
* Skip a file whose tree is too large to write, and say in the build log and console what a build leaves out of a file
* Find a phrase across a JCL, assembler or IMS gen member's comment lines
* Say which files a build step leaves out for their size, in the build log and once for the repository on the console
* Show the DB2 table note as it prints, below the line after ℹ

### CLI v4.10.1 (2026-10-14) {/* #v4.10.1 */}

_Based on [OpenRewrite 8.93.7](https://github.com/openrewrite/rewrite/releases/tag/v8.93.7)_

#### What's Changed
* Pin ClassGraph to 4.x
* `DependencyInsight` no longer reports each Gradle dependency twice in projects that have a `gradle.properties` file, or marks that file as a match. LSTs built with 4.9.2 or 4.10.0 keep the duplicates until they are rebuilt
* Keep trigrep regex narrowing from dropping files the regex matches
* Narrow trigrep regex and structural candidates from the rarest trigrams, once per file
* Converting LSTs to the V3 format builds npm, pip and Go dependency type tables concurrently, and for Go only for the module versions a build compiles, making conversion of JavaScript, Python and Go repositories many times faster
* Recipes scoped to a module, such as those using `ModuleHasDependency` as a precondition, now apply to a Gradle project's `gradle.properties`. LSTs need to be rebuilt to pick this up
* Hold a repository too large for one shard in pieces that answer only together
* Code search finds npm usages attributed to separate declaration packages and supports runtime-version filtering when builds provide verified npm identity and version metadata
* Run every Gradle the CLI forks with a plain console
* Converting LSTs to V3 asks a registry for a package it doesn't serve once per run, not once for every source set that depends on it. A monorepo with unresolvable dependencies no longer stalls conversion for hours
* Fixed `mod claude chat` on Windows dropping keystrokes at the agent's interactive prompt
* Drop SectionReader's unreachable zstd-frame path
* Decompress a type table straight off its mapping
* On Windows, the CLI now installs on machines whose endpoint security blocked unpacking the bundled Java runtime, and a failed unpack now stops with an error instead of reporting "Cannot find Moderne CLI JAR"
* Query the git index in place, and reload it when its file changes
* Bazel: Rebuild every target a changed file can affect in an incremental build
* Keep JVM warnings off the wrapper's stdout
* `sym:` and type filters such as `ref:` accept a wildcard in an unqualified name (`sym:get*`, `ref:*List`), and `sym:/regex/` is always searched as a regex

### CLI v4.10.0 (2026-10-12) {/* #v4.10.0 */}

_Based on [OpenRewrite 8.93.3](https://github.com/openrewrite/rewrite/releases/tag/v8.93.3)_

#### What's Changed
* One trigrep per tenant: shards of whole repositories, segment postings over resolved names, and a build's index as the one thing assembled
* Assemble a converted build's index where the build is, not in the temp directory the swap discards
* Map a rune on a file boundary past empty files, so a search does not spin on one
* Read a shard's trigram table and section indexes where it is mapped, so an open shard holds no heap for them
* Sweep the tenant's shards several at a time, widening as shards come back without filling the page
* Keep the Bazel build bar's percentage on the count it shows while the target total grows
* More efficient check in `EclipseBuildStepTest`
* Record the created commit's SHA in the commit trace
* Sweep every shard of a trigrep index at full width, for readers that want every match
* Stop `mod build` silently skipping Maven
* JvmLstDependencies to skip remote lookups for IntelliJ Platform local jars
* Fix `mod study` to honor `--json` options
* JvmLstDependencies to skip remote lookups for a build’s own modules
* Give Bazel java_test and java_binary targets their compile classpath
* Locate each type-table chain entry once
* Build and run pip recipe packages a working set holds as source
* Fail Maven builds loudly on validation errors
* Let the trace analyzer page scroll so the data table stays reachable
* Read trigrep `file:` values as Sourcegraph-style path regexes
* Build a converted source set's npm, pip, Go and NuGet type tables from packages fetched by coordinate
* Keep secrets out of moderne.yml, in the OS keychain or a secrets file
* Report a failed `nuget.config` write as a warning, not a stack trace
* Reject unconstrained searches and expose precise trigrep evidence

### CLI v4.9.2 (2026-10-10) {/* #v4.9.2 */}

_Based on [OpenRewrite 8.93.0](https://github.com/openrewrite/rewrite/releases/tag/v8.93.0)_

#### What's Changed
* Incorporates the latest version of OpenRewrite ([v8.93.0](https://github.com/openrewrite/rewrite/releases/tag/v8.93.0)) to improve code parsing accuracy and recipe execution reliability.
* Count only aspect-eligible targets in the Bazel build progress bar
* Rebuild the packages that load a changed .bzl instead of escalating to a full build
* Break BazelHarvest down into BazelHarvest, BazelTargetOutput and BazelTypeTables
* Read each Bazel source set's dependencies.bin once when resolving missing type tables from local jars
* Accept Bazel query syntax in targetExpression
* Restyle the agent tools browser with the Moderne design system
* Attach JavaProject + GradleProject + BuildTool to gradle.properties
* Pass configured Maven settings and package repositories to every recipe resolver
* Negative cache for misses in JvmLstDependencies
* Strip the -beta suffix from the Chocolatey download URL
* Say why modw is downloading the Moderne CLI
* Stop latest.release from picking milestones and release candidates
* Report a failed Bazel query by Bazel's errors, and log why an incremental build escalated
* Don't apply git ignore rules in the Bazel per-target build
* Match the parse aspect's BEP key when Bazel appends its resolved parameters

### CLI v4.9.1 (2026-10-07) {/* #v4.9.1 */}

_Based on [OpenRewrite 8.92.18](https://github.com/openrewrite/rewrite/releases/tag/v8.92.18)_

#### What's Changed
* Search for the calls and references that come from a dependency, by name and version
* Show each search match under the class and method that enclose it
* Point at the first failed repository, and suggest build trace commands only when building more than one
* Find Go files in mod search after converting V2 LSTs that store empty spaces as null
* Convert a V2 LST to V3 a fragment at a time, without holding each scope or its types in memory
* Stop a repository's markers from being replaced by another marker with the same id
* Resolve a variable's body with the unsafeSet that keeps its flags
* Resolve six dependency vulnerabilities in Jackson, Maven and the embedded Kotlin compiler
* Keep a searched shard's symbol tables small, and let an index bound how many shards hold theirs
* Stop a prompt longer than 4,096 characters from failing an agent chat after its session ends
* Build search match context from the newlines the index stores
* Record why a build failed in its trace, and group builds that failed alike in the analyzer
* Show why a build failed in the mod build output, and group failures by reason
* Resolve a converted LST's dependencies through the configured Maven settings, mirrors included
* Escape `<` and `{` in the CLI reference so moderne-docs can parse it as MDX
* Write nuget.config through a temp file and rename it into place
* Let a configured timeout bound how long a repository's exec command runs
* Retry the nuget.config rename when Windows denies access
* Accept a username and password for artifact repository env var config
* Convert a V2 LST to V3 without language processes or a copy of the Maven reactor per module, and keep edits to a module's resolution
* Point spectator-reg-atlas at the CLI's own Jackson

### CLI v4.9.0 (2026-10-04) {/* #v4.9.0 */}

_Based on [OpenRewrite 8.92.17](https://github.com/openrewrite/rewrite/releases/tag/v8.92.17)_

#### What's Changed
* Read an unquoted proxy port from moderne.yml
* Say what a receive-pack failure was caused by
* Index a chain's readers by package
* Decode only the package pool of a reader a chain indexes
* Stop recording metrics twice into per-task modjava registries
* Open a session on a changeset before the agent runs, and close it however the agent exits
* Skip CycloneDX tasks during the Gradle metadata prebuild
* Share one set of CHD parameter tables across readers
* C#: Defer C# nuget.config write until engine starts
* Carry data tables to a changeset as git notes
* Search the latest build of each partition
* Cap each recipe's work on one source file at 10 minutes
* Honor Retry-After on LST downloads from the tenant, and stop requesting an origin's LSTs while its SCM is rate-limited
* Unify fix suggestion markup
* Say which JDKs were skipped because they failed to start
* Require a license for private code on self-hosted forges and in mod mcp
* Checkout to a changeset: keep the agent running, keep the branch, skip what has no LST, say why a fetch failed
* Agents add their follow-on changes to the recipe run's data tables
* Skip docker-compose-maven-plugin goals during Maven builds
* Fix Windows-flaky ClonelessGitTest push to origin
* Finish a canceled run's data table aggregates
* Count repositories built under another organization as skipped in the `mod publish --sync-csv` summary
* Resolve RELEASE against the wrapper's own distribution repository
* Join a changeset with its data tables and message board, and split a sync with --shard
* Run MODERNE_BUILD_TOOL_COMPILE and MODERNE_BUILD_TOOL_CHECK the way the build runs Maven and Gradle
* Point FileUtils.sanitize at its moderne-saas copy
* Resolve Flyway locations and dynamic SQL for offline jOOQ codegen
* Remove unused JavaRuntime.findRtJar, selectModJavaHome and Run.javaHome
* Check the license in mod doctor
* Remove outdated LST download references from `mod build`
* Check the Node.js 14 minimum in mod doctor
* Record a Java version the build uses, not an unreplaced POM placeholder
* Tell agents to describe a data table and its columns when they note it
* Fix recipes from source on a changeset: build them where they are checked out, compare runs, and share the fix
* Regenerate the V3 tag registry for the C# trees rewrite 8.92.16 changed
* Commit a run's result onto a branch an earlier attempt left at the base
* Commit the binary files a recipe run changed, such as the Gradle wrapper jar
* Start a V2 to V3 conversion's RPC servers the way mod build and mod run do
* Commit to a changeset's message board as the session that checked it out
* `mod git commit` accepts `-a`/`--all` to stage a recipe run's changes and commit them in one step.
* Skip JREs when detecting JDKs, and report them in mod doctor
* Walk a decorated recipe once when deciding whether to cache it
* Give Claude Code, Codex and Copilot chat sessions the tenant's MCP server
* Run npm recipe packages from source in a working set
* `mod postbuild search index` builds an organization-wide trigram index
* Tell agents how to scope a Moderne run to chosen repositories, and how to record a recipe issue
* Note what each recipe project lists on its tree, for the changeset it is pushed to
* Build against rewrite 8.92.17, and convert a V2 LST to V3 without starting Node or Python
* Find a file in every repository of a compound shard when a query combines terms
* End agent chat sessions cleanly, accept a push that undoes a change, and say where recipe repositories came from

## September 2026

### CLI v4.8.10 (2026-09-28) {/* #v4.8.10 */}

_Based on [OpenRewrite 8.92.11](https://github.com/openrewrite/rewrite/releases/tag/v8.92.11)_

#### What's Changed
* OpenRewrite 8.92.11

### CLI v4.8.9 (2026-09-27) {/* #v4.8.9 */}

_Based on [OpenRewrite 8.92.10](https://github.com/openrewrite/rewrite/releases/tag/v8.92.10)_

#### What's Changed
* Write the name index into assembled search shards
* Introduce minimal Node version (14)
* Write trace CSV timestamps as ISO instants
* Record .NET dependency resolution time in the build trace
* Record the data tables each repository produced so mod study stops walking the organization
* Count a repository shared by suborganizations once, and run it once
* Pin httpclient5 to 5.6.4 to restore authenticated proxy support
* Bound the resource build step and stop attributing leftover Java
* Build a repository once per `mod publish --sync-csv`, whatever organizations list it
* Sync LSTs the tenant holds from the SaaS instead of the internal artifact store
* Take a polyglot engine permit when the engine starts, not when the recipe prepares
* Aggregate data tables per organization during mod run (mod config features pre-study)
* Detect line separators when PreStudyTest reads an aggregate back
* Check a working set out to a Moderne changeset and push to it

### CLI v4.8.8 (2026-09-23) {/* #v4.8.8 */}

_Based on [OpenRewrite 8.92.8](https://github.com/openrewrite/rewrite/releases/tag/v8.92.8)_

#### What's Changed
* Scope an unpartitioned Bazel build to its enumerated targets
* Match whole rule kinds when enumerating the Bazel target universe
* Name the generating machine's JDK, not a repository the consumer may not have
* DevCenter report: Morpheus design system
* Skip the recipe cache for composites that wrap an RPC engine recipe
* CLI changelogs to name OR version explicitly
* Apply, commit, rebase and push a recipe run with no clone
* Keep a clone URL from becoming a second command
* Revert "Skip the recipe cache for composites that wrap an RPC engine recipe" (#4711)
* Give the metrics writer a private lock
* Search the SaaS v2 recipe marketplace in `mod config recipes moderne install`

### CLI v4.8.7 (2026-09-21) {/* #v4.8.7 */}

_Based on [OpenRewrite 8.92.6](https://github.com/openrewrite/rewrite/releases/tag/v8.92.6)_

#### What's Changed
* Use full configured Go environment when building Go RPC binary

### CLI v4.8.5 (2026-09-16) {/* #v4.8.5 */}

_Based on [OpenRewrite 8.92.3](https://github.com/openrewrite/rewrite/releases/tag/v8.92.3)_

#### What's Changed
* Upgrade `csv-parse` to 7.0.2
* Don't take `gradle` directory as an executable
* Exempt the loopback recipe registry from a configured proxy
* Register `PlainText.Snippet` in the V3 tree codec so text search results serialize

### CLI v4.8.4 (2026-09-14) {/* #v4.8.4 */}

_Based on [OpenRewrite 8.92.2](https://github.com/openrewrite/rewrite/releases/tag/v8.92.2)_

#### What's Changed
* Additional memory lock around Go RPC server
* Fix conditional bazel configuration unconditionally winning 
* Bound a build step by its timeout rather than each project within it
* Make trigrep error messages clearer
* Stop scrubbing NODE_EXTRA_CA_CERTS so npm trusts private CAs
* Bound the Go and Ruby build steps by a timeout
* Shut down every Bazel server the build started; drop --max_idle_secs
* Expand npm and pip recipes in `mod config recipes tree`
* Skip install scripts in JavaScript builds, generating Prisma Client in their place
* Cap every child's committed memory below the cgroup budget
* Re-read repos-lock.csv when a writer replaces it mid-download
* Exit red when a run's final lock flush is lost
* Resolve the Bazel CLI distribution from the configured repository
* Run MODERNE_BUILD_TOOL_CHECK in JavaScript and Python repositories
* Run the Maven wrapper by a path relative to its build directory
* Bound an S3 LST upload's wait and rebuild the client after a timeout
* Keep git credentials after a rejected clone, and exit 0 on partial success
* Read ~/.git-credentials when no credential helper is configured
* Download public S3 LSTs without usable AWS credentials

### CLI v4.8.3 (2026-09-10) {/* #v4.8.3 */}

_Based on [OpenRewrite 8.92.1](https://github.com/openrewrite/rewrite/releases/tag/v8.92.1)_

#### What's Changed
* Give the Go RPC server its own log instead of the build log
* Give the Python RPC server its own log, and each server its own metrics file
* Bundle the Python engine against Python 3.12 so releases stop shipping without it
* Serve build logs the trace records with absolute paths

### CLI v4.8.2 (2026-09-09) {/* #v4.8.2 */}

_Based on [OpenRewrite 8.92.1](https://github.com/openrewrite/rewrite/releases/tag/v8.92.1)_

#### What's Changed
* Incorporates the latest version of OpenRewrite ([v8.92.1](https://github.com/openrewrite/rewrite/releases/tag/v8.92.1)) to improve code parsing accuracy and recipe execution reliability.

### CLI v4.8.1 (2026-09-09) {/* #v4.8.1 */}

_Based on [OpenRewrite 8.92.1](https://github.com/openrewrite/rewrite/releases/tag/v8.92.1)_

#### What's Changed
* Incorporates the latest version of OpenRewrite ([v8.92.1](https://github.com/openrewrite/rewrite/releases/tag/v8.92.1)) to improve code parsing accuracy and recipe execution reliability.

### CLI v4.8.0 (2026-09-02) {/* #v4.8.0 */}

_Based on [OpenRewrite 8.91.4](https://github.com/openrewrite/rewrite/releases/tag/v8.91.4)_

#### What's Changed
* Add daily repository backup workflow to S3
* Open the agent on a partial sync and fill the agent trace from its transcript

### CLI v4.7.5 (2026-09-01) {/* #v4.7.5 */}

#### What's Changed
* use Invoke-RestMethod to resolve CLI version in get-mod.ps1
* Commit the regenerated V3 tag registry
* Add `mod login`, and sync the recipe marketplace on login
* Start a coding agent on a synced organization with `mod <agent> chat`
* Make `mod` available immediately after install, without sourcing the shell rc
* Run the prompt to completion with `mod <agent> chat --unattended`
* Validate login with `currentUser` instead of the admin-gated `users` query
* End an inline COBOL comment at column 72
* Survive a vendored engine bundle that cannot be renamed into place

## August 2026

### CLI v4.7.3 (2026-08-30) {/* #v4.7.3 */}

#### What's Changed
* Retrieve a pip package that installed no recipes from its dist-info on disk

### CLI v4.7.2 (2026-08-29) {/* #v4.7.2 */}

#### What's Changed
* Find a pip bundle's dist-info inside the venv the sidecar installs it into
* Make a dry run legible, and stop the harness scoring what builds regenerate

### CLI v4.7.1 (2026-08-28) {/* #v4.7.1 */}

#### What's Changed
* Stop stashing the working tree around TypeSync
* Definalize a tree node whose package nests deeper than one segment
* Resolve and download the CLI from the Code Genome Project by default
* Let the compiler hold trigrep's search invariants
* Retire noMavenCentral in favor of settings.xml mirrors
* Add mod config recipes jar retrieve to record a recipe's classpath
* Name the retrieve JSON fields explicitly so obfuscation cannot rename or drop them
* Make the CLI findable and legible to a coding agent
* Relay an npm archive the upstream streams without a length
* Skip the POSIX-path Sh dialect tests on Windows
* Build against rewrite-mainframe, and every member kind it reads

### CLI v4.7.0 (2026-08-26) {/* #v4.7.0 */}

#### What's Changed
* Dependency type tables for V2 to V3 LST conversion
* Index V2 object ids by the id instead of two hash maps
* Search COBOL, JCL and BMS with trigrep
* Make the CLI usable by an agent that cannot answer a prompt

### CLI v4.6.5 (2026-08-25) {/* #v4.6.5 */}

#### What's Changed
* Warning when configuring Go environment with bearer token
* Read a deferred tree from its root manifest
* Stamp the stat cache once a deferred run settles
* Resolve mod exec build tool variables for Maven and Gradle again
* Constrain log4j-api to 2.26.+ for CVE-2026-49844
* Pin the Go RPC engine to a toolchain that can decode what it reads
* Count a line match's offset instead of decoding up to it
* Compile a pattern once for a search, and compare a simple name in place
* Read a sym: glob as a glob, not as a regex
* Let ref: see a symbol whose name the shard stored inline

### CLI v4.6.4 (2026-08-23) {/* #v4.6.4 */}

#### What's Changed
* Resolve io.moderne and org.openrewrite only from Code Genome
* Stop symbol narrowing once it stops paying, and decode the rest against a local cursor
* Reclaim superseded LST cache slots whatever the artifact is named
* Create repository directories lazily in mod run --sync-csv

### CLI v4.6.3 (2026-08-19) {/* #v4.6.3 */}

#### What's Changed
* (V3) Never fail a recipe run because edit scratch could not be deleted
* Gate the MCP tray side channel on macOS, matching the tray app
* Skip NFS tombstones when clearing a source set's edit directory
* Build BMS map sets alongside COBOL and JCL
* Fix silently wrong trigrep results when two threads read one shard
* Resolve a type-table slot without holding the reader's monitor
* Benchmark the trigrep query path, and fix what it found
* MavenJavaVersionDetector now takes active profiles from maven config into account. Remove failed pom requests from SqlitePomCache
* Bump Jackson to 2.21.6
* Lease the MCP search index, and fix two defects found reviewing #4532

### CLI v4.6.2 (2026-08-17) {/* #v4.6.2 */}

#### What's Changed
* Merge npm packuments across the configured registry chain
* correct comments claiming MODERNE_JAVA_HOME rescues Intel macs
* Constrain the MCP grep tool's path argument to the repository root
* Fix recipe-generated classes failing to be written

### CLI v4.6.1 (2026-08-16) {/* #v4.6.1 */}

#### What's Changed
* Resolve COPY in a mainframe build, and stop routing the step through OmniParser
* Read back a COBOL LST: recurse into a composite that holds another composite
* Point pip at the PEP 503 index rather than the repository root
* Parent-load every mainframe LST type, not just the four visitors

### CLI v4.6.0 (2026-08-14) {/* #v4.6.0 */}

#### What's Changed
* Restore the create-recipe and create-organization skills
* Add Google Cloud Storage as an LST artifact source
* Include anonymous class type information in zoekt index
* Fail the repository that wedged a run instead of losing the whole run
* Add Ruby language support with RubyBuildStep
* Resolve recipes and their native packages through the connected Moderne tenant
* Delete the flaky RunStallSupervisor tests
* Detect the CSV line separator so npm recipe scopes resolve on Windows
* Resolve Windows subst drives when rebasing build tool paths onto the repository root
* Remove stale NpmExecutor parent-delegated package entry
* Pin nebula.release to 21.0.0 to unbreak tag releases

### CLI v4.5.2 (2026-08-12) {/* #v4.5.2 */}

#### What's Changed
* Drop the BouncyCastle exclusion now that jgit-gpg-bc 1.5.0 ships jdk18on
* Add Go to the build trace analyzer
* Resolve org.openrewrite and io.moderne artifacts from the Code Genome Project
* Upgrade pip packages through the resolver, not a --target install
* Parse WSAD/RAD projects that have no build tool at all
* Write JavaType flag bitmaps as 64-bit varints so high flags survive
* Accept Kotlin recipe sources in `mod config recipes active set`
* Take recipe bundle identity from the resolver

### CLI v4.5.1 (2026-08-10) {/* #v4.5.1 */}

#### What's Changed
* Restore type attribution on Gradle build scripts
* Build bazel type tables exactly once per dependency
* C#: in-process NuGet restore + fix V3 literal round-trip RPC desync
* Remove vestigial nebula integtest-standalone plugin
* Raise the CLI's thread stack size to 6 MB
* Don't harvest Bazel mini-builds from another workspace sharing the output base
* Skip git-commit-id-plugin during the Maven prebuild
* Stop injecting hardcoded NuGet sources during .NET LST builds
* Emit plain progress bar lines in claim order, with the values they were queued at
* Lock @moderne_cli repo staging against concurrent builds
* Revalidate SNAPSHOT dependency graphs even when resolved to a dated version
* Attach MavenResolutionResult markers to sub-module poms not parented to the reactor root
* Tag Gradle wrapper files with BuildTool(Gradle), matching the Maven handling

### CLI v4.5.0 (2026-08-05) {/* #v4.5.0 */}

#### What's Changed
* Fail `mod publish` when every repos-lock.csv update attempt loses the race
* Fail loudly when a V2 edit page cannot be read
* Skip maven animal sniffer plugin by default.
* Fix content search dropping matches after a non-ASCII rune in stitched shards
* Suppress jna/jna-jpms 2009 JDK CPE false positives
* Give V3 marker serialization the same Jackson limits as V2
* Keep LST paths repository-relative in V3 marker storage
* Fix offline jOOQ codegen gaps reported by bol.com against embedded pglite
* build: stop restating BOM-managed versions in the version catalog
* Index V2LstReader.findByPath by source path (fixes O(N*S) stall on file-generating recipes)
* Fix Bazel LST builds on Bazel 9 (JavaInfo/java_common no longer autoloaded)
* Kill wedged rewrite-rpc peer descendants when the CLI is terminated
* Pin npm to the repository's existing lockfileVersion
* Per-coordinate V3 type tables for C#, JavaScript, Go, and Python

## July 2026

### CLI v4.4.3 (2026-07-29) {/* #v4.4.3 */}

#### What's Changed
* Incorporates the latest versions of OpenRewrite ([v8.88.0](https://github.com/openrewrite/rewrite/releases/tag/v8.88.0)), the rewrite-gradle-plugin ([v7.38.0](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.38.0)), and the rewrite-maven-plugin ([v6.45.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.45.0)) to improve code parsing accuracy and recipe execution reliability.

### CLI v4.4.2 (2026-07-27) {/* #v4.4.2 */}

#### What's Changed
* Split oversize V2 LST partitions so they stay under the reader's load cap
* Bump log4j to 2.26.1 (CVE-2026-49844)
* Suppress moderne-cli report #1128 findings: msal4j CVE-2024-35255, commons-lang3 CVE-2025-48924, gotemplate4j CVE-2025-68120
* Renew the Kotlin CVE-2026-53914 suppression to 2026-10-01
* Fix the CVE-2026-53914 suppression rationale
* Handle race conditions during harvest
* Fix MCP server ignoring existing LST in favor of an incremental rebuild.

### CLI v4.4.1 (2026-07-23) {/* #v4.4.1 */}

#### What's Changed
* Validate trust/key store before persisting it to config
* Represent oversize source files as Quarks in the RPC project parsers

### CLI v4.4.0 (2026-07-22) {/* #v4.4.0 */}

#### What's Changed
* bound recipe-run HTTP senders with timeouts so a stalled repository can't hang the run
* resolve recipe by exact id before suffix fallback
* Generate a Maven toolchains.xml from installed JDKs
* Cache the wrapper's latest-version lookup with a per-channel TTL
* Offline jOOQ code generation during mass-ingest via embedded pglite
* Publish CLI snapshots and releases to the Code Genome Project
* Run builds on Java 11+ when using com.mycila license-maven-plugin 5+
* Tag Maven wrapper files with BuildTool(Maven) so UpdateMavenWrapper runs under the CLI

### CLI v4.3.18 (2026-07-20) {/* #v4.3.18 */}

#### What's Changed
* Force spectator-reg-atlas to 1.10.x for patched shaded Jackson
* Stage both paths of a renamed file in `mod git add`
* Cap concurrent polyglot rewrite-rpc engines to run.polyglotParallel
* Remove the query-time relevance ranker from trigrep search
* Publish LST jars under a valid Maven 2 path
* Retry failed CLI telemetry, and permanently set aside what can never be sent

### CLI v4.3.17 (2026-07-16) {/* #v4.3.17 */}

#### What's Changed
* Union macOS system roots and keychain trust for `trust-store edit system`
* share the Maven auth cache with POM resolution in the recipe bundle downloader
* Fix incorrect comments + description about parallelization
* Fix ModerneCliRepoGenerator self extract
* Align text in plain progress bar wrt different lengths of time descri…
* populate run.log for other languages too
* Correct Prethink recipe id in examples and config test
* Intern JavaTemplate types on the V2 read path to prevent recipe-run OOM

### CLI v4.3.16 (2026-07-15) {/* #v4.3.16 */}

#### What's Changed
* Solve Lombok warnings
* Explain 'mod git apply' failures by showing the conflicting code
* Drop commas from organization directory names
* Fix proguard config for bazel
* Float httpclient5 to latest.release (CVE-2026-54399, CVE-2026-54428)
* Add kind-qualified ref: filters to trigrep symbol search

### CLI v4.3.15 (2026-07-14) {/* #v4.3.15 */}

#### What's Changed
* Incorporates the latest versions of OpenRewrite ([v8.87.0](https://github.com/openrewrite/rewrite/releases/tag/v8.87.0)), the rewrite-gradle-plugin ([v7.37.0](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.37.0)), and the rewrite-maven-plugin ([v6.44.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.44.0)) to improve code parsing accuracy and recipe execution reliability.

### CLI v4.3.14 (2026-07-13) {/* #v4.3.14 */}

#### What's Changed
* Add opencode support to `mod config agent-tools`
* Ensure that we preserve maven settings repositories in the built LST

### CLI v4.3.13 (2026-07-12) {/* #v4.3.13 */}

#### What's Changed
* Upgrade to Jackson 2.21.5
* Remove CLI telemetry sweep
* Strip non-host platform natives from per-platform CLI distributions
* Trigrep search fidelity: javadoc-ref symbol kind, balance-aware structural holes, dependency-type ref coverage
* Inject moderne_cli via the module graph on Bazel < 8 with Bzlmod active
* Download each shared type table once in the Bazel harvest
* Derive missing type tables from dependencies.bin, dropping types-manifest.txt
* Kill the process tree on build timeout, tolerate list-shaped android manifests, and lead with the verb for bazel wrappers

### CLI v4.3.12 (2026-07-10) {/* #v4.3.12 */}

#### What's Changed
* Add LST v3 entries for go.sum
* Add `mod mcp --no-build` (INCUBATING) to serve search over a prebuilt index
* Verify Bazel CLI distribution download + self-heal a corrupt cli_dist
* Fall back to default Maven settings in the prebuild MavenParser pass
* Pass configured recipe artifact repositories to RPC servers during recipe resolution

### CLI v4.3.10 (2026-07-08) {/* #v4.3.10 */}

#### What's Changed
* Cache reflection accessors in TreeWriter's remaining generic write paths
* Run the delegated structure sync inside the host run's output and record Skipped sync outcomes for repos with no published LST
* Fix issue with manual CLI publishing
* Match local recipe bundles by absolute path on uninstall
* Add lines added/removed metrics to recipe run report
* Fix RPC servers running on Windows - `error: unknown option --package'`

### CLI v4.3.9 (2026-07-07) {/* #v4.3.9 */}

#### What's Changed
* Migrate from tibdex/github-app-token to actions/create-github-app-token
* Re-record build tool versions after validation so node/python traces carry real versions
* serialize Remote recipe results in the V3 tree codec
* Add `--gzip` to `mod study` for compressed CSV output
* Approximate mod study Excel column widths instead of POI autoSizeColumn
* remove leftover merge conflict markers in V3 tree registry
* Custom JVM build tools: pick up hand-authored prebuild trees + V3 book chapter
* Expand external SYSIN/SYSTSIN .prm members into the JCL LST during build
* Call JclParser parmMembers(List`<Path>`) for the rewrite-cobol 2.20.1 seam

### CLI v4.3.8 (2026-07-06) {/* #v4.3.8 */}

#### What's Changed
* Speed up the organization-directory walk (read git metadata from files)
* mcp: rebase trigrep fragment offsets onto the trimmed line
* Fix Gradle metadata extraction crash on older Gradle wrapper versions
* Tell users to reload their shell after the curl installer updates PATH
* Move the CI scheduled run to the UTC evening
* Extend OWASP vuln suppression for azure
* Set maxStringLength on edit-store and LST-writer serializers
* mcp: query_datatable echoes the bare view name as `name`, not the dotted FQN
* Fix NPE writing null JavaTypes in the V3 type-table writer
* mcp: steer the agent on a 0-result run_recipe instead of going silent
* Generate typed structural and comment serializers for non-Java V3 trees
* Skip the organization walk for large orgs with a stat cache
* actions/checkout@v7
* Upgrade official GitHub Actions to their latest versions
* Fix the StatCacheTests
* mcp: accept the bare Comby form trigrep_structural_search advertises
* Bound exported metric cardinality (and stop per-repo registry leak) in mod run
* Validate the run_recipe 'recipe' argument before the LST/store precondition
* Aggregate mod study data tables bottom-up without build-time dedup
* Fix MavenResolutionResult dependencies losing their depth field during serialization roundtrip
* Add responsive layout so the trace analyzer table keeps usable rows on short screens

### CLI v4.3.7 (2026-07-01) {/* #v4.3.7 */}

#### What's Changed
* Add an `annotated:` filter to trigrep symbol search
* Narrow recipe runs for all MethodMatcher separator forms
* trace analyze: surface builds with undetermined tool versions
* Report target-count progress and phases for Bazel monorepo builds
* Share the repository-markers parse across source sets
* mcp: compact trigrep_search content-mode results for token efficiency
* Stop parsing `manifest.csv` to detect LST format version
* mcp: guard run_recipe against missing required options
* Prevent invalid rows from reaching repos-lock.csv
* `GoRpcServerWithRecipes`
* Fail Bazel build when the server crashes mid-build (truncated build event stream)
* Speed up the V3 .tree read path: ByteBuffer fast paths, heap header read, single-open
* Fix corrupted GolangRecipeBundleResolver import breaking the build
* Revert "Synthesize V3 build LST node ids on read instead of persisting them (#4230)"
* Raise Gradle classpath-extraction timeout from 2 to 5 minutes
* Re-land synthesized V3 build-LST ids; degrade unreadable trees to quarks
* Release class bytes before writeTo to prevent OOM on large JARs
* Back JavaSourceSetProxy.getTypeFactory() with the V3 type-table chain
* Skip the resource build step when no resource files changed incrementally
* Pick up SNAPSHOT recipe republishes immediately
* Index V3LstReader.findByPath by pathHash (fixes quadratic stall on file-generating recipes)
* Write data tables to a single shared file per table for RPC-language recipes
* Drop the ANTLR4 codegen tool from the CLI runtime (CVE-2026-13500)
* Comby structural fidelity fixes + full-scan guard for non-narrowable searches
* Go: add memory limits and a way to configure them
* Fixing race condition in PlainProgressBar
* Bound the build-metadata git walk to the committers window
* Eliminate allocation hotspot and exception-as-control-flow in mini-builds
* Filter cross-package resources in Bazel LST aspect to eliminate duplicate manifest entries
* mcp: hand back the queryable DataTable name + matchCount honesty on run_recipe
* mcp: trigrep_search robustness — parse leniency + typed-search redirect
* MCP: stream recipe data tables to disk instead of buffering them in memory
* Detect Gradle Daemon JVM criteria for LST builds
* Fix rewrite-polyglot install rejected with wrong-GAV suggestion
* Include sibling source-set outputs on the Gradle test parse classpath

## June 2026

### CLI v4.3.6 (2026-06-23) {/* #v4.3.6 */}

#### What's Changed
* Incremental `mod build` for Bazel: git-diff target differ + in-place LST reuse
* Index constructor calls so call: and UsesMethod preconditions match them
* Lock the build slot for in-place incremental builds
* Stop probing non-existent files during recipe runs over large monorepos
* Remove redundant per-repo stat calls in data-table enumeration
* Skip the unused per-repo isDirectory stat during org-structure read

### CLI v4.3.5 (2026-06-22) {/* #v4.3.5 */}

#### What's Changed
* Live Prethink context refresh in mod mcp
* Synthesize V3 build LST node ids on read instead of persisting them
* Fall back to install-from-index when the bundled Python engine offline-install fails
* Unify MCP tool descriptions on the compact form; replace workflow skills with per-tool flow skills
* Make Bazel per-target mini-build JVMs cheap and quiet to start
* Incrementally update the mcp LST for any covered language, not just Java
* Suggest running the first installed recipe after yaml install
* Emit AndroidProject LST marker during mod build
* Favor configured gradleVersion over the Gradle wrapper
* Auto-detect (and provision) the Android SDK for Gradle builds
* Improve handling of concurrent ecosystem engine extraction
* Fix modw wrapper exit 1 when Java is resolved from PATH
* Reorder RunTrace stage columns to follow Sync, Build, Run
* Handle empty plugin configuration in Maven prebuild serialization

### CLI v4.3.4 (2026-06-19) {/* #v4.3.4 */}

#### What's Changed
* Fix v3 roster root store
* Upgrade Jackson from 2.21.1 to 2.21.4
* Install the vendored Python engine offline instead of via a server-wide pip env
* tolerate lost staging race when unpacking the bundled Python wheels

### CLI v4.3.3 (2026-06-19) {/* #v4.3.3 */}

#### What's Changed
* Match type-FQN search filters by simple name and AspectJ glob
* Warn when YAML-installed recipes reference recipes missing from the marketplace
* Don't persist negative POM cache results to disk
* Delete .github/workflows/ci-4-2-x.yml
* Auto-convert V2 LSTs to V3 in mod search
* Move recipe pip install into the Python RPC server
* Evaluate scanning and editing preconditions per phase
* Vendor the npm/pip/nuget RPC recipe engines into the fat jar
* Detect Git worktrees as repositories in `OrganizationWalkingCommand`
* Bazel: scale LST builds + search to whole monorepos (partition analysis, fix finalize, fast aggregate search)

### CLI v4.3.2 (2026-06-17) {/* #v4.3.2 */}

#### What's Changed
* Publish repos.csv and repos-lock.csv to a Maven coordinate on Maven artifact stores
* Detect additional locations where copilot may be in use
* Preserve J.Literal value's boxed type across v3 LST round-trip
* Register cross-ecosystem resolvers for npm/pip recipe installs

### CLI v4.3.1 (2026-06-16) {/* #v4.3.1 */}

#### What's Changed
* Add mainframe build step with configurable Cobol parse timeout
* Fall back to GraphQL when /api/recipes returns HTTP 400 on SaaS v1
* BuildOutput.upToDate: O(1) HashSet membership instead of List.contains
* Reset PlainProgressBar on setMax so non-TTY progress no longer pins at 100% during the edit phase
* Discover versioned, pyenv, and uv Python interpreters

### CLI v4.3.0 (2026-06-15) {/* #v4.3.0 */}

#### What's Changed
* Support `${os}` and `${arch}` placeholders in wrapper jdkUrl
* Key the H2 POM cache by repository credentials
* Add prebuild/build separation for V3 LST format
* Inline moderne-ast-write into core/serialization
* Exclude sync failures from build success stats in trace builds analyze
* Add create-build-partitions skill for monorepo moderne.yml generation
* Fix CI test failures from moderne-ast-write inline
* Remove modgradle/modmaven; V2 LSTs flow through new build step
* Restore missing Definalize buildSrc helper to fix main CI
* Rename GradleBuildStep2/MavenBuildStep2 in tests to fix main CI
* Fix V2 prebuild gate, partition inclusion, partial gradle metadata
* Decouple RunIntegTest data-table assertion from prethink table names
* Gate snapshot publishing on ci success
* RunIntegTest: assert any data table reads back non-empty
* PythonBuildStep: recognize Pipenv projects via Pipfile
* Log: suggest `mod trace ... analyze` as a next step after `mod log`
* Log effective pom.xml to it's own file to avoid `build.log` bloat
* Skip uploading `repos-lock.csv` if no LSTs were published via `mod publish` and improve upload failure error messaging
* Rename `mod{maven,gradle}-metadata` → `prebuild-{maven,gradle}`
* Fix `mod run` bug not finding LST artifact after prebuild feature was integrated
* Fix terminal escape leak by disabling JLine grapheme cluster probe
* Add ci-4-2-x.yml for 4.2.x maintenance branch CI
* cli: add 'mod config run polyglot-parallel' to cap rewrite-rpc concurrency
* mod run: shut down Python and Go rewrite-rpc per repo
* Stop closing cached recipe classloaders on resolver close
* Fail the build when a prebuild step fails
* Fix TrayClient HTTP connection leak that exhausts ephemeral ports
* agent-tools bench v1: corpus mode + mcp warm-start + 12 portable tasks
* Add actionable error messages to wrapper version resolution
* Defer npx/python/dotnet probes until corresponding RPC starts
* Restore @Builder.Default values in V3 binary POJO read path
* mod run: share the polyglot-parallel Semaphore across RunTasks
* Fix BuildIntegTest.gradleArgsOnOneRepoButNotAnother broken by #3812
* DevCenter: add Hide N/A toggle to Change campaigns section
* Register Claude Code MCP server directly without bash -c wrapper
* Quote JVM system property values in `JvmArgsResolver` output
* Fix MCP recipes failing silently on stale-snapshot recipe bundles
* MCP: edit_code/analyze_code split + auto-installed skill bridge
* Fix race condition in RepositoryGitTask#updateBranchChangeset
* mod run: exclude filter-mismatched repos from the progress bar
* V3: partition-backed LST format
* Unbundle `rewrite-devcenter` from CLI fat jar; consume DevCenter via JSON
* Remove unused moderne-recipe-loading-commons dependency
* Drop McpToolsAuditTest to unblock CI on main
* Drop dead `moderne-recipe-loading-commons` dep and unauth Artifactory access
* Fix DevCenter spec loading for declarative parent recipes
* mod run: write Canceled trace.csv rows for partitions that did not complete
* Add `${extension}` placeholder to wrapper distributionUrl template
* Detect uninitialized remote repos during bulk clone
* mod build: don't NPE when GitProvenance is unavailable
* Surface "Repository not found" specifically on clone failure
* Show total applicable projects per DevCenter upgrade card
* Add `mod log execs` to aggregate exec logs
* Fix `NullPointerException` in `mod git clone csv`
* Underline OSC 8 hyperlinks in CLI output
* Upgrade to `actions/checkout@v6`
* Move JDK selection logging out of JavaRuntime into JvmExternalBuildTool
* Preserve full recipe chain in changes.json
* Surface MCP LST build failures instead of silently going READY
* Require .NET SDK 10+ for building .NET LSTs and running C# recipes
* Add PowerShell completion to `mod generate-completion`
* Add `mod clean repos` to remove broken or orphaned repository directories
* Handle git-worktree `.git` files in GitInfoExclude
* Add `mod config recipes csv sync` and use it from `moderne sync`
* Keep DevCenterSpec record from being obfuscated
* Print expiration date when generating a license key
* mod clean builds: also delete prebuild.json manifests
* LST download: tighten corrupt-download handling and lock cache safety with tests
* Preserve retired type schemas across V3 codegen runs
* DevCenter: stretch Change campaigns cards to full row width and equal height
* Fix LST staleness from JDK partition miss; add compact MCP tool descriptions
* Wire V3 LST precondition fast-path into `mod run`
* Amend CliRecipeClassLoader to have NestHost-aware routing of class lo…
* Fix gitignore staleness; tighten LST incremental update consistency
* Extract and build go RPC from sources
* Trigrep: V3 integration, .tri size reduction, symbol search, and trigram-indexed symbols
* Wrapper: pass argv to JVM without `eval exec`
* Trigrep: stitch postings during merge instead of re-extracting
* Preserve leading slash on absolute paths in mod config show
* Fix OOM during V2→V3 LST conversion on large repositories
* Build .NET Framework (packages.config) projects on non-Windows via NuGet CLI
* Fix V3 silently dropping marker fields (TrailingComma whitespace + 5 others)
* Reduce modw.cmd Windows startup overhead by ~2.5s
* Fix V3 silently dropping J.Case caseLabels after-spaces
* Use G1 unconditionally in modw to stop AOT cache thrash
* Fix V3 prebuild OOM when expanding flat dependency table into trees
* mod search: fix select:symbol.`<kind>` folding; drop requote heuristics
* mod search: support the select:file projection
* mod search: don't render filename matches as "L1: `<path>`"
* Pipeline the trigram search engine with a lazy stage-1/stage-2 split
* Apply clone timeout to checkout step in `mod git sync csv`
* Remove bench/ — moved to moderneinc/agent-tools-bench
* Drop Claude-specific path from skill version check
* Apply lsts.artifacts auth when fetching remote repos.csv
* JvmArgsResolver: stop wrapping -D values in literal quotes (post-#3900 fixup)
* Stop the modw wrappers from rebuilding the AOT cache on every run
* Upgrade `mod trace builds analyze` for 50k+ repo datasets
* Wrapper: fall back to installed CLI jar on 403/404 download failure
* Fix query-parser, symbol-search, and mod search bugs
* mod search: rank-order the index; add `count:all` exhaustive search
* `mod config recipes artifacts show`: drop `default-repositories` suggestion, use new `add` subcommand
* mod mcp: trigrep_search reads a single, live LST-derived index
* feat: honor Maven `toolchains.xml` for JDK discovery and pass to subprocess
* Fix `mod config moderne login` retrying against the same description
* mod search: give field and enum-constant symbols a real declaration section
* extract generic RepositoriesProperty`<T>` base class
* MCP: surface zero-match diagnostics + wildcard hint in pattern_replace
* Fix ExportContext empty CSVs: wire inputStreamFactory in RunTask CsvDataTableStore
* MCP: gate pattern_replace diagnostics correctly + add partial-match follow-up
* Fix V3 type-table write-time late-add producing out-of-range refs (#3954)
* Fix 10 correctness bugs in mod search and the MCP server
* New way of installing go recipes
* Add Azure Blob Storage as LST artifact source
* Answer V3 lazy SourceFile markers from the file index
* Add prometheus false-positive suppression, drop expired/resolved plexus-utils entry
* Intern equal-by-value Maven dep-graph POJOs during LST deserialization
* MCP: defer LST state=READY until startup incremental flush completes
* Don't fail Java-only recipe runs on polyglot repos without Node/Python
* Don't auto-add Maven snapshots repo when configuring Artifactory
* V3 LST: global markers, per-group meta.bin sections, and verbatim fragment merge
* Fix two V3 LST serialization regressions found by mod build sweep
* Fix classpath when utilizing snapshot versions on Windows
* MCP: type-blind LST detection + directive search→edit descriptions + repo-relative grep paths
* Move file-size filtering into FileInclusion, delete BuildFilter
* MCP: scope type-blind detection + structured nextStep on edit_code/learn_recipe
* Install edit-code and analyze-code skills via mod agent-tools
* Lower Python runtime floor to 2.7 for LST building
* Filter `config recipes artifacts {artifactory,maven} show` by type
* Fix formatting of description
* Fix PythonInstallationTest after lowering minimum version to 2.7
* fix bare mdx expression
* Add --jdk-url option to mod wrapper
* Fix GitInfoExclude to write to the shared info/exclude in git worktrees
* Push CLI telemetry traces to the tenant gateway
* Skip hidden subcommands in PowerShell completion script
* Register resolvers for Go for recipe runs
* Don't mistake folders named "BUILD" as being bazel BUILD files
* Force Netty 4.2.14.Final to patch CVE-2026-4257x cluster
* Fix modw.cmd using stale CLI_VERSION when MODERNE_JAR is set
* Fix docs automation bug with branch names
* Suppress azure-* CVE-2026-33117 and azure-identity CVE-2023-36415/-2024-35255 false positives
* Adapt to Go split of java/golang packages
* V3 partition-memory redesign: type/marker/tree formats, build-step ports, trigrep rewire
* V3 trigrep: merged .zoekt shard search engine (replaces per-file .tri)
* Restore lang:/file: stage-1 search filters dropped in #4021
* Disable main CI build
* Guard null JavaType.Class.getKind() in V3 TypeTableWriter
* Fix V2 cross-fragment/cross-parser dedup CI failures
* Flush manifest.csv after each write batch so later build steps read whole lines
* Clean up mod build prebuild/build console + log output
* V3 codegen: cast int to char for char-typed AST node fields
* pattern_replace: migrate from Refaster to Kotlin recipe DSL
* Fix V3 build-pipeline integration regressions (resource/manifest/path)
* V3 marker codec: identity-stable intern, plus two codegen bug fixes
* Provision yarn/pnpm via corepack when not on the PATH
* V3 marker codec: slim RecipesThatMadeChanges payload
* V3 marker codec: fix RecipesThatMadeChanges serialization (override serializeWithType)
* V2→V3 LST converter + deserializable V2 builds
* Recommend 'mod build' after 'git sync csv --with-sources'
* MCP incremental build: handle deleted source files
* MCP: enable immediateExecution so parallel tool calls don't crash the session
* Re-enable main CI build (revert #4035)
* MCP: K2 langver pin and trigrep query auto-escape
* Fix V2 run path dropping all recipe edits (finalizeCycle over-deletion)
* MCP incremental build: handle recipe-driven file renames
* V3 type tables: block-compress entry bodies + read-once sections (~2x smaller)
* modw self-update: write wrapper to bin/, not dist/
* Propagate a valid `user.home` and `HOME` to build subprocess JVMs
* Fix V3 tree codegen NPE on @Nullable boxed-primitive fields
* mod study: right-align orgN columns to max depth in CSV merger
* Serialize modw cache population behind the install lock
* V3 codegen: stabilize wire tags/field ids via a committed tag registry
* Relax global.json when installed SDK can't satisfy the pin (.NET build)
* Route LST extraction through the NVMe cache via a version-keyed slot + symlink
* V3 search: align symbol-kind names with the query vocabulary
* Restore prebuild-based Gradle subproject discovery
* Suppress false-positive OpenTelemetry CVEs on Prometheus simpleclient shim
* Report LST serialization failures as build failures instead of silent success
* Fix V3 types.bin NPE on null JavaType identifier names
* Enable `-XX:+UseCompactObjectHeaders` in `modw` and `modw.cmd`
* Restore SNAPSHOT content-hashing in V3 dependency type table filenames
* Bundle LTS JDK type tables and tolerate jmods-less runtimes
* Fix V3 edit-overlay directory collision that dropped most recipe changes
* Capture and re-apply auto-detected styles in V3 LSTs
* V2 LSTs: type-attribute Groovy/Kotlin/Scala via DefaultJavaTypeFactory
* Tighten `mod build` per-repo output to a start + outcome line
* Speed up devFatJar packaging and make the build configuration-cache compatible
* mod search: union AND line matches; fix progress-bar wrap mangling
* Sync V3 tree registry with rewrite-csharp pragma directive fields
* Fix trigrep symbol-search: NoOp crash, filter regex, and parameterized-type hierarchy walks
* Restore `moderne.cli.buildstep` metrics
* Fix double-including some files
* Wire the root source set's edit-overlay extern resolver
* Show exact matching-file totals instead of `N+` when search results are capped
* fix: follow build/`<id>` symlink when enumerating LST fragments
* fix: re-map stale marker-table mmap segment when markers.bin is rewritten
* Skip collecting git committers on code paths where that information is irrelevant and potentially expensive to collect.
* Fix stale-LST after applyRecipeResults; improve recipe discovery
* Add /run-dev-cli and /sync-organization skills; remove cross-repo-dev
* Fix Windows CI: mark POSIX-only marker-table re-map test @DisabledOnOs(WINDOWS)
* mod build: assemble per-source-set search shards into one repo-level index
* Use `GitProvenance.CommitHistory.none()` in place of the removed `includeCommitters` boolean
* Fix duplicate symbol matches and leaked highlight markers in search
* mod build: sort prebuild tree depth-first so prefix-colliding modules aren't dropped to PlainText
* mod mcp: emit per-call trace.csv for tool calls into the telemetry queue
* mcp: seed from newest usable build dir + keep partially type-blind LSTs READY
* mod build: isolate nested Gradle builds, skip frontend Node download, type JS/Python by default
* Fix red main CI: make McpTraceRecorder non-git fallback test hermetic
* mod build: resolve `${java.version}` to the POM, tolerate strict-CEN jars, soften engines.node
* Replace H2 MVStore Maven POM cache with SQLite (WAL mode)
* Add `mod config recipes artifacts {npm,pip,nuget,go}` commands
* Fix double frontmatter and weak descriptions in installed agent skills
* Recipe `pip`/`npm`/`nuget`/`go` install honors configured artifact repos
* Fold accumulated incremental search deltas per source set
* Windows: don't hold an mmap of markers.bin across flushTables rewrites
* mod build: publish sibling SNAPSHOTs so standalone Gradle roots build
* mod mcp: nudge agents off lst_status polling deadlock toward trigrep_search
* Parse leftover JVM sources as real (untyped) compilation units
* Upgrade to JUnit 6.1 + global @TempDir retrying deletion strategy
* Run: shut down the metrics aggregator in onComplete()
* Document the V3 LST format and reconcile its docs with the code
* Require Python 3.12+ for the rewrite-python parser interpreter
* Adding CommonMarkers, incl. LstProvenance in LST V3 too
* Add `config build python timeout` and `config build node timeout` subcommands
* mod mcp: bench-driven nudges + close the LST staleness gap on agent native-tool writes
* Fix NumberFormatException when re-aggregating manifest.csv
* Install uv into a CLI-managed location and expose it via the launcher PATH
* Propagate JVM warning-suppression flags to forked build JVMs
* Provision Python dependencies so ty resolves third-party supertypes
* Stop resolving third-party snapshots from Sonatype
* Distinguish recipe-run timeouts from user cancellations
* Fix progress bar wrap artifacts when a status line exceeds terminal width
* Move and decompose the run command into a dedicated run package
* Test for LST v3 serialization of all source files
* Cap DuckDB memory so query_datatable can't consume ~80% of system RAM
* Reclaim memory-mapped type/marker tables once their readers are unreachable
* Add `mod run --sync-csv` to sync LSTs from a repos.csv before running
* Do not reuse the relaxed project-listing JDK for the Gradle LST build
* mod mcp: don't write recipe results for files that errored while visiting
* Fix V3 matchOverrides under-matching; chain-aware run-path type resolution
* Pool PostingTable heavy buffers across shard builders
* Fix empty Maven-recipe results from older LSTs failing to deserialize
* Share the run read path's full type chain with the V3 edit-overlay predicate
* Intern ChainResolvers on their chain's first reader instead of a static map
* Rebuild Go RPC binary after recipes upgrade
* Guard against null HEAD when recording sync changeset
* Infer mod study output format from --output-file extension
* Deprioritize the CLI's bundled JRE during JDK selection
* Fingerprint the JDK binary in the AOT cache staleness check
* Drive the V3 edit type-overlay to zero for search recipes + sibling type-table dedup
* Shrink V3 type tables and remove string transcoding from the read path
* Remove the V3 type-table structural-dedup pass
* Guard repository-path split when the path has no organization
* Cap mod mcp heap at min(25% RAM, 4 GB) by default
* Multipart upload and download across HTTP, S3, and Azure
* Accept an installation directory for config `<lang>` installation edit
* V3 Bazel monorepo support: recursive per-target build + pure-copy union
* Add `mod config dotnet version` command to match Java, Python, and Node
* Store per-symbol relationship arrays sparsely in the zoekt shard
* Store the repo-index assembly manifest as streaming CSV

### CLI v4.2.14 (2026-06-10) {/* #v4.2.14 */}

#### What's Changed
* [4.2.x] Backport #4067 + #4070: modw wrapper path + mod study CSV merger
* [4.2.x] Add config build python timeout and config build node timeout subcommands
* [4.2.x] Regenerate DevCenter template to include backported Hide N/A toggle
* [4.2.x] Fix progress bar wrap artifacts when a status line exceeds terminal width (#4137)
* [4.2.x] Distinguish recipe-run timeouts from user cancellations (#4138) 
* [4.2.x] Fix double-including some files
* [4.2.x] Do not reuse the relaxed project-listing JDK for the Gradle LST build

### CLI v4.2.13 (2026-06-04) {/* #v4.2.13 */}

#### What's Changed
* [4.2.x] Minor command documentation fixes
* [4.2.x] Preserve full recipe chain in changes.json (#3876)

### CLI v4.2.12 (2026-06-01) {/* #v4.2.12 */}

#### What's Changed
* [4.2.x] Propagate a valid `user.home` and `HOME` to build subprocess JVMs
* [4.2.x] Backport trust-store quoting + eval-mangled recipe names

### CLI v4.2.11 (2026-06-01) {/* #v4.2.11 */}

#### What's Changed
* [4.2.x] cli: add 'mod config run polyglot-parallel' to cap rewrite-rpc concurrency

## May 2026

### CLI 4.2.10 (2026-05-29) {/* #v4.2.10 */}

#### What's Changed
* `mod config recipes artifacts show`: now suggests `add` subcommand
* Honor Maven `toolchains.xml` for JDK discovery
* `mod generate-completion --shell powershell` now generates a tab-completion script for PowerShell. Dot-source the output from your `$PROFILE` to enable subcommand and option completion for mod and modw.
* DevCenter Change campaigns improvements
* Don't fail Java-only recipe runs on polyglot repos when node or python are missing
* Lower Python runtime floor to 2.7 for LST builds
* Add Azure Blob Storage as LST artifact source
* Stop modw wrappers from rebuilding the AOT cache on every run 
* Add `mod telemetry publish` and auto-publish CLI traces on license-lease refresh
* Don't mistake folders named "BUILD" as being bazel BUILD files 
* Add create-build-partitions skill for monorepo `moderne.yml` generation
* Don't auto-add Maven snapshots repo when configuring Artifactory 
* Add `--jdk-url` option to mod wrapper
* Support placeholders in wrapper jdkUrl

### CLI v4.2.9 (2026-05-21) {/* #v4.2.9 */}

#### What's Changed
* [4.2.x] Keep DevCenterSpec record from being obfuscated (#3881)
* [4.2.x] PythonBuildStep: recognize Pipenv projects via Pipfile (#3755)
* [4.2.x] Reduce modw.cmd Windows startup overhead by ~2.5s (backport)
* [4.2.x] Preserve leading slash on absolute paths in mod config show
* [4.2.x] Use G1 unconditionally in modw to stop AOT cache thrash
* [4.2.x] Add `mod log execs` to aggregate exec logs (#3822)
* [4.2.x] `mod search`: don't render filename matches as `L1: <path>`
* [4.2.x] Apply clone timeout to checkout step in `mod git sync csv`
* [4.2.x] Drop Claude-specific path from skill version check
* [4.2.x] Apply lsts.artifacts auth when fetching remote repos.csv (#3922)
* [4.2.x] `modw`: fall back to installed CLI jar on 403/404 download failure

### CLI v4.2.8 (2026-05-14) {/* #v4.2.8 */}

#### What's Changed
* Exclude filter-mismatched repos from the `mod run` progress bar (#3835)
* Restore JDK selection logging for gradle build steps
* Fix DevCenter spec loading for declarative parent recipes (#3851)
* Fix `mod` commands finding zero repos when sync target is nested in a parent git worktree

### CLI v4.2.7 (2026-05-12) {/* #v4.2.7 */}

#### What's Changed
* Fix race condition in RepositoryGitTask#updateBranchChangeset
* mod run: release recipe classloader handles when all partitions complete
* Unbundle rewrite-devcenter from CLI fat jar; consume DevCenter via JSON

### CLI v4.2.6 (2026-05-11) {/* #v4.2.6 */}

#### What's Changed
* Fix terminal escape leak by disabling JLine grapheme cluster probe
* Quote JVM system property values in `JvmArgsResolver` output (#3823)

### CLI v4.2.5 (2026-05-11) {/* #v4.2.5 */}

#### What's Changed
* [4.2.x] Stop closing cached recipe classloaders on resolver close

### CLI v4.2.4 (2026-05-08) {/* #v4.2.4 */}

#### What's Changed
* [4.2.x] Publish repos.csv and repos-lock.csv to a Maven coordinate on Maven artifact stores
* [4.2.x] Log effective pom.xml to it's own file to avoid `build.log` bloat

### CLI v4.2.3 (2026-05-06) {/* #v4.2.3 */}

#### What's Changed
* Migrate to `gotemplate4j` 0.5.0 API
* Fix `NullPointerException` in `mod git sync moderne`
* install.cmd: create `mod` forwarder alongside `modw.cmd`
* GoBuildStep: parse via project-aware `parseProject` RPC

### CLI v4.2.2 (2026-05-05) {/* #v4.2.2 */}

#### What's Changed
* Do not clobber clone log when writing per-repo sync.log
* Pick GC and LST seed pool sizes to match the workload
* Stop the Moderne CLI from stealing focus on macOS
* Train AOT cache under the runtime GC, invalidate on mismatch
* Use `SimpleQueryParser` for recipe search to tolerate special characters
* Build a Linux aarch64 CLI distribution; wrapper picks by arch
* Stay JAR-only on auto-upgrade when the install has no bundled JRE
* JAR-only upgrade: pin DIST_ARTIFACT to moderne-cli before version resolution
* Set SSL/proxy props as -D flags from `modw`, before JVM boot
* Give legacy Linux publication its own source file for signing
* Use actual command name, e.g `modw`, in next steps
* Correct regression which saw `mod run` not obey configured run timeout
* modw.cmd: command-aware GC + GC-aware AOT cache training
* Bump `org.apache.maven` dependencies to address CLI CVEs
* trace: --trace-tag option for arbitrary k=v columns in trace.csv

## April 2026

### CLI v4.2.1 (2026-04-28) {/* #v4.2.1 */}

#### What's Changed
* JavaScript: when building have another fallback with `--legacy-peer-deps` option
* JavaScript: handle custom NPM registry overrides in `typesync` phase
* Don't trace RPC messages for NPM and Pip
* Skip runtime lookup in resource build steps when no work
* Allow installing rewrite-docker again

### CLI v4.2.0 (2026-04-27) {/* #v4.2.0 */}

#### What's Changed
* Incorporates the latest versions of OpenRewrite ([v8.81.0](https://github.com/openrewrite/rewrite/releases/tag/v8.81.0)), the rewrite-gradle-plugin ([v7.32.0](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.32.0)), and the rewrite-maven-plugin ([v6.38.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.38.0)) to improve code parsing accuracy and recipe execution reliability.

### CLI v4.1.9 (2026-04-23) {/* #v4.1.9 */}

#### What's Changed
* Upgrade MCP SDK
* Skip eager verification in `mod config <lang> installation edit`

### CLI v4.1.8 (2026-04-22) {/* #v4.1.8 */}

#### What's Changed
* Rename `mod config java jdk` to `installation` (with `jdk` alias)
* Include sync and build details in mod publish trace.csv
* Revert "Deduplicate cross-sub-org repository clones via shared cache (#3703)" (this was done to give us more space to test this feature before releasing)

### CLI v4.1.7 (2026-04-22) {/* #v4.1.7 */}

#### What's Changed
* Cache recipe bundle reader per bundle to avoid classloader duplication
* Fix wrapper race in concurrent `mod` invocations
* Deduplicate cross-sub-org repository clones via shared cache

### CLI v4.1.6 (2026-04-21) {/* #v4.1.6 */}

#### What's Changed
* Fix unreadable diff output on light terminal backgrounds
* Support custom artifact repository for CLI install and wrapper
* Record each LST's publish timestamp in repos.csv and repos-lock.csv
* Revert "Support custom artifact repository for CLI install and wrappe…
* Handle removed active recipe gracefully instead of crashing
* Skip exec partition when no build tool is detected
* Correct max JDK for `--source 7` to 19
* Include sibling Java output on Scala parser classpath
* Allow selecting `MavenBuildStep2` via `moderne.yml` (`maven2` type)

### CLI v4.1.5 (2026-04-17) {/* #v4.1.5 */}

#### What's Changed
* When building a JavaScript project perform `npm install` as a fallback if lock file is not in sync
* Fix metrics reporting for subset of Gradle builds
* Fix intermingled file paths during mod build with included builds
* Buildstep metrics to be reported per step
* Set `ThreadContextClassLoader` on new threads created
* Add detailed descriptions to agent-tools command docs
* Fix repos with empty org columns invisible after sync
* Auto-select datatable on exact --data-table match
* Check branch existence before checkout during sync
* Gate MCP side-channel HTTP server behind agentToolsTray flag

### CLI v4.1.4 (2026-04-14) {/* #v4.1.4 */}

#### What's Changed
* Fix .moderne/context files not ending up in the LST
* Declare rewrite-go dependency as `latest.release`
* Internal test and development flow fixes
* ModerneLauncher to delete stale files when extracting the libraries

### CLI v4.1.3 (2026-04-11) {/* #v4.1.3 */}

#### What's Changed
* Fix wrapper startup time regression (~3s -> 0.5s on warm runs)
* Add Atlas metrics publishing support
* Register build_status tool before background init to fix empty tool list
* Fix tray icon not launching from MCP server
* Add trace.csv support to mod publish command
* Fix `modw.cmd` using wrong CLI version when `System.IO.Compression` isn't pre-loaded
* Shutdown RPC servers on completion of recipe upgrade and install commands
* Fix configured styles not applied during builds
* Fix mod devcenter aggregation for grouped data tables

### CLI v4.1.2 (2026-04-09) {/* #v4.1.2 */}

#### What's Changed
* Remove jansi native access warnings from wrapper scripts
* Fix MCP server startup deadlock
* Fix `modw.cmd` stdout capture bug resulting in `ClassNotFoundException`
* Fix trace.json TOCTOU race by making to Json write atomically
* Fix intermingled path error when building from a repository subdirectory
* Fix NPE in mod run when Node.js is not installed

### CLI v4.1.1 (2026-04-08) {/* #v4.1.1 */}

#### What's Changed
* Simplify DotNetBuildStep to use unified parseSolution API

### CLI v4.1.0 (2026-04-08) {/* #v4.1.0 */}

#### What's Changed
* Add `mod config recipes upgrade` command, to upgrade only already installed recipe modules
* Enable checkstyle configuration to be explicitly specified and attached to the LST during the build
* Add recipe discovery guidance to the run-recipe skill
* Show total result count in recipe search
* Fix repos-lock.csv branch corruption on detached HEAD
* Reintroduce CLI layout changes to reduce bundle size
* Clean up attributes in modmaven plugin.xml file
* Use project-specific Node version for run too
* Recognize requirements.txt as a Python project indicator
* Fix modw classpath for nested-JAR layout
* Fix `query_datatable` always failing with DuckDB `access_mode` error

### CLI v4.0.11 (2026-04-07) {/* #v4.0.11 */}

#### What's Changed
* Defer CSharp RPC startup until a C# recipe is actually needed
* Downgrade kotlin-compiler-embeddable from 2.3.0 to 2.2.0
* Add Scala language support with SBT build step
* Warn when zero repositories are found
* Enforce Java 9 minimum when maven.compiler.release is set as a property
* Fix binary patch OID mismatch for Quark source files
* Fix single-task progress bar not showing progress
* Fix looking up Git tree information for CLI custom build steps
* Report per-file parsing progress in Gradle, Maven, and SBT build steps
* Fix outdated and inaccurate README files
* Test for OmniParser skipping tracked gitignored files
* Fix incorrect token expiry docs and improve login error message
* Only write Scala audit detections for projects with Scala sources
* Add Go language support with GoBuildStep
* Add authentication support for wrapper distribution downloads
* Ensure data tables can be read during recipe runs.
* Test fix: workaround for open `.git` files
* Fix npm recipe install log message
* Fix repository discovery when running `mod list` against a subdirectory of a git repository.
* Fix devcenter rendering all repositories as N/A regardless of the actual data
* Enable recipes to append to Gzip data tables mid-run.
* Use PathUtils.matchesGlob for custom parser mappings
* Set version=RELEASE in wrapper properties after install
* Ensure files are closed when no longer needed to prevent file resource leaks
* Gradle: prevent parsing subprojects as separate if the top project fails
* Change `mod mcp` server name to `io.moderne/cli`

## March 2026

### CLI v4.0.10 (2026-03-30) {/* #v4.0.10 */}

#### What's Changed
* Add per-agent subcommands to mod config agent-tools
* Unify V3 store across build steps
* Fix Cursor MCP server not registering outside Cursor projects
* Fix NullPointerException in mod run when path is a file
* Add ScanningRecipe section to create-recipe skill

### CLI v4.0.9 (2026-03-27) {/* #v4.0.9 */}

#### What's Changed
* Fix duplicate CSV headers when collecting data tables from multiple repos
* Fix unrendered bold markup in login success message
* Reduce CLI fat JAR size from 587 MB to ~324 MB
* Fix Chocolatey install on PowerShell 5.1
* Log JDK selection reasoning to Gradle build log
* Only record version updates when something meaningful has changed
* Use directory-watcher for native file system events in MCP server
* Bump picomatch from 2.3.1 to 2.3.2 in /devcenter-workbench
* Bump yaml from 1.10.2 to 1.10.3 in /devcenter-workbench
* Allow to build using multiple non-wrapper Gradle versions
* Expand tabs to spaces in diff rendering to fix indentation
* Add pip/uv SSL environment variables to external tool config
* MCP: pass LST version through LstWriter instead of mutating global config
* Show orange warning circle on tray icon when any build step fails
* Connect MCP server to stdio immediately, defer init to background
* Detect copy-dependencies in effective POM to avoid MDEP-187
* Fix duplicate CSV headers when merging data tables from multiple repos

### CLI v4.0.8 (2026-03-24) {/* #v4.0.8 */}

#### What's Changed
* When node installation fails to be found, include information on what were the constraints
* Suggest mod trace runs analyze after recipe run
* Detect JDKs from JAVA_HOME env var and Amazon Corretto install directory
* Use skills/ directory with SKILL.md for Claude Code plugin
* Warn when deprecated --jvm-debug flag is used
* Suppress stderr in Chocolatey install instead of moving echo to stdout
* Set PATH for npx version check so symlinked npx can find node

### CLI v4.0.7 (2026-03-23) {/* #v4.0.7 */}

#### What's Changed
* Fix Windows terminal rendering: UTF-8 icons and inline-diff contrast
* Use `CsvDataTableStore` for streaming data table output
* Fix Chocolatey package install failure due to stderr
* Upgrade Jackson from 2.17.2 to 2.21.1
* Fix CLI auto-update not working on unix systems
* Factory V2: foreman, smart verification, conversational output
* Artifacts without `recipes.csv` not to cause emptying of the marketplace
* Preserve clone error when .git cleanup fails
* Start MCP server transport before heavy initialization

### CLI v4.0.6 (2026-03-20) {/* #v4.0.6 */}

#### What's Changed
* Remove --last-search and --search from mod study
* Native Build summaries in the logs
* Handle read-only and locked files during directory deletion on Windows
* Exclude .moderne from resource build to fix race with trigram indexer
* MCP: exit quickly for non-git dirs, hide from help
* Add continueOnError property to build steps
* Fix Bitbucket Server repos with org columns skipped as no source code
* `build.log` to have explicit logging on build steps start/stop
* CI: 60 min timeout for build
* Add mod factory command and MavenBuildStep2 with LstManager refactor
* Harden AOT cache invalidation and prevent RELEASE downgrades
* Add Python, .NET, and Bazel to build trace analysis
* Make tray icon a macOS template image
* Pass Maven resolvers to C# RPC for cross-ecosystem recipe preparation
* Permit old .NET builds with new .NET on path, relax audit checks, etc
* When reading recipe bundle from the cache, set the version of all recipes
* Fix mod config moderne login deserialization failure
* Cap default recipe run parallelism at 4
* CI improvement: Remove Android SDK
* Fix .NET NuGet restore semicolon escaping and deduplicate rewrite-csharp
* Update docs action to handle more versions
* Add CsprojParser to DotNetBuildStep
* Fix MalformedInputException when build output is non-UTF-8
* Fix flaky Windows CI: remove ON_SUCCESS TempDir cleanup mode
* Fix version downgrading issue
* Add `mod config python version edit/delete/show` commands

### CLI v3.57.16 (2026-03-19) {/* #v3.57.16 */}

#### What's Changed
* Fix Bitbucket Server repos with org columns skipped as no source code
* Daemon running recipes not to advertise port number until the server is started

### CLI v4.0.5 (2026-03-12) {/* #v4.0.5 */}

#### What's Changed
* Skip --experimental_show_artifacts on Bazel 7+
* Fix CLI upgrade failing on read-only JRE legal files
* Remove some synchronization overhead
* Fix `mod search` rich output and deprecated command references
* Avoid selecting a Graal runtime as those are incompatible with AOT cache
* Automatic shell completion for mod/modw
* Add single-line progress bars when downloading large artifacts
* Hint about missing password when PKCS12 trust store reports no certificates
* Invalidate AOT cache when the CLI jar path changes
* Fix MCP server support for Windows and backfill MCP server support to other AI agents
* Expand MCP server instructions to promote search and edit tools
* Invalidate AOT cache when jar is rebuilt at the same path
* Add pattern_replace MCP tool for Refaster template execution
* Gradle: `moderne.classpath.dir` in `org.gradle.jvmargs`
* Fix node not found when PATH env var is unset
* Add C# build and run support via CSharpRewriteRpc
* Add macOS tray icon with tool browser for MCP monitoring
* Fix tracked files matching .gitignore being skipped during LST building
* Use customized HttpSender when running recipes
* Fix Windows bug with determination of AOT jar fingerprint
* Support login against both SaaS v1 and v2
* Pass JVM options during Gradle project discovery
* Support deleting jar recipe artifacts by full GAV coordinates using `mod config recipes jar delete`
* Avoid excessive printing of detected Java versions
* Sync recipe marketplace from REST endpoint on SaaS v2
* Wire nodeVersion from repos.csv to per-repo Node.js selection
* JavaScript: Prefer node from `PATH` if it satisfies constraints
* Convert dotted groupIds to slashes in Maven GAV download URL

### CLI v3.57.15 (2026-03-12) {/* #v3.57.15 */}

#### What's Changed
* Support Bazel 8 for building LSTs
* Fix node not found when PATH env var is unset
* Pass JVM options during Gradle project discovery
* Use `nodeVersion` from `repos.csv`

### CLI v4.0.4 (2026-03-05) {/* #v4.0.4 */}

#### What's Changed
* Fix wrapper distributionUrl to use template format
* Fix NoSuchFileException when adding second branch to synced repo
* Add searchResultOnly and invisible to changes.json
* Fix CommandTraceTest NPE when git email is not configured
* Improve HttpClientSender error reporting
* Requote shell-stripped search queries and add --syntax option
* Add multi-version Node.js auto-discovery, PATH isolation, and devEngines detection
* Replace `StreamingResultPrinter` with RPC-safe offset computation
* We're suppressing logging of some errors during maven java version detection

### CLI v3.57.14 (2026-03-05) {/* #v3.57.14 */}

#### What's Changed
* Includes OpenRewrite v8.75.1
* Add custom file-extension-to-parser mappings (build.parsers)
* Add multi-version Node.js auto-discovery, PATH isolation, and devEngines detection

### CLI v3.57.13 (2026-03-04) {/* #v3.57.13 */}

#### What's Changed
* Fix YAML recipe deletion and :null display in listing
* Add `mod config build javascript nodeoptions` commands
* Python fixes
* Add `mod git rm` subcommand
* Fix node config installation edit not persisting for list
* Include sibling branches in repo-level repos-lock.csv
* GPG commit signing
* Fix delete to handle installed YAML recipes where paths are not normalized

### CLI v4.0.3 (2026-03-02) {/* #v4.0.3 */}

#### What's Changed
* Remove snapshot fallback from get-mod installer scripts
* Remove duplicate publication preventing platform distribution deployment
* Include sibling branches in repo-level repos-lock.csv
* Clean up `trace.csv.lock` files after the job is done
* Improve worktree readiness check and seed LST from parent
* Fix mod `git push --set-upstream` without remote/branch arguments
* Add next step suggestions after `mod git rm`
* Fix `pip install --target` not overwriting existing recipe files
* Fix OOM in gradle-metadata JSON serialization
* Fix node config installation edit not persisting for list
* Publish platform distributions to separate Maven Central artifacts

## February 2026

### CLI v4.0.2 (2026-02-27) {/* #v4.0.2 */}

#### What's Changed
* Fix documentation publishing for release

### CLI v4.0.1 (2026-02-27) {/* #v4.0.1 */}

#### What's Changed
* Fix publishing of platform distributions

### CLI v4.0.0 (2026-02-27) {/* #v4.0.0 */}

#### What's Changed
* JAR only distribution with modw wrapper
* Update Java version to 25.0.2-zulu in .sdkmanrc
* Support modw command name in shell completion
* Add more details to the create and run recipe skills
* Fix StackOverflowError from mutual recursion in installation discovery
* Polish - Remove selection sorting of installations.
* Add V3 LST format support with per-repo conversion reporting
* Add graceful cancel support to `mod git sync csv` command
* Fix source file count string concatenation for mainframe build step
* Support Bazel 8 for building LSTs 
* Add missing syncs.zip argument in sync next-steps hint
* Remove org.takes dependency to eliminate CVE-2025-66905
* Surface fix recipe on DevCenter cards
* Add MCP server with trigram search integration
* Fix MalformedURLException in git sync csv on Windows
* Fix `mod log syncs add` crash on Windows
* Enable `mod config moderne login` to be able to verify tokens for SaaS2
* Fall back to root org when current org not found in CSV
* Drop `--parallel` from `mod config recipes jar install` docs
* Split MCP search into separate text and structural search tools, add pagination.
* Redirect JVM unified logging to stderr in wrapper scripts
* Detecting Node versions based on various configuration files found in the project
* Add `--debug` to modw wrappers, deprecate `--jvm-debug`
* Drop daemon related classes
* Fall back to SNAPSHOT then LATEST when dated snapshots are unavailable in the marketplace
* Pass marketplace resolvers to JS and Python RPC factories
* Fix OverlappingFileLockException in parallel trace CSV writes
* Fix tests writing to user's real ~/.moderne/cli/moderne.yml
* Bake enable-native-access into the JAR manifest to avoid runtime warning
* Lazily start Python and JavaScript RPC processes
* Surface human-readable SSL diagnostics across all CLI commands
* Refactor `NodeVersionDetectorTest` to use `@Nested`
* Add multi-line progress bars for parallel repository processing
* Minor refactoring, rename `Skills` class to `AgentTools` class
* Add correct line ending handling to ensure shell scripts work 
* Fix ZipException: zip END header not found
* Auto-bump old Gradle wrapper versions for LST generation
* Fix `mod config recipes list` crash and null version display
* `mod git add` should suggest `mod git commit` with used path and message
* Pin `io.modelcontextprotocol.sdk:mcp` to 0.18.1
* Fix progress bar flickering
* Dropping Copybook absolute path mitigation following fix in `rewrite-cobol`
* Fix NPE from concurrent TreeSet access in Run command
* Add `mod git rm` subcommand
* Make AnimatedProgressBar rendering modes explicit
* Update common recipe modules to reduce friction
* Remove trailing whitespace
* Add `~/.moderne/cli/recipes/pip` to Python path when calling Python Rewrite RPC in build and run
* Python: Force reinstall pip packages to pick up source changes
* Use `pipPackagesPath` consistently in Python RPC setup
* Add MCP tools and GradleBuildStep2 for incremental compilation
* Update README for modw wrapper workflow
* Add custom file-extension-to-parser mappings (build.parsers)
* Gate MCP writes on .git existence to fix Conductor worktree race
* Add nodeOptions argument to IngestSpec constructor calls
* Fix missing argument preventing compilation
* Fix YAML recipe deletion and :null display in listing
* Add GPG commit signing support to mod git commit
* Update recipes CSV export and add CSV import command
* Add granular per-file MCP progress for recipe runs
* Switch CLI distribution to Maven Central
* Fix `mod config recipes yaml delete` path handling on Windows
* Fix yaml delete bare path matching on Windows
* Fix snapshot upload artifact paths
* Add `mod config build javascript nodeoptions` commands
* Fix delete to handle installed YAML recipes where paths are not normalized
* Isolate openrewrite Python package per version
* Add distributionUrl customization and v4 minimum to wrapper scripts

### CLI v3.57.12 (2026-02-26) {/* #v3.57.12 */}

#### What's Changed
* Fix ZipException: zip END header not found
* Fix StackOverflowError from mutual recursion in installation discovery
* Add `~/.moderne/cli/recipes/pip` to Python path when calling Python Rewrite RPC in build and run

### CLI v3.57.11 (2026-02-23) {/* #v3.57.11 */}

#### What's Changed
* Fix `mod search` in native binary throwing an error deserializing `IndexData$IndexMetadata`
* Drop Copybook absolute path mitigation following fix in `rewrite-cobol`

### CLI v3.57.10 (2026-02-20) {/* #v3.57.10 */}

#### What's Changed
* References latest release of `org.openrewrite:rewrite-cobol`, providing parsing improvements

### CLI v3.57.9 (2026-02-19) {/* #v3.57.9 */}

#### What's Changed
* Don't require Python and JS RPC to run unless running a Python/JS recipe

### CLI v3.57.8 (2026-02-18) {/* #v3.57.8 */}

#### What's Changed
* Pass marketplace resolvers to JS and Python RPC factories

### CLI v3.57.7 (2026-02-18) {/* #v3.57.7 */}

#### What's Changed
* Fall back to root org when current org not found in CSV

### CLI v3.57.6 (2026-02-13) {/* #v3.57.6 */}

#### What's Changed
* Fix partition matching sibling false positives

### CLI v3.57.5 (2026-02-13) {/* #v3.57.5 */}

#### What's Changed
* Show all artifact repositories in artifacts show command
* Remove JDK path validation from `mod config java jdk edit`
* Dynamically compute `mod exec` variables from repository source instead of LST
* Use configurable run timeout for JavaScript/Python RPC calls
* Fix JavaScript build to use configured Node installation instead of system `PATH`
* Fix partition matching to use git root instead of Gradle root
* Fix recipe execution failure on Apple Silicon Macs using homebrew install

### CLI v3.57.4 (2026-02-11) {/* #v3.57.4 */}

#### What's Changed
* Fix ClassCastException when running COBOL recipes
* Add `mod config node version` command for Node.js version selection

### CLI v3.57.3 (2026-02-11) {/* #v3.57.3 */}

#### What's Changed
* Fix issue with `mod config (recipes|lsts) (artifactory|maven) (add|delete)` causing `ClassCastException`s in places that still expected the old map style

### CLI v3.57.2 (2026-02-10) {/* #v3.57.2 */}

#### What's Changed
- Based on [OpenRewrite 8.73.0](https://github.com/openrewrite/rewrite/releases/tag/v8.73.0)
* Fix ZipException by validating cached LST files

### CLI v3.57.1 (2026-02-10) {/* #v3.57.1 */}

#### What's Changed
* Handle null NodeInstallation in JavaScriptBuildStep.getVersion()
* Include skills resources in native image

### CLI v3.57.0 (2026-02-10) {/* #v3.57.0 */}

#### What's Changed
#### # New Features
* `mod config moderne skills update` (f.k.a. `mod config claude plugin update`)
* Support multiple repositories for recipe dependency resolution and LSTs download (adds new commands `mod config recipes artifacts artifactory add`, `mod config recipes artifacts maven add`, `mod config lsts artifacts artifactory add`, and `mod config lsts artifacts maven add`)
#### # Fixes
* Fix trace files not to set irrelevant tool versions
* Allow using `mod search` as a prefilter to a `mod run`
* Ensure `mod build` always prints absolute paths to its log files to make it easier to access them (#3162)
* Fix issue where `mod config node installation list` might sometimes fail with a StackOverflowException
* Fix `mod search` license check to accept lease keys from Moderne SaaS tenants
* Increase recipe installation timeout to 5 minutes for pip and NPM
* Ensure command prompt subprocess executions are always quoted
* Fix `mod postbuild zoekt update` in native binaries
* Fix `mod config recipes active set` in native binaries
* Ensure branch is always present in `repos-lock.csv` when changeset is present
* Update `mod list` to show partitions instead of just repositories
* Only read available JDKs from central moderne CLI `moderne.yml` (i.e. don't allow it to be overridden by a repo or org-local `moderne.yml`)
* Add warning comment at the top of `moderne.yml` to recommend not editing by hand
* Fix loading of recipes that originate from multiple recipeJars when used within a declarative YAML recipe
* Fix issue preventing partitions with a very long inclusion list from building
* Fix `repos-lock.csv` error handling during `mod publish`
* Fix publish error message which previously rendered a raw byte array

### CLI v3.56.8 (2026-02-04) {/* #v3.56.8 */}

#### What's Changed
- Uses OpenRewrite 8.72.6
* Fix error with launching python from the system path

### CLI v3.56.7 (2026-02-03) {/* #v3.56.7 */}

#### What's Changed
* Add `mod log syncs add` and `mod trace syncs analyze` commands for debugging sync issues
* Fix npm recipe installation failing with marketplace.install not a function
* Fix mod build failing to find source code with multi-org CSV
* Fix race condition in LST cache causing ZipException
* Allow .moderne/context directory to be tracked by git
* Fix multi-partition Gradle builds to only resolve dependencies for partition projects
* Add cross-repository development skill for Claude Code
* Add license check to mod search command
* Add Python build step and `mod config recipes pip` support for Python recipes
* Stay with current organization by default in mod git sync

### CLI v3.56.6 (2026-02-02) {/* #v3.56.6 */}

#### What's Changed
* Logging parse errors for copybooks upfront before we try to relativize the path, as there's insufficient information to tell which file failed to parse otherwise.
* `mod exec` to properly handle repositories with partitions
* Wrap special characters into double quotes for Windows invocations

### CLI v3.56.5 (2026-02-02) {/* #v3.56.5 */}

#### What's Changed
* Remove requirement for system-installed mvn in tests
* Wait and retry the apple notarization process for as long as it takes
* Include claude-skills resources in GraalVM native image
* `mod config recipes active` now supports YAML recipes
* Show friendly error when Node.js is missing for trace analysis
* Fix NPE when using --last-recipe-run option
* Add trace support for `mod exec`
* Fix errors when building LSTs that container Docker and TOML types
* Enable syncing of partitions
* Workflow to notify issues their fix is released
* Made the `MainframeBuildStep` also print the file it's parsing in the same way as other build steps.
* Fix shell special character quoting in ExecShell
* Adding basic-mod-commands-check CI step
* Add Sourcegraph/Zoekt-compatible trigram search

## January 2026

### CLI v3.56.4 (2026-01-28) {/* #v3.56.4 */}

#### What's Changed
* Fix yaml recipe installation
* Allow targeted building of partitions
* Render search results in native mode
* Skip .moderne directories when reading organization
* Allow local recipe marketplace without a global one
* A recipe should not be executed when it has validation errors
* Improve error handling for Windows path not found errors
* Add DockerParser and ability to run related recipes
* Sanitize build arguments for Gradle, Maven, and Bazel

### CLI v3.56.3 (2026-01-26) {/* #v3.56.3 */}

#### What's Changed
* Run `mod exec` `CHECK` and `COMPILE` tools in the tool directory
* Allow recipes to run more than one cycle
* Add Moderne plugin for Claude Code with recipe development skills
* Fix missing space between JVM args in command logging

### CLI v3.56.2 (2026-01-23) {/* #v3.56.2 */}

#### What's Changed
* Refactor diff rendering to use fenced markers for search results

### CLI v3.56.1 (2026-01-23) {/* #v3.56.1 */}

#### What's Changed
* Fix issue with reading of organizations
* Fix running of YAML recipes that depend upon external recipes that must be retrieved
* Enable running a recipe across all partitions in a partitioned repository
* Report `Mainframe` build step after `mod build`
* Do not attempt to download if no tenant is configured
* Fixing passing arguments to `mod run` subprocess calls in the JAR variant of `mod`
* Fix `mod run` wrt Maven POM cache statistics

### CLI v3.56.0 (2026-01-21) {/* #v3.56.0 */}

#### What's Changed
* Batch partitions together by build tool

### CLI v3.55.3 (2026-01-20) {/* #v3.55.3 */}

#### What's Changed
* Fix issue where yaml recipes are not runnable
* Trace Analysis for runs
* Detect Java version from `maven.compiler.testRelease`
* Adopt updated recipe marketplace api
* Add cliVersion to BuildTrace
* Fix installation of YAML recipes

### CLI v3.55.2 (2026-01-19) {/* #v3.55.2 */}

#### What's Changed
* `mod run`: Optimize diff generation
* Trace Analysis - fix for not being able to search for `e`
* Trace to store build tool version even if the build fails during validate
* Create trace file for add command
* Add inline diff viewer for mod run output
* Trace analysis - various fixes 
* Write a build trace with outcome if LST download step is skipped

### CLI v3.55.1 (2026-01-13) {/* #v3.55.1 */}

#### What's Changed
* Add `mod config java jdk edit` documentation example
* Set recipe marketplace resolvers prior to validating recipes during DevCenter dashboard generation
* Introduce Cobol build step
* Remove `node` installation dependency when running recipes

### CLI v3.55.0 (2026-01-08) {/* #v3.55.0 */}

#### What's Changed
* Introduce a CSV-based recipe marketplace
* Fix CSV column alignment when stages are null in `trace.csv` files
* Claude Code does not support line erasure in task output so use a plain progress bar
* Use dedicated `package.json` parser for JavaScript sources
* Add `mod git sync moderne --with-lsts=false` to create org folder structure on disk
* Correct regression which skipped escaping JSON data table values
* Continue Maven Java version detection when `RawPom.parse` fails on POM
* Correct invalid paths in zip archive when built from Windows
* Properly handle org hierarchies with multiple roots during `mod build`

## December 2025

### CLI / DX v3.54.5 (2025-12-31) {/* #v3.54.5 */}

#### What's Changed
* Failing to update the `repos-lock.csv` is no longer considered an error

### CLI / DX v3.54.4 (2025-12-24) {/* #v3.54.4 */}

#### What's Changed
* add takes CVE suppression and extend expired dates
* Failing to publish `repos-lock.csv` updates is not a critical failure

### CLI / DX v3.54.3 (2025-12-23) {/* #v3.54.3 */}

#### What's Changed CLI
* Include `Remote` binary source files in Git patch files
* Improve HTTP timeout error messages with URL and timeout type

### CLI / DX v3.54.2 (2025-12-18) {/* #v3.54.2 */}

#### What's Changed
* When installing plugins extracting temporary files to the same directory as target
* Improve GraphqlRequest http client error reporting
* `publish` operation to perform exponential backoff on concurrent operations
* Propagate proxy and trust store config when calling external tools

### CLI / DX v3.54.1 (2025-12-16) {/* #v3.54.1 */}

#### What's Changed
* Improve network error messages for `mod config moderne login`

### CLI / DX v3.54.0 (2025-12-16) {/* #v3.54.0 */}

#### What's Changed
* uses OpenRewrite 8.69.0
* Do not build orphaned Gradle subprojects
* Fix build logs being overwritten with one download success log line when downloading LST
* Fix `mod run-history` not listing past run ids
* Fix concurrent FileSystemAlreadyExistsException when processing cached LST files
* Extend the Maven In-memory Cache to handle cache locked error

### CLI / DX v3.53.2 (2025-12-09) {/* #v3.53.2 */}

#### What's Changed
* Fix `mod publish` merging of repos-lock.csv to always include new repos

### CLI / DX v3.53.1 (2025-12-05) {/* #v3.53.1 */}

#### What's Changed
* Fix native image publishing on moderneinc/moderne-cli-releases

### CLI / DX v3.53.0 (2025-12-05) {/* #v3.53.0 */}

#### What's Changed
* Update `mod publish` to publish and update a centrally-hosted effective repos.csv (repos-lock.csv)

### CLI / DX v3.52.0 (2025-12-04) {/* #v3.52.0 */}

#### What's Changed
* Using OpenRewrite v8.68.1
* JavaScript: `typesync` needs to support workspaces
* Collects CommitMessage markers and writes a commit-messages.txt for the recipe run
* Deprecated: Options `--user` and `--password` of the `mod config moderne edit` command. They were part of a deprecated DX feature
* Deprecated: Option `--token` of the `mod config moderne edit` command. The same feature can now be found at `mod config moderne login --with-token`
* Fix HTML title in `fix.html` output from `mod run`
* Added support for Java 25 for running the Moderne CLI
* Fixing the "What to do next" suggestions for `mod git checkout`
* Improve license error message
* Fix: `mod git sync` write its trace and log files at the expected location: `.moderne/sync/{commandId}/`
* Make sure the `modjava` daemon is stopped when the CLI main process exits
* When reading HTTP response headers for downloading LSTs, treat them as case-insensitive
* JavaScript: Fix processing of JSON source files

## November 2025

### CLI / DX v3.51.4 (2025-11-25) {/* #v3.51.4 */}

#### What's Changed
* Improve recipe dependency download logging to distinguish cache hits from actual downloads
* JavaScript: Fix `typesync` failures in `pnpm` projects
* Fixing sync command when the same repository exists twice in the organization hierarchy
* preserve DevCenter recipe ordering in dashboard panels
* Fixed `mod git add` to also stage removed files to be included in commits
* Fixing discovery of repositories on disk when they are placed in a subdirectory on `mod build`
* Mask moderne.license.key in run.log
* `mod git sync` now generates an aggregated build trace.csv file usable by `mod trace builds analyze`

### CLI / DX v3.51.3 (2025-11-18) {/* #v3.51.3 */}

#### What's Changed
* Upgrade `org.graalvm.buildtools.native` gradle plugin to version 0.11.3
* Clean build/runs to clean organization folders too
* Fix specific cases of organization and repository discovery on disk
* JavaScript: Use `typesync` for enhanced type attribution
* Display a warning on auth failure only if a token was set when running `mod config moderne edit` 
* Fallback to in-memory H2MvStore
* Dependency maintenance and other project technical improvements
* Fix test priorResourceStepTakesPreventsGradleParsing
* Use a faster gh action windows runner to build the windows native image
* Migrate from Gradle plugin `com.github.johnrengelman.shadow:8.1.1` to `com.gradleup.shadow:9.0.+`
* Gradle wrapper 9.2.0
* CLI to depend on the latest version of OpenRewrite

### CLI / DX v3.51.2 (2025-11-12) {/* #v3.51.2 */}

#### What's Changed
* Fix maven-cache.cache being created as a folder, not a file, if it is first created by a recipe run. This bug affected only CLI 3.51.1

### CLI / DX v3.51.1 (2025-11-12) {/* #v3.51.1 */}

#### What's Changed
* Use a persistent POM cache to accelerate dependency resolution in recipe runs

### CLI / DX v3.51.0 (2025-11-12) {/* #v3.51.0 */}

#### What's Changed CLI
- Add Git metadata, Autocrlf and Eol, to build trace
- New command: `mod config moderne login` streamlines the CLI authentication process by launching the browser for consent and automatically configuring the token
- Capture the correct run end time in `trace.csv` on failure
- New Lombok version compatibilities for Maven Java version detection
- Add support for publishing and downloading LSTs from S3. S3 can be set as publish and download location via `mod config lsts artifacts s3 edit`.
- Ensure that ConEmu terminal, which does not support OSC8 hyperlinks, does not attempt to show OSC8 hyperlinks
- Invalidate cache entry for recipe upon new version installation to prevent stale recipes after successful installation
- Fixed a bug where the LSTs artifact repository configuration would interfere with `mod build` and make it fail.
- Adding missing entries in `~/.moderne/cli/trace` for Apply, Commit, Push commands
- Fix examples in `mod config recipes` command
- Enable JavaTemplate to correctly generate code for repos that use Java 21 or 25
- Skip resolving Scala plugin-internal Gradle configurations, which eliminates unnecessary warning messages

## October 2025

### CLI / DX v3.50.1 (2025-10-24) {/* #v3.50.1 */}

#### What's Changed
* JavaScript: Support `pnpm` and `yarn`
* Use configured Maven settings' `localRepository` when installing recipes

### CLI / DX v3.50.0 (2025-10-22) {/* #v3.50.0 */}

#### What's Changed CLI
* Add support for `-f | --force` flag in `mod git push`
* Enable fully qualified Windows path as CSV argument for `mod git sync csv`
* Fixing `which` to `where` commands for checking Node installations.
* Add operating system provenance to build trace
* Use localhost instead of * for `jvm-debug` in `mod run`
* JavaScript: Check for `npm install` failure
* Fix concurrency issue running JavaScript recipes

### CLI / DX v3.49.4 (2025-10-17) {/* #v3.49.4 */}

#### What's Changed CLI
* Fix reporting of number of parallel tasks in progress bar
* `mod run`: Fix error when running with `--parallel 1`

### CLI / DX v3.49.3 (2025-10-16) {/* #v3.49.3 */}

#### What's Changed CLI
* Fix audit output so that the Moderne IntelliJ plugin can show the organization view again
* Fix recipe installation `ArrayIndexOutOfBoundsException`

### CLI / DX v3.49.2 (2025-10-14) {/* #v3.49.2 */}

#### What's Changed
* Ensure JavaScript recipes can correctly call Java recipes
* Mask sensitive values in environment variables when logging what command is being run

### CLI / DX v3.49.1 (2025-10-13) {/* #v3.49.1 */}

#### What's Changed CLI
* Fix native build npm recipe installation
* Ensure JVM options are quoted when they contain a space or a vertical pipe
* Prevent logging of proxy password into the build log

### CLI / DX v3.49.0 (2025-10-09) {/* #v3.49.0 */}

#### What's Changed
* Fix space handling when issuing shell commands
* Mark `mod config lsts cache-dir` as incubating
* Add proxy username:password configuration support
* Validate all trust store and key store properties at configuration and startup time
* Fix recipe options being reset + fix study cell limit converting to Excel
* `mod git sync csv` performance improvement
* Pass license key into recipe run so that licensed recipe modules can work seamlessly
* Add parliament chart to CLI DevCenter
* Ensure that repos-lock.csv contains changeset even when re-syncing a directory
* Clean older builds on sync
* Add support for file inclusions to Maven
* Fix glob expansion handling when issuing shell commands
* Adding support for configuring build environment variables
* Fix artifact and org name extraction from repository path
* Adopt plain text parsing from OpenRewrite

## September 2025

### CLI / DX v3.48.8 (2025-09-29) {/* #v3.48.8 */}

#### What's Changed CLI
* Fix `--local` on 5 config commands
* Fix race condition while checking for a daemon to be ready
* Add CLI version as dimension to child process metrics
* 'Selected the root organization' when the 'epsilon' org is selected
* Add Ghostty support
* Fixes for build trace analyzer
* Make sure `trace.json` gets updated with `Skipped` outcome
* Use origin and branch from repos(-lock).csv at LST build time (if available) instead of trying to determine them

### CLI / DX v3.48.7 (2025-09-25) {/* #v3.48.7 */}

#### What's Changed CLI
* Solve an issue where GraphQL requests fail when a content type is not set.

### CLI / DX v3.48.6 (2025-09-25) {/* #v3.48.6 */}

#### What's Changed CLI
* Gradle: Parent-classload ClassGraph in LST task
* Deprecate superfluous trust-store java-home option
* Add LST cache support
* Fix `GradleJavaVersionDetector` not to catch digits after `JavaLanguageVersion.of`
* Use origin and branch from `repos.csv` at LST build time (if available) instead of trying to determine them 
* Correctly set build metrics' outcome based on success/failure of the build
* Only add system metrics in main process
* Add `Content-Length` header support for JAR uploads during `mod publish`
* Maven: Better support for older plugin versions
* URL encode spaces (and other special chars) in path segments during `mod publish`

### CLI / DX v3.48.5 (2025-09-23) {/* #v3.48.5 */}

#### What's Changed
* Revert "System processor and network metrics"

### CLI / DX v3.48.4 (2025-09-23) {/* #v3.48.4 */}

#### What's Changed CLI
* Prefer Java 25 as LTS version in JVM selection
* Maven: `tycho-compiler-plugin` v2 requires Java 11
* JavaScript: class reference fix for native CLI support
* Use `rewrite-kotlin` and `rewrite-javascript` version from BOM
* Non-binary trace outcomes for commands
* Read LSTs without extracting jar
* Gradle: Allow Kotlin compiler daemon shutdown
* Bazel: Pass `--max_idle_secs` on each invocation
* Add system memory metrics
* Add system processor and network metrics
* Update Gradle compatibility matrix for Gradle 9.1.0
* Fix redundant mentions of recipe id in next-steps
* Trace analysis - styling of outcomes in the table
* Adding traces to git apply/commit/push commands
* Add metric to track total build time by repository
* Run `npm install` on JavaScript build step
* Improvements to git clone operation (only perform a single `git fetch` operation)

### CLI / DX v3.48.3 (2025-09-19) {/* #v3.48.3 */}

#### What's Changed CLI
* GNU Screen doesn't support OSC8, UTF-8, or truecolor by default
* Fixing confusing `Built 1 repository` output
* Align Jackson version to 2.17.2 to avoid conflicts
* Fix JavaScript support in native CLI

### CLI / DX v3.48.2 (2025-09-18) {/* #v3.48.2 */}

#### What's Changed CLI
* Removing `.git` directory on failed clone
* `modgradle`: Don't load `libzstd-jni` in isolated classloader

### CLI / DX v3.48.1 (2025-09-18) {/* #v3.48.1 */}

#### What's Changed CLI
* Remove JS from `Autodetections#enableResources()`

### CLI / DX v3.48.0 (2025-09-17) {/* #v3.48.0 */}

#### What's Changed CLI
* Setting `GIT_TERMINAL_PROMPT=0` environment variable for git operations
* Handle the cases better when there's no dotnet installation
* Support gradle.properties references in Java version detection for Gradle Groovy files
* Deduplicate version ranges when presenting version constraint summary
* Maven: Use `dependency:go-offline` rather than `dependency:resolve`
* Start Bazel with idle timeout of 2 mins
* Install native ZSTD library into `.moderne` for re-use
* Add `--organization` and `--refresh-organization` options to `mod git sync` subcommands
* Include a more useful message when recipe installation errors out
* Fix DevCenter card ordering
* Gradle ModernePlugin - copy configurations before iterating over them
* Allow `mod trace builds analyze` to process log zip files from mass ingest
* Apply KeyStore config
* Fix recipe run timeout incorrectly reporting success
* Links now render correctly on Windows Subsystem for Linux (WSL)
* Refactor how some config properties are applied as system properties
* Clear `ThreadLocal`s in `DelegatingSerializingProjectParser`
* Add additional support for `@Example` annotations
* Add JavaScript support via Rewrite RPC

### CLI / DX v3.47.1 (2025-09-12) {/* #v3.47.1 */}

#### What's Changed CLI
* Use actual time savings estimate from shrink wrapped recipe
* `mod study`: Fix CsvToExcel to preserve numeric formatting with empty cells
* `mod build` performance: Optimize `RepositoryDirectory#isGitIgnored()` check
* Redact sensitive Authorization header from the `/installRecipes` daemon logs
* Configure the micrometer meters before registering them
* Fix usage documentation saying recipe sync runs in parallel
* Trace analysis - charts improvements
* Adding constraint summary to `VersionConstraintException`
* `mod run`: Use actual `mod config run timeout` value and report failure on timeout
* `mod build`: Parse all non-binary files as PlainText
* Suggest additional next steps from `git checkout`, `git commit` and `git push`

### CLI / DX v3.47.0 (2025-09-09) {/* #v3.47.0 */}

#### What's Changed CLI
* Handle odd Java versions like `1.17` in Maven detection
* Parse `.csv` and `.tsv` files as plain text
* Don't take Maven wrapperVersion as Maven version
* Trace analysis - don't show links for build log files which don't exist
* Trace analysis - prevent `Others #NaN`
* `mod monitor`: Avoid creating temp files
* Correct references to `.modernecfg` in command help
* Fix `mod run` performance regression introduced in 3.46

### CLI / DX v3.46.2 (2025-09-05) {/* #v3.46.2 */}

#### What's Changed CLI
* `mod git sync csv` now correctly handles repos that appear in multiple orgs
* `gradle` build step no longer uses Gradle daemon to prevent issues with zombie daemons

### CLI / DX v3.46.1 (2025-09-04) {/* #v3.46.1 */}

#### What's Changed CLI
* `mod log [builds|runs] add` now append in case zip file already exists
* `mod config java options edit` command now properly saves global configuration
* Lower memory footprint for `mod run`
* Fix bug in `mod git sync` causing subsequent `mod build` to not find sources
* Add rewrite-java-25 to `modmaven` and `modgradle`

### CLI / DX v3.46.0 (2025-09-01) {/* #v3.46.0 */}

#### What's Changed CLI
* Improved how HTTP(s) connections are managed internally, allowing for better configurability of proxy, credentials and trust-store options.
* Fix repository-specific gradleArgs not to leak to other repositories
* Correct handling of spaces present in executable path for `mod exec`
* Bug fix - preventing NullPointerException being thrown by `mod log builds add`
* Performance improvements
* Added a new proxy configuration option `mod config http proxy edit --non-proxy-hosts` allowing you to specify hostnames (including optional wildcards) that bypass a configured proxy and connect directly
* Bug fix - `mod git pull` failure for one repository not to fail the whole command
* Other minor fixes

## August 2025

### CLI / DX v3.45.5 (2025-08-28) {/* #v3.45.5 */}

#### What's Changed DX
* Correct obfuscation rules - solving potential serialization issues intoduced in 3.45.4

### CLI / DX v3.45.4 (2025-08-28) {/* #v3.45.4 */}

#### What's Changed CLI
* Fix package-info.java headers misstating the license terms of CLI/DX.
* Parse Containerfile as plain text
* Don't log "Cleaned 0 older builds" messages
* Parse additional container files
* Adjust "visit sources" stage trace
* Restore ability to set active recipe to recipe not yet installed
* Record `moderne.cli.build` metrics
#### What's Changed DX
- Fix DX proguard issue possibly causing NPE on startup
- and ensure jackson pinned to 2.17.2 - while without it it is implicitly set to 2.17.2 again now, by pinning it we ensure it.

### CLI / DX v3.45.3 (2025-08-26) {/* #v3.45.3 */}

#### What's Changed CLI
* Record failed execution when `mod exec` command returns non-zero
* Trace analysis - don't consider `Failed to download LST` as failure
* Fixing the empty trace file placed in `~/.moderne/cli/trace/build`
* Trace analysis - fix syntax highlighting
* Trace analysis - filtering out empty lines on CSV input
* Trace analysis - Display "No data available" instead of missing chart
* Fix case in `org.gradle.daemon.idletimeout` property

### CLI / DX v3.45.2 (2025-08-21) {/* #v3.45.2 */}

#### What's Changed
* Update with rewrite 8.60.2
* When no maven settings are explicitly configured, recipe runs should read them from the default location.

### CLI / DX v3.45.1 (2025-08-21) {/* #v3.45.1 */}

#### What's Changed
* Fixed to ensure no 404 response is saved as an LST jar file

### CLI / DX v3.45.0 (2025-08-21) {/* #v3.45.0 */}
This release is not available due to publishing issues please use v3.45.1 instead.

#### What's Changed
* Fixed `.gitignore` rule evaluation for Windows OS
* Fixed Avoid double counting of parse errors during `mod build`
* Fixed partition printing at top of build.log
* Improved Build Performance with Short-Lived Gradle Daemons
* Improved Commands by adding command workflow telemetry for BI system integration

### CLI / DX v3.44.6 (2025-08-18) {/* #v3.44.6 */}

#### What's Changed CLI
* Address memory leak when downloading LSTs via `mod git sync`
* Detect Java version properties in `gradle.properties`
* Fix `mod git stashset push` support for existing `--include-untracked` option
* Improve `mod exec` usage help documentation
* Ensure `mod list` output appropriately indicates absence of an LST
#### What's Changed DX
* N/A

### CLI / DX v3.44.5 (2025-08-15) {/* #v3.44.5 */}

#### What's Changed
* Fixed a `mod build` bug where the wrong `gradleArgs` were applied causing some repository builds to fail
* Fixed a `mod build` bug where a git repository using Gradle and an Ivy artifact repository couldn't be built
* Fixed a `mod git sync` bug where a `git clone` operation wasn't respecting a timeout
* Fixed a `mod git sync` bug where some git operations were executed while the repo isn't accessible leading to confusing error messages
* Fixed a `mod git *` bug where `repos-lock.csv` columns weren't properly updated
* Fixed a `mod *` bug where the trust-store configuration wasn't applied to every commands
* Improved the CLI output by removing duplicated partition name for repository using partitions
* Improved `mod git sync csv` by fully documenting its usage
* Improved error and exception reporting for commands, especially in cases with limited context
* Improved `mod exec` by adding `JAVA_HOME` to the process environment variables based on the detected/configured java home
* Improved `mod build` by adding `Makefile`, `*.jelly`, `lombok.config`, `.env` and a few others filenames to be treated as text files by the parser
* Improved `mod config build maven show` outputs by specifying if the default maven settings are used as a fallback

## July 2025

### CLI / DX v3.44.4 (2025-07-29) {/* #v3.44.4 */}

#### What's Changed CLI
* `RepositoryActivityTable` and more default data going into activity tables
* Do not render paths as OSC 8 hyperlinks in VSCode
* Adjust `jvmTarget` matcher
* Enable UTF-8 output on Windows only if `sun.stderr/out.encoding` properties specify it
* Take toolchain usage into consideration when determining Gradle Java version constraint
* Search all organization repositories for last build ID when executing `mod log builds add --last-build`
* Process results in batches to prevent Out of Memory errors during patch writing
* Update `mod log runs add` to be organizations-specific
* Serialize JSON numbers without quotes when executing `mod study`
* Merge repo-defined orgs with root when traversing organization hierarchies on disk
#### What's Changed DX
* Do not publish latest tag for DX docker to aws ecr

### CLI / DX v3.44.3 (2025-07-23) {/* #v3.44.3 */}

#### What's Changed CLI

* Incorporates the latest versions of OpenRewrite ([v8.59.1](https://github.com/openrewrite/rewrite/releases/tag/v8.59.1)), rewrite-gradle-plugin ([v7.12.1](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.12.1)), and the rewrite-maven-plugin ([v6.15.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.15.0)) to improve code parsing accuracy and recipe execution reliability.

### CLI / DX v3.44.2 (2025-07-22) {/* #v3.44.2 */}

#### What's Changed CLI

* Incorporates the latest versions of OpenRewrite ([v8.59.0](https://github.com/openrewrite/rewrite/releases/tag/v8.59.0)), rewrite-gradle-plugin ([v7.12.0](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.12.0)), and the rewrite-maven-plugin ([v6.14.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.14.0)) to improve code parsing accuracy and recipe execution reliability.

### CLI / DX v3.44.1 (2025-07-22) {/* #v3.44.1 */}

#### What's Changed CLI

* BuildSrc with Java plugin needs to add Gradle API dependency
* Stop iteration on successful fetch in repository cloning

#### What's Changed DX

* Remove DX publishing to Azure Container Registry

### CLI / DX v3.44.0 (2025-07-21) {/* #v3.44.0 */}

#### What's Changed

* Update DevCenter visualization to match improvements in Moderne SaaS @zieka in https://github.com/moderneinc/moderne-cli/pull/2614
* Parse `**/*.cfg` as `PlainText`
* **Major overhaul of multi-repository commands to become organization aware**

### CLI / DX v3.43.6 (2025-07-15) {/* #v3.43.6 */}

#### What's Changed DX

* Fixed an issue that prevented cloning the root organization.

### CLI / DX v3.43.5 (2025-07-15) {/* #v3.43.5 */}

#### What's Changed

* Avoid circular task dependency in Gradle builds that include themselves as a composite build.

### CLI / DX v3.43.4 (2025-07-14) {/* #v3.43.4 */}

#### What's Changed CLI

* Fix release issues on windows/chocolatey. The previous version will not be available on windows.

### CLI / DX v3.43.2 (2025-07-14) {/* #v3.43.2 */}

#### What's Changed CLI

* Updated where the CLI is published. We are no longer publishing to Azure due to size limitations of what could be uploaded. 
    * If you were downloading the CLI via an Azure URL, you will need to [download it from the new URL](../user-documentation/moderne-cli/getting-started/cli-installation.md#install-the-cli-and-log-in).

### CLI / DX v3.43.0 (2025-07-09) {/* #v3.43.0 */}

#### What's Changed CLI

* Incorporates the latest versions of [OpenRewrite](https://github.com/openrewrite/rewrite/releases/tag/v8.57.0), [rewrite-gradle-plugin](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.10.0), and the [rewrite-maven-plugin](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.13.0) to improve code parsing accuracy and recipe execution reliability.

### CLI / DX v3.42.9 (2025-07-08) {/* #v3.42.9 */}

#### What's Changed CLI

* Corrected HTTP redirection logic in the CLI to allow for certain authorization workflows.

### CLI / DX v3.42.6 (2025-07-04) {/* #v3.42.6 */}

#### What's Changed CLI

* Improve documentation around the `mod config recipes moderne push` command so that it's clearer that it only overrides recipes that exist in the local marketplace.
* Fixed an issue that resulted in a `NullPointerException` when running `mod run` with a `--parallel` flag.
* [Updated Maven central repository to the new URL](https://central.sonatype.org/pages/ossrh-eol/#publishing-to-central-portal).
* Fixed a build issue that prevented DevCenter from running.

#### What's Changed DX

* Use `OrganizationReader` to consolidate DX logic to parse `repos.csv` and change organization ID to new format
* During DX's artifact sync, ensure that all "artifacts to process" will be processed oldest to newest
* Fix /graphiql for DX, which was broken by upstream CDN changes in graphql itself
* dx build improvements

## June 2025

### CLI / DX v3.42.5 (2025-06-12) {/* #v3.42.5 */}

#### What's Changed CLI & DX

* OpenRewrite 8.55.3, which contains fixes for resolving Maven dependencies of type tgz.

### CLI / DX v3.42.4 (2025-06-11) {/* #v3.42.4 */}

#### What's Changed CLI

* Register `io.moderne.cli.commands` for reflection for native images
* More Specific Java version pattern matching for toolchain configurations
#### What's Changed DX

* Avoid a potential divide by zero exception when logging LST sync progress

### CLI / DX v3.42.3 (2025-06-10) {/* #v3.42.3 */}

#### What's Changed CLI

* Skip YAML recipe artifacts when executing `mod config recipes moderne push` command

#### What's Changed DX

* Ensure all LSTs are synced prior to incrementing modified time in AQL query
* Delete downloaded LSTs from prior DX sync operations

### CLI / DX v3.42.2 (2025-06-10) {/* #v3.42.2 */}

#### What's Changed CLI

* Printing the estimatedEffortTimeSavings in the CLI

### CLI / DX v3.42.1 (2025-06-09) {/* #v3.42.1 */}

#### What's Changed

* Re-enable native building for Mac

### CLI / DX v3.42.0 (2025-06-08) {/* #v3.42.0 */}

#### What's Changed CLI

* Suggest `mod exec . --last-recipe-run MODERNE_BUILD_TOOL_CHECK` after `git apply`
* Drop all non whitelisted headers on cross realm redirect
* Recipe-based DevCenter generation using `mod devcenter`
* Normalize paths returned by `Links#link`
* Expose recipe options and datatable descriptors with `mod config recipes export json`
* Avoid double counting of no-LST repositories when generating DevCenter dashboards
* Improve error message when `~/.moderne` isn't accessible or isn't a directory
* Add .cbl files to NativeBuild for when cobol parser is not available
* Test value's type before parsing recipe list options as strings
* Disable Mac native building until we can get a new notarization ID

#### What's Changed DX

* Remove returning DevCenter configurations in DX's `/organization` query

## May 2025

### CLI / DX v3.41.0 (2025-05-20) {/* #v3.41.0 */}

#### What's Changed CLI

* [OpenRewrite v8.53.0](https://github.com/openrewrite/rewrite/releases/tag/v8.53.0)

### CLI / DX v3.40.0 (2025-05-14) {/* #v3.40.0 */}

#### What's Changed CLI

* Allow `mod git clone moderne` to clone by organization name or organization id
* Improve windows file path handling for `JAVA_HOME`
* Pinning jinjava to 2.7.4
* Blocking Javascript build step for now
* Fix duplicated command issue with docs

### CLI / DX v3.39.2 (2025-05-09) {/* #v3.39.2 */}

#### What's Changed CLI

* Do not forward `Authorization` header on following cross realm redirects
* wrap parameters and option names in backticks for preformatted text output for docs
#### What's Changed DX

* Propagate download errors to ensure completion of LST sync task
* Catch exception when failing to fetch `repos.csv` by DX to ensure fallback is executed
* Avoid infinite loop when executing `/refreshOrganizations` DX mutation

### CLI / DX v3.39.1 (2025-05-07) {/* #v3.39.1 */}

#### What's Changed CLI

* Parse Gradle lockfiles as plain text so that recipes may manipulate them

#### What's Changed DX

* Optimize DX parsing of `repos.csv` files

### CLI / DX v3.39.0 (2025-05-07) {/* #v3.39.0 */}

#### What's Changed CLI

* [OpenRewrite v8.52.0](https://github.com/openrewrite/rewrite/releases/tag/v8.52.0)
* [rewrite-gradle-plugin v7.6.0](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.6.0)
* [rewrite-maven-plugin v6.8.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.8.0)
* Drop special Java version detection for `maven.compiler.release` as requiring Java 9+

#### What's Changed DX

* Add the ability to pull reposCsv and devCenterJson from URIs in DX

### CLI / DX v3.38.3 (2025-05-01) {/* #v3.38.3 */}

#### What's Changed CLI

* Avoid NPE when publishing batch changes on git repos with no commits
* Detect Java version from pom.xml properties even when parsing fails
* Sorting options in root command alphabetically
* Suggest to run `mod config recipes export` after `mod config recipes list`

## April 2025

### CLI / DX v3.38.2 (2025-04-29) {/* #v3.38.2 */}

#### What's Changed CLI

* Exclude the flyway migration task for Gradle
* Add ability to clone organizations whose IDs don't match their names

### CLI / DX v3.38.1 (2025-04-24) {/* #v3.38.1 */}

#### What's Changed CLI

* Exec `git --version` test in current directory when executing `mod git clone csv`

### CLI / DX v3.38.0 (2025-04-24) {/* #v3.38.0 */}

#### What's Changed CLI

* [OpenRewrite v8.51.0](https://github.com/openrewrite/rewrite/releases/tag/v8.51.0)
* [rewrite-gradle-plugin v7.5.0](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.5.0)
* [rewrite-maven-plugin v6.7.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.7.0)

### CLI / DX v3.37.5 (2025-04-23) {/* #v3.37.5 */}

#### What's Changed CLI

* Show helpful message when git clone attempted but git not found
* Use `CommandException.getFixSuggestions` in error output
* Suggest visiting results page after successful `mod batch publish`
* Allow `mod build` to assemble LST jar files with no LST fragments
* Fix `JavaType.Method`, `MavenRepository` constructor calls
* Pin PicoCLI to 4.7.6

#### What's Changed DX

* Add Jansi dependency to DX

### CLI / DX v3.37.4 (2025-04-14) {/* #v3.37.4 */}

#### What's Changed CLI

* Catch all Throwables in isGitRepository
* Document parallel behavior
* Add `mod batch publish` command

### CLI / DX v3.37.3 (2025-04-11) {/* #v3.37.3 */}

#### What's Changed CLI

* Fix settings.xml server configuration being ignored, potentially leading to missing HTTP headers failing dependency resolution requests
* `mod config recipes moderne sync` - save recipes on partial success

### CLI / DX v3.37.2 (2025-04-10) {/* #v3.37.2 */}

#### What's Changed CLI

* [OpenRewrite v8.50.2](https://github.com/openrewrite/rewrite/releases/tag/v8.50.2)
* [rewrite-gradle-plugin v7.4.1](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.4.1)
* [rewrite-maven-plugin v6.6.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.6.0)

### CLI / DX v3.37.1 (2025-04-10) {/* #v3.37.1 */}

#### What's Changed CLI

* `mod config recipes moderne sync` - save recipes on partial success
* Adding back negation `!` in `lstIsExtracted()`; This fixes a `java.nio.file.NoSuchFileException` bug when building and then running a recipe
#### What's Changed DX

* Improve warnings when `mod config moderne edit` is run with token and DX

### CLI / DX v3.37.0 (2025-04-09) {/* #v3.37.0 */}

#### What's Changed CLI

* [OpenRewrite v8.50.0](https://github.com/openrewrite/rewrite/releases/tag/v8.50.0)
* [rewrite-gradle-plugin v7.4.0](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.4.0)
* [rewrite-maven-plugin v6.5.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.5.0)
* Suggest running afterburner after `mod build`

#### What's Changed DX

* Update DX to pass devCenter configuration to the CLI when `mod git sync moderne` is executed
* Do not create Maven artifact repositories for indexing if `astSource` config is false

### CLI / DX v3.36.1 (2025-04-04) {/* #v3.36.1 */}

#### What's Changed CLI

* listRepositories to handle Git exceptions as warnings
#### What's Changed DX

* Pre-populate cache of recently described LSTs to avoid redundant downloads

### CLI / DX v3.36.0 (2025-04-01) {/* #v3.36.0 */}

#### What's Changed CLI

* Document `mod exec` output options `Console` and `File`
* Remove obsolete `mod config recipes jar install` `--repository-url` parameter
* Use FormatStyle.LONG for license expiry
* Fix parsing truststore config

## March 2025

### CLI / DX v3.35.0 (2025-03-27) {/* #v3.35.0 */}

#### What's Changed CLI

* [OpenRewrite v8.49.0](https://github.com/openrewrite/rewrite/releases/tag/v8.49.0)
* [rewrite-gradle-plugin v7.3.0](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.3.0)
* [rewrite-maven-plugin v6.4.0](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.4.0)
- v6.4.0

### CLI / DX v3.34.5 (2025-03-26) {/* #v3.34.5 */}

#### What's Changed CLI

* Add `DurationProperty` for parsing `Duration` `CommandLine` arguments
* Skip the build for a repository if there are no source files found
#### What's Changed DX

* Extract LST `scm.properties` in same pipeline as download to avoid disk space exhaustion

### CLI / DX v3.34.4 (2025-03-24) {/* #v3.34.4 */}

#### What's Changed CLI

* Fix NumberFormatException when getting java from SDKMAN file with java version like java=21-tem
* Extract native `libzstd-jni` library from already packaged `zstd-jni` jar
* Fix issue where patch apply would fail if a diff hunk was for a file not in the repository.
#### What's Changed DX

* Reduce DX LST download concurrency to mitigate disk space exhaustion

### CLI / DX v3.34.3 (2025-03-19) {/* #v3.34.3 */}

#### What's Changed DX

* Make origin and path case insensitive for LST resolution
#### What's Changed CLI

* [OpenRewrite v8.48.1](https://github.com/openrewrite/rewrite/releases/tag/v8.48.1)
* [rewrite-maven-plugin v6.3.2](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v6.3.2)
* [rewrite-gradle-plugin v7.2.1](https://github.com/openrewrite/rewrite-gradle-plugin/releases/tag/v7.2.1)

### CLI / DX v3.34.2 (2025-03-18) {/* #v3.34.2 */}

#### What's Changed CLI

* Don't skip the "dependencies" plugin's goals by default.

#### What's Changed DX

* Resolve the issue where fetching a large repos.csv from the organization service REST endpoint causes a DataBufferLimitException.

### CLI / DX v3.34.1 (2025-03-13) {/* #v3.34.1 */}

#### What's Changed CLI

* Ignore `transient` recipe fields
* Register `style` subpackages for reflection in GraalVM
* Configured JVM options are also used when running recipes
* Use multiple steps to build an LST in Maven to prevent OOME in the SaaS
* Output `bazel query` in XML to broaden support of bazel versions

### CLI / DX v3.34.0 (2025-03-07) {/* #v3.34.0 */}

#### What's Changed CLI

* Update suppressions 03-05-2025 vulnerability report
* Remove snappy constraint

#### What's Changed DX

* Get organization from rest endpoint that returns the repos.csv on the org if it's available

### CLI / DX v3.33.7 (2025-03-07) {/* #v3.33.7 */}

#### What's Changed CLI

* Fix regression setting minimum supported gradle version to 5.0 from 4.10

#### What's Changed DX

* Remove commit options from DX

### CLI / DX v3.33.6 (2025-03-03) {/* #v3.33.6 */}

#### What's Changed

* Add new column `Error log` to the `mod log run add` command
* Add timeout configuration for clone operations
* Fix "plugin descriptor version mismatch" errors you can get in local development.
* Update IntelliJ run config to use the correct module.
* Refine matching of version strings from `gradle --version` output
* Downstream fix for maven.config parsing fix

## February 2025

### CLI / DX v3.33.5 (2025-02-27) {/* #v3.33.5 */}

#### What's Changed CLI

* Revert "Complete removal of XZ and LZ4 dependencies"

### CLI / DX v3.33.3 (2025-02-27) {/* #v3.33.3 */}

#### What's Changed CLI

* Update with rewrite 8.47.3
* Fixes small typo in run command.
* Complete removal of XZ and LZ4 dependencies
* Update `RecipeMarketplace` wrt new `RecipeDescriptor` API
* Fix data table API change

#### What's Changed DX

* Delete LST files on download failures

### CLI / DX v3.33.2 (2025-02-25) {/* #v3.33.2 */}

#### What's Changed DX

* Add support for Nexus maven repositories as LST sources to DX

### CLI / DX v3.33.1 (2025-02-24) {/* #v3.33.1 */}

#### What's Changed

* Re-enable Maven dependency resolution

### CLI / DX v3.32.7 (2025-02-19) {/* #v3.32.7 */}

#### What's Changed CLI

* Revert nullability validation which caused some recipe runs to fail
* Update devcenter security polar area color scale

### CLI / DX v3.32.6 (2025-02-19) {/* #v3.32.6 */}

#### What's Changed CLI

* Remove C#/dotnet from list of default build steps

### CLI / DX v3.32.5 (2025-02-17) {/* #v3.32.5 */}

#### What's Changed CLI

* Avoid a NPE when running `mod config recipes install` with search term

### CLI / DX v3.32.4 (2025-02-15) {/* #v3.32.4 */}

#### What's Changed CLI

* Adopt [OpenRewrite v8.45.5](https://github.com/openrewrite/rewrite/releases/tag/v8.45.5) to support `TypeTable`s

### CLI / DX v3.32.3 (2025-02-13) {/* #v3.32.3 */}

#### What's Changed CLI

* Update to rewrite [8.45.4](https://github.com/openrewrite/rewrite/releases/tag/v8.45.4) to get access to lombok parsing fixes
* Do not load trust-store on `trust-store` configuration attempts
* Detect Azul Zing JDK installation path at `/opt/zing`
* Make parallel recipe execution more robust by adding retries in `sendToDaemon()`

### CLI / DX v3.32.2 (2025-02-12) {/* #v3.32.2 */}

#### What's Changed CLI

*  OpenRewrite v8.45.2 with Lombok enabled by default on Java 11+ in https://github.com/openrewrite/rewrite/releases/tag/v8.45.2
* Add message when repository normalization failed previously

### CLI / DX v3.32.1 (2025-02-10) {/* #v3.32.1 */}

#### What's Changed

* Fix ANSI formatting of `CommandException` suggestions
* Remove duplicated output on incorrect `indent()` and/or `unindent()` calls.
* Allow empty commits using `--allow-empty` and fix default behaviour to not allow these empty commits.

### CLI / DX v3.32.0 (2025-02-07) {/* #v3.32.0 */}

#### What's Changed

* Add duration to timeout exception message
* Prevent more unwanted Gradle tasks to run
* Enable JSON formatting auto-detection
* Prevent NPE on nullable tools when reporting build outcome
* Build projects where some configurations fail to resolve
* Add inclusions into the Gradle plugin
* Apply Remote files

## January 2025

### CLI / DX v3.31.2 (2025-01-29) {/* #v3.31.2 */}

#### What's Changed

* Skip the Maven Dependency Plugin's goals by default.
* Add clearer side label and description to auto-generated docs
* Do not overwrite valid license.key when running recipes on unhosted repos
* Skip recording metrics for known build errors to avoid skewing ingest success rates
* Fixes issue with `mod build` for classes with `lombok.Generated`. **If you were affected by this problem, you will need to rebuild all affected LSTs.**

### CLI / DX v3.31.1 (2025-01-27) {/* #v3.31.1 */}

#### What's Changed CLI

* Log warning and continue building when failing to calculate maven dependency resolution times

### CLI / DX v3.31.0 (2025-01-24) {/* #v3.31.0 */}

#### What's Changed

* Do not run `install.sh` or `mod help` when publishing
* Follow symlinks when discovering projects
* Ensure native image adds rewrite-javascript-remoting-server resources
* Use `mod git push -u` to set upstream branch
* Support TOML parsing in native image
* Add npm build step and related config commands for node based projects

### CLI / DX v3.30.0 (2025-01-21) {/* #v3.30.0 */}

#### What's Changed CLI

* Migrate JS build on generic remoting API
* Add support for offline temporary CLI licenses
#### What's Changed DX

* Add support for offline temporary CLI licenses

### CLI / DX v3.29.5 (2025-01-17) {/* #v3.29.5 */}

#### What's Changed

* Parse `**/*.jsonnet` as PlainText
* Clarify afterburner command
* Handle nullable response from `retrieveData()`
* Delete daemon port file if daemon shuts down/dies

### CLI / DX v3.29.4 (2025-01-16) {/* #v3.29.4 */}

#### What's Changed CLI

* Remove duplicate timer

### CLI / DX v3.29.3 (2025-01-16) {/* #v3.29.3 */}

#### What's Changed CLI

* Update with rewrite 8.43.2 which includes [this fix](https://github.com/openrewrite/rewrite/commit/2586748a25b90b3d7f272a8f06bf80ea4628550e) for system property precedence in Maven property substitutions
* When running in parallel default to using one fewer core than is available when called by IDE

### CLI / DX v3.29.2 (2025-01-15) {/* #v3.29.2 */}

#### What's Changed CLI

* Measure maven dependency resolution without using the Maven Invoker plugin
* Remove `ProgressBar#step()` from `Tasks#forEach()` handlers
* Add `--parallel` option to DevCenter run to be able to tweak the cores used
* Improve description for parallel flag

### CLI / DX v3.29.1 (2025-01-14) {/* #v3.29.1 */}

#### What's Changed CLI

* Flag error on outcome failure
* Correct command output field index when detecting bazel tool version
* Use /bin/zsh for mac native install since we write to ~/.zshrc
* Add python and node versions to build activity log

### CLI / DX v3.29.0 (2025-01-13) {/* #v3.29.0 */}

#### What's Changed

* Parallelization of recipe runs, installation, etc. More details in this [deck](https://docs.google.com/presentation/d/1K8-kJX4hkpA0eBtNbn4XTkZG9OA9dXbX/edit?usp=sharing&ouid=108669801108622792389&rtpof=true&sd=true)
* Mod study excel output: freeze top row, correctly converts numerics
* Support parallel task progress bar tracking, and enable it for `mod run`
* Progress indicator: Updates to color coding to improve readability
* Support Java detection for multiline `.sdkmanrc`
* Add `build.tool.family` CLI metric
* Fix for `ZipException: invalid entry size`
* Add `maxFragmentWeight` to `scm.properties` to determine if an LST fragment might be too big to load into memory.
* Add `TomlParser`
* Also resolve snapshots from `s01.oss.sonatype.org`

## December 2024

### CLI / DX v3.28.0 (2024-12-31) {/* #v3.28.0 */}

#### What's Changed CLI

* OpenRewrite [v8.42.4](https://github.com/openrewrite/rewrite/releases/tag/v8.42.4)
* rewrite-python [v1.27.5](https://github.com/openrewrite/rewrite-python/releases/tag/v1.27.5)

### CLI / DX v3.27.9 (2024-12-30) {/* #v3.27.9 */}

#### What's Changed CLI

* Rewrite-JavaScript [v0.26.0](https://github.com/openrewrite/rewrite-javascript/releases/tag/v0.26.0)

### CLI / DX v3.27.8 (2024-12-27) {/* #v3.27.8 */}

#### What's Changed CLI

* OpenRewrite [v8.42.3](https://github.com/openrewrite/rewrite/releases/tag/v8.42.3)
* Rewrite-JavaScript [v0.25.4](https://github.com/openrewrite/rewrite-javascript/releases/tag/v0.25.4)

### CLI / DX v3.27.7 (2024-12-24) {/* #v3.27.7 */}

#### What's Changed CLI

* Rework logic after seeing metadata only failures

### CLI / DX v3.27.6 (2024-12-23) {/* #v3.27.6 */}

#### What's Changed CLI

* Show commands as deprecated when run and in the docs
* Installing new recipe no longer returns the old version in some cases
* Detect Java version from `.sdkmanrc` files
* Detect more common recipe jars when installing
* Do not read SNAPSHOT versions from `.moderne/cli/maven-cache`
* Suggest next steps when recipe not found
* fix issues around missing mod configuration
* Color repositories based on LST availability
* On mod build, correctly set the path for partitioned repositories

### CLI / DX v3.27.5 (2024-12-19) {/* #v3.27.5 */}

#### What's Changed CLI

* Allow `git clone csv` to work with `--metadata-only`
* Allow .NET builds in directories with Gradle, Maven or Bazel build scripts
* Pass the dependency resolution time using the properties files

### CLI / DX v3.27.4 (2024-12-13) {/* #v3.27.4 */}

#### What's Changed

* Add scss, save, config extensions to plain text parsing list

### CLI / DX v3.27.3 (2024-12-12) {/* #v3.27.3 */}

#### What's Changed CLI

* Add libspec and robot files to plaintext masks
* On clone, only build url for configured clone protocol

### CLI / DX v3.27.2 (2024-12-11) {/* #v3.27.2 */}

#### What's Changed CLI

* Revert "Consider alternative urls when retrieving latest builds"
* Download resources to "~/.moderne/cli/rewrite-classpath"
* Use `git.properties` alternateUri field when parsing `GitRemote`
* Generate uri using `GitRemote`
#### What's Changed DX

* Add default ssh alternate url if only https is configured

### CLI / DX v3.27.0 (2024-12-05) {/* #v3.27.0 */}

#### What's Changed CLI

* Upgrade to [OpenRewrite v8.41.2](https://github.com/openrewrite/rewrite/releases/tag/v8.41.2) and associated plugin versions

#### What's Changed DX

* Consider alternative urls when retrieving latest builds

### CLI / DX v3.26.9 (2024-12-03) {/* #v3.26.9 */}

#### What's Changed CLI

* Drop trailing empty `env:` from native GitHub Actions
* Filter out DevCenter recipe runs with null files with results count

### CLI / DX v3.26.8 (2024-12-03) {/* #v3.26.8 */}

#### What's Changed

* Record dependency resolution time for Gradle and Maven builds
* Fallback to `python` when `python3` is not available
* Enable completion from `install.sh` by default

## November 2024

### CLI / DX v3.26.7 (2024-11-29) {/* #v3.26.7 */}

#### What's Changed CLI

* Pick up [OpenRewrite v8.41.1](https://github.com/openrewrite/rewrite/releases/tag/v8.41.1) and associated plugins

### CLI / DX v3.26.6 (2024-11-26) {/* #v3.26.6 */}

#### What's Changed CLI

* Fix `NPE` in `mod study`
* Correct logic error when detecting bazel version that required both bazel and bazelisk be installed
* Continue to list projects through JSON despite partial failure
* Do not log stack trace when recipes fail to sync when `dotnet` is not installed
* Gradle 8.10 supports Java 23
* Register `JS` types for reflection in native image
* Suggest a branch name related to recipe name

#### What's Changed DX

* Exclude older groovy

### CLI / DX v3.26.5 (2024-11-20) {/* #v3.26.5 */}

#### What's Changed

* Gitignore `buildSrc/.kotlin` over nebula release plugin complaints
* Use `worker-large-ssd` for Linux native image build
* Handle empty data table gracefully in `mod study`
* Use OS-specific casing for PATH environment variable for CLI subprocesses

### CLI / DX v3.26.4 (2024-11-19) {/* #v3.26.4 */}

#### What's Changed CLI

* Add option to install recipes from NPM
* Add suggestion to install .NET SDK when failing to sync nuget recipes
* Adding dependency resolution time to the generated excel file from "mod log runs"
* Suppress JvmGcMetrics warnings from micrometer when native images do not support GC notifications
* Do not overwrite recipe sync log when installing nuget recipes
* Stop updating CLI version in mass-ingest-example Dockerfile

### CLI / DX v3.26.3 (2024-11-18) {/* #v3.26.3 */}

#### What's Changed CLI

* Fix error caused by `mod config recipes moderne sync` for NuPkg packages
* Prevent NPE on unmatched arguments
* Address performance degradation when running `mod config recipes moderne sync`
* Log error details when unable to read from CSV
* Improve performance of `mod study`

#### What's Changed DX

* Fix NPE when generating devcenter where no security results exist
* Only display devcenter cards where data is available

### CLI / DX v3.26.2 (2024-11-14) {/* #v3.26.2 */}

#### What's Changed CLI

* Handle preferred versions in TOML for Android version detection

### CLI / DX v3.26.1 (2024-11-12) {/* #v3.26.1 */}

#### What's Changed CLI

* Remove `rewrite-kotlin` dependency

### CLI / DX v3.26.0 (2024-11-12) {/* #v3.26.0 */}

#### What's Changed

* send notification to ops-alerts when native image build fails on a release.
* Allow deletion of YAML recipes using file name
* Update with latest changes in JS/TS, Python, and C# parsers.

### CLI / DX v3.25.6 (2024-11-08) {/* #v3.25.6 */}

#### What's Changed CLI

* Allow deletion of YAML recipes using file name

### CLI / DX v3.25.5 (2024-11-06) {/* #v3.25.5 */}

#### What's Changed CLI

* Add missing `org.openrewrite.kotlin.style.Autodetect` class to CLI classpath

### CLI / DX v3.25.4 (2024-11-05) {/* #v3.25.4 */}

#### What's Changed CLI

* `mod config organizations show` now shows all organizations. The query was setting after to "0" and was omitting the first organization listed.
#### What's Changed DX

* The `organizationsPages` query now shows counts correctly for all organizations.

### CLI / DX v3.25.3 (2024-11-04) {/* #v3.25.3 */}

#### What's Changed DX

* Include child organizations when fetching organizations the user has access to.

### CLI / DX v3.25.2 (2024-11-01) {/* #v3.25.2 */}

#### What's Changed

* Include gradle build tools that fail validation in order to record tool versions in build activity log
* Latest OpenRewrite patch release to allow multiple `SearchResult`s on the same element.

### CLI / DX v3.25.1 (2024-11-01) {/* #v3.25.1 */}

#### What's Changed CLI

* Consistently set a timeout per job, not step
* Revert "Align ~/.rewrite/classpath to ~/.moderne/cli/rewrite-classpath in the CLI"

## October 2024

### CLI / DX v3.25.0 (2024-10-31) {/* #v3.25.0 */}

#### What's Changed

* Store a persistent copy of the organizations locally to avoid doing a full sync on restart
* Align ~/.rewrite/classpath to ~/.moderne/cli/rewrite-classpath in the CLI

### CLI / DX v3.24.9 (2024-10-29) {/* #v3.24.9 */}

#### What's Changed

* Recognize NO_COLOR environment variable to disable colored text output
* adopt new remoting components

### CLI / DX v3.24.8 (2024-10-25) {/* #v3.24.8 */}

#### What's Changed CLI

* Upgrade to rewrite-maven-plugin 5.34.1, which removes a limit on file traversal depth when parsing code in deeply-nested maven projects

#### What's Changed DX

* Update doc path for cli-dx changelog markdown
* Add admin artifact diagnostics to DX

### CLI / DX v3.24.7 (2024-10-24) {/* #v3.24.7 */}

#### What's Changed CLI

* Update aspects.bzl to not build LSTs for transitive dependencies of Bazel targets 

#### What's Changed DX

* Reduce the time it take to perform an organization sync when connected to organization service

### CLI / DX v3.24.6 (2024-10-23) {/* #v3.24.6 */}

#### What's Changed CLI

* Ensure Python remote parser logs errors to build log
* fix reporting telemetry of javascript build steps
* Release a parallel stable major.minor version

#### What's Changed DX

* Support bearer tokens for DX artifactory authentication

### CLI / DX v3.24.5 (2024-10-20) {/* #v3.24.5 */}

#### What's Changed

* Detect gradle script execution errors due to Windows line endings and provide a fix suggestion
* Merge `/META-INF/services` files for fat-jar distribution

### CLI / DX v3.24.3 (2024-10-17) {/* #v3.24.3 */}

#### What's Changed

* Suppress lucene vulnerability
* pin lucene to v9
* use jspecify
* change groovy namespace from codehaus to apache to fix project compilation error
* Allow for DX application to start
* Clean up doc generation for Docusaurus
* add required remoting codecs dependencies for python/js buildsteps

### CLI / DX v3.24.2 (2024-10-10) {/* #v3.24.2 */}

#### What's Changed

* Remove checkstyle dependency as it now shaded and package-relocated within rewrite-java.

### CLI / DX v3.24.1 (2024-10-10) {/* #v3.24.1 */}

#### What's Changed

* Improve print idempotence report in native CLI
* Handle double slash in publish URL

### CLI / DX v3.24.0 (2024-10-09) {/* #v3.24.0 */}

#### What's Changed

* Support building C# repos in native CLI
* Adding auto detection for gradle and groovy

### CLI / DX v3.23.0 (2024-10-07) {/* #v3.23.0 */}

#### What's Changed CLI

* Update with rewrite 8.37.0
* Don't fail if `dotnet` not found on Windows

### CLI / DX v3.22.6 (2024-10-06) {/* #v3.22.6 */}

#### What's Changed CLI

* Fix CLI IDE debug code path on Windows.

### CLI / DX v3.22.5 (2024-10-04) {/* #v3.22.5 */}

#### What's Changed DX

* Add the missing rewrite-remote dependency that prevented startup.

### CLI / DX v3.22.4 (2024-10-04) {/* #v3.22.4 */}

#### What's Changed CLI

* Add JavaScript build step
* Register `H2MvStorePomCache` class for GraalVM in order to serialize maven metadata cache keys
* Improve performance of metric aggregation

### CLI / DX v3.22.3 (2024-10-03) {/* #v3.22.3 */}

#### What's Changed CLI

* Migrate onto latest rewrite-remoting api
* Continue java runtime detection even if java executable cannot be found on PATH
* Supporting building moderne-cli on Windows ARM
* Removing the newly set CLI classpath

### CLI / DX v3.22.2 (2024-10-01) {/* #v3.22.2 */}

#### What's Changed CLI

* Upgrade rewrite-polyglot to `1.14.1` which fixes `OmniParser` throwing an exception when presented with a source file type it doesn't have a parser for
* Hide stacktrace on failing recipe install

### CLI / DX v3.22.1 (2024-10-01) {/* #v3.22.1 */}

#### What's Changed CLI

* Allow empty option displayname
* Use paginated query for organizations if available when fetching organizations

```mermaid
sequenceDiagram
    participant CLI
    participant DX/SaaS
    participant OrgService

    CLI->>DX/SaaS: Introspect DX
    DX/SaaS->>DX/SaaS: Paginated Query Exists?
    alt Yes
        DX/SaaS->>OrgService: Execute Paginated Query
        OrgService->>OrgService: Paginated Query Exists?
        alt Yes
            DX/SaaS->>OrgService: Execute Paginated Query
        else No
            DX/SaaS->>OrgService: Execute Fallback Query
        end
    else No
        DX/SaaS->>OrgService: Execute Fallback Query
    end
    OrgService->>DX/SaaS: Response
    DX/SaaS->>CLI: Response
```

Action Required:

When the CLI is configured with DX or the SaaS the `organizationPages` query will now be used to retrieve organization if available. The implementation of `organizationPages` query will check if the organization service also has an `organizationsPages` query and retrieve its data from the organization service through this query.  

Please ensure your organization service is updated to support this new `organizationPages` query. This query is designed to efficiently handle larger lists of organizations and repositories. We recommend planning for migration to this new query in your organization service, as the existing organizations query is deprecated and will be removed in the future. Sync your organization implementation with the latest [reference implementation](https://github.com/moderneinc/moderne-organizations). The pagination support was added in this [commit](https://github.com/moderneinc/moderne-organizations/commit/127600abe6cec60b51d06a63f9801b6c116b650d).

#### What's Changed DX

* We've introduced a new query `organizationsPages` for paginated organization data and deprecated the organizations query.
```graphql
    @deprecated(reason: "use `organizationsPages` in stead")
    organizations(
        id: ID!
    ): Organization!

    organizationsPages(
        after: String
        first: Int = 100
    ): OrganizationConnection!
```

Key Changes:
* `organizations` query deprecated: This query is deprecated in favor of the new paginated query.
* New `organizationsPages` query: Provides a paginated list of organizations with parameters:
    * `after`: A cursor to fetch subsequent pages.
    * `first`: The maximum number of organizations to return (default: 100).

Action Required:

When DX is integrated with the organization service, it will now utilize the new `organizationsPages` paginated query to request organization data. Please ensure your organization service is updated to support this new `organizationPages` query. This query is designed to efficiently handle larger lists of organizations and repositories. We recommend planning for migration to this new query in your organization service, as the existing organizations query is deprecated and will be removed in the future. Sync your organization implementation with the latest [reference implementation](https://github.com/moderneinc/moderne-organizations). The pagination support was added in this [commit](https://github.com/moderneinc/moderne-organizations/commit/127600abe6cec60b51d06a63f9801b6c116b650d).

### CLI / DX v3.20.14 (2024-10-01) {/* #v3.20.14 */}

#### What's Changed CLI

* backport orphaned repositories

## September 2024

### CLI / DX v3.22.0 (2024-09-30) {/* #v3.22.0 */}

#### What's Changed CLI

* Enhance`mod config recipes moderne sync` to install C# recipes
* Update to rewrite-polyglot 1.14.0 which fixes missing type attribution in code parsed from Bazel builds
* Only save on at least partial success
* When recipes use the classpathFromResources mechanism use default location \~/.moderne/cli/rewrite-classpath instead of \~/rewrite/classpath

### CLI / DX v3.21.2 (2024-09-27) {/* #v3.21.2 */}

#### What's Changed

* Adding partition name to study output
* When building Bazel LSTs, include the full classpath in the build log.

### CLI / DX v3.21.1 (2024-09-26) {/* #v3.21.1 */}

#### What's Changed

* Display error in the dev center data table when any recipe errors out
* Add user provided dotnets to list of installed

### CLI / DX v3.21.0 (2024-09-25) {/* #v3.21.0 */}

#### What's Changed CLI

* Add `no-maven-central` and `no-nuget-org` to `mod config features`
* Deprecate `mod config recipes artifacts default-repositories` - replaced by the new commands.

### CLI / DX v3.20.12 (2024-09-24) {/* #v3.20.12 */}

#### What's Changed

* Disable maven central during recipe run if `mod config recipes artifacts default-repositories` is disabled
* When mod monitor fails to start, provide additional information to understand why it could not start
* Parse .NET .props and .sln files as PlainText to ensure recipes can be run on them

### CLI / DX v3.20.11 (2024-09-20) {/* #v3.20.11 */}

#### What's Changed CLI

* Update rewrite-gradle-plugin version to 6.23.3 to get [a fix](https://github.com/openrewrite/rewrite-gradle-plugin/commit/98c7cd75bfaae0efddb9ac9e69f6e10937b39660) for freestanding gradle scripts missing `GradleProject` markers
* Configure reflection for classes required for native CLI binaries running `mod study`

### CLI / DX v3.20.10 (2024-09-19) {/* #v3.20.10 */}

#### What's Changed CLI

* Keep track of which directories a given build step has claimed, and prevent subsequent build steps from also trying to build those directories

### CLI / DX v3.20.9 (2024-09-17) {/* #v3.20.9 */}

#### What's Changed CLI

* Simplify RemoteRecipe execution. Rework NuGet Recipes loading. Adopt new API

### CLI / DX v3.20.8 (2024-09-13) {/* #v3.20.8 */}

#### What's Changed

* Correctly set executable after `MODERNE_BUILD_TOOL_COMPILE` substitution
* Report failure when `mod exec` commands exit with error codes
* Suggest trust-store configuration on `mod config moderne edit` SSL failures

### CLI / DX v3.20.7 (2024-09-12) {/* #v3.20.7 */}

#### What's Changed CLI

* Adapt to changes in [rewrite-maven-plugin v5.40.2](https://github.com/openrewrite/rewrite-maven-plugin/releases/tag/v5.40.2)
* Continue downloading artifacts when encountering individual errors during `mod config recipes moderne sync`

### CLI / DX v3.20.6 (2024-09-12) {/* #v3.20.6 */}

#### What's Changed CLI

* Shutdown dotnet process on any exception

### CLI / DX v3.20.5 (2024-09-11) {/* #v3.20.5 */}

#### What's Changed CLI

* Exclude Checkstyle's transitive dependencies. We don't use them but they were getting flagged by security scanners and bloating the size of the CLI binary

### CLI / DX v3.20.4 (2024-09-11) {/* #v3.20.4 */}

#### What's Changed CLI

* Correct pluralization in mod config scm moderne sync output
* Remove lucene sneaking in via modcsharp
* Add timeout propagation to dotnet server

### CLI / DX v3.20.3 (2024-09-10) {/* #v3.20.3 */}

#### What's Changed CLI

* Update with moderne-recipe-loading-commons 1.0.5 which resolves the classloading issue when running recipes that reference MavenExecutionContextView, such as the DependencyResolutionDiagnostic recipe
* Prevent mod exec hang when --output flag is not supplied
* Group properties in one block when executing `mod config moderne show`

### CLI / DX v3.20.2 (2024-09-10) {/* #v3.20.2 */}

#### What's Changed CLI

* Prevent mod exec hang when --output flag is not supplied
* Group properties in one block when executing `mod config moderne show`

### CLI / DX v3.20.1 (2024-09-10) {/* #v3.20.1 */}

#### What's Changed CLI

* Update Gradle wrapper to 8.10.1
* Register `Moderne$ScmToolConfiguration` in the native image to allow deserialization This fixes a deserialization issue in the native version when using `mod config scm moderne sync`

### CLI / DX v3.20.0 (2024-09-09) {/* #v3.20.0 */}

#### What's Changed CLI

* Update with rewrite-gradle-plugin 6.23.1, which allows Gradle dependency upgrade recipes to operate successfully on Gradle script plugins
* Extract AGP versions from libs.versions.toml \[libraries] definitions
* Disable CLI progress output when detecting JDK for `scm.properties`

### CLI / DX v3.19.5 (2024-09-09) {/* #v3.19.5 */}

#### What's Changed CLI

* Do not print `@null` for default branch
* Add integration of dotnet remoting server with execution log
* Downgrade netty-bom to avoid using 4.2.0.Alpha\*
* Add `mod config scm moderne sync` command

### CLI / DX v3.19.4 (2024-09-05) {/* #v3.19.4 */}

#### What's Changed CLI

* Migrate to JSpecify
* Save active socket and close before terminating the server

### CLI / DX v3.19.3 (2024-09-05) {/* #v3.19.3 */}

#### What's Changed CLI

* Add support for parsing source sets defined using the Android Gradle plugin
* Right align the number of recipes in `mod config recipes list` and show total

### CLI / DX v3.19.2 (2024-09-04) {/* #v3.19.2 */}

#### What's Changed CLI

* `--json` option of mod study is parsed properly again

### CLI / DX v3.19.1 (2024-09-04) {/* #v3.19.1 */}

#### What's Changed CLI

* Separate python into its own build step
* Use `pip` to install Python packages required by `python` build step
* Auto adjust row height in Excel exports
* Extract JDK version constraints from android plugin versions

#### What's Changed DX

* Case insensitive repository handling in DX
* Case insensitive SCM type configuration in DX

### CLI / DX v3.19.0 (2024-09-02) {/* #v3.19.0 */}

#### What's Changed CLI

* mod study now has --csv option to output datatable in csv format
* Parse Python using `PythonParser` in native build step
* Add `mod config scm *` commands to add/remove SCM configurations `mod config scm gitlab` and `mod config scm bitbucket` have been deprecated and existing configurations are automatically migrated.

#### What's Changed DX

* Add support for alternate URLs for private SCMs to allow for better origin matching for different protocols/port combinations

## August 2024

### CLI / DX v3.18.8 (2024-08-27) {/* #v3.18.8 */}

#### What's Changed CLI

* Add dotnet recipes installation and running

### CLI / DX v3.18.7 (2024-08-26) {/* #v3.18.7 */}

#### What's Changed CLI

* Add csharp dependency for recipe running
* Add missing org.openrewrite:rewrite-csharp breaking `mod build`

### CLI / DX v3.18.6 (2024-08-26) {/* #v3.18.6 */}

#### What's Changed CLI

* Enable autodetection of styles for C#
* Migrate to new TCP Socket usage in a Dotnet remoting mechanism
* Fix compilation errors related to remoting API changes

### CLI / DX v3.18.5 (2024-08-25) {/* #v3.18.5 */}

#### What's Changed CLI

* Properly shutdown dotnet remote server when build times out This solves an issue where a build would not recover after a timeout.

### CLI / DX v3.18.4 (2024-08-24) {/* #v3.18.4 */}

#### What's Changed CLI

* report unidentified build steps as `Unknown` to ensure reporting
* Disable the `dotnet build` until it can be operationalized step.
* Use dotnet build timeout during the parse & lst write steps

#### What's Changed DX

* Update ingested repos periodically when using CSV source This fixes an issue where when using `repos.csv` as an organization source new LSTs were not exposed on GraphQL

### CLI / DX v3.18.3 (2024-08-23) {/* #v3.18.3 */}

#### What's Changed CLI

* Remove duplicate parameter for sync command `path` and `organizationPath`

#### What's Changed DX

* Fix GraphQl schema inspection issue where `RecipeSearchConnection` does not match `Recipe` node type
* Fix `Invalid destruction signature` in `MVStoreConfig` @pstreef

### CLI / DX v3.18.2 (2024-08-21) {/* #v3.18.2 */}

#### What's Changed CLI

* Fix mod git clone moderne description

#### What's Changed DX

* Do not close in memory store for each read/write operation. This fixes an issue where repositories would not show up as having LSTs when using `moderne.dx.storage.enabled=false`

### CLI / DX v3.18.1 (2024-08-21) {/* #v3.18.1 */}

#### What's Changed

* Add support for recipes that have list type options

### CLI / DX v3.18.0 (2024-08-20) {/* #v3.18.0 */}

#### What's Changed CLI

* Allow `mod git sync moderne` to convert a metadata clone to a full clone

This requires a slight change to how `mod git sync moderne` is used. Previously we would keep the same type (metadata or full) clone as the original clone command. Now, to keep a clone as a metadata only type when using `mod git sync moderne` you have to supply the `--metadata(-only)` option. If the option is not supplied the clone will become a full clone if it is not already. Switching from a full clone to a metadata only clone is not supported.

* Add milliseconds to LST jar name to avoid collisions
* Add publish LST partial success handling
* Replace default compliant with N/A in DevCenter
* Fix `link(path)` not working for relative paths not starting with `./`

### CLI / DX v3.17.2 (2024-08-19) {/* #v3.17.2 */}

#### What's Changed in CLI

* Add `mod config run timeout` subcommand to configure recipe run timeouts
* Idempotent publish of LSTs
* Add `--last-recipe-run` to `mod run` for repeated runs

### CLI / DX v3.17.1 (2024-08-15) {/* #v3.17.1 */}

#### What's Changed in CLI

* Update JacksonXML dependency to 2.17.2
* Increase recipe run execution timeout

### CLI / DX v3.17.0 (2024-08-14) {/* #v3.17.0 */}

#### What's Changed in CLi

* Support `--host_jvm_args` for Bazel
* Add `mod config build bazel arguments` for Bazel
* Avoid organizations API queries with Azure DevOps types to DX instances that do not support them
* `mod git status` command

#### What's Changed in DX

* Close MvStore DB after each use and retry when opening

### CLI / DX v3.16.5 (2024-08-13) {/* #v3.16.5 */}

#### What's Changed CLI

* Add DotnetServer.zip to included resources for native build
* `mod build` improvements for DotNet
* Remove javax.servlet and jakarta.servlet over license flagging

### CLI / DX v3.16.4 (2024-08-12) {/* #v3.16.4 */}

#### What's Changed

* Use `to_list()` on `kt_provider.transitive_compile_time_jars`

### CLI / DX v3.16.3 (2024-08-09) {/* #v3.16.3 */}

#### What's Changed CLI

#### # Bug fixes

* Use `DotNet` as LST provenance for C# projects

### CLI / DX v3.16.2 (2024-08-08) {/* #v3.16.2 */}

#### What's Changed CLI

#### # Bug fixes:

* use alternate url if the url origin is unknown and alternateUrl has a known origin
* Use the configured SCM origins when doing metadata only clone

#### # Features

* Permit cloning CSV with no branch

### CLI / DX v3.16.1 (2024-08-08) {/* #v3.16.1 */}

#### What's Changed CLI

* Upgrade jackson to 2.17.2
* Study supports partitions
* Add `mod git clone moderne` support for Azure DevOps repositories

#### What's Changed DX

* SCM support for Azure DevOps Services

### CLI / DX v3.16.0 (2024-08-07) {/* #v3.16.0 */}

#### What's Changed CLI

* Defensively code Bazel aspect to allow for empty sources/classpath in Kotlin rules
* Bazel query enhanced to use json output to get list of jvm rules
* Exclude lucene coming in from `org.openrewrite.tools:h2database`
* Remove `Connected with provider of type [org.slf4j.nop.NOPServiceProvider]` output
* add rewrite-kotlin dependency and migrate to rewrite-remote-csharp api improvements
* Use JavaSourceSet.build variation which does not use Classgraph, which should improve parsing performance

#### What's Changed DX

* Dependency version upgrades

### CLI / DX v3.15.0 (2024-08-06) {/* #v3.15.0 */}

#### What's Changed CLI

* Use `GitRemote` to determine origin/path and organization parsed from the clone url

### CLI / DX v3.14.3 (2024-08-06) {/* #v3.14.3 */}

#### What's Changed CLI

* Share timeout configuration when calling bazel info.
* Install multiple Yaml recipes at once for WM
* parameters no longer quoted together
* A JDK must have a java compiler
* fix it tests
* Cli should not stop subsequent publishing on bad jar file contents.
* Implement new interface method
* Register class GitRemote with GraalVM
* use tool version from build step if not available in buildTools

### CLI / DX v3.14.2 (2024-08-01) {/* #v3.14.2 */}

#### What's Changed CLI

* use `apiHost` for `curl` examples on exceptions involving GraphQL
* Fix expected repo count when cloning in DxCliIntegrationTests
* Pass base64 encoded inclusion as String
* Cache git provenance

## July 2024

### CLI / DX v3.14.1 (2024-07-31) {/* #v3.14.1 */}

#### What's Changed CLI

* add mod csharp as implementation for all cases
* Pick up latest rewrite to no longer generate duplicate files

### CLI / DX v3.14.0 (2024-07-30) {/* #v3.14.0 */}

#### What's Changed CLI

**Significant Changes**

* Always clone with org structure
* Parse C# projects

**What Else Has Changed**

* Fix build step exclusion of prior build step outputs
* Add next steps for git commands
* Prevent NPE when response body is null
* Include description of the expected argument format in timeout edit commands.
* Extend clone timeout to 10m
* Exclude .moderne directories from git.properties assertions
