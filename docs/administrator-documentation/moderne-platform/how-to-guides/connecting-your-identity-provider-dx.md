---
sidebar_label: Connecting your identity provider
description: How to let people sign in to Moderne DX with their company accounts through an OIDC or SAML identity provider.
---

# Connecting your identity provider to Moderne DX

DX signs people in through [Keycloak](https://www.keycloak.org/) (an open-source sign-in service that DX runs for you). Until you connect your identity provider, the only way to sign in is as DX's [first user](../getting-started/installing-moderne-dx.md#the-first-user).

Once you connect your identity provider, people will be able to sign in with their company accounts. Keycloak can talk to your identity provider over Security Assertion Markup Language (SAML) or OpenID Connect (OIDC).

In this guide, we will walk you through how to connect an OIDC or SAML provider, how to choose DX's administrators, and how to fix common sign-in problems.

:::warning
By default, Keycloak keeps its data in a file on the DX machine. If you'd like it to use PostgreSQL instead, [set up the database first](./running-moderne-dx.md#keeping-keycloaks-data-in-postgresql).
:::

## Opening Keycloak's admin console

You'll set up your identity provider in Keycloak's admin console:

1. Open `https://login.acme.moderne.direct/auth/admin/`. Replace `acme.moderne.direct` with your DX's host name, and add the port if your route has one.
2. Sign in as `admin`. You'll find the password in the `dx/secrets/keycloak-admin-password` file inside DX's permanent directory. If you set `moderne.keycloak.server.password` in your `moderne.yml` file, use that password instead.
3. Switch from the `master` realm to the `dx` realm.

:::info
Keycloak's `admin` user and DX's first user are two different users, even though both are named `admin` by default. DX's first user can administer DX, but it can't sign in to Keycloak's admin console.
:::

## Connecting an OIDC provider

Before you start in Keycloak, you'll need to choose an alias for your provider, such as `corporate-sso`. The alias is part of DX's redirect URI. If you change it later, you'll need to update the redirect URI in your identity provider too.

You will need to register DX as an application in your identity provider first:

1. Set the redirect URI to `https://login.acme.moderne.direct/auth/realms/dx/broker/corporate-sso/endpoint`. Replace `acme.moderne.direct` with your DX's host name and `corporate-sso` with your alias.
2. Grant the `openid`, `profile`, and `email` scopes.
3. If you want to choose DX's administrators by group, have your identity provider send each user's groups in a claim, such as `groups`.
4. Note the discovery URL, the client ID, and the client secret that your identity provider gives you.

Then add the provider in Keycloak:

1. Under **Identity providers**, add an **OpenID Connect v1.0** provider. Set **Alias** to the alias in your redirect URI.
2. Paste the discovery URL into **Discovery endpoint**. Keycloak will fill in the other endpoints for you.
3. Set **Client authentication** to **Client secret sent in the request body**, and enter the client ID and client secret.
4. Set **Scopes** to `openid profile email`, and add the name of your groups scope if your identity provider has one (such as `openid profile email groups`). Keycloak only asks for `openid` unless you list the others.
5. If your identity provider requires Proof Key for Code Exchange (PKCE), turn on **Use PKCE** and set **PKCE Method** to `S256`.
6. Set **Sync mode** to `Force` and click **Save**.

### Choosing DX's administrators by group

To grant access to administer DX, you will grant the `admin` realm role in Keycloak. To give that role to everyone in one of your identity provider's groups, we will set up a mapper, which will grant or remove the `admin` role each time the user logs in.

To set up the mapper:

1. Open the provider's **Mappers** tab and click **Add mapper**.
2. Set **Mapper type** to **Advanced Claim to Role**, and set **Sync mode override** to `Force`.
3. Under **Claims**, set the key to your groups claim (such as `groups`). Set the value to your administrators' group, written exactly as your identity provider sends it.
4. Set **Role** to the `admin` realm role and click **Save**.

Some identity providers send group names, while others send group IDs such as `10293847`. If you aren't sure which yours sends, you can [look at the claims your identity provider sends](#seeing-what-your-identity-provider-sends).

## Connecting a SAML provider

You will need to register DX as an application in your identity provider with these values:

| Field                       | Value                                                                            |
|-----------------------------|----------------------------------------------------------------------------------|
| Single sign-on URL          | `https://login.acme.moderne.direct/auth/realms/dx/broker/corporate-sso/endpoint` |
| Audience URI (SP Entity ID) | `https://login.acme.moderne.direct/auth/realms/dx`                               |

In each URL, replace `acme.moderne.direct` with your DX's host name and `corporate-sso` with the alias you'll give your provider in Keycloak.

Then add the provider in Keycloak:

1. Under **Identity providers**, add a **SAML v2.0** provider with the same alias.
2. Import your identity provider's SAML metadata.
3. Add the mappers listed in the [Keycloak IdP mapping table](../references/authentication.md#keycloak-idp-mapping). The `admin` mapper is the one that will make your administrators into DX administrators.

## Seeing what your identity provider sends

Keycloak doesn't show you the claims it gets from an OIDC provider. You can request them yourself with `curl` instead. You'll need a terminal that can reach your identity provider, and a browser where you can sign in to it.

First, set some values as environment variables as they will be used later:

```bash
client_id='<client id of your oidc app>'
client_secret='<client secret of your oidc app>'
```

Next, make a PKCE code verifier and its challenge. Run the rest of these commands in the same terminal, so that `$verifier` stays set:

```bash
verifier=$(openssl rand -base64 48 | tr -d '=+/' | cut -c1-64)
challenge=$(printf %s "$verifier" | openssl dgst -sha256 -binary | base64 | tr '+/' '-_' | tr -d '=')
echo "$challenge"
```

Next, print the address to sign in at. Replace `<authorization url>` with the provider's **Authorization URL**, which is shown on the provider's page in Keycloak:

```bash
echo "<authorization url>?client_id=$client_id&response_type=code&scope=openid%20profile%20email%20groups&state=debug&nonce=debug&code_challenge=$challenge&code_challenge_method=S256&redirect_uri=https://login.acme.moderne.direct/auth/realms/dx/broker/corporate-sso/endpoint"
```

Open the address it prints in a browser.

After you sign in, Keycloak will show an error, because it didn't start this sign-in. That's expected. Copy the `code` value from the address of that page, or from your browser's network tab.

The code expires quickly (generally within one minute), so exchange it for tokens right away. Use the **Token URL** from the provider's page in Keycloak:

```bash
code='<code from previous step>'

curl -s <token url> -d grant_type=authorization_code --data-urlencode "code=$code" \
  -d redirect_uri=https://login.acme.moderne.direct/auth/realms/dx/broker/corporate-sso/endpoint \
  --data-urlencode "client_id=$client_id" --data-urlencode "client_secret=$client_secret" \
  -d code_verifier="$verifier" > tokens.json
```

Now you can print the claims in the ID token:

```bash
jq -r .id_token tokens.json | cut -d. -f2 | python3 -c 'import sys,base64,json;s=sys.stdin.read().strip();print(json.dumps(json.loads(base64.urlsafe_b64decode(s+"="*(-len(s)%4))),indent=2))'
```

You can also print what the provider's **User Info URL** returns:

```bash
curl -s -H "Authorization: Bearer $(jq -r .access_token tokens.json)" <user info url>
```

`tokens.json` will contain live tokens, so delete it when you are done.

## Fixing sign-in problems

Keycloak writes its errors to the `dx/logs/authentication.log` file inside DX's permanent directory. To see the latest failed sign-ins, run this from the permanent directory:

```bash
grep -A2 "Failed to make identity provider oauth callback" dx/logs/authentication.log | tail -6
```

These are the problems you're most likely to run into:

* If your identity provider shows `invalid code challenge`, set **PKCE Method** to `S256`. If your identity provider doesn't use PKCE, turn off **Use PKCE** instead.
* If the log shows `NullPointerException: Cannot invoke "String.hashCode()"`, one of the provider's mappers has an empty **Claim** field. Fill it in or delete the mapper.
* If users sign in without a name, an email address, or their groups, check the provider's **Scopes**. Keycloak only asks for the scopes you list there.
* If your identity provider answers with `invalid_client`, check the client secret. If it's right, set **Client authentication** to **Client secret sent as HTTP Basic authentication**.
* If administrators sign in without the `admin` role, check that the value in the **Advanced Claim to Role** mapper matches what your identity provider sends. Then have them sign out and back in.

Once your administrators can sign in through your identity provider, you should disable DX's first user. You can do that under **Users** in Keycloak's admin console.
