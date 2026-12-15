---
document_id: CAT-02
title: Stock and Availability Policy
group: Group 3 — Product and Catalog Knowledge
type: Knowledge Governance Policy
audience: Customers, AI Assistant, Inventory Operations
purpose: Govern real-time inventory checks, stock statuses, cart reservations, synchronization delays, and availability claims.
version: 1.0.0
status: DRAFT
owner: "[NEEDS_BUSINESS_DECISION: Inventory & Supply Chain Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["CAT-01", "POL-01", "POL-09", "POL-12", "AI-03", "TOOL-01"]
tags: ["inventory", "stock", "availability", "out-of-stock", "backorder", "reservation"]
keywords: ["in stock", "out of stock", "low stock", "restock date", "reserve item", "available quantity"]
sensitivity_classification: Public
---

# Stock and Availability Policy (`CAT-02`)

## 1. Real-Time Availability & Source Authority
* **Live Query Mandate**: Stock availability is dynamic. The AI assistant **must always query the live inventory/product `@Tool`** before confirming whether a specific SKU variant is in stock. Static RAG documents must never be used to answer stock availability questions (`AI-03`).

## 2. Stock Status Definitions
* **In Stock**: Available in fulfillment inventory for immediate order processing (`OPS-01`).
* **Low Stock**: Available inventory is at or below `[LOW_STOCK_THRESHOLD]` units. The assistant may note limited availability without fabricating exact warehouse counts unless exposed by the tool.
* **Out of Stock**: Zero sellable units currently available. Unless backorders or pre-orders are explicitly enabled for that SKU (`POL-12`), the item cannot be ordered.
* **Backorder / Pre-Order**: Temporarily out of stock or pre-release, eligible for order placement with an estimated restock/release window (`POL-12`).

## 3. Stock Reservations vs. Cart Placement
* **Terminology Rule**: **Product availability** (unit exists in inventory) must not be confused with **product reservation** (unit locked for a specific buyer).
* **Cart Behavior**: `[NEEDS_BUSINESS_DECISION: Adding an item to a shopping cart does NOT reserve inventory until checkout payment/order confirmation is completed (POL-01) / Cart reserves stock for X minutes]`.

## 4. Inventory Synchronization & Stock Discrepancies
* **Sync Latency**: During high-traffic promotional events (`POL-02`), brief synchronization delays between storefront display and warehouse stock may occur.
* **Post-Order Stockout**: If an item becomes unavailable after order submission but before dispatch (`POL-01`), the customer is notified immediately and offered a full refund (`POL-08`) or alternative item selection (`CAT-03`).
* **Restock Dates**: The assistant must never invent restock dates; share an estimated restock date only if explicitly returned by the inventory tool.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 4).
* **Suggested Retrieval Keywords**: `in stock`, `out of stock`, `availability`, `when will it be back in stock`, `reserve in cart`, `low stock`.
* **Important Metadata Filters**: `document_id = "CAT-02"`, `status = "APPROVED"`.
* **Related Documents**: `CAT-01`, `CAT-03`, `POL-01`, `POL-09`, `POL-12`, `AI-03`, `TOOL-01`.
* **Example Customer Questions**:
  * "Is the large black version of this hoodie currently in stock?"
  * "If I leave this in my cart overnight, is it reserved for me?"
  * "When will this sold-out item be restocked?"