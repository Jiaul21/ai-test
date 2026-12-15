---
document_id: GOV-DISC-01
title: Business Discovery Questionnaire
group: Governance & Intake
type: Discovery Instrument
audience: Store Owners, Product Managers, Legal Counsel, Lead Engineers
purpose: Gather authoritative business rules, legal jurisdictions, and Spring AI technical specifications prior to finalizing policy values.
version: 1.0.0
status: PENDING_APPROVAL
owner: "[NEEDS_BUSINESS_DECISION: Project Sponsor]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION]"
applicable_product_categories: ["ALL"]
related_document_ids: ["GOV-REG-02", "AI-00", "GOV-04"]
tags: ["discovery", "intake", "requirements", "spring-ai", "ecommerce-ops"]
keywords: ["business discovery", "policy configuration", "jurisdiction", "Spring AI", "pgvector", "SLA"]
sensitivity_classification: Internal
---

# Business Discovery Questionnaire

## Purpose & Instructions
To prevent fabricated policies, unauthorized legal assumptions, or inaccurate tool specifications, complete the sections below. Items marked `[CONFIGURABLE]` may use system placeholders during initial drafting, while items marked `[CRITICAL]` directly dictate legal compliance and AI operational boundaries.

---

## Section A: Business Identity, Jurisdiction & Market Scope
*Why needed: Consumer protection laws (cooling-off periods, statutory warranties, tax display rules) and data privacy regulations (GDPR, CCPA, etc.) vary strictly by jurisdiction.*

1. **Store Legal Entity & Brand Name** `[CRITICAL]`: What is the registered legal business name and customer-facing storefront name?
2. **Primary Operating Country & Legal Jurisdictions** `[CRITICAL]`: Where is the business registered, and which countries/states/regions do you ship to or accept orders from?
3. **Supported Languages & Currencies** `[CONFIGURABLE]`: Which languages must the AI assistant converse in, and which currencies are displayed at checkout?
4. **Business Model & Product Categories** `[CRITICAL]`: Do you sell physical goods, digital downloads, subscriptions, gift cards, customized items, or perishable/hygiene-restricted goods? Are you a first-party retailer, dropshipper, or multi-vendor marketplace?

---

## Section B: Pricing, Payments & Order Lifecycle
*Why needed: Governs how the AI explains checkout rules, payment failures, tax inclusivity, and order status transitions.*

5. **Tax & Fee Display Rules** `[CRITICAL]`: Are catalog prices displayed tax-inclusive (e.g., VAT/GST) or tax-exclusive? Are there handling fees, import duties, or minimum order thresholds?
6. **Accepted Payment Methods** `[CRITICAL]`: Which payment methods are supported (e.g., credit/debit cards, digital wallets, bank transfer, Buy Now Pay Later, Cash on Delivery)?
7. **Order Statuses & Fulfillment Workflow** `[CRITICAL]`: What exact order statuses exist in your backend database (e.g., `CREATED`, `PAID`, `PROCESSING`, `SHIPPED`, `DELIVERED`, `CANCELLED`), and at what exact stage does an order become locked against customer cancellation or address edits?
8. **Split Shipments & Backorders** `[CONFIGURABLE]`: Do you allow split shipments for multi-item orders, pre-orders, or out-of-stock backorders?

---

## Section C: Shipping, Returns, Refunds, Exchanges & Warranties
*Why needed: Prevents the AI from hallucinating return windows, refund timelines, or shipping costs.*

9. **Shipping Methods, Coverage & SLAs** `[CONFIGURABLE]`: What shipping tiers do you offer (e.g., Standard, Express), what are their estimated transit windows, and what qualifies for free shipping?
10. **Return & Exchange Windows** `[CRITICAL]`: How many days after delivery can a customer request a return or direct exchange? Which product categories are non-returnable?
11. **Return Shipping & Restocking Fees** `[CONFIGURABLE]`: Who pays return shipping (store vs. customer) for change-of-mind returns versus defective/wrong items? Are restocking fees charged?
12. **Refund Processing Timelines & COD Handling** `[CRITICAL]`: Within how many business days after warehouse inspection is a refund issued? How are Cash-on-Delivery (COD) orders refunded (e.g., store credit, bank transfer)?
13. **Warranty Coverage** `[CRITICAL]`: Do products carry a store warranty, manufacturer warranty, or statutory legal guarantee? What is the duration and claim procedure?

---

## Section D: Customer Support & Escalation Operations
*Why needed: Defines when and how the AI executes a human handoff and sets realistic customer expectations.*

14. **Support Channels & Operating Hours** `[CONFIGURABLE]`: What human support channels exist (live chat, email, phone, ticketing system), what are the operating hours/time zones, and what is the target response SLA?
15. **Escalation Triggers & Thresholds** `[CRITICAL]`: Which scenarios require mandatory human escalation (e.g., orders above a specific monetary value, chargebacks/payment disputes, damaged high-value items, repeated complaints, legal threats)?

---

## Section E: Technical Stack, Spring AI & Data Governance
*Why needed: Ensures `AI-00`, `TOOL-01`, `MEM-01`, and `GOV-01/02` align with your actual Spring Boot architecture without inventing APIs or security controls.*

16. **Spring Boot, Spring AI & LLM Configuration** `[CRITICAL]`:
    * Which Spring Boot and Spring AI versions are in use?
    * Which LLM provider(s) and model(s) are deployed (hosted cloud API vs. self-hosted local model), and does the model natively support structured function/tool calling?
17. **Vector Store & RAG Ingestion Pipeline** `[CRITICAL]`:
    * Are you using PostgreSQL with `pgvector`? What embedding model and dimension size are configured?
    * How are documents chunked, tagged with metadata, and refreshed when policies update?
18. **Authentication & Session Identity** `[CRITICAL]`: How are customers authenticated (e.g., Spring Security JWT, OAuth2, session cookies, guest order-lookup tokens)? How does the backend verify that a user owns an `orderId` before executing a `@Tool`?
19. **Existing Java `@Tool` Methods & Backend Services** `[CRITICAL]`: Which backend services (Catalog, Inventory, Order, Payment, Shipping, RMA, Support) already exist, and which `@Tool` methods are implemented vs. planned? Which write actions require explicit user confirmation?
20. **Conversation Memory & Data Retention** `[CRITICAL]`: Where is `ChatMemory` persisted (in-memory, JDBC/PostgreSQL, Redis), what is the session retention/TTL policy, and what PII redaction rules apply to logs and third-party LLM providers?