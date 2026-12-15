---
document_id: TOOL-01
title: Tool Catalog and Capability Registry
group: Group 6 — Tool Usage and Integration
type: Technical Tool Specification
audience: Backend Engineers, Spring AI Developers, QA Engineers
purpose: Define the standard documentation template for Java @Tool methods and organize capability groups without inventing unprovided backend tools.
version: 1.0.0
status: NEEDS_BUSINESS_DECISION
owner: "[NEEDS_BUSINESS_DECISION: Backend & Spring AI Lead]"
approval_status: PENDING_APPROVAL
effective_date: "[YYYY-MM-DD]"
last_reviewed_date: "2026-12-15"
next_review_date: "[YYYY-MM-DD]"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["TOOL-02", "OPS-01", "OPS-02", "CAT-01", "CAT-02", "GOV-02", "GOV-03"]
tags: ["spring-ai", "tool-calling", "@Tool", "tool-registry", "capability-groups"]
keywords: ["tool catalog", "@Tool annotation", "tool template", "read write tool", "tool groups", "placeholders"]
sensitivity_classification: Internal
---

# Tool Catalog and Capability Registry (`TOOL-01`)

> **Constraint Notice**: Do not invent actual Java method names, REST endpoints, or database columns that have not been provided. All concrete tool entries below use `[PLACEHOLDER_TOOL_NAME]` markers until populated from the actual Spring Boot codebase (`GOV-DISC-01` Question 19).

## 1. Standard `@Tool` Documentation Template
Every Spring AI `@Tool`-annotated Java method registered in the application must be documented using all 19 fields below:

1. **Tool Name**: Exact Java method / Spring AI tool name (`[TOOL_NAME]`).
2. **Business Group**: Capability group (e.g., Product, Inventory, Order, Payment, Delivery, Customer, Return & Refund, Support).
3. **Description**: Concise LLM-facing summary explaining what the tool does and when it applies.
4. **Purpose**: Engineering/operational purpose within the backend domain service.
5. **Input Parameters**: Parameter names, types, required/optional status, and allowed formats.
6. **Parameter Validation**: Backend validation rules (non-null, regex/ID format, range bounds, enum checks).
7. **Expected Output**: Structured return schema or DTO fields returned to the calling context.
8. **Data Source**: Authoritative service or database table/system (`[BACKEND_SERVICE_OR_DB]`).
9. **Read or Write Classification**: `READ_ONLY` or `WRITE_MUTATING`.
10. **Required Authentication**: `ANONYMOUS_ALLOWED` or `AUTHENTICATED_USER_REQUIRED` (`OPS-02`).
11. **Required Authorization**: Role/permission and ownership rule (e.g., `order.customerId == currentUserId`).
12. **Side Effects**: State changes, external API calls, notifications, or audit events triggered (`TOOL-02`).
13. **Error Conditions**: Expected domain/system errors (not found, unauthorized, invalid state transition, timeout).
14. **When the LLM Should Call It**: Specific customer intents and preconditions.
15. **When the LLM Should Not Call It**: Missing parameters, unauthenticated account queries, or unconfirmed write actions.
16. **Example User Questions**: 2–3 natural phrasing examples.
17. **Example Tool Invocation**: Representative parameter payload (`[PLACEHOLDER]`).
18. **Example Successful Response**: Representative sanitized response payload (`[PLACEHOLDER]`).
19. **Example Failure Response**: Representative structured error payload (`[PLACEHOLDER]`).

## 2. Capability Groups & Placeholder Tool Slots
Organize registered Spring AI tools into these business groups (`[NEEDS_BUSINESS_DECISION: Populate actual tools per group]`):

* **Product Tools**: `[PLACEHOLDER_SEARCH_PRODUCTS_TOOL]`, `[PLACEHOLDER_GET_PRODUCT_DETAILS_TOOL]` (`CAT-01`, `CAT-03`).
* **Inventory Tools**: `[PLACEHOLDER_CHECK_STOCK_AVAILABILITY_TOOL]` (`CAT-02`).
* **Order Tools**: `[PLACEHOLDER_GET_ORDER_DETAILS_TOOL]`, `[PLACEHOLDER_LIST_CUSTOMER_ORDERS_TOOL]`, `[PLACEHOLDER_CANCEL_ORDER_TOOL]`, `[PLACEHOLDER_MODIFY_ORDER_TOOL]` (`POL-01`, `POL-06`, `OPS-01`).
* **Payment Tools**: `[PLACEHOLDER_GET_PAYMENT_STATUS_TOOL]` (`POL-03`).
* **Delivery Tools**: `[PLACEHOLDER_GET_SHIPMENT_TRACKING_TOOL]` (`POL-04`, `POL-05`).
* **Customer Tools**: `[PLACEHOLDER_GET_CUSTOMER_PROFILE_SUMMARY_TOOL]` (`OPS-02`, `GOV-01`).
* **Return and Refund Tools**: `[PLACEHOLDER_INITIATE_RETURN_TOOL]`, `[PLACEHOLDER_GET_REFUND_STATUS_TOOL]` (`POL-07`–`POL-09`).
* **Support Tools**: `[PLACEHOLDER_CREATE_SUPPORT_ESCALATION_TICKET_TOOL]` (`CS-01`, `CS-02`).

---

## RAG & Knowledge Engineering Metadata
* **Suggested Chunking Boundaries**: Keep Section 1 (19-field template) as one chunk and each Business Group in Section 2 as separate chunks.
* **Suggested Retrieval Keywords**: `@Tool`, `tool catalog`, `tool template`, `product tools`, `order tools`, `return tools`, `support tools`.
* **Important Metadata Filters**: `document_id = "TOOL-01"`, `status = "APPROVED"`, `sensitivity_classification = "Internal"`.
* **Related Documents**: `TOOL-02`, `OPS-01`, `OPS-02`, `CAT-01`, `CAT-02`, `GOV-02`, `GOV-03`.
* **Example Customer Questions**:
  * "What fields must be documented when adding a new `@Tool` method?"
  * "Which business groups organize the assistant's backend tools?"