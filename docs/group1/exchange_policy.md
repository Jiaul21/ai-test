---
document_id: POL-09
title: Exchange Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define rules for size/color exchanges, product replacements, stock verification, price differences, and exchange shipping.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Customer Service & Merchandising Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-02", "POL-04", "POL-07", "POL-08", "CAT-02"]
tags: ["exchange", "size-exchange", "color-exchange", "replacement", "variant-swap"]
keywords: ["exchange policy", "swap size", "different color", "exchange item", "exchange shipping", "out of stock exchange"]
sensitivity_classification: Public
---

# Exchange Policy (`POL-09`)

## 1. Exchange Eligibility & Deadlines
* **Supported Exchange Model**: `[NEEDS_BUSINESS_DECISION: Specify whether the store supports (A) Direct Variant Exchanges (same SKU, different size/color) or (B) Return-and-Reorder only (customer returns item under POL-07 for a refund under POL-08 and places a new order)]`.
* **Exchange Window**: Where direct exchanges are supported, requests must be submitted within `[EXCHANGE_WINDOW_DAYS]` calendar days of delivery (`OPS-01`).
* **Condition & Restrictions**: Items must meet all condition, packaging, and category eligibility requirements defined in `POL-07` (Non-returnable items in `POL-07` are also non-exchangeable).

## 2. Size, Color & Different-Product Exchanges
* **Size and Color Variants**: Direct exchanges are limited to `[NEEDS_BUSINESS_DECISION: Different size/color of the exact same product model / Any product of equal or greater value]`.
* **Different Product Models**: Switching to a completely different product requires returning the original item (`POL-07`) and placing a new order (`POL-01`).

## 3. Stock Availability & Price Differences
* **Live Stock Requirement**: Replacement variants are subject to real-time inventory availability (`CAT-02`). The AI assistant must verify variant availability using the inventory `@Tool` before suggesting an exchange.
* **Out-of-Stock Variants**: If the requested replacement size or color is out of stock, the customer will receive a refund (`POL-08`) or store credit (`[NEEDS_BUSINESS_DECISION]`) instead.
* **Price Differences**: If the replacement variant has a different current price due to variant pricing or expired promotions (`POL-02`), `[NEEDS_BUSINESS_DECISION: Same-SKU size/color swaps honor the original paid price / Customer pays or is refunded the net price difference]`.

## 4. Exchange Shipping & Processing Workflow
* **Exchange Shipping Costs**: `[NEEDS_BUSINESS_DECISION: First size/color exchange shipping is free / Customer pays return shipping, store covers outbound replacement shipping]`.
* **Processing Sequence**: Replacement items are dispatched only after `[NEEDS_BUSINESS_DECISION: Original item is scanned in transit by carrier / Original item arrives and passes warehouse inspection (POL-07)]`.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 4).
* **Suggested Retrieval Keywords**: `exchange policy`, `change size`, `exchange color`, `swap item`, `exchange out of stock`, `exchange shipping`.
* **Important Metadata Filters**: `document_id = "POL-09"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `POL-02`, `POL-04`, `POL-07`, `POL-08`, `CAT-02`.
* **Example Customer Questions**:
  * "Can I exchange these shoes for a larger size?"
  * "Do I have to pay extra if the sale ended and I want to swap colors?"
  * "When will you ship my replacement size?"