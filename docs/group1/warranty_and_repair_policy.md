---
document_id: POL-10
title: Warranty and Repair Policy
group: Group 1 — Store Policies and Purchase Rules
type: Store Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define store and manufacturer warranty coverage, durations, exclusions, claim workflows, and repair/replacement rules.
version: 1.0.0
status: NEEDS_LEGAL_REVIEW
owner: "[NEEDS_BUSINESS_DECISION: After-Sales & Quality Assurance Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION: REQUIRES_LEGAL_REVIEW]"
applicable_product_categories: ["ALL"]
related_document_ids: ["POL-07", "POL-08", "POL-11", "CAT-01", "CS-02"]
tags: ["warranty", "repair", "guarantee", "defects", "after-sales"]
keywords: ["warranty policy", "warranty period", "repair", "manufacturer warranty", "broken product", "warranty claim"]
sensitivity_classification: Public
---

# Warranty and Repair Policy (`POL-10`)

## 1. Warranty Coverage, Duration & Start Date (`REQUIRES_LEGAL_REVIEW`)
* **Scope**: Covers manufacturing defects in materials and workmanship under normal intended consumer use.
* **Warranty Duration**: Standard store warranty duration is `[WARRANTY_PERIOD_MONTHS]` unless a specific product listing (`CAT-01`) states a longer or shorter manufacturer warranty.
* **Start Date**: Warranty coverage begins on the verified **date of delivery** (`DELIVERED` status in `OPS-01`) or invoice date (`[NEEDS_BUSINESS_DECISION]`).
* **Statutory Consumer Rights**: Commercial warranties are provided in addition to—and do not limit—mandatory statutory legal guarantees for non-conforming goods under `[JURISDICTION]` consumer law.

## 2. Manufacturer vs. Seller Warranty
* **Manufacturer Warranty**: For branded electronics, appliances, and third-party goods carrying direct manufacturer warranties (`CAT-01`), claims may be serviced directly by authorized manufacturer service centers or facilitated by the store (`[NEEDS_BUSINESS_DECISION]`).
* **Seller / Store Warranty**: For private-label or store-warranted items, claims are handled directly by the store's after-sales team (`CS-01`).

## 3. Warranty Exclusions
Warranty coverage does **not** apply to:
* Accidental damage, drops, physical impact, liquid/water ingress, or fire damage.
* Misuse, neglect, unauthorized modifications, improper voltage/power supply, or repairs performed by unauthorized third parties.
* Normal wear and tear, consumable parts (e.g., batteries, filters, blades, straps) beyond their expected service life, or cosmetic scratches that do not impair functionality.
* Products with altered, removed, or illegible serial numbers.

## 4. Proof of Purchase, Claims & Repair/Replacement Conditions
* **Proof of Purchase**: Customers must provide their valid `orderId` or original purchase invoice (`OPS-02`) and product serial number (if applicable).
* **Claim Submission**: Customers submit warranty claims through `CS-01` with a clear description of the fault and supporting photo/video evidence.
* **Resolution Hierarchy**: For validated warranty claims, the store or authorized service partner will, at its discretion and subject to applicable consumer law:
  1. Repair the defective product at no charge (`[REPAIR_TURNAROUND_DAYS]`);
  2. Replace the item with an identical or equivalent model (`CAT-02`); or
  3. Issue a full or partial refund (`POL-08`) if repair or replacement is impossible or disproportionate.
* **Warranty Disputes**: Disputed technical assessments or out-of-warranty repair quotes are escalated under `CS-02`.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 4).
* **Suggested Retrieval Keywords**: `warranty`, `how long is warranty`, `broken after a few months`, `repair`, `manufacturer warranty`, `warranty claim`, `water damage`.
* **Important Metadata Filters**: `document_id = "POL-10"`, `status = "APPROVED"`, `applicable_jurisdiction`, `applicable_product_categories`.
* **Related Documents**: `POL-07`, `POL-08`, `POL-11`, `CAT-01`, `CS-01`, `CS-02`.
* **Example Customer Questions**:
  * "Does this product come with a warranty and how long does it last?"
  * "My device stopped working after 4 months—how do I get it repaired?"
  * "Does the warranty cover accidental screen damage?"