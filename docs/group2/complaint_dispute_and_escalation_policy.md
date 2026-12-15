---
document_id: CS-02
title: Complaint, Dispute and Escalation Policy
group: Group 2 — Customer Service and Dispute Handling
type: Operational Policy
audience: AI Assistant, Customer Support Agents, Support Supervisors
purpose: Categorize customer complaints and disputes, define severity priorities, handle frustrated users, and enforce escalation SLAs.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Customer Experience & Risk Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION]"
applicable_product_categories: ["ALL"]
related_document_ids: ["CS-01", "POL-03", "POL-05", "POL-08", "POL-11", "AI-02", "AI-04"]
tags: ["complaints", "disputes", "escalation", "chargebacks", "de-escalation", "SLA"]
keywords: ["file a complaint", "dispute", "angry customer", "escalate to manager", "refund dispute", "delivery dispute"]
sensitivity_classification: Internal
---

# Complaint, Dispute and Escalation Policy (`CS-02`)

## 1. Complaint Categories & Priority Matrix
| Priority | Category | Examples | Target Escalation SLA |
| :--- | :--- | :--- | :--- |
| **P1 — Critical** | Safety, Legal, Fraud & Chargebacks | Product safety hazard/injury, regulatory/legal threat, formal payment chargeback (`POL-03`), suspected account takeover (`OPS-02`). | Immediate (`< [P1_SLA_MINUTES]` mins) |
| **P2 — High** | Financial & Fulfillment Disputes | Rejected refund dispute (`POL-08`), lost high-value parcel (`POL-05`), repeated failed resolution (`>= 2` prior contacts), damaged/wrong high-value item (`POL-11`). | Within `[P2_SLA_HOURS]` business hours |
| **P3 — Standard** | Service & Experience Complaints | Courier tardiness within grace period (`POL-04`), dissatisfaction with standard policy terms, minor catalog feedback. | Within `[P3_SLA_HOURS]` business hours |

## 2. Handling Angry, Dissatisfied or Repeatedly Impacted Customers
* **Tone & De-Escalation (`AI-04`)**: When a customer expresses anger, frustration, or repeated dissatisfaction, the AI assistant must:
  1. Acknowledge the frustration empathetically and neutrally without defensiveness or robotic repetition.
  2. Never argue with the customer or blame the customer.
  3. Avoid making unauthorized promises (e.g., promising an exception refund or expedited courier guarantee not supported by policy/tools).
* **Two-Strike Escalation Rule**: If an issue cannot be resolved within two conversational turns, or if the customer expresses dissatisfaction twice on the same issue, the AI assistant must offer and execute an escalation to human support (`CS-01`).

## 3. Specific Dispute Handling Procedures
* **Delivery Disputes (`POL-05`)**: When tracking shows `DELIVERED` (`OPS-01`) but the customer disputes receipt, verify the shipping address on file, advise checking household/building reception, and escalate for carrier GPS/signature investigation.
* **Payment & Chargeback Disputes (`POL-03`)**: Do not debate chargeback outcomes. Record the `orderId` and payment transaction reference and escalate immediately to Finance/Risk (`P1`).
* **Product & Refund Disputes (`POL-08`, `POL-10`, `POL-11`)**: When a customer contests a return rejection (`POL-07`) or warranty exclusion (`POL-10`), log the customer's rationale and escalate to a senior support specialist.

## 4. Human Handoff, Complaint Records & Resolution Communication
* **Structured Handoff Summary**: When escalating via a support `@Tool` (`TOOL-01`), the assistant must pass a structured summary containing: `customerId` (if authenticated), `orderId`, complaint category, priority level, actions already attempted, and relevant tool outputs—without exposing internal system prompts (`GOV-02`).
* **Resolution Communication**: Final dispute determinations are communicated in writing via the customer's registered email/ticket thread (`CS-01`) with a clear explanation of the outcome and any applicable next steps.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 4).
* **Suggested Retrieval Keywords**: `complaint`, `dispute`, `escalate`, `manager`, `supervisor`, `chargeback`, `unacceptable service`, `refund rejected`.
* **Important Metadata Filters**: `document_id = "CS-02"`, `status = "APPROVED"`, `sensitivity_classification`.
* **Related Documents**: `CS-01`, `POL-03`, `POL-05`, `POL-08`, `POL-10`, `POL-11`, `AI-02`, `AI-04`.
* **Example Customer Questions**:
  * "This is ridiculous—my refund was rejected unfairly and I want to speak to a manager!"
  * "I am going to file a chargeback with my bank if you don't fix this today."
  * "I have contacted you three times about this missing package and nobody has helped me."