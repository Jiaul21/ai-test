---
document_id: POL-04
title: Shipping and Delivery Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define shipping coverage, delivery methods, shipping charges, transit estimates, restrictions, and split-shipment rules.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Logistics & Fulfillment Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-01", "POL-05", "POL-07", "OPS-01"]
tags: ["shipping", "delivery", "transit-time", "freight", "split-shipment", "international"]
keywords: ["shipping cost", "free shipping", "delivery time", "international shipping", "remote area", "split shipment"]
sensitivity_classification: Public
---

# Shipping and Delivery Policy (`POL-04`)

## 1. Delivery Coverage, Remote Areas & International Shipping
* **Domestic Coverage**: Deliveries are fulfilled across `[SUPPORTED_DOMESTIC_REGIONS]`.
* **Remote-Area Restrictions**: Deliveries to remote, rural, or island postal codes may incur additional courier surcharges or extended transit times (`[NEEDS_BUSINESS_DECISION: Specify remote area rules]`).
* **International Delivery**: `[NEEDS_BUSINESS_DECISION: Specify whether international shipping is supported, eligible destination countries, and Incoterms (DDP/DDU)]`.
* **Shipping Restrictions**: Certain hazardous, oversized, or regulated items (e.g., lithium batteries, aerosols) cannot be shipped via air freight or to P.O. Boxes / military addresses (`[RESTRICTED_ADDRESS_TYPES]`).

## 2. Delivery Methods, Charges & Estimated Delivery Times
* **Available Tiers**: `[NEEDS_BUSINESS_DECISION: e.g., Standard Shipping, Express Shipping, Same-Day/Next-Day Local Delivery]`.
* **Shipping Charges & Free Shipping Threshold**: Exact shipping charges are calculated dynamically at checkout based on weight, dimensions, destination, and method. Orders above `[FREE_SHIPPING_THRESHOLD]` qualify for free standard shipping where applicable.
* **Estimated vs. Guaranteed Delivery**: All transit timeframes (`[STANDARD_TRANSIT_DAYS]`, `[EXPRESS_TRANSIT_DAYS]`) are **estimates** measured in business days after dispatch—**not guaranteed delivery dates**. Processing/handling time (`[HANDLING_TIME_HOURS]`) applies prior to courier handover.

## 3. Delivery Address Requirements
* Customers must provide a complete, accurate physical delivery address and valid recipient phone number at checkout (`POL-01`).
* Address changes after order submission are subject to the cutoff rules in `POL-06`.

## 4. Split Shipments
* `[NEEDS_BUSINESS_DECISION: Specify whether multi-item orders stored across different warehouses or containing pre-order/backorder items (POL-12) may be shipped in multiple parcels]`.
* If split shipments occur, separate tracking numbers are issued for each parcel without additional shipping charges to the customer unless explicitly selected at checkout.

## 5. Delayed Deliveries & Delivery Exceptions
* Deliveries may be delayed due to severe weather, customs clearance, peak holiday volume, or carrier disruptions.
* When a shipment exceeds its estimated delivery window or encounters a carrier exception, follow the tracking, investigation, and escalation procedures in `POL-05`.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 5).
* **Suggested Retrieval Keywords**: `shipping cost`, `free shipping`, `how long does delivery take`, `international shipping`, `PO box`, `split shipment`, `delayed delivery`.
* **Important Metadata Filters**: `document_id = "POL-04"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `POL-01`, `POL-05`, `POL-06`, `POL-07`, `POL-12`, `OPS-01`.
* **Example Customer Questions**:
  * "How much is shipping and how do I get free delivery?"
  * "Do you ship to P.O. boxes or internationally?"
  * "Why did my order arrive in two separate packages?"