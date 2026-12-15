---
document_id: POL-07
title: Return Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define return eligibility, return windows, item condition rules, non-returnable categories, RMA procedures, and inspection criteria.
version: 1.0.0
status: NEEDS_LEGAL_REVIEW
owner: "[NEEDS_BUSINESS_DECISION: Customer Service & Reverse Logistics Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION: REQUIRES_LEGAL_REVIEW]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-04", "POL-06", "POL-08", "POL-09", "POL-11", "POL-12"]
tags: ["returns", "RMA", "return-window", "non-returnable", "reverse-logistics"]
keywords: ["return policy", "return deadline", "return item", "RMA", "original packaging", "return shipping cost"]
sensitivity_classification: Public
---

# Return Policy (`POL-07`)

## 1. Return Eligibility & Return Deadlines (`REQUIRES_LEGAL_REVIEW`)
* **Terminology Rule**: A **Return** is the physical sending back of delivered merchandise to the store/warehouse. A return does not automatically equal a **Refund** (`POL-08`), which occurs only after return receipt and inspection.
* **Return Window**: Customers may initiate a return request within `[RETURN_WINDOW_DAYS]` calendar days from the verified delivery date (`DELIVERED` status in `OPS-01`).
* **Statutory Cooling-Off Rights**: Where mandatory consumer withdrawal laws apply in `[JURISDICTION]`, statutory return rights apply in accordance with applicable law.

## 2. Product Condition & Original Packaging Requirements
To qualify for a standard (change-of-mind) return, items must satisfy all of the following:
* **Condition**: Unused, unwashed, unworn, free of stains, odors, pet hair, or physical damage, with all original tags, labels, and security seals intact.
* **Packaging & Accessories**: Returned in the original manufacturer packaging alongside all included manuals, cables, accessories, and promotional free gifts (`POL-02`).

## 3. Non-Returnable Product Categories (`REQUIRES_LEGAL_REVIEW`)
Unless delivered damaged, defective, or incorrect (`POL-11`), the following categories are excluded from change-of-mind returns (`[NEEDS_BUSINESS_DECISION: Confirm applicable categories]`):
* Perishable goods, food, beverages, and items with short expiration dates.
* Sealed hygiene, intimate apparel, cosmetics, and personal care items once unsealed after delivery.
* Digital downloads, software licenses, and redeemed gift cards (`POL-12`).
* Personalized, engraved, or custom-made products (`POL-12`).
* Items marked explicitly as "Final Sale" or "Non-Returnable" on the product page (`CAT-01`).

## 4. Proof of Purchase, Return Authorization (RMA) & Procedure
* **Proof of Purchase**: A valid order number (`orderId`) or electronic receipt linked to the purchasing account (`OPS-02`) is required.
* **Return Merchandise Authorization (RMA)**: Customers must obtain an approved RMA number and return shipping instructions via the self-service return portal or authorized support channel (`CS-01`) **before** shipping any item back. Unsolicited parcels sent without an RMA may be refused or delayed.
* **Drop-Off Deadline**: Once an RMA is issued, the parcel must be handed over to the carrier within `[RMA_DROPOFF_DAYS]` days.

## 5. Return Shipping Costs
* **Change-of-Mind Returns**: Return shipping costs are `[NEEDS_BUSINESS_DECISION: Deducted from refund at flat rate [RETURN_SHIPPING_FEE] / Paid directly by customer / Free prepaid label]`.
* **Defective, Damaged, or Wrong Items**: Return shipping is covered 100% by the store under `POL-11`.

## 6. Inspection, Rejection & Exceptions
* **Warehouse Inspection**: Returned parcels are inspected within `[INSPECTION_BUSINESS_DAYS]` business days of warehouse receipt.
* **Rejection Criteria**: Items returned outside the return window, missing parts, showing signs of customer use/damage, or belonging to non-returnable categories will be rejected. Rejected items are `[NEEDS_BUSINESS_DECISION: Returned to customer at customer's shipping expense / Disposed if unclaimed after X days]`.
* **Approved Returns**: Upon passing inspection, the return transitions to financial settlement under `POL-08` (Refunds) or fulfillment under `POL-09` (Exchanges).

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 6).
* **Suggested Retrieval Keywords**: `return policy`, `how to return`, `return window`, `non-returnable items`, `RMA`, `return shipping label`, `damaged box`, `return rejected`.
* **Important Metadata Filters**: `document_id = "POL-07"`, `status = "APPROVED"`, `applicable_jurisdiction`, `applicable_product_categories`.
* **Related Documents**: `POL-04`, `POL-06`, `POL-08`, `POL-09`, `POL-11`, `POL-12`.
* **Example Customer Questions**:
  * "How many days do I have to return an item?"
  * "Can I return opened headphones or skincare products?"
  * "Do I have to pay for return shipping if I changed my mind?"