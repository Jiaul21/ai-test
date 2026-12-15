---
document_id: POL-12
title: Special Purchase Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define specific purchase, fulfillment, cancellation, and return exceptions for pre-orders, backorders, subscriptions, digital goods, gift cards, bundles, custom, and limited-edition items.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Merchandising & Operations Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION: REQUIRES_LEGAL_REVIEW]"
applicable_product_categories: ["SPECIAL_CATEGORIES"]
related_document_ids: ["POL-01", "POL-02", "POL-04", "POL-06", "POL-07", "POL-08", "CAT-02"]
tags: ["pre-order", "backorder", "subscription", "digital-goods", "gift-cards", "bundles", "customized", "limited-edition"]
keywords: ["pre-order", "backorder", "subscription cancel", "digital download", "gift card", "bundle return", "personalized item"]
sensitivity_classification: Public
---

# Special Purchase Policy (`POL-12`)

> **Configuration Note**: Store owners must mark any section below that the store does not sell as `NOT_APPLICABLE` prior to vector database ingestion.

## 1. Pre-Orders & Backorders (`[NEEDS_BUSINESS_DECISION: APPLICABLE / NOT_APPLICABLE]`)
* **Definitions**: A **Pre-Order** is a purchase of an unreleased item scheduled for a future launch date. A **Backorder** is an order for a temporarily out-of-stock item (`CAT-02`) scheduled for restock.
* **Payment Timing**: Payment is `[NEEDS_BUSINESS_DECISION: Charged immediately at checkout / Authorized at checkout and captured upon dispatch]`.
* **Estimated Dates**: Release and restock dates are estimates and subject to manufacturer delays. If a pre-order/backorder is delayed beyond `[MAX_DELAY_DAYS]` days, the customer may cancel for a full refund (`POL-08`).
* **Combined Orders**: Orders mixing in-stock items and pre-order/backorder items are `[NEEDS_BUSINESS_DECISION: Held until all items are ready / Shipped in split shipments per POL-04]`.

## 2. Subscriptions (`[NEEDS_BUSINESS_DECISION: APPLICABLE / NOT_APPLICABLE]`)
* **Billing & Renewal**: Recurring subscriptions renew automatically at the selected billing interval (`[BILLING_INTERVALS]`) until cancelled.
* **Cancellation Cutoff**: Customers must cancel or pause a subscription at least `[SUBSCRIPTION_CUTOFF_HOURS]` before the next scheduled billing date to avoid being charged for the upcoming cycle.

## 3. Digital Products (`[NEEDS_BUSINESS_DECISION: APPLICABLE / NOT_APPLICABLE]`, `REQUIRES_LEGAL_REVIEW`)
* **Delivery**: Digital downloads, e-books, and software keys are delivered electronically upon payment confirmation (`POL-03`).
* **Non-Returnable Exception**: Once a digital product has been downloaded, accessed, or had its license key revealed, it is **non-returnable and non-refundable** (`POL-07`), subject to statutory consumer consent requirements in `[JURISDICTION]`.

## 4. Gift Cards (`[NEEDS_BUSINESS_DECISION: APPLICABLE / NOT_APPLICABLE]`, `REQUIRES_LEGAL_REVIEW`)
* **Redemption**: Store gift cards are redeemable only toward eligible purchases on `[STORE_URL]` and cannot be redeemed for cash except where required by law.
* **Returns & Expiration**: Gift cards are non-returnable (`POL-07`). Expiration terms and inactivity rules follow `[JURISDICTION]` gift card regulations.

## 5. Bundles (`[NEEDS_BUSINESS_DECISION: APPLICABLE / NOT_APPLICABLE]`)
* **Bundle Returns**: Items purchased as part of a discounted product bundle (`POL-02`) must be returned together as a complete set for a full refund (`POL-08`).
* **Partial Bundle Returns**: If only part of a bundle is returned (where permitted), the refund is calculated by deducting the full standalone retail price of the retained item(s) from the bundle price paid.

## 6. Customized & Personalized Products (`[NEEDS_BUSINESS_DECISION: APPLICABLE / NOT_APPLICABLE]`, `REQUIRES_LEGAL_REVIEW`)
* **Final Sale**: Items engraved, monogrammed, or manufactured to custom customer specifications cannot be cancelled once production begins (`POL-06`) and are excluded from change-of-mind returns (`POL-07`), unless defective or damaged (`POL-11`).

## 7. Limited-Edition Products (`[NEEDS_BUSINESS_DECISION: APPLICABLE / NOT_APPLICABLE]`)
* **Purchase Limits**: Limited-edition releases are subject to strict per-customer quantity caps (`POL-01`) and `[NEEDS_BUSINESS_DECISION: Standard return policy POL-07 / Exchange-only or Final Sale terms]`.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 7) so each special purchase type retrieves cleanly without cross-contamination.
* **Suggested Retrieval Keywords**: `pre-order`, `backorder`, `subscription`, `digital download`, `gift card`, `bundle return`, `custom item`, `engraved`, `limited edition`.
* **Important Metadata Filters**: `document_id = "POL-12"`, `status = "APPROVED"`, `applicable_jurisdiction`, `applicable_product_categories`.
* **Related Documents**: `POL-01`, `POL-02`, `POL-04`, `POL-06`, `POL-07`, `POL-08`, `POL-11`, `CAT-02`.
* **Example Customer Questions**:
  * "When will my card be charged for a pre-order item?"
  * "Can I return just one item from a 3-piece bundle?"
  * "Can I return a custom engraved watch if I don't like it?"