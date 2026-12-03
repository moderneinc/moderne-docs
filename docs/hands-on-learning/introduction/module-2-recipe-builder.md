---
sidebar_label: "Module 2: Recipe builder and declarative recipes"
description: How to compose declarative YAML recipes using the recipe builder.
---

# Module 2: Recipe builder and declarative recipes

In this module, you'll learn how to use the Moderne recipe builder to compose custom recipes and understand the anatomy of declarative YAML recipes.

## Key concepts

### What is a declarative recipe?

A [declarative recipe](../../user-documentation/recipes/authoring-recipes/concepts/recipes.md#declarative-recipes) is a recipe defined in YAML that combines and configures existing recipes. Declarative recipes are powerful because they allow you to:

* Combine multiple recipes into a single, reusable unit
* Configure recipe options for your specific needs
* Create organization-specific migration recipes without writing code

For example, the `org.openrewrite.staticanalysis.CommonStaticAnalysis` recipe you ran in Module 1 is a declarative recipe that composes many smaller static-analysis fix recipes. You can browse its YAML definition in the OpenRewrite recipe source: [CommonStaticAnalysis YAML](https://github.com/openrewrite/rewrite-static-analysis/blob/main/src/main/resources/META-INF/rewrite/static-analysis.yml).

### Anatomy of a YAML recipe

A declarative YAML recipe has the following basic structure:

```yaml
---
type: specs.openrewrite.org/v1beta/recipe
name: com.yourorg.MyRecipe
displayName: My Custom Recipe
description: A recipe that does something useful.
recipeList:
  - org.openrewrite.java.SomeRecipe:
      option1: value1
      option2: value2
  - org.openrewrite.java.AnotherRecipe
```

Key elements:

* **type**: Always `specs.openrewrite.org/v1beta/recipe`
* **name**: Fully-qualified unique name for your recipe
* **displayName**: Human-readable name for your recipe
* **description**: Description of the recipe explaining what it does (must end with a period)
* **recipeList**: The list of recipes to run, with their options

### Recipe builder

The Moderne recipe builder provides a visual interface for creating declarative recipes without writing YAML by hand. You can:

* Search and add recipes from the catalog
* Configure recipe options
* Preview and download the resulting YAML
* Run your custom recipe directly from the builder

## Exercise 2-1: Compose a YAML recipe with the recipe builder

In this exercise, you'll create a custom migration recipe that replaces Spring's `StringUtils` with Apache Commons `StringUtils`.

### Goals for this exercise

* Use the recipe builder to compose a new recipe
* Combine "Add dependency" with "Change type" recipes
* Download the YAML and run it locally with the CLI

### Steps

#### Step 1: Open the recipe builder

1. Navigate to [app.moderne.io](https://app.moderne.io/) and sign in if you haven't already.
2. Make sure the `Sample Estate` organization is still selected.
3. Click on `Builder` in the left navigation.
4. Now click the `+ New recipe` at the bottom of the "Manage my recipes" screen, or if the Builder is already showing a recipe, click the recipe name in the upper left and select `New`.

<figure>
![Recipe builder welcome screen with New recipe and Import from YAML buttons](./assets/recipe-builder-start.png)
<figcaption>_Recipe builder start screen_</figcaption>
</figure>

#### Step 2: Define your recipe

1. Enter the name `Use Apache StringUtils` for your recipe.
2. The system will auto-generate an ID like `com.yourorg.UseApacheStringUtils`. You can customize this if you want by toggling "Auto-generate ID from name" to "Manually enter ID".
3. Add a description: `Migrate from Spring StringUtils to Apache Commons StringUtils`.
4. Click **Save**.

<figure>
![New recipe form with Name, ID, and Description fields filled in](./assets/recipe-builder-new.png)
<figcaption>_Recipe builder New Recipe screen_</figcaption>
</figure>

#### Step 3: Add the dependency recipe

First, you need to add the Apache Commons Lang dependency:

1. Mouse over the root node in the recipe list on the right and click the `+` button. The root node should match the display name you entered in the previous step (`Use Apache StringUtils`).

<figure>
![Root recipe node with tooltip showing Add recipe to this recipe node](./assets/recipe-builder-root-node.png)
<figcaption>_Hovering over the root node shows options to add or edit._</figcaption>
</figure>

2. Search for `Add Gradle or Maven dependency (java)` and select it.
3. Click **Add recipe** in the lower right of the screen.

<figure>
![Add a recipe dialog with search results for Add Gradle or Maven dependency](./assets/recipe-builder-add-recipe.png)
<figcaption>_Select the recipe you want to add_</figcaption>
</figure>

4. Configure the options:
   * **Group ID:** `org.apache.commons`
   * **Artifact ID:** `commons-lang3`
   * **Version:** `3.x`
   * **Only if using:** `org.springframework.util.StringUtils`
   * You can leave all of the other options blank/default.
5. Scroll down and click **Update** to add the configured recipe.

#### Step 4: Add the change type recipe

Now you'll add a recipe to change the import from Spring to Apache:

1. Click the `+` button on the root node again.
2. Now search for `Change type (java)` and select it.
3. Click **Add recipe** in the lower right of the screen.
4. Configure the options:
   * **Old fully-qualified type name:** `org.springframework.util.StringUtils`
   * **New fully-qualified type name:** `org.apache.commons.lang3.StringUtils`
5. Click **Update** to add the recipe.

#### Step 5: Add method name changes (optional)

Spring's `StringUtils` has some methods with different names than Apache's version. Let's add a recipe to handle `trimWhitespace`:

1. Click the `+` button on the root node once again.
2. This time, search for `Change method name (java)`.
3. Click **Add recipe** in the lower right of the screen as before.
4. Configure the options:
   * **Method pattern:** `org.apache.commons.lang3.StringUtils trimWhitespace(java.lang.String)`
   * **New method name:** `strip`
5. Click **Update** to add this recipe.

:::info
Notice that the method pattern uses `org.apache.commons.lang3.StringUtils` even though you're changing from Spring's method. This is because recipes run in order, so by the time this recipe runs, the `ChangeType` recipe has already changed the import and type references.
:::

#### Step 6: Preview and download the YAML

1. Your recipe should now have three sub-recipes in the list.

<figure>
![Recipe list with three sub-recipes: Add dependency, Change type, and Change method name](./assets/recipe-builder-complete.png)
<figcaption>_Recipe builder with configured recipes_</figcaption>
</figure>

2. From the recipe builder, click `Dry Run` at the top of the screen to quickly test your custom recipe against the currently selected organization.
3. Once the recipe run completes you can verify the results. Then return to the recipe builder and click on the recipe name in the upper left corner.
4. Select **Download YAML** to save the recipe file. Alternatively, you can use **Copy as YAML to clipboard** and paste into a new YAML document on your computer.

<figure>
![Recipe dropdown menu with Download YAML option highlighted](./assets/recipe-builder-download-yaml.png)
<figcaption>_Download declarative recipe in YAML format_</figcaption>
</figure>

The downloaded YAML should look similar to this:

```yaml
---
type: specs.openrewrite.org/v1beta/recipe
name: com.yourorg.UseApacheStringUtils
displayName: Use Apache StringUtils
description: Migrate from Spring StringUtils to Apache Commons StringUtils.
recipeList:
  - org.openrewrite.java.dependencies.AddDependency:
      groupId: org.apache.commons
      artifactId: commons-lang3
      version: 3.x
      onlyIfUsing: org.springframework.util.StringUtils
  - org.openrewrite.java.ChangeType:
      oldFullyQualifiedTypeName: org.springframework.util.StringUtils
      newFullyQualifiedTypeName: org.apache.commons.lang3.StringUtils
  - org.openrewrite.java.ChangeMethodName:
      methodPattern: org.apache.commons.lang3.StringUtils trimWhitespace(java.lang.String)
      newMethodName: strip
```

#### Step 7: Install and run with the CLI

To run your custom recipe locally:

1. Copy the downloaded YAML file to the workspace folder you created in the last module.

```bash
# Use the path that you downloaded the yml file to
cp ~/Downloads/Use\ Apache\ StringUtils.yml ~/moderne-workshop/stringutils.yml
```

2. Install the recipe into the CLI:

```bash
mod config recipes yaml install ~/moderne-workshop/stringutils.yml
```

<details>
<summary>Reference output</summary>

```text
   ▛▀▀▚▖  ▗▄▟▜
   ▌   ▜▄▟▀  ▐
   ▛▀▀█▀▛▀▀▀▀▜
   ▌▟▀  ▛▀▀▀▀▜
   ▀▀▀▀▀▀▀▀▀▀▀
Moderne CLI 4.14.6

● Installing recipes from YAML files

▶ file:///Users/somebody/moderne-workshop/stringutils.yml
    Found 1 recipes
    ✓ Installed YAML
Done (1s)

Installed 1 YAML file.

● What to do next
    > Run mod run <working-set> --recipe com.yourorg.UseApacheStringUtils to run the recipe

MOD SUCCEEDED in 1s
```

</details>

3. Run the recipe against your workspace:

```bash
# If you used a different fully-qualified name for your recipe, make sure to use that here instead
mod run ~/moderne-workshop --recipe com.yourorg.UseApacheStringUtils
```

<details>
<summary>Reference output</summary>

```text
   ▛▀▀▚▖  ▗▄▟▜
   ▌   ▜▄▟▀  ▐
   ▛▀▀█▀▛▀▀▀▀▜
   ▌▟▀  ▛▀▀▀▀▜
   ▀▀▀▀▀▀▀▀▀▀▀
Moderne CLI 4.14.6

● Reading organization

Found 11 organizations containing 96 git repositories (1s)

● Running recipe com.yourorg.UseApacheStringUtils

▶ spring-projects/spring-petclinic@refactor/common-static-analysis
    ● Update(src/main/java/org/springframework/samples/petclinic/owner/PetController.java)
         19   import java.util.Collection;
         20   import java.util.Objects;
         21   import java.util.Optional;
         22 - 
         22 + import org.apache.commons.lang3.StringUtils;
         23   import org.springframework.dao.DataIntegrityViolationException;
         24   import org.springframework.stereotype.Controller;
         25   import org.springframework.ui.ModelMap;
         26   import org.springframework.util.Assert;
         27 - import org.springframework.util.StringUtils;
         27   import org.springframework.validation.BindingResult;
         28   import org.springframework.web.bind.WebDataBinder;
         29   import org.springframework.web.bind.annotation.GetMapping;
         30   
    
    ● Update(src/main/java/org/springframework/samples/petclinic/owner/PetValidator.java)
         15    */
         16   package org.springframework.samples.petclinic.owner;
         17   
         18 - import org.springframework.util.StringUtils;
         18 + import org.apache.commons.lang3.StringUtils;
         19   import org.springframework.validation.Errors;
         20   import org.springframework.validation.Validator;
         21   
         22   
    
    Fix results at file:///Users/somebody/moderne-workshop/Java%20Estate/Java%20Apps/Legacy%20Java%20Apps/spring-projects/spring-petclinic/.moderne/run/20261202181655-qY97Q/fix.patch
    ✓ Recipe run complete
▶ RameshMF/springboot-blog-rest-api@refactor/common-static-analysis
    ● Update(pom.xml)
         75               <artifactId>jjwt-api</artifactId>
         76               <version>0.12.3</version>
         77           </dependency>
         78 +         <dependency>
         79 +             <groupId>org.apache.commons</groupId>
         80 +             <artifactId>commons-lang3</artifactId>
         81 +         </dependency>
         82           <!-- https://mvnrepository.com/artifact/io.jsonwebtoken/jjwt-jackson -->
         83           <dependency>
         84               <groupId>io.jsonwebtoken</groupId>
         85   
    
    ● Update(src/main/java/com/springboot/blog/security/JwtAuthenticationFilter.java)
          4   import jakarta.servlet.ServletException;
          5   import jakarta.servlet.http.HttpServletRequest;
          6   import jakarta.servlet.http.HttpServletResponse;
          7 + import org.apache.commons.lang3.StringUtils;
          8   import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
          9   import org.springframework.security.core.context.SecurityContextHolder;
         10   import org.springframework.security.core.userdetails.UserDetails;
         11   import org.springframework.security.core.userdetails.UserDetailsService;
         12   import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
         13   import org.springframework.stereotype.Component;
         13 - import org.springframework.util.StringUtils;
         14   import org.springframework.web.filter.OncePerRequestFilter;
         15   
         16   import java.io.IOException;
         17   
    
    Fix results at file:///Users/somebody/moderne-workshop/Java%20Estate/Java%20Apps/RameshMF/springboot-blog-rest-api/.moderne/run/20261202181655-qY97Q/fix.patch
    ✓ Recipe run complete
▶ szerhusenBC/jwt-spring-security-demo@refactor/common-static-analysis
    ● Update(pom.xml)
         67            <artifactId>jjwt-jackson</artifactId>
         68            <version>${jjwt.version}</version>
         69         </dependency>
         70 +       <dependency>
         71 +          <groupId>org.apache.commons</groupId>
         72 +          <artifactId>commons-lang3</artifactId>
         73 +       </dependency>
         74   
         75         <dependency>
         76            <groupId>org.springframework.boot</groupId>
         77   
    
    ● Update(src/main/java/org/zerhusen/security/jwt/JWTFilter.java)
          1   package org.zerhusen.security.jwt;
          2   
          3 + import org.apache.commons.lang3.StringUtils;
          4   import org.slf4j.Logger;
          5   import org.slf4j.LoggerFactory;
          6   import org.springframework.security.core.Authentication;
          7   import org.springframework.security.core.context.SecurityContextHolder;
          7 - import org.springframework.util.StringUtils;
          8   import org.springframework.web.filter.GenericFilterBean;
          9   
         10   import javax.servlet.FilterChain;
         11   
    
    Fix results at file:///Users/somebody/moderne-workshop/Java%20Estate/Java%20Apps/szerhusenBC/jwt-spring-security-demo/.moderne/run/20261202181655-qY97Q/fix.patch
    ✓ Recipe run complete
▶ find-sec-bugs/find-sec-bugs@refactor/common-static-analysis
    ● Update(findsecbugs-samples-deps/src/main/java/org/apache/commons/lang3/StringUtils.java)
          1 - package org.springframework.util;
          1 + package org.apache.commons.lang3;
          2   
          3   public abstract class StringUtils {
          4   }
          5   
    
    Fix results at file:///Users/somebody/moderne-workshop/Java%20Estate/find-sec-bugs/find-sec-bugs/.moderne/run/20261202181655-qY97Q/fix.patch
    ✓ Recipe run complete
... (92 more repositories)
Done (55s)

1h 57m saved by using previously built LSTs
6h 45m saved by using recipes

Produced results for 96 repositories.

● What to do next
    > Run mod study to examine the following data tables produced by this recipe:
          > mod study . --last-recipe-run --data-table MavenMetadataFailures
          > mod study . --last-recipe-run --data-table RecipeRunStats
          > mod study . --last-recipe-run --data-table SourcesFileResults
    > Run mod git checkout . -b refactor/UseApacheStringUtils --last-recipe-run to prepare a refactor/UseApacheStringUtils branch for applying the changes
    > Run mod git apply . --last-recipe-run to apply the changes
    > Run mod git apply . --recipe-run 20261202181655-qY97Q to apply the changes
    > Run mod trace runs analyze . --last-run to launch an interactive trace analyzer for this recipe run
    > Run mod log runs add . logs.zip --last-recipe-run to aggregate run logs
    > Examine run telemetry at file:///Users/somebody/moderne-workshop/.moderne/run/20261202181655-qY97Q/trace.csv

MOD SUCCEEDED in 55s
```
</details>

:::tip
You also need the recipes referenced in your YAML to be available. The recipe marketplace that `mod login` syncs includes them.
:::

Once again, you can open any of the `Fix results` links and review the diffs to see exactly what would change in each repository from this recipe if you were to apply the patch.

### Takeaways

* The recipe builder provides a visual way to create declarative recipes
* Recipes in the `recipeList` are executed in order, which matters for chained transformations
* You can download YAML recipes and run them locally with the CLI
* Custom recipes can be shared with your team by distributing the YAML file

## Learn more

* [Recipe builder documentation](../../user-documentation/moderne-platform/how-to-guides/new-recipe-builder.md)
* [Declarative YAML format reference](../../user-documentation/recipes/authoring-recipes/references/yaml-format-reference.md)
* [Customizing recipes](https://docs.openrewrite.org/running-recipes/customize-recipe)
