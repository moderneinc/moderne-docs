---
sidebar_label: Lossless Semantic Trees in Moderne
description: How the Moderne CLI and the Moderne Platform build, store, and use Lossless Semantic Trees.
keywords: [lossless semantic tree, lst, lst lifecycle, ast.jar, serialized lst]
---

# Lossless Semantic Trees in Moderne

A Lossless Semantic Tree (LST) is a tree representation of your code that includes type information and preserves formatting. Recipes read and change the LST rather than your source files. The OpenRewrite docs explain [what an LST contains and why recipes need it](https://docs.openrewrite.org/concepts-and-explanations/lossless-semantic-trees).

OpenRewrite's build plugins keep the LST in memory and build a new one for every recipe run. Moderne saves the LST to disk instead, so you can build it once and run many recipes against it. A saved LST can also be read in pieces, which means it doesn't have to fit into memory all at once.

:::info
LST artifacts use the `-ast.jar` file extension rather than `-lst.jar`. The name dates from earlier versions of OpenRewrite, when these trees were called Abstract Syntax Trees (ASTs).
:::

## LST lifecycle with the Moderne CLI

1. You build the LST for each repository with `mod build`, or download one that was already built. The LST is saved to disk.
2. When you run a recipe, the CLI reads the LST from disk. If your code has changed since the LST was built, the CLI warns you to rebuild it.
3. The recipe makes its changes to the LST in memory. Your source files are not changed.
4. The CLI writes the results to patch files and discards the changed LST. A recipe that changes code produces a `fix.patch` file, and a search recipe produces a `search.patch` file.
5. You review the patch files and apply the ones you want with `mod git apply`.

:::warning
Applying a patch does not update the LST. If you want the next recipe to see those changes, you will need to run `mod build` again first.
:::

## LST lifecycle with the Moderne Platform

1. Your [mass ingest pipeline](../../../../administrator-documentation/moderne-platform/how-to-guides/mass-ingest.md) builds the LSTs and publishes them to your artifact repository. It keeps them up to date as your code changes.
2. When you run a recipe, the Platform reads the published LSTs.
3. The recipe makes its changes to a copy of the LST, which is discarded after the run. Your repositories are not changed.
4. You [review the results](../../../moderne-platform/getting-started/running-your-first-recipe.md#step-6-view-the-results) and [choose which changes to commit](../../../moderne-platform/getting-started/running-your-first-recipe.md#step-7-commit-your-changes).

Later recipe runs will include your changes once you have committed them and the pipeline has published a new LST.

:::tip
An LST can be slightly behind your latest code. This is rarely a problem, because Moderne rebases recipe results when you commit them. Avoid combining many recipes into one large recipe to work around it, since the results are harder to review and the run may time out.
:::
