---
document_id: CAT-01
title: Product Information and Catalog Policy
group: Group 3 — Product and Catalog Knowledge
type: Knowledge Governance Policy
audience: AI Assistant, Knowledge Engineers, Merchandising Team
purpose: Define authoritative product catalog attributes, variant rules, approved claims, and handling of missing or inconsistent product specifications.
version: 1.0.0
status: DRAFT
owner: "[NEEDS_BUSINESS_DECISION: Merchandising & Catalog Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["CAT-02", "CAT-03", "CAT-04", "POL-02", "POL-10", "AI-03"]
tags: ["catalog", "product-specs", "variants", "SKU", "product-data"]
keywords: ["product specifications", "dimensions", "materials", "variants", "SKU", "compatibility", "manufacturer"]
sensitivity_classification: Public
---

# Product Information and Catalog Policy (`CAT-01`)

## 1. Product Identity, Variants & Core Attributes
* **Product Hierarchy**: Every catalog item is uniquely identified by a parent `productId` and specific sellable variant `skuId` (e.g., size, color, capacity, voltage/plug type).
* **Authoritative Catalog Fields**: Official product titles, descriptions, technical specifications, dimensions, weight, materials, included box contents, manufacturer name, and warranty classification (`POL-10`) come strictly from the approved product catalog database (`@Tool`) or verified catalog RAG documents (`AI-03`).

## 2. Product Images & Packaging Disclaimers
* **Visual Representation**: Product images are illustrative; minor color variations may occur due to display calibration, and packaging designs may be updated by the manufacturer without altering core product specifications.
* **Included Accessories**: Only accessories explicitly listed under "What's in the Box" / included specifications are guaranteed to ship with the item (`POL-11`).

## 3. Approved Product Claims & Limitations
* **Strict Factuality**: The AI assistant may state only product features, certifications, water-resistance ratings, or performance capabilities explicitly documented in the official catalog record.
* **Prohibited Claims**: The assistant **must never invent** technical specs, medical/health benefits (`AI-02`), safety certifications, or compatibility guarantees not present in the catalog data.

## 4. Handling Missing or Inconsistent Catalog Information
* **Missing Specifications**: If a customer asks about a specification not recorded in the catalog (e.g., exact internal lining material or third-party accessory fit), the assistant must state clearly that the specific detail is not listed in the product specifications rather than guessing.
* **Data Conflict Resolution**: If static RAG catalog text conflicts with live catalog `@Tool` attributes (e.g., updated model dimensions or price), live `@Tool` data takes precedence (`AI-03`), and the discrepancy should be flagged for catalog re-indexing (`GOV-04`).

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 4). For product catalog ingestion, chunk per `productId` with variant tables kept intact.
* **Suggested Retrieval Keywords**: `specifications`, `dimensions`, `material`, `what's in the box`, `variants`, `colors`, `sizes`, `model number`.
* **Important Metadata Filters**: `document_id = "CAT-01"`, `status = "APPROVED"`, `applicable_product_categories`.
* **Related Documents**: `CAT-02`, `CAT-03`, `CAT-04`, `POL-02`, `POL-10`, `AI-03`.
* **Example Customer Questions**:
  * "What are the exact dimensions and weight of this backpack?"
  * "Does this camera come with a memory card and battery in the box?"
  * "What colors and sizes are available for this jacket?"