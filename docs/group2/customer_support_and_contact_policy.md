---
document_id: CS-01
title: Customer Support and Contact Policy
group: Group 2 — Customer Service and Dispute Handling
type: Operational Policy
audience: Customers, AI Assistant, Customer Support Agents
purpose: Define official support channels, operating hours, response SLAs, AI assistant boundaries, and required customer context for human handoffs.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Customer Support Operations Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: "[NEEDS_BUSINESS_DECISION]"
applicable_product_categories: ["ALL"]
related_document_ids: ["CS-02", "AI-01", "AI-02", "OPS-02", "GOV-03"]
tags: ["customer-support", "contact", "SLA", "working-hours", "escalation", "handoff"]
keywords: ["contact support", "customer service hours", "talk to a human", "response time", "support email", "live agent"]
sensitivity_classification: Public
---

# Customer Support and Contact Policy (`CS-01`)

## 1. Official Support Channels & Contact Information
Customers can reach human support through the following official channels (`[NEEDS_BUSINESS_DECISION: Populate active channels]`):
* **Live Chat / Human Agent Handoff**: Available directly within the chat widget during live support hours via `[HANDOFF_MECHANISM]`.
* **Email / Support Ticket**: `[SUPPORT_EMAIL]` or `[SUPPORT_PORTAL_URL]`.
* **Phone Support**: `[SUPPORT_PHONE_NUMBER]` (`[NEEDS_BUSINESS_DECISION: APPLICABLE / NOT_APPLICABLE]`).

## 2. Working Hours & Expected Response Times (SLAs)
* **AI Assistant Availability**: 24/7/365 automated assistance for policy questions, catalog discovery, and self-service order inquiries.
* **Human Support Working Hours**: `[SUPPORT_DAYS, e.g., Monday–Friday]`, `[SUPPORT_HOURS, e.g., 09:00–18:00]` `[TIMEZONE]`, excluding public holidays in `[JURISDICTION]`.
* **Target Response SLAs**:
  * Live Chat Handoff (during working hours): `[LIVE_CHAT_SLA_MINUTES]` minutes.
  * Email / Ticket Inquiries: Within `[EMAIL_SLA_HOURS]` business hours.
  * Out-of-Hours Requests: Queued for the next business day (`GOV-03`).

## 3. Support Responsibilities & AI Assistant Boundaries
* **What the AI Assistant Handles**: Product search and comparisons (`CAT-01`, `CAT-03`), live stock and price lookups (`CAT-02`, `POL-02`), authenticated order status and tracking (`POL-05`, `OPS-01`), policy explanations (`POL-01`–`POL-12`), and initiating eligible pre-approved workflows (`TOOL-01`, `TOOL-02`).
* **Support Limitations (Human-Only Scope)**: Neither the AI assistant nor frontline agents may grant unauthorized policy overrides, process unverified manual refunds outside system rules (`POL-08`), provide legal/medical/financial advice (`AI-02`), or bypass identity verification (`OPS-02`).

## 4. Information Customers Should Provide & Contact Escalation
To expedite human support resolution, customers should provide:
1. Full name and registered account email (`OPS-02`).
2. Order ID (`orderId`) or tracking/RMA reference number (if applicable).
3. Concise description of the issue and supporting evidence (e.g., photos for damaged items under `POL-11`).
* **Escalation Trigger**: Whenever a customer explicitly requests a human agent, or when an issue triggers mandatory escalation rules in `AI-02` or `CS-02`, the AI assistant must smoothly hand off the conversation without obstructive loops.

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Split by `##` numbered headings (Sections 1 through 4).
* **Suggested Retrieval Keywords**: `contact customer service`, `talk to human`, `support hours`, `phone number`, `support email`, `response time`, `live agent`.
* **Important Metadata Filters**: `document_id = "CS-01"`, `status = "APPROVED"`, `applicable_jurisdiction`.
* **Related Documents**: `CS-02`, `AI-01`, `AI-02`, `OPS-02`, `GOV-03`.
* **Example Customer Questions**:
  * "How can I speak to a real person?"
  * "What are your customer service working hours?"
  * "How long does it take for support to reply to an email?"