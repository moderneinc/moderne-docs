---
title: Creating a personal access token
sidebar_label: Creating a personal access token
description: How to create a personal access token to use the CLI or the Moderne APIs.
---

# Creating a personal access token

In order to use the [Moderne GraphQL API](https://api.app.moderne.io/), you will need to create a Personal Access Token. These tokens have the same level of permissions as your account – meaning that if you are an admin, your tokens will have admin permissions.

:::info
If you want to learn how to use an access token, please go to the [Accessing the Moderne API doc](./accessing-the-moderne-api.md).

You can also give this token to the Moderne CLI. Run `mod login --with-token` and paste the token at the prompt. This authorizes the CLI without a browser. You need that on a CI runner or anywhere the [install script](../../moderne-cli/getting-started/cli-installation.md#install-the-cli-and-log-in) can't open one.
:::

In this doc, you can find out:

* [How to make a new access token](#how-to-make-an-access-token)
* [How to view what access tokens already exist](#how-to-view-your-access-tokens)
* [How to revoke access tokens you no longer want](#how-to-revoke-an-access-token)

## How to make an access token

1. In the top-right corner of the app, click on your profile picture and select _Account settings:_

<figure>
  ![Profile dropdown menu with Account settings option highlighted](./assets/account-settings.png)
  <figcaption></figcaption>
</figure>

2. Click on _Access Tokens_ in the middle of the page:

<figure>
  ![Account settings page with Access Tokens tab indicated by an arrow](./assets/access-tokens.png)
  <figcaption></figcaption>
</figure>

3. You should now see a page that looks like:

<figure>
  ![Access Tokens page with token name input, expiration selector, and Generate button](./assets/access-tokens-page.png)
  <figcaption></figcaption>
</figure>

4. In the text box that says `Enter token name`, enter a descriptive name for your token so that it can easily be distinguished from other tokens.

5. Set when the token should expire by clicking on the date selector next to the token name. Note that your organization's administrator may have configured a maximum expiry limit, which will restrict the available date range.

<figure>
  ![Expiration dropdown showing options for 7, 30, 90 days, Custom, and No expiration](./assets/access-token-expiration.png)
  <figcaption></figcaption>
</figure>

6. Press the `generate` button. You should see something that looks like:

<figure>
  ![Token generated success message with obfuscated token value and copy buttons](./assets/obfuscated-token.png)
  <figcaption>_Hint: Click the clipboard icon to copy your access token_</figcaption>
</figure>

7. Copy your token to a safe place such as a password manager. You won't be able to see the token again if you close the window.

## How to view your access tokens

From the [access token](https://app.moderne.io/settings/access-token) page (where you previously created the token), you can see a list of all the tokens:

<figure>
  ![Table listing existing access tokens with descriptions, creation dates, and expiration status](./assets/tokens-list.png)
  <figcaption></figcaption>
</figure>

## How to revoke an access token

From the [access token](https://app.moderne.io/settings/access-token) page, click the _Delete_ icon next to the token you wish to revoke:

<figure>
  ![Token list with delete icons highlighted in the Actions column](./assets/revoke-token.png)
  <figcaption></figcaption>
</figure>

