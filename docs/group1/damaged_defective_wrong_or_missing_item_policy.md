---
document_id: POL-11
title: Damaged, Defective, Wrong or Missing Item Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define reporting deadlines, evidence requirements, investigation steps, and resolutions for damaged, defective, incorrect, or incomplete orders.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Customer Service & Fulfillment Quality Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION: REQUIRES_LEGAL_REVIEW]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-04", "POL-05", "POL-07", "POL-08", "POL-09", "POL-10", "CS-02"]
tags: ["damaged-item", "defective", "wrong-item", "missing-item", "DOA", "claim"]
keywords: ["damaged package", "broken on arrival", "wrong item sent", "missing item", "incomplete order", "defective"]
sensitivity_classification: Public
---

# Damaged, Defective, Wrong or Missing Item Policy (`POL-11`)

## 1. Covered Issues
This policy governs post-delivery order discrepancies where the customer receives:
* **Damaged Products**: Items physically broken, crushed, leaked, or damaged during transit.
* **Manufacturing Defects (Dead on Arrival / DOA)**: Items that fail to function properly upon initial unboxing/use.
* **Incorrect Products**: Items differing in SKU, model, size, or color from what was confirmed on the order (`POL-01`).
* **Missing Items / Accessories / Incomplete Orders**: Parcels missing one or more ordered items, components, or included accessories (after verifying whether the order was sent as a split shipment under `POL-04`).

## 2. Reporting Deadlines & Evidence Requirements
* **Reporting Window**: Customers should report transit damage, wrong items, or missing items within `[INCIDENT_REPORT_HOURS_OR_DAYS]` of delivery (`OPS-01`). Statutory defect remedies under `[JURISDICTION]` remain unaffected (`REQUIRES_LEGAL_REVIEW`).
* **Required Evidence**: To expedite verification, customers must provide:
  1. Order ID (`orderId`) and affected SKU(s).
  2. Clear photos or video showing the outer shipping box, shipping label, internal packaging, and the damaged/incorrect item (or serial number).
* **Retention of Packaging**: Customers must retain all original packaging and contents until the investigation is resolved.

## 3. Investigation & Resolution
* **Verification**: Customer support reviews warehouse packing weight logs, split-shipment records (`POL-04`), and submitted evidence within `[CLAIM_INVESTIGATION_DAYS]` business days.
* **No Return Shipping Cost to Customer**: When a store or courier error is confirmed, the store provides a prepaid return label (if return is required) at zero cost to the customer (`POL-07`).
* **Resolution Options**: Depending on stock availability (`CAT-02`) and customer preference:
  1. Free replacement shipment of the correct/undamaged item or missing accessory; or
  2. Full refund (`POL-08`), including original shipping charges.
* **Escalation**: High-value claims, suspected courier tampering, or disputed rejections are escalated to `CS-02`.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 3).
* **Suggested Retrieval Keywords**: `damaged item`, `arrived broken`, `wrong item`, `missing item`, `missing accessory`, `incomplete order`, `dead on arrival`.
* **Important Metadata Filters**: `document_id = "POL-11"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `POL-04`, `POL-05`, `POL-07`, `POL-08`, `POL-09`, `POL-10`, `CS-02`.
* **Example Customer Questions**:
  * "My order arrived today and the screen is cracked—what do I do?"
  * "You sent me the wrong color shirt, how do I get the right one?"
  * "One of the two items I ordered wasn't in the box."