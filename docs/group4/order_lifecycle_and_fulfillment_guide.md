---
document_id: OPS-01
title: Order Lifecycle and Fulfillment Guide
group: Group 4 — Order and Customer Operations
type: Operational Specification
audience: AI Assistant, Customer Support Agents, Backend Engineers
purpose: Define order statuses, allowed state transitions, internal vs. customer-facing status mappings, and plain-language explanations.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Fulfillment & Backend Engineering Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-01", "POL-03", "POL-04", "POL-05", "POL-06", "POL-07", "POL-08", "TOOL-01"]
tags: ["order-lifecycle", "order-status", "fulfillment", "state-machine", "operations"]
keywords: ["order status", "processing", "packed", "dispatched", "in transit", "delivered", "cancelled", "refunded"]
sensitivity_classification: Internal
---

# Order Lifecycle and Fulfillment Guide (`OPS-01`)

> **Implementation Note**: The statuses below represent the canonical reference state machine. Only statuses implemented in the store's backend order database (`[NEEDS_BUSINESS_DECISION: Confirm active backend enum values]`) will be returned by order `@Tool` calls.

## 1. Canonical Order Statuses & Customer-Facing Explanations

| Backend Status | Visibility | Meaning | Customer-Facing Explanation |
| :--- | :--- | :--- | :--- |
| `CREATED` | Internal / Customer | Order record initialized at checkout before payment/validation completes. | "Your order has been received and is awaiting initial verification." |
| `PENDING_CONFIRMATION` | Internal | Awaiting automated fraud screening, stock allocation (`CAT-02`), or manual review. | "Your order is currently being verified before we begin preparing it." |
| `PAYMENT_PENDING` | Customer | Asynchronous payment (`POL-03`) initiated but not yet settled. | "We are waiting for your payment confirmation before processing your order." |
| `PAID` | Internal / Customer | Payment captured/settled (`POL-03`). | "Your payment has been confirmed." |
| `CONFIRMED` | Customer | Order accepted (`POL-01`) and queued for warehouse fulfillment. | "Your order is confirmed and queued for warehouse preparation." |
| `PROCESSING` | Customer | Warehouse picking and quality check in progress. | "Our warehouse team is currently picking and preparing your items." |
| `PACKED` | Internal / Customer | Parcel sealed and shipping label generated; cancellation locked (`POL-06`). | "Your order has been packed and is awaiting courier pickup." |
| `READY_FOR_SHIPMENT` | Internal | Staged on outbound dock for carrier manifest handover. | "Your parcel is packed and scheduled for handover to the courier." |
| `DISPATCHED` | Customer | Physically handed over to carrier; tracking active (`POL-05`). | "Your order has been handed over to the courier and is on its way." |
| `IN_TRANSIT` | Customer | Moving through carrier sorting hubs toward destination (`POL-04`). | "Your parcel is currently in transit with the courier." |
| `OUT_FOR_DELIVERY` | Customer | Loaded onto local delivery vehicle for same-day delivery attempt. | "Your parcel is out for delivery today." |
| `DELIVERED` | Customer | Carrier recorded final delivery scan; starts return/warranty windows (`POL-07`, `POL-10`). | "Your order has been marked as delivered." |
| `COMPLETED` | Internal | Post-delivery return window closed with no open disputes. | "Your order is complete." |
| `CANCELLED` | Customer | Voided prior to dispatch (`POL-06`). | "Your order has been cancelled." |
| `FAILED` | Customer | Payment failed (`POL-03`) or order rejected prior to fulfillment. | "Your order could not be completed due to a payment or verification issue." |
| `RETURNED` | Customer | Returned parcel received by warehouse (`POL-07`). | "Your returned item has arrived at our warehouse for inspection." |
| `REFUNDED` | Customer | Full or partial refund issued (`POL-08`). | "Your refund has been processed." |

## 2. Permitted State Transitions & Operational Rules
* **Pre-Dispatch Flow**: `CREATED` $\rightarrow$ (`PAYMENT_PENDING` / `PENDING_CONFIRMATION`) $\rightarrow$ `PAID` / `CONFIRMED` $\rightarrow$ `PROCESSING` $\rightarrow$ `PACKED` $\rightarrow$ `READY_FOR_SHIPMENT` $\rightarrow$ `DISPATCHED`.
* **Transit & Completion Flow**: `DISPATCHED` $\rightarrow$ `IN_TRANSIT` $\rightarrow$ `OUT_FOR_DELIVERY` $\rightarrow$ `DELIVERED` $\rightarrow$ `COMPLETED`.
* **Exception & Reverse Flows**:
  * Cancellation (`POL-06`) is permitted only from `CREATED`, `PENDING_CONFIRMATION`, `PAYMENT_PENDING`, `PAID`, or `CONFIRMED` (unless warehouse cutoff allows `PROCESSING`).
  * `DELIVERED` $\rightarrow$ `RETURNED` $\rightarrow$ `REFUNDED` follows `POL-07` and `POL-08`.
* **Strict Terminology Boundaries**:
  * Never report an order as `DELIVERED` when its status is `DISPATCHED` or `IN_TRANSIT`.
  * Internal-only states (e.g., `READY_FOR_SHIPMENT`, `COMPLETED`) should be translated into their plain-language customer explanations above.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Keep Section 1 (Status Table) and Section 2 (Transitions) as two distinct chunks.
* **Suggested Retrieval Keywords**: `order status`, `what does processing mean`, `packed`, `dispatched`, `in transit`, `out for delivery`, `completed`.
* **Important Metadata Filters**: `document_id = "OPS-01"`, `status = "APPROVED"`.
* **Related Documents**: `POL-01`, `POL-03`, `POL-04`, `POL-05`, `POL-06`, `POL-07`, `POL-08`, `TOOL-01`.
* **Example Customer Questions**:
  * "My order says 'Processing'—what does that mean and can I still cancel it?"
  * "What is the difference between 'Dispatched' and 'Out for Delivery'?"