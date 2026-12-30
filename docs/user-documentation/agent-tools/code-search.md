---
sidebar_label: Code Search
description: Learn how to write Code Search queries, how agents use SQL search, and how the search index works.
---

import ReactPlayer from '@site/src/components/VideoPlayer';

# Code Search

Moderne Code Search, powered by [Trigrep](#how-code-search-works), provides fast, indexed search across your entire codebase, delivering sub-second search times even across thousands of repositories. It operates within the context of a Moderne organization, so you can scope searches to specific business units, teams, or application portfolios.

Code Search supports [Sourcegraph query syntax](https://sourcegraph.com/docs/code-search/queries) and [Comby structural patterns](https://comby.dev/docs/syntax-reference), so AI models already trained on those tools can use it without learning a new query language. Beyond standard Sourcegraph filters, Code Search adds semantic filters like `call:`, `extends:`, and `implements:` powered by Lossless Semantic Tree (LST) metadata.

You can also [save a search and run a recipe on just the repositories it matched](#using-search-as-a-prefilter-for-recipes), instead of every repository in the organization.

You can use Code Search from the [Code search page](../moderne-platform/getting-started/code-search.md) in the Moderne Platform, the CLI's `mod search` command, or the search tools on the [remote MCP server](./mcp/remote-server.md). Agents can use it to find every call to a method or use of a library across an organization in a single search, instead of grepping and reading files one at a time.

<ReactPlayer className="reactPlayer" url='https://www.youtube.com/watch?v=jAJRUJHLtoo' controls="true" />

## Why use Code Search

Traditional text search tools struggle with enterprise codebases for several reasons:

1. Linear file scanning scales poorly as repositories multiply.
2. Regular expressions without indexing are even worse (they require full file reads to evaluate patterns).
3. They lack an understanding of code structure. For example, they treat a method named `getUserById` in the same way they treat a comment that happens to mention it.

**Code Search addresses these challenges** with [Trigrep](#how-code-search-works), a search engine that builds trigram indexes during the repository build process. Once indexed, queries run against pre-computed data structures rather than raw files.

The search engine also understands code structure, so you can filter by:

* Symbol type (class, method, field)
* Method calls and type references, including through subtypes
* Dependencies and their versions
* Inheritance relationships (extends, implements)
* Return types and thrown exceptions

This combination of speed and structural awareness makes exploratory queries practical (the kind of queries you wouldn't even bother attempting with grep).

For example, consider the situation where you want to search for all methods that return a `List` across 500 repositories. A naive `grep` run would need to read every Java file and manually parse method signatures. Code Search, on the other hand, answers the same question in under a second.

## Getting started

### Searching with your agent

Your agent can search once it's connected to Moderne. To connect it, you can use the [remote MCP server](./mcp/remote-server.md) or start the agent with [`mod <agent> chat`](../moderne-cli/getting-started/agent-chat.md). Then ask your question in plain language. The agent will write the query.

With the remote MCP server, your agent also has tools for common jobs:

* [`findMethods`](./mcp/remote-server.md#findmethods) finds the callers of a method.
* [`findImplementations`](./mcp/remote-server.md#findimplementations) finds the classes that implement an interface.
* [`readFile`](./mcp/remote-server.md#readfile) shows more of a file around a match.
* [`codeSearchSql`](./mcp/remote-server.md#codesearchsql) counts results or groups them by repository.

A search only covers the organizations and repositories your account can read.

### Searching an organization in the Moderne Platform

If your organization's LSTs are already in the Moderne Platform, you can search it from the CLI without syncing anything to your machine:

```bash
mod search "moderne://Spring" "KafkaTemplate"
```

This runs the same search as the Platform's [Code search page](../moderne-platform/getting-started/code-search.md), against the same index.

To share a search with other people, add the `--save` flag. The search will show up in the [activity view](../moderne-platform/getting-started/activity-view.md) as if you had saved it in the Platform. You can use `--name` to give it a name other than the query.

### Searching a working set

To search repositories on your machine instead, sync an organization to a working set first. `mod git sync moderne` downloads the LST of each repository, which is all `mod search` needs:

```bash
# Sync the Spring organization to the working-set directory
mod git sync moderne working-set --organization Spring

# Search for the term "KafkaTemplate" across them all
mod search working-set "KafkaTemplate"
```

Code Search needs an LST for every repository it searches, because the trigram index is derived from the LST rather than from the source text. The first `mod search` over a repository converts its LST to the V3 format in place, if it isn't already, and writes the index as part of the conversion. You should expect that first search to take a while on a large repository. Every search after that runs in under a second, because the converted LST and its index are reused.

If a repository has no LST in Moderne - or you want to search your own local changes - clone the sources and build them yourself instead:

```bash
# Sync the Spring organization, cloning source code as well
mod git sync moderne working-set --organization Spring --with-sources

# Build an LST for every repository in the working-set directory
mod build working-set

# Search for the term "KafkaTemplate" across them all
mod search working-set "KafkaTemplate"
```

`mod search` skips any repository that still has no LST and reminds you to build one.

Below, we'll dive into various ways you can refine your searches based on your needs.

## Three ways to search

Code Search supports three query paradigms, each suited to different tasks. You can combine them freely in a single search.

### Literal and Sourcegraph-style queries

The simplest searches are literal text matches. For example, searching for `System.out.println` finds _every_ occurrence of that _exact_ string.

To refine your search, you can combine terms with boolean logic:

* **AND** (implicit): Multiple terms are combined with AND. For example, `@Service getUserById` only matches files containing both.
* **OR**: Use `or` for either term to match. For example, `@Service or @Controller` matches files with either annotation.
* **NOT**: Prefix with `-` to exclude. Because the CLI intercepts leading `-` as an option marker, insert `--` between the path and the query: `mod search . -- @RestController -test` finds files containing `@RestController` but not `test`.
* **Grouping**: Parentheses control precedence. For example, `(@Service or @Controller) getUserById` finds files with `getUserById` that also have either annotation.

You can also combine literal searches with [filters](#filters) to narrow results by file path, repository, language, or semantic properties like inheritance.

<details>
<summary>Common literal queries</summary>

| Category     | Command                                                         | What it finds                                             |
|--------------|-----------------------------------------------------------------|-----------------------------------------------------------|
| Logging      | `mod search working-set "System.out.println"`                   | Console output that should use a logger                   |
| Logging      | `mod search working-set "e.printStackTrace()"`                  | Exception handling that swallows stack traces             |
| Logging      | `mod search working-set "log.debug"`                            | Debug logging (useful for auditing verbosity)             |
| Spring       | `mod search working-set "@Autowired"`                           | Field injection (often flagged for constructor injection) |
| Spring       | `mod search working-set "@RequestMapping"`                      | Legacy request mapping annotations                        |
| Spring       | `mod search working-set "extends WebSecurityConfigurerAdapter"` | Deprecated Spring Security configuration                  |
| Spring       | `mod search working-set "@EnableWebSecurity"`                   | Security configuration entry points                       |
| Kafka        | `mod search working-set "@KafkaListener"`                       | Kafka consumer endpoints                                  |
| Kafka        | `mod search working-set "KafkaTemplate"`                        | Kafka producer usage                                      |
| Kafka        | `mod search working-set "ConsumerConfig."`                      | Consumer configuration constants                          |
| Security     | `mod search working-set "@PreAuthorize"`                        | Method-level security annotations                         |
| Security     | `mod search working-set "BCryptPasswordEncoder"`                | Password encoding implementations                         |
| Security     | `mod search working-set "csrf().disable()"`                     | Disabled CSRF protection                                  |
| Security     | `mod search working-set "permitAll()"`                          | Open endpoints without authentication                     |
| Cryptography | `mod search working-set 'getInstance("SHA-1")'`                 | Weak hash algorithms                                      |
| Cryptography | `mod search working-set 'getInstance("MD5")'`                   | Broken hash algorithms                                    |
| Cryptography | `mod search working-set 'getInstance("DES")'`                   | Weak encryption algorithms                                |
| Cryptography | `mod search working-set "SecureRandom"`                         | Cryptographic random number generation                    |

</details>

### Regular expressions

When literal matching isn't enough, you can use regular expressions to match patterns rather than exact text. To do so, wrap your pattern in forward slashes. For example, `/log\.(info|debug|warn)\(/` finds logging calls at any of three levels.

Code Search optimizes regex searches by extracting literal fragments from your pattern to narrow down candidate files first, so most regex searches are nearly as fast as literal ones.

<details>
<summary>Common regex queries</summary>

| Category                        | Command                                                                    | What it finds                          |
|---------------------------------|----------------------------------------------------------------------------|----------------------------------------|
| Logging                         | `mod search working-set '/log\.(trace\|debug\|info\|warn\|error)\(/'`      | All SLF4J/Logback logging calls        |
| Spring                          | `mod search working-set '/Logger\.(getLogger\|getAnonymousLogger)/'`       | Logger instantiation                   |
| Spring                          | `mod search working-set '/@(Get\|Post\|Put\|Delete\|Patch)Mapping/'`       | REST endpoint annotations              |
| Spring                          | `mod search working-set '/@Value\("\$\{[^}]+\}"\)/'`                       | Property injection with SpEL           |
| Spring                          | `mod search working-set '/@(Service\|Repository\|Component\|Controller)/'` | Spring stereotype annotations          |
| Spring                          | `mod search working-set '/spring\.(datasource\|jpa\|security)\./'`         | Spring configuration properties        |
| Kafka                           | `mod search working-set '/kafka\.(bootstrap\|consumer\|producer)\./'`      | Kafka configuration properties         |
| Kafka                           | `mod search working-set '/@KafkaListener\([^)]*topics/'`                   | Kafka listeners with topic definitions |
| Kafka                           | `mod search working-set '/ProducerRecord<[^>]+>/'`                         | Typed Kafka producer records           |
| Security                        | `mod search working-set '/password\s*=\s*"[^"]+"/'`                        | Hardcoded passwords                    |
| Security                        | `mod search working-set '/(api[_-]?key\|apikey)\s*[:=]/'`                  | API key assignments                    |
| Cryptography                    | `mod search working-set '/Cipher\.getInstance\("[^"]+"\)/'`                | Cipher algorithm selection             |
| Cryptography                    | `mod search working-set '/MessageDigest\.getInstance\("(MD5\|SHA-1)"\)/'`  | Weak digest algorithms                 |
| PQC (Post-Quantum Cryptography) | `mod search working-set '/ML-KEM-(512\|768\|1024)/'`                       | NIST ML-KEM parameter sets             |
| PQC                             | `mod search working-set '/ML-DSA-(44\|65\|87)/'`                           | NIST ML-DSA parameter sets             |
| PQC                             | `mod search working-set '/(SLH-DSA\|SPHINCS\+)/'`                          | Hash-based signature schemes           |

</details>

### Structural pattern matching

When you need to match code shapes that regular expressions struggle with (like balanced parentheses or nested generics), you can use structural pattern matching. Instead of working with raw text, structural matching understands code as code.

The key concept is the **hole**, written as `:[name]`. A hole matches content and optionally captures it for reference. For example, the pattern `logger.:[level](:[message])` matches any logger call, capturing the log level and message separately. Unlike the regex equivalent, this correctly handles nested parentheses in the message argument.

To use structural matching, add the `struct:` prefix (or its `structural:` alias) before your pattern (e.g., `mod search working-set struct:'logger.:[level](:[message])'`). Without this prefix, hole syntax is treated as literal text. In Sourcegraph mode you can also enter structural mode with `patternType:structural`, which lets bare terms in the rest of the query be parsed as Comby patterns.

You can use typed holes to constrain what they match:

* `:[name:e]` matches a syntactically complete expression, respecting balanced parentheses, brackets, and braces. For example, `doSomething(:[args:e])` correctly matches `doSomething(foo(bar), baz)` where a naive regex would stop at the first closing paren.
* `:[name:id]` matches a valid identifier.
* `:[name:stmt]` matches to the next semicolon or newline.
* `:[name:block]` matches balanced braces, useful for capturing method bodies or control flow blocks.
* `:[name:g]` extends expression matching to include angle brackets, handling Java generics like `List<Map<String, Integer>>`.

You can also add constraints to holes:

* `:[method~get.*]` requires the captured text to match a regex pattern.
* `:[level:!debug,trace]` excludes specific values.
* `:[port:1..65535]` constrains to a numeric range.
* `:[name?]` makes the hole optional.
* `...` or `:[_]` matches without capturing.

Structural matching also respects string and comment boundaries, so a pattern won't match text inside a string literal or comment unless you explicitly want it to.

<details>
<summary>Common structural queries</summary>

| Category     | Command                                                                              | What it finds                                         |
|--------------|--------------------------------------------------------------------------------------|-------------------------------------------------------|
| Logging      | `mod search working-set struct:'logger.:[level](:[msg] + :[rest])'`                  | String concatenation in log calls (performance issue) |
| Logging      | `mod search working-set struct:'log.:[level:!trace,debug](:[args:e])'`               | Non-debug logging only                                |
| Logging      | `mod search working-set struct:'catch (:[ex:e] :[var:id]) { :[_].printStackTrace()'` | Catch blocks that only print stack traces             |
| Logging      | `mod search working-set struct:'if (log.isDebugEnabled()) :[body:block]'`            | Guarded debug logging                                 |
| Spring       | `mod search working-set struct:'@RequestMapping(:[attrs:e])'`                        | Request mappings with any attributes                  |
| Spring       | `mod search working-set struct:'@Autowired :[type:id] :[field:id]'`                  | Field injection candidates                            |
| Spring       | `mod search working-set struct:'@Value(":[expr]") :[type:id] :[field:id]'`           | Value-injected fields                                 |
| Spring       | `mod search working-set struct:'ResponseEntity<:[type:g]>'`                          | Typed REST responses                                  |
| Spring       | `mod search working-set struct:'@Transactional(:[attrs:e])'`                         | Transactional methods with attributes                 |
| Kafka        | `mod search working-set struct:'kafkaTemplate.send(:[topic:e], :[payload:e])'`       | Kafka message sends                                   |
| Kafka        | `mod search working-set struct:'@KafkaListener(topics = :[topics:e])'`               | Kafka listener topic bindings                         |
| Kafka        | `mod search working-set struct:'new ProducerRecord<>(:[args:e])'`                    | Producer record construction                          |
| Kafka        | `mod search working-set struct:'ConsumerRecords<:[key:g], :[val:g]>'`                | Typed consumer records                                |
| Security     | `mod search working-set struct:'http.:[method](:[args:e]).permitAll()'`              | Endpoints with permitAll                              |
| Security     | `mod search working-set struct:'.antMatchers(:[patterns:e]).:[auth]()'`              | Ant matcher security rules                            |
| Security     | `mod search working-set struct:'@PreAuthorize(":[expr]")'`                           | Method security expressions                           |
| Security     | `mod search working-set struct:'new BCryptPasswordEncoder(:[strength:e])'`           | BCrypt with configurable strength                     |
| Cryptography | `mod search working-set struct:'Cipher.getInstance(:[algo:e], :[provider:e])'`       | Cipher with explicit provider                         |
| Cryptography | `mod search working-set struct:'KeyFactory.getInstance(:[algo:e])'`                  | Key factory algorithm selection                       |
| Cryptography | `mod search working-set struct:'SecretKeySpec(:[key:e], :[algo:e])'`                 | Secret key construction                               |
| PQC          | `mod search working-set struct:'KeyPairGenerator.getInstance(:[algo~ML-.*])'`        | ML-KEM/ML-DSA key generation                          |
| PQC          | `mod search working-set struct:'Signature.getInstance(:[algo:e], :[pqc~.*PQC.*])'`   | PQC signature with provider                           |

</details>

## Choosing a query syntax

Code Search supports two query language dialects: **Sourcegraph** and **Zoekt**. You can switch between them with the `--syntax` flag:

```bash
# Sourcegraph syntax (default), path: is a Sourcegraph alias for file:
mod search working-set 'path:*.java' @Autowired

# Zoekt syntax uses file: directly
mod search working-set --syntax zoekt 'file:*.java' @Autowired
```

The default is `sourcegraph`, which is what most online documentation and AI training data use. If you're already familiar with the original [Zoekt query language](https://github.com/google/zoekt), you can switch to `zoekt` to use its native syntax directly.

A third option, `--syntax=sql`, lets agents run [SQL search](#sql-search) from the CLI on an organization in Moderne using `moderne://`.

### Differences between the two syntaxes

Both dialects share the same core query features: literal search, regex, boolean operators, filters like `file:`, `lang:`, `sym:`, and all of the semantic filters (`call:`, `extends:`, `implements:`, etc.). The differences are mostly syntactic shortcuts that Sourcegraph adds on top of Zoekt:

| Feature                | Sourcegraph                  | Zoekt                         |
|------------------------|------------------------------|-------------------------------|
| Explicit AND keyword   | `foo AND bar`                | `foo bar` (implicit AND)      |
| Path filter alias      | `path:*.java`                | `file:*.java`                 |
| Language shorthand     | `l:java`                     | `lang:java`                   |
| Content prefix         | `content:"text"`             | `"text"` (bare literal)       |
| Pattern type switching | `patternType:regexp foo.bar` | `/foo.bar/` (slash-delimited) |

### Example queries in both syntaxes

**Filter by file path:**

```bash
# Sourcegraph, path: is an alias for file:
mod search working-set 'path:*.java' @Deprecated

# Zoekt uses file: directly
mod search working-set --syntax zoekt 'file:*.java' @Deprecated
```

**Explicit AND vs implicit AND:**

```bash
# Sourcegraph supports the explicit AND keyword
mod search working-set KafkaTemplate AND @Autowired

# Zoekt allows implicit AND only (terms separated by space)
mod search working-set --syntax zoekt KafkaTemplate @Autowired
```

## Using search as a prefilter for recipes

Running an OpenRewrite recipe across thousands of repositories can be expensive since each one requires parsing its LST and running visitor patterns across the entire tree. If you know a recipe will only affect files containing a specific pattern, you can search first to skip repositories that don't match.

To do this, [save the search](../moderne-platform/getting-started/code-search.md#saving-and-exporting-a-search) with `--save`, which creates a [changeset](../moderne-platform/references/changesets.md) covering only the repositories it matched. You can then run the recipe on that changeset, using the ID `mod search` prints once the search is saved. An agent narrows a recipe run the same way:

```bash
mod search "moderne://Spring" "KafkaTemplate or KafkaProducer or @SendTo" --save --name "Kafka producers"
mod run moderne://changeset/<changesetId> --recipe=io.moderne.java.spring.kafka.KafkaMigration
```

If your search found matches in 47 repositories out of 10,000 total, the recipe run processes 47 instead of 10,000.

This is particularly useful for migrations. Before converting all usages of a deprecated API, you can verify the scope with an instant search. The results also serve as a checklist for verifying that the recipe transformed every occurrence.

## Output modes

The `mod search` command offers three options for how results are displayed.

### Rich mode (default)

Rich mode gives you colorized output with the file path, line number, and a code snippet with matches highlighted:

```bash
mod search working-set "@Deprecated"
```

By default, output stops after 100 matching files. If you need more results, use the `--max` flag.

### Plain mode

Plain mode produces uncolored output optimized for AI coding agents like Claude Code or Cursor. Each match appears with its line number, two lines of context, and the class and method declarations that enclose it. That way an agent can tell where a match is without opening the file:

```bash
mod search working-set "@Deprecated" --output plain
```

Use plain mode when integrating with automated workflows or when you don't need the visual formatting.

:::warning[Very short searches scan every file]
`mod search` needs at least three plain characters in a row to use the index. A query without them, such as `ab` or a wildcard-only regex like `/.*/`, has to read every file in the working set instead. That can take minutes on a large working set.

If you try and run a `mod search` that violates this, you will be asked to confirm that's what you really want by running the command with the `-y` flag. If a script or an agent tries to run a command like this, it will fail with a message instead.
:::

### Summary mode

Summary mode shows how many matches, files, and repositories a search found, without listing them:

```bash
mod search "moderne://Spring" "dependency:org.springframework:*:5.x" --output summary
```

Agents can use summary mode to see how many matches a search has before they read any of them. If a search finds 4,000 matches across 300 repositories, the agent can narrow the query instead of paging through all of them.

### Match notes

Some matches come with a note that explains why they matched. It appears below the match. For example, the note on a `dependency:` match gives the version the code compiled against, such as `com.fasterxml.jackson.core:jackson-databind:2.9.2`. That version can differ from the one in the build file.

## SQL search

SQL search is built for agents. An agent writes a [DuckDB](https://duckdb.org/) SQL query and gets back just the answer it needs, like how many repositories still use a library.

Agents use it through the [`codeSearchSql` tool](./mcp/remote-server.md#codesearchsql) on the remote MCP server, or with `mod search moderne://<organization> --syntax=sql` in the CLI. It isn't available on the Code search page. You don't need to write the SQL yourself, because the server gives agents a guide to every function and column.

The SQL reads from functions that run a search and return the results as rows:

| Function                             | One row per                                    |
|--------------------------------------|------------------------------------------------|
| `search('<query>')`                  | Matching file                                  |
| `search_lines('<query>')`            | Matching line                                  |
| `search_matches('<query>')`          | Individual match                               |
| `organizations()`                    | Repository in the organization tree            |
| `recipe('<recipe>', '<data table>')` | Row of a data table from an earlier recipe run |

An agent can also combine a recipe's results with a search. For example, this query finds the methods where the SQL injection flows from `FindSqlInjection` reach `executeQuery`:

```sql
SELECT r.path, s.enclosing_method_id, count(*) AS flows
FROM recipe('FindSqlInjection', 'TaintFlowTable') r
JOIN search_matches('call:java.sql.Statement.executeQuery') s
  ON (s.origin, s.path, s.branch, s.file, s.start_line) = (r.origin, r.path, r.branch, r.file, r.sinkLine)
WHERE NOT r.stale
GROUP BY ALL
ORDER BY flows DESC
```

An agent can also save the results of a SQL query as a [changeset](../moderne-platform/references/changesets.md). The rows are saved to the `io.moderne.codesearch.SqlResults` data table.

## Query reference

This section provides a quick reference for all query operators, filters, and structural hole types.

### Boolean operators

Terms separated by space are implicitly ANDed. The `or` keyword creates disjunction. Parentheses group terms. A leading `-` negates a term (requires `--` between the path and the query, as in the [NOT example above](#literal-and-sourcegraph-style-queries)).

### Filters

| Filter         | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | Example                       |
|----------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------|
| `file:`        | Match file paths. You can write the path as a glob (`file:*.java`, `file:src/**/*.java`) or as a regular expression (`file:\.kt$`, `file:^src/(main\|test)/`). Aliases: `f:`, `path:` (Sourcegraph).                                                                                                                                                                                                                                                                                | `file:src/**/*.java`          |
| `lang:`        | Filter by language. Aliases: `language:`, `l:` (Sourcegraph).                                                                                                                                                                                                                                                                                                                                                                                                                       | `lang:java`                   |
| `repo:`        | Match part of a repository's origin and path, to narrow a search to some of the repositories it covers.                                                                                                                                                                                                                                                                                                                                                                             | `repo:payments`               |
| `case:`        | Control case sensitivity (`yes`/`no`). Searches ignore case by default. Add `case:yes` to match case exactly.                                                                                                                                                                                                                                                                                                                                                                       | `case:yes findById`           |
| `type:`        | Choose what a term matches against: file content (`file`, the default), file paths only (`path`), or symbol declarations only (`symbol`).<br/><br/>`type:symbol` is easy to confuse with `sym:`, which [matches declarations by name rather than by text](#typesymbol-versus-sym).                                                                                                                                                                                                  | `type:symbol Person`          |
| `sym:`         | Match symbol declarations by name. A bare name (`sym:add`) matches every symbol whose own name is exactly `add`, in any class. A fully qualified name (`sym:java.util.List.add`) matches that one symbol. A partly qualified name needs `..` for the packages it leaves out (`sym:..List.add`), and `/regex/` matches against the simple name, or against the whole FQN when the pattern contains a dot. Declarations only: use `call:` or `ref:` to find usages. Alias: `symbol:`. | `sym:UserRepository`          |
| `select:`      | Return matching files without their lines (`select:file`), or filter symbol matches by kind: `symbol.class`, `symbol.interface`, `symbol.enum`, `symbol.method`, `symbol.constructor`, `symbol.field`, `symbol.record`, `symbol.javadoc-ref`, `symbol.comment`, `symbol.string-literal`, plus mainframe kinds under `symbol.mainframe`, such as `symbol.mainframe.program` or `symbol.mainframe.jcl.job`.                                                                                                                            | `select:symbol.method`        |
| `scope:`       | Search only comments (`comments`), only string literals (`strings`), or everything except comments (`code`). Today only COBOL records where its comments and strings are. In other languages, `scope:comments` finds nothing and `scope:code` finds everything.                                                                                                                                                                                                                     | `scope:comments TODO`         |
| `count:`       | Cap the results of a search in a local working set, or use `count:all` to return every match. Searches that run in Moderne ignore `count:`, because their results are paged.                                                                                                                                                                                                                                                                                                        | `count:500`                   |
| `content:`     | Match the given text in file content (Sourcegraph). Use it when a search term would otherwise be read as a filter name, such as `content:"type:"`.                                                                                                                                                                                                                                                                                                                                  | `content:"text"`              |
| `patternType:` | Sourcegraph-only. Switch how unquoted terms are read: `keyword` (default), `literal`, `regexp`, or `structural`.                                                                                                                                                                                                                                                                                                                                                                    | `patternType:regexp foo.bar`  |
| `extends:`     | Match classes that extend the given class, directly or through any intermediate superclass.                                                                                                                                                                                                                                                                                                                                                                                         | `extends:BaseService`         |
| `implements:`  | Match classes that implement the given interface, directly or through a superclass or superinterface.                                                                                                                                                                                                                                                                                                                                                                               | `implements:Repository`       |
| `annotated:`   | Match declarations (class, method, or field) that carry the given annotation directly. Meta-annotations don't count, so a Spring `@Service` class does not match `annotated:Component`.                                                                                                                                                                                                                                                                                             | `annotated:AutoConfiguration` |
| `returns:`     | Match methods by return type.                                                                                                                                                                                                                                                                                                                                                                                                                                                       | `returns:List`                |
| `throws:`      | Match methods by declared exceptions.                                                                                                                                                                                                                                                                                                                                                                                                                                               | `throws:IOException`          |
| `ref:`         | Match the places a type is named: variable and field declarations, generics, casts, `new`, and Javadoc links (like OpenRewrite's `FindTypes`). Narrow to one kind of use with `ref.call:`, `ref.field:`, and so on. See [the `ref:` and `call:` filters](#the-ref-and-call-filters). Alias: `references:`.                                                                                                                                                                          | `ref:java.util.List`          |
| `call:`        | Match method and constructor call sites by the called method's declaring type and name, subclass-aware. An argument list picks out one overload. See [the `ref:` and `call:` filters](#the-ref-and-call-filters). Alias: `calls:`.                                                                                                                                                                                                                                                                                           | `call:java.util.List.add`     |
| `dependency:`  | Match the calls and references whose target comes from a dependency, by name and optional version. See [the `dependency:` filter](#the-dependency-filter). Alias: `dep:`.                                                                                                                                                                                                                                                                                                           | `dependency:guava:29.x`       |
| `author:`      | Match lines whose last commit's author matches, as `git blame` attributes them. A word or quoted value matches part of `Name <email>`, ignoring case. A `/regex/` matches as a regular expression. See [searching by author and date](#searching-by-author-and-date).                                                                                                                                                                                                           | `author:alex`                 |
| `after:`       | Match lines last changed on or after a day in UTC (`2026-01-31`) or a time ago (`"3 months ago"`). See [searching by author and date](#searching-by-author-and-date).                                                                                                                                                                                                                                                                                                               | `after:2026-01-01`            |
| `before:`      | Match lines last changed before a day in UTC or a time ago. See [searching by author and date](#searching-by-author-and-date).                                                                                                                                                                                                                                                                                                                                                      | `before:2025-01-01`           |

:::info[Which filters require symbol data]
The symbol-aware filters read from LST symbol metadata rather than raw text. They come in two groups:

* **Declaration filters** (`sym:`, `select:`, `type:symbol`) read a symbol's name and kind off the parse tree, so they work across all supported source languages: Java, Kotlin, Groovy, Scala, Python, JavaScript, TypeScript, Go, C#, COBOL, JCL, and BMS. The mainframe languages declare their own symbol kinds (programs, paragraphs, jobs, steps, DD statements, and maps) and reference kinds such as `ref.pgm:`, `ref.perform:`, and `ref.copy:`.
* **Type-reference filters** (`extends:`, `implements:`, `annotated:`, `returns:`, `throws:`, `ref:`, `call:`, `dependency:`) resolve types through the LST, so how much they find depends on the language's type attribution, which is most complete for Java.

Configuration and data files (XML, JSON, YAML, and the like) are indexed for text only. Literal search, regex, and the text-oriented filters (`file:`, `lang:`, `case:`, `content:`, `count:`, `patternType:`) work everywhere, but the symbol-aware filters above do not apply to text-only files.
:::

:::info
The filters `branch:`, `rev:`, `context:`, `fork:`, `archived:`, and `timeout:` are parsed but have no effect: they emit a warning and are dropped from the query. An index covers one branch of each repository, so there is no other branch to select.

The modifier filters `visibility:`, `static:`, `final:`, and `abstract:` aren't supported yet. They're ignored with a warning too.
:::

:::tip[Quoting queries for the shell]
Quote the whole query once, so that the shell passes it through unchanged. To search for an exact phrase, put double quotes around it inside the single quotes:

```bash
mod search . '@Service or @Controller'
mod search . 'annotated:Test throws:Exception'
mod search . '"two words"'
```
:::

### Specifying a type or symbol in a filter

Several filters take the name of a type or symbol: `sym:`, `extends:`, `implements:`, `annotated:`, `returns:`, `throws:`, `ref:`, and `call:`. The name can be fully qualified, a simple name, or a glob:

| You write                         | It matches                                              |
|-----------------------------------|---------------------------------------------------------|
| `implements:java.io.Serializable` | exactly that type                                       |
| `implements:Serializable`         | a type named `Serializable` in any package              |
| `extends:java.lang.*`             | any class in the `java.lang` package (`*` is one name)  |
| `call:*..ImmutableList.of`        | `ImmutableList.of` in any package (`..` spans packages) |
| `call:requests..get`              | the Python `get` function, however it's imported        |

:::warning
You can only use one `call:`, `ref:`, or `sym:` filter per query. To find files that match two of them, search for each with `select:file` and compare the results. You can also [join the two searches in SQL](#sql-search).
:::

### `type:symbol` versus `sym:`

`type:symbol` and `sym:` both look at symbols, but they are not synonyms.

`type:symbol Person` matches the text `Person` at declaration sites only: class headers, method and constructor signatures, and field declarations. That includes `class PersonRepository`, `Person currentPerson;`, and `void savePerson(Person p)`. Uses inside method bodies, imports, and comments do not match.

`sym:Person` matches every symbol whose own name is exactly `Person`, such as the class `com.example.Person`. It doesn't match `PersonRepository`, and it doesn't match members of `Person` such as `Person.getFirstName`, because a bare name has to equal the symbol's final name segment. To reach a member, qualify the name (`sym:..Person.getFirstName`). The match is limited to declarations, so it won't surface usages, string literals, or comments.

A bare `Person` is broader than either. It matches every textual occurrence, including imports, comments, and string literals.

:::note
The `type:symbol` restriction only applies to literal terms. A regex such as `type:symbol /Person/` currently bypasses it and searches the full file.
:::

### The `ref:` and `call:` filters

`ref:` and `call:` resolve each occurrence through the LST type tables rather than matching text, so they're subclass-aware.

**`ref:T`, where a type is used.** Every occurrence the index records carries a *kind*. Bare `ref:T` matches where `T` appears **as a type** (a written type-name position, a `new T()`, or a Javadoc link), the same surface as OpenRewrite's `FindTypes`. It deliberately leaves out references that are merely an *expression* of type `T` (a method call or field access on a `T` value), which would otherwise flood a search for a common type like `List`. Narrow or widen to specific kinds with a dotted qualifier:

| Query               | Matches                                                                                                          |
|---------------------|------------------------------------------------------------------------------------------------------------------|
| `ref:T`             | `T` as a type: type-name positions, `new T()`, or Javadoc links (the default; `ref.usage:` is an explicit alias) |
| `ref.type:T`        | a written type-name position only                                                                                |
| `ref.new:T`         | a `new T()` constructor call                                                                                     |
| `ref.doc:T`         | a Javadoc `{@link}` or `@see`                                                                                    |
| `ref.call:T`        | a method call on a `T` value (by receiver / declaring type)                                                      |
| `ref.field:T`       | a field access whose owner is `T`                                                                                |
| `ref.fieldtype:T`   | a field-access expression whose result type is `T` (`this.list` where `list` is a `List`)                        |
| `ref.subtype:T`     | a use of a type that has `T` among its supertypes (`new ArrayList<>()` for `java.util.List`)                     |
| `ref.import:T`      | an import of `T`, whether or not the file uses it                                                                |
| `ref.owner:T`       | members **declared in** `T` (its surface), not uses of it                                                        |
| `ref.[type,call]:T` | a union of the listed kinds                                                                                      |
| `ref.any:T`         | every reference kind, no filtering                                                                               |

**`call:Type.method`, where a method is called.** `call:` finds the places that call a method, named by the type that declares it: `call:java.util.List.add` finds every call to `List.add`. Constructors use `<init>`, so `call:java.util.ArrayList.<init>` finds every `new ArrayList<>()`. Subtypes count too. `call:java.util.Collection.add` also matches calls made through a `List` or an `ArrayList`, because each call is indexed against every supertype that declares the same method, including types from the JDK and your dependencies. Values take the same forms as the type filters: a fully qualified name, an AspectJ glob, or `/regex/`. A type alone, such as `call:java.util.List`, finds the calls of every method and constructor the type declares.

To find the calls of one overload, add an argument list, as you would in an OpenRewrite method pattern. Use `*` for any one argument and `..` for any number of them:

| Query                                            | Matches                                         |
|--------------------------------------------------|-------------------------------------------------|
| `call:java.util.List.remove(int)`                | removals by index, not by element               |
| `call:java.lang.String.format(String, Object...)` | the varargs `format`                           |

:::warning[Requires LSTs built with CLI 4.12.0 or later]
Some filters, like `ref.subtype:`, don't work in LSTs built with an older CLI. Update the CLI and rebuild the LSTs with `mod build`, or sync them again from the Moderne Platform.
:::

### The `dependency:` filter

`dependency:` finds every call and reference to a given library. You don't need to know which packages or classes the library contains. Write its name the way you would in a build file, with an optional version at the end. Any part of the name can be a glob.

| Query                                        | Matches                                                                 |
|----------------------------------------------|-------------------------------------------------------------------------|
| `dependency:guava`                           | every use of an artifact, group, or package named `guava`               |
| `dependency:com.fasterxml.*`                 | every use of a group matching the glob                                  |
| `dependency:com.google.guava:guava`          | a Maven `group:artifact`                                                |
| `dependency:guava:29.x`                      | Guava 29, any patch level (`29.0-jre` included)                         |
| `dependency:com.fasterxml.*:jackson*:2.15.x` | Jackson 2.15 artifacts in any `com.fasterxml` group                     |
| `dependency:lodash@4.x`                      | an npm package by `name@version`, including `@types/*` scopes           |
| `dependency:"log4j-core:[2.0,2.17.1)"`       | a Maven version range (quotes are needed due to the use of `[` and `)`) |

The version doesn't have to be exact. `2.15` and `2.15.x` both mean any 2.15 release. Ranges like `^2.15` and `~2.15.1` work too. A glob such as `*-jre` matches against the version text as written. Go modules (`github.com/gin-gonic/*@1.9.x`), pip packages, and NuGet packages follow the same pattern.

On its own, `dependency:` matches every way code can use a library, including method calls on values whose type was inferred rather than written out. This makes it broader than `ref:`, which only matches where a type is written by name. To narrow it to one kind of use, add the same qualifiers `ref:` takes, such as `dependency.call:` or `dependency.[type,new]:`.

Transitive dependencies match under their own name. A `JsonProcessingException` is found by `dependency:jackson-core` even if your build only declares `jackson-databind`. Types from the JDK and from the repository itself never match.

The filter combines with the others. For example, this query finds every call to `ImmutableList.of` that resolves to Guava 29:

```bash
mod search working-set dependency:guava:29.x call:*..ImmutableList.of
```

:::warning[Requires an index built by CLI 4.9.1 or later]
Older CLIs did not record which dependency a reference came from. If an LST was built or converted before 4.9.1, `dependency:` finds nothing in it. Rebuild it with `mod build`, or sync it again from Moderne.
:::

### Searching by author and date

`author:` limits a search to lines changed by a specific person. `after:` and `before:` limit it to lines changed within a date range. A line's author and date come from the most recent commit that changed it, the same as with `git blame`.

For example, `author:Alex call:*..ImmutableList.of` finds the calls to `ImmutableList.of` on lines Alex changed. `after:2026-01-01 TODO` finds the TODOs added or edited since the start of 2026. With no search term, `author:Alex lang:java` lists every Java line Alex changed.

:::warning[Matching exact lines needs full file contents in the LST]
By default, `mod git sync` downloads up to 1,000 commits but leaves out the old contents of each file. An LST built from that clone knows who changed each file, but not each line. These filters then match whole files instead of single lines.

To match exact lines, run `mod git sync` with `--filter=none`. Add `--depth=0` to download every commit, not just the last 1,000. A repository you cloned yourself with `git clone` already has its full history.

The `mod config features build git-blame` setting is deprecated and no longer does anything.
:::

### Mainframe filters

`sym:` finds where a mainframe name is declared, like a COBOL program or paragraph, or a JCL job. The reference filters below find the statements that use it:

| Query                      | Matches                                                                                  |
|----------------------------|------------------------------------------------------------------------------------------|
| `call:CLMU010`             | each COBOL `CALL`, `EXEC CICS LINK`, and `XCTL` that transfers control to program `CLMU010` |
| `ref.copy:CLMREC`          | each `COPY` or `EXEC SQL INCLUDE` of copybook `CLMREC`                                   |
| `ref.pgm:IDCAMS`           | each JCL step that runs `IDCAMS` (`EXEC PGM=`)                                           |
| `ref.data:CLM-STATUS`      | each use of a data item, including its level-88 condition names                          |

Mainframe name searches are case-insensitive. You can narrow a mainframe search with `repo:` and `lang:`, such as `lang:cobol` or `lang:jcl`. The [`mod search` CLI reference](../moderne-cli/cli-reference.md#mod-search) lists every mainframe language, symbol kind, and reference filter.

### Structural holes

These holes require the `struct:` prefix (see [structural pattern matching](#structural-pattern-matching)).

| Syntax            | Description                                |
|-------------------|--------------------------------------------|
| `:[name]`         | Matches anything non-greedily              |
| `:[name:e]`       | Matches balanced expressions               |
| `:[name:id]`      | Matches identifiers                        |
| `:[name:stmt]`    | Matches statements                         |
| `:[name:block]`   | Matches balanced braces                    |
| `:[name:g]`       | Matches generics (includes angle brackets) |
| `:[name:ws]`      | Matches whitespace                         |
| `:[name~pattern]` | Constrains by regex                        |
| `:[name:!a,b]`    | Excludes specific values                   |
| `:[name?]`        | Makes the hole optional                    |
| `:[name:1..100]`  | Constrains to numeric range                |
| `...` or `:[_]`   | Matches without capturing                  |

## When to start with search

Code Search is a useful first step in many workflows. You can use it to gauge the scope of a migration before writing or running a recipe. For example, a quick search for `extends:AbstractController` tells you how many classes inherit from a base class you plan to refactor.

Search also helps when you're building a recipe. Before you write it, you can find examples of the pattern in real code. These examples become test cases and help you understand the variations you need to handle.

## How Code Search works

Code Search runs on Trigrep, combining a trigram index with what the LST knows about your code. The trigram index makes text search fast. The LST records the type behind each symbol and the dependency it came from. Filters like `call:`, `extends:`, and `dependency:` search that data.

Trigram indexing has been referenced in research papers since the 1940s. In 2012, Russ Cox [described the approach](https://swtch.com/~rsc/regexp/regexp4.html) he used to build Google Code Search. Google later open-sourced [Zoekt](https://github.com/google/zoekt), a trigram-based search engine, which Sourcegraph subsequently forked. Trigrep is a from-scratch Java implementation that is compatible with Sourcegraph's query syntax but does not share any code with the Google or Sourcegraph implementations.

A trigram is a sequence of three consecutive characters. A sliding window moves across the text, extracting each overlapping triple:

```
g e t M e s s a g e
└─┬─┘                 → "get"
  └─┬─┘               → "etM"
    └─┬─┘             → "tMe"
      └─┬─┘           → "Mes"
        └─┬─┘         → "ess"
          └─┬─┘       → "ssa"
            └─┬─┘     → "sag"
              └─┬─┘   → "age"
```

During indexing, every position where each trigram appears is recorded. When you search for `getMessage`, the engine looks up the posting lists for each trigram and intersects them. Only files containing all required trigrams at consecutive positions are candidates for a full match. Most files are rejected by the index lookup alone, which is why trigram search is so fast.

Even in a codebase with millions of files, the intersection of posting lists typically narrows the search to a handful of files that need actual verification. A typical trigram index runs about 10-20% of the original source code size.

Trigrep generates its indexes from LSTs rather than raw source code, which gives the index access to symbol information, type data, and other semantic details that wouldn't be available from text alone. This is what powers semantic filters like `sym:`, `call:`, and `extends:`. Each symbol's related types are stored as compact V3 type-table slots (resolved at search time through the source set's type tables) rather than duplicated inline strings, so a query like `sym:`, `extends:`, or `implements:` narrows the candidate file set before any byte reads.

The index is written at the same time as the V3 LST and lives next to it. Look under `.moderne/build/{buildId}/` for the `.zoekt` files: there's one shard per source set plus a merged index for the whole repository. A search never sees a half-written index, because the CLI marks it as complete only after the last file is written on disk. Each shard also keeps a copy of the file's content, which is why you can search repositories you have only synced LSTs for, without cloning their source. To refresh the index after significant code changes, re-run `mod build`.

## Further reading

Since Code Search supports both Sourcegraph and Zoekt query syntax as well as Comby-style structural patterns, documentation for those tools applies directly here:

* [Sourcegraph query syntax](https://sourcegraph.com/docs/code-search/queries) covers the full Sourcegraph query language including boolean operators, filters, and regex patterns. This is the default syntax for `mod search`.
* [Zoekt query syntax](https://github.com/google/zoekt) documents the original Zoekt query language. Use `--syntax zoekt` to switch to this dialect.
* [Comby documentation](https://comby.dev/docs/syntax-reference) explains hole types and matching semantics in depth. The [Comby playground](https://comby.live/) lets you experiment with patterns interactively.
* [How Trigram Indexing Works](https://swtch.com/~rsc/regexp/regexp4.html) by Russ Cox explains the theory behind trigram indexes.

## Next steps

* [Go to definitions and find references with code navigation](./code-navigation.md), across repositories and into dependency sources.
* [Moderne CLI reference](../moderne-cli/cli-reference.md) for the full `mod search` command documentation.
* [Getting started with Code Search in the Moderne Platform](../moderne-platform/getting-started/code-search.md) to run the same searches from your browser.
