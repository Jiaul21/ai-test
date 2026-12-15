---
document_id: GOV-REG-02
title: Assumptions and Unresolved Business Decisions Register
group: Governance & Intake
type: Governance Register
audience: Product Owners, Legal Counsel, Engineering Leads
purpose: Track all missing business decisions, legal review gates, and baseline architectural assumptions across the documentation set.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Product & Legal Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION]"
applicable_product_categories: ["ALL"]
related_document_ids: ["GOV-DISC-01", "AI-00", "GOV-04"]
tags: ["decisions", "assumptions", "legal-review", "placeholders", "governance"]
keywords: ["NEEDS_BUSINESS_DECISION", "REQUIRES_LEGAL_REVIEW", "architectural assumptions", "policy register"]
sensitivity_classification: Internal
---

# Assumptions and Unresolved Business Decisions Register

## 1. Governance Rule
No placeholder in this register may be treated as an active store policy until explicitly approved by the designated business owner or legal counsel. In production, the AI assistant must never invent numeric timelines, fees, or legal rights where a decision remains unresolved.

---

## 2. Unresolved Business Decisions (`NEEDS_BUSINESS_DECISION`)

| Decision ID | Target Document(s) | Placeholder / Missing Rule | Impact on AI Assistant Behavior | Required Approver |
| :--- | :--- | :--- | :--- | :--- |
| **DEC-01** | `AI-00`, `POL-01`, `CS-01` | Store brand name, legal entity name, and primary contact channels/hours | AI cannot provide verified contact emails/phone numbers or state operating hours until populated. | Store Owner / Ops Lead |
| **DEC-02** | `POL-01`, `POL-02` | Minimum/maximum order quantities, tax-inclusive vs. tax-exclusive display, and coupon stacking rules | AI must defer to live cart/checkout tool calculations rather than estimating totals or promo eligibility. | E-commerce Manager |
| **DEC-03** | `POL-03`, `POL-08` | Accepted payment methods, Cash-on-Delivery (COD) availability, and COD refund mechanism | AI must list only configured payment methods and escalate COD refund method questions if undefined. | Finance / Payments Lead |
| **DEC-04** | `POL-04`, `POL-05` | Delivery zones, shipping fee tiers, free-shipping threshold, and transit time estimates | AI must state that delivery estimates depend on checkout/courier calculation and are not guaranteed. | Logistics / Fulfillment Lead |
| **DEC-05** | `POL-06`, `OPS-01` | Exact order status cutoff point after which cancellation or address modification is blocked | AI must check live order status via tool and refuse self-service cancellation once past the configured cutoff. | Fulfillment Operations |
| **DEC-06** | `POL-07`, `POL-08`, `POL-09` | Return window (`[RETURN_WINDOW_DAYS]`), exchange window (`[EXCHANGE_WINDOW_DAYS]`), return shipping payer, and refund processing SLA (`[REFUND_SLA_DAYS]`) | AI must cite placeholders or escalate return/refund timeline questions until approved values are ingested. | Customer Service & Finance |
| **DEC-07** | `POL-10`, `POL-11` | Store warranty duration (`[WARRANTY_PERIOD]`), damaged/missing item reporting window (`[DAMAGE_REPORT_HOURS]`), and photo/video evidence rules | AI must collect order details and route claims according to configured thresholds. | After-Sales / QA Lead |
| **DEC-08** | `POL-12` | Applicability of pre-orders, backorders, subscriptions, digital goods, gift cards, bundles, and custom items | Non-applicable modules must be marked `NOT_APPLICABLE` before vector ingestion to prevent false retrieval. | Merchandising Lead |
| **DEC-09** | `CS-01`, `CS-02` | Human support SLA response times and high-value/dispute escalation thresholds | AI uses default escalation triggers (frustration, payment/legal disputes, tool failure) until thresholds are set. | Customer Support Manager |
| **DEC-10** | `TOOL-01`, `TOOL-02` | Exact production Java `@Tool` signatures, parameter schemas, and confirmation-required write actions | AI operates strictly with the `@Tool` beans registered in the Spring AI `ChatClient` context at runtime. | Backend / AI Tech Lead |
| **DEC-11** | `MEM-01`, `GOV-01` | Conversation memory retention period (`[MEMORY_TTL_DAYS]`) and hosted vs. local LLM data-processing disclosure | Engineering must enforce TTL purge jobs and privacy notices aligned with retention policies. | Data Protection Officer / CTO |

---

## 3. Jurisdiction-Dependent Legal Review Gates (`REQUIRES_LEGAL_REVIEW`)

| Legal ID | Target Document(s) | Legal Requirement Area | Why Legal Review Is Mandatory |
| :--- | :--- | :--- | :--- |
| **LEG-01** | `POL-06`, `POL-07`, `POL-08` | Statutory right of withdrawal / cooling-off period | Jurisdictions such as the EU/UK mandate a minimum 14-day cooling-off period for distance sales with specific exemptions; other jurisdictions differ. |
| **LEG-02** | `POL-02` | Price error / unilateral order cancellation rights and drip-pricing laws | Laws governing whether a merchant may cancel orders placed under obvious pricing errors, and mandatory upfront display of taxes/fees, vary strictly by jurisdiction. |
| **LEG-03** | `POL-10`, `POL-11` | Statutory legal guarantees vs. commercial warranties | Consumer statutory remedies for defective goods (e.g., EU 2-year legal guarantee, consumer rights acts) cannot be waived by store policy. |
| **LEG-04** | `GOV-01`, `MEM-01` | Personal data protection, cross-border LLM API transfers, and right to erasure | Processing customer PII through hosted LLM APIs requires valid legal basis, Data Processing Agreements (DPAs), and deletion compliance (e.g., GDPR, CCPA). |
| **LEG-05** | `POL-03` | Payment Card Industry (PCI-DSS) scope and chargeback/dispute disclosures | Ensures neither the AI chat interface nor vector store ever captures, logs, or stores raw cardholder data (PAN/CVV). |

---

## 4. Baseline Architectural Assumptions (Non-Policy Technical Defaults)
*These assumptions guide the technical design of `AI-00` through `GOV-04` and may be adjusted by the engineering team:*

1. **Runtime Stack**: Java 17+ / Spring Boot 3.x with Spring AI `ChatClient`, using advisor chains (`QuestionAnswerAdvisor` or equivalent retrieval advisor, plus `MessageChatMemoryAdvisor` or JDBC-backed chat memory).
2. **Vector Database**: PostgreSQL with `pgvector` storing chunked Markdown policies and product knowledge enriched with structured metadata (`document_id`, `group`, `status`, `version`, `jurisdiction`, `category`).
3. **Authoritative Source Separation**: Dynamic state (stock levels, live prices, cart state, order status, payment status, shipment tracking) resides in relational backend databases accessed exclusively via Spring `@Tool` methods—never in static RAG documents.
4. **Model Agnosticism**: Not all local or open-weight models reliably support parallel or nested tool calling; therefore, tool schemas must remain flat, well-described, and backed by strict Java-side parameter validation and Spring Security authorization.
5. **Zero-Trust Prompt Boundary**: System instructions cannot prevent all prompt injections; backend Java services must independently enforce authentication, customer ownership (`authenticatedUserId == order.customerId`), rate limits, and idempotency.