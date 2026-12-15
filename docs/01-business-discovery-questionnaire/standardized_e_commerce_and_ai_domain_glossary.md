---
document_id: GOV-GLOS-05
title: Standardized E-Commerce and AI Domain Glossary
group: Knowledge Reference
type: Controlled Vocabulary
audience: AI Assistant (via RAG), Developers, Policy Writers, Support Agents
purpose: Enforce strict, unambiguous terminology across all 41 documents and prevent the AI assistant from conflating distinct operational concepts.
version: 1.0.0
status: APPROVED
owner: AI Architecture & Operations Lead
approval_status: APPROVED
effective_date: "2026-12-15"
last_reviewed_date: "2026-12-15"
next_review_date: "2027-06-15"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["AI-00", "AI-03", "POL-01", "POL-06", "POL-07", "POL-08", "OPS-01"]
tags: ["glossary", "terminology", "definitions", "consistency", "rag"]
keywords: ["return vs refund", "cancellation vs return", "dispatched vs delivered", "stock vs reservation"]
sensitivity_classification: Public
---

# Standardized E-Commerce and AI Domain Glossary

## 1. Critical Distinctions (Mandatory Guardrails)
The AI assistant and all policy documents must never conflate the following paired terms:

| Term A | Term B | Mandatory Operational Distinction |
| :--- | :--- | :--- |
| **Order Confirmation** | **Payment Confirmation** | **Order Confirmation** acknowledges receipt of an order request (`CREATED`/`CONFIRMED`); **Payment Confirmation** verifies funds were authorized or captured (`PAID`). An order may be confirmed before payment settles (e.g., COD or pending bank transfer). |
| **Cancellation** | **Return** | **Cancellation** voids an order *before* physical dispatch/fulfillment cutoff (`POL-06`). **Return** is the physical sending back of goods *after* they have been dispatched or delivered (`POL-07`). |
| **Return** | **Refund** | **Return** is the physical logistics process of sending an item back to the warehouse (`POL-07`). **Refund** is the financial reversal of funds back to the customer (`POL-08`), which typically occurs *after* a return is inspected or a pre-dispatch cancellation is finalized. |
| **Dispatched** | **Delivered** | **Dispatched** means the parcel has left the merchant's warehouse and been handed over to the carrier (`DISPATCHED`). **Delivered** means the carrier has completed physical drop-off at the destination address (`DELIVERED`). |
| **Estimated Delivery Time** | **Guaranteed Delivery Time** | **Estimated Delivery Time** is a non-binding transit projection calculated by carrier averages (`POL-04`). Unless explicitly sold as a binding SLA tier, estimates must never be stated as guarantees. |
| **Product Availability** | **Product Reservation** | **Product Availability** indicates current sellable stock in the catalog (`CAT-02`). Viewing an item or adding it to a cart does **not** create a **Product Reservation** unless explicitly locked by checkout reservation logic. |
| **Tool Result** | **Policy Statement** | A **Tool Result** is live, dynamic transactional data retrieved from a backend service (e.g., "Order #123 is currently `PACKED`"). A **Policy Statement** is an approved static business rule from RAG (e.g., "Orders cannot be cancelled once `DISPATCHED`"). |
| **Conversation Memory** | **Authoritative Record** | **Conversation Memory** is transient session context used for continuity (`MEM-01`). It is **never** an **Authoritative Record** of customer identity, order ownership, or account state. |

---

## 2. Alphabetical Domain Glossary

### A – D
* **Approved Policy**: A governance-controlled document with `status = APPROVED` and a valid `effective_date`, authorized for ingestion into the RAG vector store (`GOV-04`).
* **Authentication**: Cryptographic verification of a user's identity via backend security controls (e.g., Spring Security session/JWT), independent of claims typed in chat (`OPS-02`).
* **Authorization**: Backend verification that an authenticated customer has permission to read or mutate a specific resource (e.g., verifying `customerId` owns `orderId`) (`TOOL-02`).
* **Backorder**: An order placed for an item temporarily out of stock, scheduled to ship once replenishment arrives (`POL-12`, `CAT-02`).
* **Chargeback / Payment Dispute**: A formal reversal request initiated by a customer through their card issuer or payment provider rather than through the store's refund workflow (`POL-03`, `CS-02`).
* **Confirmation Gate**: A mandatory interactive step where the AI summarizes a consequential write action (e.g., cancelling an order) and requires explicit user confirmation before invoking the mutating `@Tool` (`TOOL-02`).
* **Context Window**: The maximum token capacity an LLM can process in a single request, encompassing system instructions, retrieved RAG chunks, tool schemas, conversation history, and the current user prompt (`MEM-01`).

### E – P
* **Escalation / Human Handoff**: Structured transfer of a conversation—along with session context and case metadata—from the AI assistant to a human customer support agent (`CS-01`, `CS-02`).
* **Exchange**: Replacement of a purchased item with a variant (e.g., different size or color) or replacement unit under `POL-09`, distinct from a standalone return-for-refund.
* **Idempotency**: The property ensuring that executing the same write `@Tool` call multiple times with the same idempotency key (e.g., due to network retry or double-click) produces the same single state change without duplicate orders or refunds (`TOOL-02`).
* **Indirect Prompt Injection**: Malicious instructions embedded inside external data sources—such as product descriptions, customer reviews, RAG documents, or tool outputs—designed to hijack the LLM's behavior (`GOV-02`).
* **Metadata Filter**: Structured key-value predicates (e.g., `status == 'APPROVED'`, `jurisdiction == 'US'`) applied during vector similarity search in `pgvector` to prevent retrieving outdated or inapplicable documents (`AI-03`).
* **Pre-Order**: An order placed for a new product prior to its official commercial release date (`POL-12`).

### R – Z
* **RAG (Retrieval-Augmented Generation)**: An architectural pattern in Spring AI (`QuestionAnswerAdvisor`) that retrieves relevant chunks from a vector database to ground LLM responses in verified store knowledge (`AI-03`).
* **Return Merchandise Authorization (RMA)**: A unique tracking reference issued when a return or exchange request is approved, used to identify incoming parcels at the warehouse (`POL-07`).
* **Source-of-Truth Hierarchy**: The strict precedence order governing which information source wins when data overlaps or conflicts: (1) Live Backend `@Tool` Data, (2) Approved Policy RAG Docs, (3) Approved Catalog Data, (4) Conversation Memory, (5) General LLM Knowledge (`AI-03`).
* **Split Shipment**: Fulfillment of a single customer order across two or more separate parcels and tracking numbers due to warehouse location, item size, or stock availability (`POL-04`).
* **Tool (`@Tool`)**: A Java method exposed to the Spring AI `ChatClient` with structured parameter descriptions, allowing the LLM to request live data reads or validated backend operations (`TOOL-01`).