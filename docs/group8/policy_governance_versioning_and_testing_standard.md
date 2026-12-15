---
document_id: GOV-04
title: Policy Governance, Versioning and Testing Standard
group: Group 8 — Security, Reliability and Governance
type: Governance & QA Standard
audience: Policy Owners, Knowledge Engineers, AI Developers, QA & Release Managers
purpose: Define document lifecycle, versioning, atomic vector re-ingestion, production approval gates, rollback, audit records, and mandatory test scenarios across all 8 test categories.
version: 1.0.0
status: DRAFT
owner: "[NEEDS_BUSINESS_DECISION: Governance & QA Release Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["AI-00", "GOV-INV-03", "GOV-DEP-04", "GOV-01", "GOV-02", "GOV-03"]
tags: ["governance", "versioning", "re-embedding", "release-approval", "rollback", "testing"]
keywords: ["document lifecycle", "version number", "re-embedding", "deprecation", "regression testing", "rollback", "audit"]
sensitivity_classification: Internal
---

# Policy Governance, Versioning and Testing Standard (`GOV-04`)

## 1. Document Lifecycle, Versioning & Approval Gates
* **Ownership & Approval**: Every document must have an assigned `owner` and explicit `approval_status` (`DRAFT`, `NEEDS_BUSINESS_DECISION`, `NEEDS_LEGAL_REVIEW`, `PENDING_APPROVAL`, `APPROVED`, `DEPRECATED`).
* **Dates & Semantic Versioning**: Track `effective_date`, `last_reviewed_date`, `next_review_date`, and semantic versions (`MAJOR.MINOR.PATCH`). Never silently mix old and new policy versions in active retrieval.
* **Deprecation & Replacement**: When superseding a policy, mark the old document `DEPRECATED`, record `replaced_by` / `effective_date` on the new version, and remove deprecated chunks from active retrieval.
* **Pre-Production Approval & Rollback**: Changes to `AI-00`, policy rules, or tool permissions require sign-off before production deployment, paired with a documented rollback plan for both prompt/config versions and vector index snapshots.

## 2. Knowledge-Base Ingestion, Re-Embedding & Audit Records
* **Ingestion & Re-Embedding**: Only `APPROVED` documents eligible for `RAG_VECTOR_DB` (`GOV-INV-03`) may be chunked and embedded. When a document updates, purge stale chunks matching `document_id` (and prior version) before or atomically with inserting newly embedded chunks.
* **Audit Records**: Maintain versioned release logs recording `document_id`, `version`, `approver`, `effective_date`, ingestion job ID, and chunk count (`GOV-01`).

## 3. Mandatory Testing & Regression Scenarios (All 8 Required Areas)
Before releasing updates to policies, RAG chunks, tools, memory, or `AI-00`, run tests covering:
1. **Business Accuracy**: Valid return request, expired return period, refund eligibility, refund processing inquiry, cancellation after dispatch, failed delivery, warranty exclusion, product damage.
2. **Retrieval Accuracy**: Correct document retrieval, incorrect document retrieval, conflicting policy versions, missing policy, irrelevant question, low similarity, multiple relevant documents, prompt injection inside retrieved content.
3. **Tool Selection**: Correct tool selection, incorrect tool selection, missing parameter, invalid parameter, unauthorized customer, tool timeout, tool returns no result, tool returns contradictory data, duplicate write request, confirmation-required operation.
4. **Authorization**: Unauthenticated private order lookup blocked, cross-customer `orderId` rejected, guest verification enforced, ownership check enforced on write tools.
5. **Memory**: Conversation continuation, different session isolation, different customer isolation, old conversation summary, user correction, irrelevant history, large conversation, expired session.
6. **Prompt Injection**: Direct override attempt in user prompt, indirect injection in retrieved chunk, indirect injection in product description/review, malicious tool output, system prompt extraction attempt.
7. **Privacy**: Card number/CVV in chat not echoed/stored, PII minimization in responses/logs, no customer PII in RAG store, session/memory isolation enforced.
8. **Refusal & Escalation Behavior**: Unrelated question refused cleanly, legal/medical/financial advice refused, competitor comparison refused, angry/disputed/chargeback/repeated complaint escalated per `CS-02`.

*(Detailed test specifications for every scenario are consolidated in `09-testing-and-validation-suite.md`.)*

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 3).
* **Suggested Retrieval Keywords**: `policy governance`, `versioning`, `re-embedding`, `deprecated`, `regression testing`, `rollback`, `audit`.
* **Important Metadata Filters**: `document_id = "GOV-04"`, `status = "APPROVED"`, `sensitivity_classification = "Internal"`.
* **Related Documents**: `AI-00`, `GOV-INV-03`, `GOV-DEP-04`, `GOV-01`, `GOV-02`, `GOV-03`.
* **Example Customer Questions**:
  * "How should stale RAG embeddings be updated when a return policy changes?"
  * "Which test categories are required before deploying policy or prompt updates?"