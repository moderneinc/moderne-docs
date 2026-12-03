---
title: Configuring a recipe-based DevCenter
sidebar_label: Configuring a recipe-based DevCenter
description: How to configure a recipe-based DevCenter.
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# Configuring a recipe-based DevCenter

The Moderne DevCenter is the mission-control dashboard of the Moderne Platform. It provides you with high-level details about the state of all of your repositories. Using it, you can track the progress of upgrades, migrations, and security vulnerabilities.

In this doc, we'll walk you through how to configure a recipe-based DevCenter. By the end, you should know how to access this new UI and have a recipe-based DevCenter up and running.

## Prerequisites

This guide assumes that you have already [created and deployed a DevCenter recipe to your tenant](./creating-a-devcenter-recipe.md).

## Configuring and executing a DevCenter recipe

### Step 1: Navigate to the recipe-based DevCenter

In the navigation bar on the left-side of your screen, click on the `DevCenter` icon.

You will arrive at a page asking you to configure a DevCenter (presuming nobody else in your company has already configured a DevCenter for the organization you've selected):

<figure>
  ![DevCenter landing page with Configure DevCenter button](./assets/configure-devcenter.png)
  <figcaption></figcaption>
</figure>

### Step 2: Examine the available DevCenter recipes

Click on the `Configure DevCenter` button. You will be taken to a page that lists out all of the DevCenter recipes deployed to your Moderne instance. If you [followed the instructions to create and deploy a DevCenter recipe](./creating-a-devcenter-recipe.md), you should see your recipe in this list.

<figure>
  ![Configure DevCenter page listing the available recipes, describing the selected recipe's cards, with a Save and Run button](./assets/example-devcenter-recipes.png)
  <figcaption></figcaption>
</figure>

### Step 3: Select which recipe should be associated with the organization

Select a recipe from the list on the left. The pane on the right will describe each card that the recipe produces. The recipe will apply to the current organization and to every organization configured under it, so DevCenters will be generated for all of those sub organizations whenever you generate the current (parent) DevCenter.

Once you've decided which DevCenter recipe you want, press the **Save and Run** button. This will replace any DevCenter configuration the organization already has.

You will be taken to the new DevCenter page, and a recipe will begin running to populate the DevCenter with data.

Below is an example of what this might look like:

<figure style={{maxWidth: '600px', margin: '0 auto'}}>
  ![DevCenter dashboard showing repository stats, migration progress, and security findings](./assets/example-devcenter.png)
  <figcaption></figcaption>
</figure>

