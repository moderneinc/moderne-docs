---
sidebar_label: Writing recipes with an agent
description: How to have a coding agent write a recipe for you, and which guides to give it for each language.
keywords: [write a recipe, recipe development, coding agent, recipe authoring]
---

# Writing recipes with an agent

Sometimes no recipe in [the catalog](https://codegenomeproject.org/recipes) makes the change you need. If that change repeats across many files or repositories, it's worth writing a recipe for it. You don't need to write the recipe by hand. A coding agent can write it, test it, and run it on your repositories.

In this guide, we will walk you through how to ask an agent for a recipe, how to check what it wrote, and which language guides can help it.

## Asking an agent for a recipe

Start an [agent chat](../moderne-platform/getting-started/agent-chat.md) on the organization you want to change. Then describe the change in your prompt:

```bash
mod claude chat ./work --org "Legacy Java Apps" \
  --prompt "Replace every call to our deprecated HttpUtil.get method with HttpClient. Write a recipe if none exists, and add tests for it."
```

A good prompt includes:

* A short example of the code before and after the change.
* Any cases the recipe should leave alone.
* A link to the guide for the [language you want the recipe written in](#choosing-a-language-guide).

The agent keeps the recipe's source in the `.moderne/recipes/` directory of your working set. The CLI builds Java, Kotlin, TypeScript, and Python recipes from that source when you run them there. You don't need to publish or install them first.

C# recipes are the exception. You will need to [package and install a C# recipe](./authoring-recipes/writing-recipes/writing-a-csharp-refactoring-recipe.md#packaging-and-running-with-the-moderne-cli) before you can run it.

## Checking the recipe

You should review a recipe the way you would review any other code:

1. Read the tests. They should cover the change itself and the code the recipe must not touch.
2. [Run the recipe on many repositories](./authoring-recipes/testing-and-best-practices/validating-recipes-at-scale.md) and look through the results.
3. If something looks wrong, tell the agent which repository and file to look at. Ask it to add a test for that case before it fixes the recipe.

When you are happy with the recipe, you can [publish it and deploy it to the Moderne Platform](../moderne-platform/how-to-guides/writing-and-installing-recipes.md) so that others can run it.

## Choosing a language guide

These guides show how a recipe is set up, tested, and packaged in each language. You can follow one yourself or give your agent the link.

| Recipe language | Guide |
|-----------------|-------|
| C# | [Writing a C# refactoring recipe](./authoring-recipes/writing-recipes/writing-a-csharp-refactoring-recipe.md) |
| Java | [Writing a Java refactoring recipe](https://docs.openrewrite.org/authoring-recipes/writing-a-java-refactoring-recipe) |
| JavaScript and TypeScript | [Writing a JavaScript refactoring recipe](https://docs.openrewrite.org/authoring-recipes/writing-a-javascript-refactoring-recipe) |
| Kotlin | [Writing Kotlin recipes](https://docs.openrewrite.org/authoring-recipes/writing-kotlin-recipes) |
| Python | [Writing a Python refactoring recipe](./authoring-recipes/writing-recipes/writing-python-recipes.md) |
| YAML | [YAML format reference](https://docs.openrewrite.org/reference/yaml-format-reference) |

The [OpenRewrite docs](https://docs.openrewrite.org/authoring-recipes) also cover the concepts behind recipes, testing, and best practices.

If your recipe library depends on other recipe modules, you will also want to [align their versions](./authoring-recipes/set-up/recipe-module-versions.md).
