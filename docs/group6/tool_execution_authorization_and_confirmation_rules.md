---
document_id: TOOL-02
title: Tool Execution, Authorization and Confirmation Rules
group: Group 6 — Tool Usage and Integration
type: Technical & Security Specification
audience: Backend Engineers, Spring AI Developers, Security Reviewers
purpose: Define tool selection, grouping/discovery, validation, backend authorization, confirmation gates, idempotency, retries, partial failures, and audit logging.
version: 1.0.0
status: DRAFT
owner: "[NEEDS_BUSINESS_DECISION: Backend & AI Security Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["TOOL-01", "OPS-01", "OPS-02", "AI-00", "GOV-01", "GOV-02", "GOV-03"]
tags: ["tool-execution", "authorization", "confirmation", "idempotency", "retries", "audit-log"]
keywords: ["tool selection", "tool discovery", "customer ownership", "explicit confirmation", "idempotency", "timeout", "retry"]
sensitivity_classification: Internal
---

# Tool Execution, Authorization and Confirmation Rules (`TOOL-02`)

## 1. Tool Selection, Grouping, Discovery & Clear Descriptions
* **Clear Descriptions**: Every `@Tool` description must state exact inputs, return semantics, and preconditions so the LLM selects the right tool and avoids misusing similarly named tools.
* **Grouping & Discovery**: As the tool catalog grows, group tools by business domain (`TOOL-01`) and expose only relevant tool sets or discovery mechanisms appropriate to the active intent and model capabilities (since not all local/hosted models support complex dynamic tool schemas reliably).

## 2. Parameter Validation, Authentication & Ownership Enforcement
* **Never Rely on the LLM for Authorization**: The LLM is **never** the sole authorization mechanism. Every sensitive or account-scoped `@Tool` must independently verify authentication and ownership in Java (`OPS-02`).
* **Customer Ownership Check**: Before reading or mutating an order, return, or account record, the backend service must verify that the authenticated user owns the target resource (`resource.customerId == authenticatedUserId`).
* **Parameter Validation**: Validate IDs, quantities, and enum values before execution; if required parameters are missing or malformed, ask the user for clarification (`AI-02`) rather than inventing IDs.

## 3. Automatic vs. Confirmation-Required vs. Human-Approved Actions
* **Automatic (`READ_ONLY` / Non-Destructive)**: Searching products (`CAT-01`), checking live stock/prices (`CAT-02`, `POL-02`), viewing the user's own order/tracking/refund status (`OPS-01`, `POL-05`, `POL-08`), or creating a support escalation record (`CS-02`).
* **Explicit Customer Confirmation Required (`WRITE_MUTATING` Consequential Actions)**: Cancelling an eligible order (`POL-06`), modifying an order/address (`POL-06`), or submitting a return/exchange request (`POL-07`, `POL-09`). The assistant must first display the exact target details (e.g., `orderId`, item/address, policy consequence) and receive explicit customer confirmation before invoking the write tool.
* **Human Approval Required**: Policy exceptions, disputed refunds (`POL-08`), high-value claims (`CS-02`), or actions outside automated tool scope.

## 4. Duplicate Requests, Idempotency, Timeouts, Retries & Partial Failures
* **Idempotency & Duplicate Prevention**: Mutating `@Tool` invocations must enforce idempotency keys (`[IDEMPOTENCY_KEY_HEADER_OR_PARAM]`) so duplicate LLM calls or network retries do not cancel twice, double-refund, or create duplicate records.
* **Timeouts & Retries**: Configure explicit connection/read timeouts (`[TOOL_TIMEOUT_MS]`). Safe `READ_ONLY` calls may retry briefly with backoff (`[MAX_READ_RETRIES]`); `WRITE_MUTATING` calls must retry only when idempotency is guaranteed (`GOV-03`).
* **Partial Failures**: If one step succeeds (e.g., order cancelled) but a secondary notification/downstream call fails, report only verified completed state and never claim unverified side effects.

## 5. Tool Results in Final Answers & Audit Logging
* **Ground Answers in Tool Output**: Base final responses strictly on returned tool data (`AI-03`); never claim an action succeeded unless the tool returned a confirmed success status.
* **Audit Logging**: Log `sessionId`, masked/hashed `customerId`, `toolName`, `read/write` type, `authorizationResult`, `idempotencyKey`, `outcomeStatus`, and timestamp (`GOV-01`, `GOV-02`) while excluding secrets and raw PII dumps.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 5).
* **Suggested Retrieval Keywords**: `tool execution`, `authorization`, `ownership check`, `explicit confirmation`, `idempotency`, `timeout`, `retry`, `audit log`.
* **Important Metadata Filters**: `document_id = "TOOL-02"`, `status = "APPROVED"`, `sensitivity_classification = "Internal"`.
* **Related Documents**: `TOOL-01`, `OPS-01`, `OPS-02`, `AI-00`, `GOV-01`, `GOV-02`, `GOV-03`.
* **Example Customer Questions**:
  * "Why must the assistant ask for confirmation before cancelling an order?"
  * "How are duplicate tool calls prevented during network retries?"