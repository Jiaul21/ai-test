---
document_id: GOV-DEP-04
title: Document Dependency Matrix and Conflict Resolution Procedure
group: Governance & Intake
type: Architecture Specification
audience: Knowledge Engineers, Policy Owners, AI Developers
purpose: Map cross-document dependencies and define deterministic procedures when retrieved documents or data sources conflict.
version: 1.0.0
status: APPROVED
owner: AI Architecture Lead
approval_status: APPROVED
effective_date: "2026-12-15"
last_reviewed_date: "2026-12-15"
next_review_date: "2027-06-15"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["AI-00", "AI-03", "GOV-04", "GOV-GLOS-05"]
tags: ["dependencies", "conflict-resolution", "rag", "governance", "versioning"]
keywords: ["document dependency", "policy conflict", "source hierarchy", "conflict resolution"]
sensitivity_classification: Internal
---

# Document Dependency Matrix and Conflict Resolution Procedure

## 1. Cross-Document Dependency Matrix

| Primary Document | Depends On / References | Shared Concepts & Integration Points |
| :--- | :--- | :--- |
| **`AI-00` (Master Instruction)** | `AI-01`–`AI-04`, `TOOL-01`–`02`, `MEM-01`, `GOV-01`–`03`, `OPS-02` | Consolidates operational rules, source hierarchy, refusal/escalation rules, and security boundaries into the LLM runtime prompt. |
| **`POL-01` (Purchase & Order)** | `POL-02`, `POL-03`, `POL-04`, `POL-12`, `OPS-01`, `OPS-02` | Checkout validation relies on pricing (`POL-02`), payment auth (`POL-03`), shipping zones (`POL-04`), and initial order statuses (`OPS-01`). |
| **`POL-02` (Pricing & Promos)** | `POL-01`, `POL-08`, `POL-09`, `CAT-01` | Coupon eligibility affects refund calculations (`POL-08`) and price-difference rules during exchanges (`POL-09`). |
| **`POL-03` (Payment Policy)** | `POL-01`, `POL-06`, `POL-08`, `CS-02`, `GOV-01` | Payment method governs refund destination (`POL-08`), cancellation reversals (`POL-06`), and PCI/PII redaction (`GOV-01`). |
| **`POL-04` (Shipping & Delivery)** | `POL-01`, `POL-05`, `POL-07`, `OPS-01` | Shipping methods and transit estimates feed directly into tracking (`POL-05`) and fulfillment statuses (`OPS-01`). |
| **`POL-05` (Tracking & Failed Delivery)** | `POL-04`, `POL-06`, `POL-08`, `POL-11`, `CS-02`, `OPS-01` | Undeliverable/lost parcels trigger re-shipment, refund (`POL-08`), or carrier investigation (`CS-02`). |
| **`POL-06` (Cancellation & Modification)** | `POL-01`, `POL-03`, `POL-04`, `POL-07`, `OPS-01`, `TOOL-02` | Eligibility depends strictly on live `OPS-01` fulfillment status; if already dispatched, transitions customer to `POL-07` (Returns). |
| **`POL-07` (Return Policy)** | `POL-04`, `POL-06`, `POL-08`, `POL-09`, `POL-11`, `POL-12` | Governs physical item return eligibility before triggering financial refund (`POL-08`) or replacement (`POL-09`). |
| **`POL-08` (Refund Policy)** | `POL-02`, `POL-03`, `POL-06`, `POL-07`, `POL-11`, `CS-02` | Executed only after valid cancellation (`POL-06`), approved return inspection (`POL-07`), or verified defect/non-delivery (`POL-11`). |
| **`POL-09` (Exchange Policy)** | `POL-02`, `POL-04`, `POL-07`, `POL-08`, `CAT-02` | Requires return eligibility (`POL-07`), live stock verification (`CAT-02`), and price-adjustment rules (`POL-02`). |
| **`POL-10` (Warranty & Repair)** | `POL-07`, `POL-08`, `POL-11`, `CAT-01`, `CS-02` | Applies after initial return window closes; relies on manufacturer/store warranty metadata in `CAT-01`. |
| **`POL-11` (Damaged/Wrong/Missing)** | `POL-05`, `POL-07`, `POL-08`, `POL-09`, `POL-10`, `CS-02` | Overrides standard change-of-mind return shipping fees (`POL-07`) when store/carrier fault is verified. |
| **`POL-12` (Special Purchases)** | `POL-01`, `POL-02`, `POL-06`, `POL-07`, `POL-08`, `CAT-02` | Defines explicit exceptions to standard cancellation (`POL-06`) and return (`POL-07`) rules for custom, digital, or pre-order items. |
| **`CS-01` (Support & Contact)** | `CS-02`, `AI-01`, `AI-02`, `GOV-03` | Provides human handoff channels, SLAs, and fallback contacts during system outages (`GOV-03`). |
| **`CS-02` (Complaints & Escalation)** | `CS-01`, `POL-03`, `POL-05`, `POL-08`, `POL-11`, `AI-02`, `AI-04` | Defines escalation priority tiers and tone rules (`AI-04`) for high-friction disputes. |
| **`CAT-01`–`CAT-04` (Catalog & Stock)** | `POL-01`, `POL-02`, `POL-09`, `POL-10`, `AI-03`, `TOOL-01` | Separates static product facts (`CAT-01`) from live inventory (`CAT-02`) and prohibits unverified claims (`CAT-03`, `CAT-04`). |
| **`OPS-01`–`OPS-02` (Ops & Auth)** | `POL-01`–`POL-11`, `TOOL-02`, `GOV-01`, `GOV-02` | Links backend order states (`OPS-01`) and customer ownership verification (`OPS-02`) to all account-specific `@Tool` calls. |
| **`AI-01`–`AI-04` (AI Behavior)** | `AI-00`, `TOOL-01`–`02`, `MEM-01`, `GOV-01`–`03` | Governs intent routing, RAG vs. tool selection, formatting, and escalation across all customer intents. |
| **`TOOL-01`–`TOOL-02` (Tools)** | `OPS-01`, `OPS-02`, `GOV-02`, `GOV-03`, `AI-00` | Enforces schema validation, customer ownership checks, confirmation prompts, and timeout/error handling. |
| **`MEM-01` (Session Memory)** | `AI-00`, `AI-03`, `OPS-02`, `GOV-01`, `GOV-02` | Controls context window pruning, session isolation, PII minimization, and defense against memory poisoning. |
| **`GOV-01`–`GOV-04` (Governance)** | All Documents (`AI-00` through `GOV-IMP-10`) | Establishes privacy compliance, prompt-injection defense, outage fallbacks, and RAG versioning/testing lifecycle. |

---

## 2. Deterministic Conflict-Resolution Procedure

When two sources or policy documents appear to conflict during retrieval or execution, the system and operators must follow this strict four-step resolution protocol rather than silently picking an arbitrary rule.

### Step 1: Apply the Source-of-Truth Hierarchy (Runtime)
1. **Live Authenticated Backend Data (`@Tool` Output)**: Always overrides static RAG documents for dynamic facts (e.g., current item price, live stock count, specific order status, actual shipment tracking state).
2. **Specialized Exception Policy over General Policy**: Within approved RAG documents, specific exception rules take precedence over general rules when conditions match (e.g., `POL-12` rules for digital/customized goods override general return eligibility in `POL-07`; `POL-11` rules for defective items override change-of-mind return shipping fees in `POL-07`).
3. **Version & Approval Metadata Filtering**: Documents with `status = APPROVED` and the latest `effective_date` strictly override `DRAFT`, `PENDING_APPROVAL`, or `DEPRECATED` documents.

### Step 2: Detect Unresolved Contradictions in Retrieved Chunks
If two `APPROVED` policy chunks retrieved via RAG state directly contradictory static rules (e.g., `POL-07` states a 30-day return window while `POL-09` states a 14-day exchange window without noting a deliberate distinction):
* **Assistant Behavior**: The AI assistant **must not guess or fabricate a compromise**. It must state the relevant confirmed facts if unambiguous, acknowledge that policy details require verification for the specific case, and escalate to human support (`CS-01` / `CS-02`) while logging a `POLICY_CONFLICT_DETECTED` event.

### Step 3: Engineering & Governance Remediation (Offline)
1. **Flag & Isolate**: The Knowledge Engineer logs the conflicting `document_id` pair and section headings in `GOV-REG-02`.
2. **Owner Adjudication**: The respective Document Owners (`GOV-04`) resolve the discrepancy and issue a new semantic version (`vX.Y.Z`).
3. **Atomic Re-Indexing**: Under `GOV-04`, old vector chunks for the updated document are purged from PostgreSQL (`pgvector`) before new chunks are embedded, preventing mixed-version retrieval.