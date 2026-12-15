---
document_id: POL-06
title: Order Cancellation and Modification Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define eligibility, deadlines, and procedures for cancelling or modifying orders before and after dispatch.
version: 1.0.0
status: NEEDS_LEGAL_REVIEW
owner: "[NEEDS_BUSINESS_DECISION: Fulfillment & Customer Service Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION: REQUIRES_LEGAL_REVIEW]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-01", "POL-03", "POL-04", "POL-07", "POL-08", "POL-12", "OPS-01", "TOOL-02"]
tags: ["cancellation", "order-modification", "address-change", "refund"]
keywords: ["cancel order", "change address", "modify order", "already shipped", "cancellation deadline", "cancellation fee"]
sensitivity_classification: Public
---

# Order Cancellation and Modification Policy (`POL-06`)

## 1. Cancellation Eligibility & Deadlines
* **Eligible Window**: Customers may request full order cancellation only while the order is in a pre-fulfillment state (`[CANCELLABLE_STATUSES, e.g., CREATED, PENDING_CONFIRMATION, CONFIRMED, PAID]`) and prior to warehouse packing (`OPS-01`).
* **Cutoff Deadline**: `[NEEDS_BUSINESS_DECISION: Specify whether cancellation is governed strictly by real-time warehouse status or a fixed time window, e.g., within X minutes of placement]`.
* **Special Items**: Customized, made-to-order, or already-delivered digital items (`POL-12`) cannot be cancelled once production or fulfillment begins, subject to mandatory statutory cooling-off rights (`REQUIRES_LEGAL_REVIEW`).

## 2. Orders Already Packed or Dispatched
* Once an order reaches `PACKED`, `READY_FOR_SHIPMENT`, or `DISPATCHED` (`OPS-01`), **cancellation is no longer possible** because the parcel is sealed in carrier manifest workflows.
* **Terminology Rule**: Cancellation applies *only* prior to dispatch. If a customer no longer wants an order after dispatch, they must wait for delivery (or follow carrier return procedures where supported) and initiate a **Return** under `POL-07`.

## 3. Address, Product & Quantity Modifications
* **Delivery Address Modifications**: Minor address corrections may be requested only before the order enters `PACKED` status (`[NEEDS_BUSINESS_DECISION: Specify whether address edits are allowed via tool/support or require cancel-and-reorder]`). Cross-region or cross-country address changes are not permitted after checkout due to tax and shipping rate recalculations (`POL-02`, `POL-04`).
* **Product, Variant, or Quantity Modifications**: Adding items, changing SKU variants (size/color), or increasing quantities on an existing order is `[NEEDS_BUSINESS_DECISION: Not supported after checkout; customer must cancel eligible order and place a new order]`.

## 4. Cancellation Fees, Confirmation & Refund Handling
* **Cancellation Fees**: Standard pre-dispatch cancellations incur `[NEEDS_BUSINESS_DECISION: No cancellation fee (0%) / Specify fee if applicable]`.
* **Confirmation**: A cancellation is valid only when confirmed by the backend order service (`CANCELLED` status in `OPS-01`) and accompanied by a confirmation notice.
* **Refund Handling**: If payment was already captured (`POL-03`), cancelling an order automatically triggers a full refund to the original payment method under `POL-08`. If payment was only authorized (not captured), the authorization hold is released according to the customer's bank timeline.

## 5. AI Assistant Execution Rules (`TOOL-02`)
* Before acting on any cancellation request, the AI assistant must authenticate customer ownership (`OPS-02`), fetch live order status via `@Tool`, verify eligibility, and obtain **explicit customer confirmation** before invoking any cancellation write tool.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 5).
* **Suggested Retrieval Keywords**: `cancel my order`, `change shipping address`, `edit order`, `add item to order`, `already shipped cancel`, `refund after cancellation`.
* **Important Metadata Filters**: `document_id = "POL-06"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `POL-01`, `POL-03`, `POL-04`, `POL-07`, `POL-08`, `POL-12`, `OPS-01`, `TOOL-02`.
* **Example Customer Questions**:
  * "Can I cancel my order? I just placed it 10 minutes ago."
  * "My order already shipped—can you cancel it now?"
  * "I entered the wrong apartment number, can I update my delivery address?"