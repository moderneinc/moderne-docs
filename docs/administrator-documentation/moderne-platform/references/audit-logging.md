---
title: Audit logging
sidebar_label: Audit logging
description: Describes how the Moderne Platform records and manages audit logs.
---

# Audit logging

The Moderne Platform records a structured audit log of every user-initiated and system-initiated action. Audit events are stored on your tenant's own persistent storage, in a separate file for each day, and kept for one year. Events are categorized by a CRUD action type (Create, Read, Update, Delete), tagged with the acting user's identity (or identified as a system-initiated action when performed automatically by the platform), timestamped in UTC, and marked with an outcome of Success or Failed.

Tenant administrators (users in your organization that have been granted the `admin` role) can query audit logs through a paginated GraphQL API, or export them in CEF (Common Event Format) or CSV for ingestion into a SIEM or other log aggregation system. Access to the audit log is itself audited.

:::note
Admins can download audit logs as CEF or CSV from the [audit log page](../getting-started/admin-pages.md#audit-log-page). You can also get them through the [GraphQL API](../../../user-documentation/moderne-platform/references/graphql-api-reference.md) with `auditLogs`, `auditLogsDownloads`, and the `downloadAuditLogs` mutation.
:::

## Centralized audit framework

All Moderne microservices share a common audit logging library that provides a uniform, structured approach to logging every user action. Each audit log entry contains the following fields:

| Field         | Description                                                                              |
|---------------|------------------------------------------------------------------------------------------|
| `timestamp`   | ISO-8601 offset date/time (UTC) of when the event occurred.                              |
| `user_id`     | Email address, API token name, or system identifier of the acting principal.             |
| `target`      | The object or resource being acted upon (the noun).                                      |
| `action`      | The specific operation performed (the verb), dot-separated hierarchical name.            |
| `action_type` | CRUD category: Create, Read, Update, or Delete.                                          |
| `description` | Human-readable description of the action, with variable interpolation.                   |
| `outcome`     | Started, Success, or Failed.                                                             |

## Event lifecycle

Each auditable action follows a two-phase logging pattern:

1. **Initiation**: An audit record is inserted with an outcome of `Started` before the business logic executes.
2. **Completion**: The same record is updated to `Success` or `Failed` upon completion or error.

This ensures that actions that fail or time out are still captured in the audit trail.

## Actor identity

The `user_id` field identifies who initiated the action. There are two categories of actor:

* **User-initiated actions**: The `user_id` is the authenticated user's email address (e.g., `jane.doe@example.com`) or the name of the API access token used to authenticate the request. This covers all actions taken through the Moderne UI or API, such as running recipes, committing changes, managing tokens, and viewing results.
* **System-initiated actions**: The `user_id` is set to `Moderne` for actions performed automatically by the platform without a user request. This includes automatic recipe artifact deployments, artifact indexing and downloads from agents, and Python package installations for visualizations.

This distinction allows administrators to differentiate between user activity and background platform operations when reviewing the audit trail.

## Retention

Moderne retains audit logs for **one year** from the time of recording. Customers are responsible for exporting audit logs to meet their own longer-term retention or compliance requirements.

## Export formats

Audit logs can be exported in the following formats:

* **CEF (Common Event Format)**: Compliant with ArcSight CEF v0 standard, suitable for SIEM ingestion.
* **CSV**: Tabular export with all audit log fields.
* **GraphQL API**: Paginated query interface for programmatic access with filtering and sorting.

## Time synchronization

All timestamps are recorded in UTC (RFC 3339 / ISO-8601 format: `YYYY-MM-DDTHH:MM:SS.sss+00:00`). Infrastructure runs on AWS, which synchronizes to NTP time sources.

## Access control

Audit log access is restricted to users with the `admin` role. Attempts to access audit logs without the `admin` role are denied. Access to the audit log itself is also logged.

For more on roles, see the [user roles](./user-roles.md) reference documentation.

## Confidential data exclusions

The Moderne audit logging system does **not** include:

* Passwords or credential values
* API token values (only token names/identifiers)
* Source code content
* SCM authorization codes (only the exchange event is logged, not the code itself)
* Cardholder data, PII (other than the user email that took the action), or other highly confidential data

For more details, see the [sensitive data flow](./flow.md) reference documentation.

## Audit logging in Moderne DX

Moderne DX records the same audit events once you [turn on audit logging](../../moderne-dx/references/moderne-yml-reference.md#audit-logging). It's off by default.

Since you host DX yourself, there are a few things you should consider when you maintain its audit log:

* **Retention.** DX keeps audit events for one year by default. You can change this with `moderne.audit.retention.retention`.
* **Backups.** Audit events live in DX's permanent directory. You'll need to [back it up](../../moderne-dx/how-to-guides/running-moderne-dx.md#backing-up) to keep them through a disk failure.
* **Time synchronization.** Timestamps come from the machine's clock. You should keep it synchronized with an NTP server.
