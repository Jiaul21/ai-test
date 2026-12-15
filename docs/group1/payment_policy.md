---
document_id: POL-03
title: Payment Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define accepted payment methods, authorization lifecycle, failed/duplicate payment handling, security boundaries, and refund destinations.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Finance & Payments Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION: REQUIRES_LEGAL_REVIEW]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-01", "POL-06", "POL-08", "CS-02", "GOV-01"]
tags: ["payment", "checkout", "COD", "failed-payment", "chargeback", "PCI-DSS"]
keywords: ["payment methods", "cash on delivery", "failed payment", "pending payment", "duplicate charge", "refund method"]
sensitivity_classification: Public
---

# Payment Policy (`POL-03`)

## 1. Accepted Payment Methods
* **Online Payments**: `[NEEDS_BUSINESS_DECISION: List approved methods, e.g., Credit/Debit Cards (Visa, Mastercard), Digital Wallets, Bank Transfers, BNPL]`.
* **Cash on Delivery (COD)**: `[NEEDS_BUSINESS_DECISION: Specify whether COD is supported, eligible regions, maximum COD order cap, and any COD handling fee]`.
* **Unsupported Methods**: The store does not accept cash by mail, personal checks, or payment details shared directly inside the AI chat window.

## 2. Payment Authorization and Confirmation
* **Authorization**: For online payments, funds may be authorized at checkout and captured upon order confirmation or dispatch (`OPS-01`).
* **Payment Confirmation**: An order is considered **Paid** only when the payment gateway returns a verified settlement confirmation to the backend order service.

## 3. Failed, Pending and Duplicate Payments
* **Failed Payments**: If a payment is declined or fails due to bank rejection, insufficient funds, or 3D-Secure timeout, the order will not enter fulfillment (`OPS-01`). Customers should verify card details or try an alternative payment method.
* **Pending Payments**: Asynchronous payment methods (e.g., bank transfers) remain in `PAYMENT_PENDING` status until funds clear within `[PENDING_PAYMENT_EXPIRY_HOURS]`, after which unpaid orders are automatically cancelled.
* **Duplicate Payments**: If a customer is charged multiple times for a single order due to a payment gateway retry or timeout, verified duplicate charges are refunded in full to the original payment method under `POL-08`.

## 4. Payment-Provider Failures & Payment Disputes
* **Gateway Outages**: During third-party payment provider outages (`GOV-03`), the AI assistant must not advise customers to repeatedly submit payment attempts if charges appear pending; instead, direct them to verify bank statements and contact `CS-01`.
* **Payment Disputes / Chargebacks**: If a customer initiates a formal payment dispute or chargeback with their card issuer, the order enters dispute review (`CS-02`) and must be escalated immediately to human support/finance.

## 5. Payment Security & PCI Compliance (`REQUIRES_LEGAL_REVIEW`)
* **Strict Prohibition on Card Data in Chat**: Customers must **never** enter full credit/debit card numbers, CVV/CVC security codes, PINs, or banking passwords into the AI chat interface.
* If a customer posts payment card credentials in chat, the AI assistant must immediately warn the user not to share card details in chat and avoid repeating the sensitive numbers in its response (`GOV-01`).

## 6. Refund Destinations
* Approved refunds (`POL-08`) are returned exclusively to the **original payment method** used for the transaction.
* For Cash-on-Delivery (COD) orders (if supported), refunds are processed via `[NEEDS_BUSINESS_DECISION: Store credit / Verified customer bank transfer]` after identity verification (`OPS-02`).

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 6).
* **Suggested Retrieval Keywords**: `payment methods`, `cash on delivery`, `COD`, `payment failed`, `charged twice`, `duplicate payment`, `chargeback`, `card security`, `refund destination`.
* **Important Metadata Filters**: `document_id = "POL-03"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `POL-01`, `POL-06`, `POL-08`, `CS-02`, `GOV-01`, `GOV-03`.
* **Example Customer Questions**:
  * "Do you offer Cash on Delivery?"
  * "My card was charged twice for the same order—how do I get my money back?"
  * "My payment failed but the order still shows up in my account."