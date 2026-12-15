---
document_id: POL-08
title: Refund Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define refund eligibility, full vs. partial calculation rules, refund methods (including COD), processing timelines, and failed refund handling.
version: 1.0.0
status: NEEDS_LEGAL_REVIEW
owner: "[NEEDS_BUSINESS_DECISION: Finance & Customer Service Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION: REQUIRES_LEGAL_REVIEW]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-02", "POL-03", "POL-06", "POL-07", "POL-11", "CS-02"]
tags: ["refunds", "reimbursement", "COD-refund", "partial-refund", "payment-delay"]
keywords: ["refund policy", "when will I get my refund", "partial refund", "cash on delivery refund", "refund status"]
sensitivity_classification: Public
---

# Refund Policy (`POL-08`)

## 1. Refund Eligibility & Approval
A refund is issued only after one of the following verified events occurs:
1. Pre-dispatch cancellation of a paid order (`POL-06`).
2. Physical receipt and warehouse inspection approval of a returned item (`POL-07`).
3. Verified confirmation of a lost parcel (`POL-05`) or an unresolvable damaged, defective, wrong, or missing item (`POL-11`).
4. Pre-dispatch order cancellation due to a pricing error (`POL-02`) or stockout (`CAT-02`).

## 2. Full vs. Partial Refunds & Refund Calculation
* **Net Paid Basis**: Refunds are calculated based on the actual net price paid by the customer after discounts, promo codes, and loyalty points (`POL-02`).
* **Original Shipping Charges (`REQUIRES_LEGAL_REVIEW`)**:
  * For full cancellations prior to dispatch (`POL-06`) or returns due to store error/defect (`POL-11`), original standard shipping fees are refunded in full.
  * For change-of-mind returns (`POL-07`), original shipping charges and return label fees are `[NEEDS_BUSINESS_DECISION: Non-refundable / Refunded per statutory cooling-off rules]`.
* **Partial Refunds**: Issued when only part of a multi-item order is returned, or where permitted by law when an item is returned with diminished value due to missing accessories or packaging (`POL-07`).
* **Coupons & Vouchers**: One-time promotional coupon codes used on a refunded order are `[NEEDS_BUSINESS_DECISION: Not reissued / Reissued upon full order refund]`.

## 3. Refund Methods & Cash-on-Delivery (COD) Refunds
* **Original Payment Method**: Online payments (`POL-03`) are refunded strictly back to the original card, wallet, or bank account used at checkout. Refunds cannot be redirected to a different person's card or account.
* **Cash-on-Delivery (COD) Refunds**: If COD is supported (`POL-03`), refunds for returned COD orders are issued via `[NEEDS_BUSINESS_DECISION: Store credit wallet / Electronic bank transfer to verified customer bank account]`. Customer bank details must never be collected in unencrypted chat if a dedicated secure refund portal exists (`GOV-01`).

## 4. Refund Processing Time & Payment-Provider Delays
* **Internal Approval & Initiation**: Once a return passes inspection (`POL-07`) or a cancellation is confirmed (`POL-06`), the store initiates the refund within `[REFUND_INITIATION_DAYS]` business days.
* **Bank / Card Issuer Posting Time**: After initiation, funds typically appear on the customer's statement within `[BANK_POSTING_DAYS]` business days depending on the payment provider.
* **Payment-Provider Delays**: Delays occurring after the store generates a bank/gateway refund reference number (ARN) are controlled by the receiving financial institution.

## 5. Failed Refunds & Refund Status Inquiries
* **Status Inquiries**: The AI assistant must check live refund status via the authenticated refund/order `@Tool` (`TOOL-01`) rather than quoting static timelines alone.
* **Failed Refunds**: If a refund fails due to an expired/closed bank account or gateway rejection, the customer is notified to provide valid alternative payout verification through authenticated support (`CS-01` / `CS-02`).

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 5).
* **Suggested Retrieval Keywords**: `refund policy`, `how long does a refund take`, `partial refund`, `shipping fee refund`, `COD refund`, `refund not received`, `ARN`.
* **Important Metadata Filters**: `document_id = "POL-08"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `POL-02`, `POL-03`, `POL-06`, `POL-07`, `POL-11`, `CS-01`, `CS-02`.
* **Example Customer Questions**:
  * "How long does it take to get my money back after returning an item?"
  * "I paid with Cash on Delivery—how will I receive my refund?"
  * "Why was my refund less than the full item price?"