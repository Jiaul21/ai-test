---
document_id: POL-05
title: Order Tracking and Failed Delivery Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define order tracking availability, delivery attempts, failed deliveries, incorrect addresses, and lost parcel investigations.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Logistics & Customer Support Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-04", "POL-06", "POL-08", "POL-11", "CS-02", "OPS-01"]
tags: ["tracking", "courier", "failed-delivery", "lost-parcel", "undeliverable"]
keywords: ["track order", "tracking number", "delivery attempt", "failed delivery", "lost package", "marked delivered not received"]
sensitivity_classification: Public
---

# Order Tracking and Failed Delivery Policy (`POL-05`)

## 1. Tracking Availability, Statuses & Courier Information
* **Availability**: Once an order transitions to `DISPATCHED` (`OPS-01`), a courier name and tracking identifier are assigned and accessible via the customer's account or authenticated order-tracking `@Tool`.
* **Tracking Lag**: Courier tracking events may take up to `[TRACKING_ACTIVATION_HOURS]` after dispatch to display initial scan activity.
* **Authoritative Status**: The AI assistant must retrieve live tracking data via the order/delivery `@Tool` rather than guessing transit progress.

## 2. Delivery Attempts, Failed Delivery & Undeliverable Shipments
* **Delivery Attempts**: Couriers typically perform up to `[MAX_DELIVERY_ATTEMPTS]` delivery attempts or hold the parcel at a local pickup point for `[HOLD_DAYS]` days.
* **Incorrect or Incomplete Addresses**: If a delivery fails due to an incorrect or incomplete address supplied by the customer, re-delivery or re-shipment after return-to-sender may incur a re-shipping fee (`[NEEDS_BUSINESS_DECISION: Specify re-shipping fee policy]`).
* **Undeliverable / Return-to-Sender (RTS)**: Parcels refused by the recipient or unclaimed after final delivery attempts are returned to the warehouse. Once received and inspected, refunds are processed under `POL-08` (excluding original non-refundable shipping fees where permitted by law).

## 3. Lost, Stalled or "Delivered but Not Received" Parcels
* **Stalled Transit**: If tracking shows no movement for `[STALLED_TRANSIT_DAYS]` consecutive business days past the estimated delivery date (`POL-04`), the store opens a carrier trace investigation.
* **Marked Delivered but Not Received**: Customers must check with household members, neighbors, building reception, and safe-drop locations first, then report non-receipt within `[NON_RECEIPT_REPORT_DAYS]` days of the courier's delivery scan.
* **Resolution**: Following carrier investigation (`[CARRIER_INVESTIGATION_DAYS]`), confirmed lost parcels are resolved via replacement shipment (`CAT-02`) or full refund (`POL-08`).

## 4. Customer Communication & Escalation
* For lost parcels, repeated failed deliveries, or disputed delivery scans, the AI assistant must collect the verified `orderId`, confirm the delivery address on file, and escalate to human support (`CS-01` / `CS-02`).

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 4).
* **Suggested Retrieval Keywords**: `track my order`, `tracking not updating`, `missed delivery`, `delivery failed`, `return to sender`, `lost package`, `delivered but not received`.
* **Important Metadata Filters**: `document_id = "POL-05"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `POL-04`, `POL-06`, `POL-08`, `POL-11`, `CS-02`, `OPS-01`.
* **Example Customer Questions**:
  * "Where is my order? The tracking hasn't moved in 4 days."
  * "I missed the courier delivery—will they try again?"
  * "Tracking says delivered, but I never received my package."