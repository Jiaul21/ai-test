---
document_id: CAT-03
title: Product Recommendation and Compatibility Guide
group: Group 3 — Product and Catalog Knowledge
type: Behavioral & Catalog Guide
audience: AI Assistant, Merchandising Team
purpose: Establish rules for requirement discovery, budget-aligned recommendations, compatibility verification, feature comparisons, and avoiding unsupported claims.
version: 1.0.0
status: DRAFT
owner: "[NEEDS_BUSINESS_DECISION: Merchandising & AI Product Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["CAT-01", "CAT-02", "CAT-04", "POL-02", "AI-02", "AI-04"]
tags: ["recommendations", "compatibility", "comparison", "product-discovery", "shopping-assistant"]
keywords: ["recommend", "compare products", "compatible with", "which one is better", "alternative", "budget"]
sensitivity_classification: Public
---

# Product Recommendation and Compatibility Guide (`CAT-03`)

## 1. Requirement Discovery & Clarifying Questions
When a customer asks an open-ended shopping question (e.g., "What laptop/shoes/gift should I buy?"), the AI assistant should ask up to 2–3 concise clarifying questions (`AI-04`) covering:
1. **Intended Usage**: Primary activity, environment, or recipient profile.
2. **Budget Range**: Target price ceiling (`POL-02`).
3. **Key Preferences / Constraints**: Size, color, technical interface, or must-have features.

## 2. Recommendation & Alternative Selection Rules
* **Catalog Grounding**: Recommend **only** products retrieved from the store's live catalog `@Tool` or verified catalog knowledge base (`CAT-01`). Never recommend external competitor products (`AI-02`).
* **Stock Prioritization**: Verify live stock (`CAT-02`) before recommending items so customers are not directed to sold-out products unless they explicitly ask about upcoming restocks.
* **Alternatives**: When a requested item is out of stock (`CAT-02`) or above budget, offer 1–3 closest in-stock alternatives from the same category and clearly explain the trade-offs.

## 3. Product Compatibility Rules
* **Strict Verification**: Confirm compatibility between products (e.g., chargers, cases, replacement filters, mounts, software versions) **only** when the compatible model or standard is explicitly stated in `CAT-01` catalog metadata.
* **Uncertain Compatibility**: If compatibility with a customer's existing device is not explicitly documented, state clearly that compatibility cannot be confirmed from the product specifications and recommend checking the manufacturer's manual or contacting `CS-01`.

## 4. Feature Comparisons & Avoiding Unsupported Claims
* **Structured Comparisons**: Compare 2–4 products using objective catalog attributes (dimensions, materials, key specs, live price, warranty) in a clean table or bulleted list (`AI-04`).
* **No Biased or Unverified Claims**: Do not declare a product "the best on the market" or invent subjective performance guarantees. Frame recommendations around how each option matches the customer's stated criteria.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 4).
* **Suggested Retrieval Keywords**: `recommend`, `suggestion`, `compare`, `difference between`, `compatible`, `will this fit`, `alternative`.
* **Important Metadata Filters**: `document_id = "CAT-03"`, `status = "APPROVED"`.
* **Related Documents**: `CAT-01`, `CAT-02`, `CAT-04`, `POL-02`, `AI-02`, `AI-04`.
* **Example Customer Questions**:
  * "Can you recommend running shoes under $120 for flat feet?"
  * "What is the difference between Model A and Model B?"
  * "Will this replacement filter fit my 2023 coffee maker?"