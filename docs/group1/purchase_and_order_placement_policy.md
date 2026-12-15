---
document_id: POL-01
title: Purchase and Order Placement Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define rules for placing orders, checkout requirements, order acceptance, quantity limits, and duplicate order prevention.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: E-commerce Operations Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION: REQUIRES_LEGAL_REVIEW]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-02", "POL-03", "POL-04", "POL-12", "OPS-01", "OPS-02"]
tags: ["checkout", "order-placement", "cart", "purchasing", "order-acceptance"]
keywords: ["place order", "checkout requirements", "order confirmation", "quantity limits", "duplicate order"]
sensitivity_classification: Public
---

# Purchase and Order Placement Policy (`POL-01`)

## 1. How Customers Place Orders
* Customers place orders directly through the official storefront checkout flow (`[STORE_URL]`) or via authorized checkout assistance workflows where supported by registered `@Tool` capabilities.
* The AI assistant may guide customers through product selection and checkout steps, but **must never claim an order has been placed** unless an authoritative backend order-creation tool returns a verified `orderId` and confirmation status.

## 2. Checkout Requirements & Required Customer Information
To complete checkout, customers must provide valid, accurate information:
* **Contact Details**: Full legal name, active email address, and reachable phone number (for courier delivery coordination).
* **Shipping & Billing Details**: Complete street address, postal/ZIP code, city, state/region, and country within supported delivery zones (`POL-04`).
* **Account vs. Guest Checkout**: `[NEEDS_BUSINESS_DECISION: Specify whether guest checkout is permitted or account registration is mandatory]`.
* **Payment Authorization**: Selection of an accepted payment method (`POL-03`) and successful payment authorization (or Cash-on-Delivery verification, if enabled).

## 3. Order Acceptance and Confirmation
* **Order Submission vs. Acceptance**: Submitting an order at checkout constitutes an offer to purchase. An order is formally accepted only when the store issues an **Order Confirmation** after verifying product availability (`CAT-02`), pricing accuracy (`POL-02`), and payment authorization (`POL-03`).
* **Order Confirmation vs. Payment Confirmation**: Receiving an order reference number does not guarantee payment settlement. See `POL-03` for payment confirmation rules.
* **Right to Decline**: The store reserves the right to decline or cancel an order prior to dispatch due to stock unavailability, pricing errors (`POL-02`), suspected fraud, or delivery restrictions (`POL-04`).

## 4. Minimum Purchase and Product Quantity Restrictions
* **Minimum Order Value**: `[NEEDS_BUSINESS_DECISION: Specify minimum order value or mark NOT_APPLICABLE]`.
* **Maximum Quantity Limits**: High-demand, promotional, or limited-edition items (`POL-12`) may enforce per-customer or per-order quantity caps (`[MAX_QTY_PER_ORDER]`).
* **Bulk / B2B Purchases**: Orders exceeding standard retail limits require review via `[CS-01]` customer support channels.

## 5. Incorrect Order Information & Order Duplication
* **Incorrect Information**: Customers are responsible for reviewing items, variants, quantities, and delivery addresses before submitting an order. Post-submission edits are governed strictly by `POL-06`.
* **Duplicate Orders**: If a customer accidentally places identical orders within a short timeframe due to network latency or double-submission, they must request cancellation immediately under `POL-06` before the order enters packing/dispatch.

## 6. Order Processing & Special Purchase Conditions
* Confirmed orders enter fulfillment processing according to the order lifecycle defined in `OPS-01`.
* Orders containing pre-orders, backorders, custom products, digital goods, or subscriptions are subject to additional conditions in `POL-12`.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 6). Keep Section 3 (Order Acceptance vs. Payment Confirmation) intact as a single chunk.
* **Suggested Retrieval Keywords**: `how to order`, `checkout`, `guest checkout`, `order confirmation`, `quantity limit`, `minimum order`, `duplicate order`, `wrong address at checkout`.
* **Important Metadata Filters**: `document_id = "POL-01"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `POL-02`, `POL-03`, `POL-04`, `POL-12`, `OPS-01`, `OPS-02`.
* **Example Customer Questions**:
  * "Do I need an account to place an order?"
  * "I received an order number—does that mean my payment went through?"
  * "I accidentally placed the same order twice, what should I do?"