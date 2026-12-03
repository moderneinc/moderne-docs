---
title: Managing user-configured organizations
sidebar_label: Managing user-configured organizations
description: How to create custom organizations to run recipes against so you get more relevant results.
---

# Managing user-configured organizations

When running recipes in Moderne, it's a good idea to filter them to run on a selection of repositories you care about so that you get relevant results more quickly. In filtering these recipes, many people have found that they wanted to create multiple user-configured organizations of repositories that they can easily switch between. Both of these issues can be solved by using user-configured organizations.

To help you get started with user-configured organizations, in this guide you will learn:

* [How to create a user-configured organization](#how-to-create-a-user-configured-organization)
* [How to modify or delete an existing user-configured organization](#how-to-modify-or-delete-existing-user-configured-organizations)
* [How to export user-configured organization JSON](#how-to-modify-or-delete-existing-user-configured-organizations)

## How to create a user-configured organization

1. In the top nav bar, you will see an organization selector:

<figure style={{maxWidth: '800px'}}>
  ![Marketplace page with the Sample Estate organization selector highlighted in the top nav bar](./assets/org-selector.png)
  <figcaption></figcaption>
</figure>

2. If you click on that, the Organizations modal will appear. Press the **Manage user organizations** button in the bottom-right corner:

<figure style={{maxWidth: '800px'}}>
  ![Organizations modal with the Manage user organizations button highlighted in the bottom-right corner](./assets/create-org-button.png)
  <figcaption></figcaption>
</figure>

3. You will be taken to the **User organizations** tab. This page lists every user-configured organization you have created, along with its repository count. Click **Create** and then **Create new...**:

<figure style={{maxWidth: '800px'}}>
  ![User organizations tab in account settings listing existing organizations with Export, Edit, and Delete actions, and a Create button](./assets/user-organizations-tab.png)
  <figcaption></figcaption>
</figure>

<figure style={{maxWidth: '300px'}}>
  ![Create dropdown with Create new, Create from selection, and Import user organization options](./assets/create-org-dropdown.png)
  <figcaption></figcaption>
</figure>

4. You will be taken to the **New user organization** modal:

<figure style={{maxWidth: '800px'}}>
  ![New user organization dialog with a name field, a copy-from-existing-organization field, and a searchable table of available repositories with checkboxes](./assets/create-org.png)
  <figcaption></figcaption>
</figure>

5. At the top, you should enter a descriptive name for the user organization. This will be the identifier you'll see when you go to select which organization you want to run a recipe on.
6. Once you've entered a name for your organization, it's time to select the repositories you want to be included in this organization. You can use the search box to look for repositories that contain your search term anywhere in their origin, organization, name, or branch, and then click the checkbox next to all the ones you want to use in your org. You can also start from an existing organization by picking it in the **Copy from existing organization** field, which selects all of its repositories for you.
7. Once you've selected all the repositories you want to be in the organization, click on the **Save** button in the bottom right to create the user-configured organization. Your new organization will appear in the list on the **User organizations** tab.
8. Now, when you go to run any recipe, you can open the organization selector and pick your organization from under the **My organizations** heading.

## How to modify or delete existing user-configured organizations

1. Open the organization selector in the top nav bar and press **Manage user organizations**. You will be taken to the **User organizations** tab, which lists your organizations:

<figure style={{maxWidth: '800px'}}>
  ![User organizations tab in account settings listing existing organizations with Export, Edit, and Delete actions, and a Create button](./assets/user-organizations-tab.png)
  <figcaption></figcaption>
</figure>

2. To modify a user-configured organization, click **Edit** on its row. You will be taken to the same dialog you used to create it, where you can rename it and change which repositories it contains.
3. To remove a user-configured organization, click **Delete** on its row.

## How to export user-configured organization JSON

Follow the same instructions as above, but click **Export** on the organization's row. To bring an exported organization back in, click **Create** and then **Import user organization**.

## Who can see your user-configured organizations

No one else on your team can see the organizations you create.

:::note
Administrators of your tenant are the exception. An administrator sees every user's organizations, grouped by owner under **User organizations** in the organization selector. Their own organizations stay under **My organizations**.
:::
