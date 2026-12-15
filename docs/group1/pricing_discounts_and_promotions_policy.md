---
document_id: POL-02
title: Pricing, Discounts and Promotions Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Govern product pricing authority, promotional discounts, coupon stacking, tax disclosures, and pricing error resolution.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Merchandising & Pricing Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION: REQUIRES_LEGAL_REVIEW]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-01", "POL-08", "POL-09", "CAT-01"]
tags: ["pricing", "discounts", "coupons", "promotions", "taxes", "price-errors"]
keywords: ["product price", "promo code", "coupon stacking", "VAT", "GST", "sales tax", "price discrepancy"]
sensitivity_classification: Public
---

# Pricing, Discounts and Promotions Policy (`POL-02`)

## 1. Product Price Sources & Authority
* **Authoritative Source**: Live prices returned by the backend catalog/pricing service (`@Tool` query) are the sole authoritative source for current product prices.
* **AI Restriction**: The AI assistant **must never quote prices from memory, stale conversation history, or static RAG text**. All prices are subject to change until checkout completion.

## 2. Regular Prices, Promotional Prices, Discounts & Coupons
* **Regular vs. Promotional Prices**: Items may display a standard retail price alongside a time-bound promotional price.
* **Coupons & Promo Codes**: Promotional codes must be entered at checkout prior to payment authorization. Retroactive application of promo codes after order placement is `[NEEDS_BUSINESS_DECISION: Allowed within X hours / Not permitted]`.
* **Eligibility & Validity**: Promotions apply only to eligible SKUs, customer segments, or minimum spend thresholds during the published validity window (`[TIMEZONE]`).

## 3. Discount Stacking Rules
* **Stacking Policy**: `[NEEDS_BUSINESS_DECISION: Specify whether multiple promo codes can be combined or if only one promo code applies per order, and whether codes apply on top of already-discounted sale items]`.
* **Refund & Exchange Impact**: When an order purchased with a discount or bundle promotion is partially returned or exchanged, refunds (`POL-08`) and price adjustments (`POL-09`) are calculated based on the net prorated amount actually paid, not the original list price.

## 4. Price Changes & Price Errors
* **Dynamic Price Changes**: Catalog prices may change at any time without prior notice. Items placed in a shopping cart are not price-locked until checkout is completed.
* **Pricing Errors (`REQUIRES_LEGAL_REVIEW`)**: Despite verification controls, typographical or system pricing errors may occur. If an item's true price is higher than the stated erroneous price, the store reserves the right—subject to applicable consumer protection laws in `[JURISDICTION]`—to cancel the affected order prior to dispatch and issue a full refund (`POL-08`), or contact the customer for confirmation at the corrected price.

## 5. Taxes, Duties and Additional Charges
* **Tax Display**: Catalog prices are displayed `[NEEDS_BUSINESS_DECISION: tax-inclusive (VAT/GST included) OR tax-exclusive (calculated at checkout based on delivery address)]`.
* **Shipping & Handling**: Delivery fees (`POL-04`) and any applicable payment or handling fees are itemized separately at checkout before final confirmation.
* **International Duties**: For cross-border shipments (`POL-04`), customs duties and import taxes are `[NEEDS_BUSINESS_DECISION: Delivered Duty Paid (DDP) / Delivered Duty Unpaid (DDU) paid by recipient]`.

## 6. Price Discrepancies Between Catalog and Checkout
* If a customer observes a discrepancy between a product listing page and the checkout total, the discrepancy may result from regional tax calculation, currency conversion, expired promotion caching, or variant selection.
* The AI assistant must instruct the customer to refresh their cart and escalate unresolved checkout pricing discrepancies to human support (`CS-01`) with screenshots or SKU details.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 6).
* **Suggested Retrieval Keywords**: `discount`, `coupon`, `promo code`, `stacking`, `price change`, `price error`, `tax`, `VAT`, `customs duty`, `checkout price difference`.
* **Important Metadata Filters**: `document_id = "POL-02"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `POL-01`, `POL-08`, `POL-09`, `CAT-01`, `CS-01`.
* **Example Customer Questions**:
  * "Can I use two promo codes on the same order?"
  * "Are taxes included in the listed price?"
  * "Why did the price change when I went to checkout?"