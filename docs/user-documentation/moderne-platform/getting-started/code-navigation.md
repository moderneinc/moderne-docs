---
sidebar_label: Code navigation
description: Learn how to go to a symbol's definition or find its references from the Code search page, across repositories and into your dependencies.
---

# Navigating code in the Moderne Platform

You may find it useful to look at code yourself. Maybe you want to check an answer your agent gave you, or see how a method is used before you change it. The definition you need could be in another repository or inside a library.

In this guide, we will walk you through how to follow code from the Code search page, no matter where it's declared.

## Before you begin

You will need to be able to [search your code](./code-search.md#before-you-begin). Code navigation starts from your search results.

## Going to definitions and finding references

Head over to the [Code search page](./code-search.md) and search for some code.

On the results page, you can hold `Cmd` (or `Ctrl` on Windows and Linux) and click on a method call or a type name. Moderne will then take you to its definition. If you click on the definition itself, Moderne will find everything in your organization that uses it instead.

You can also right-click on a symbol and select **Go to definition** or **Find references**:

<figure style={{maxWidth: '800px'}}>
  ![Right-clicking a logger.debug call in the Code search results and choosing from a menu with Go to definition and Find references](./assets/code-navigation-right-click.gif)
  <figcaption>_Right-clicking a symbol in the search results_</figcaption>
</figure>

## Opening a whole file

The results page only shows the lines around each match. If you want to see the whole file, click on any line:

<figure style={{maxWidth: '800px'}}>
  ![Clicking a line in the Code search results to open the whole file at that line](./assets/code-navigation-line-click.gif)
  <figcaption>_Clicking a line to open the whole file_</figcaption>
</figure>

## Keeping your results open

If a definition is in another repository or a dependency, Moderne will open that file at the version your build uses. The definition will open in the same tab and replace what you were looking at, including your search results. Click the tab's back arrow to return to them.

To keep your results open, [double-click the results tab](./code-search.md#working-with-tabs) before you click on a symbol. You can also middle-click the symbol to open its definition in a new tab.

## Next steps

* [Learn where definitions come from](../../agent-tools/code-navigation.md#where-definitions-come-from) when the same symbol is declared in more than one place.
* [Let your agent navigate code for you](../../agent-tools/code-navigation.md) when you have a bigger question to answer.
