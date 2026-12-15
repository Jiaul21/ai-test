---
document_id: GOV-INV-03
title: Complete Document Inventory and RAG Ingestion Registry
group: Governance & Intake
type: Master Index
audience: Engineering Team, Knowledge Engineers, Operations Leads
purpose: Catalog all 41 deliverables, their filenames, groups, storage targets (System Prompt, Vector DB, or Internal Ops), and RAG ingestion eligibility.
version: 1.0.0
status: APPROVED
owner: AI Architecture Lead
approval_status: APPROVED
effective_date: "2026-12-15"
last_reviewed_date: "2026-12-15"
next_review_date: "2027-06-15"
applicable_jurisdiction: Global / Configurable
applicable_product_categories: ["ALL"]
related_document_ids: ["AI-00", "GOV-04", "GOV-DEP-04"]
tags: ["inventory", "catalog", "rag-ingestion", "index", "architecture"]
keywords: ["document inventory", "vector store ingestion", "system prompt", "knowledge base"]
sensitivity_classification: Internal
---

# Complete Document Inventory and RAG Ingestion Registry

## 1. Runtime & Storage Classification
* **System Prompt (`LLM_SYSTEM`)**: Loaded directly into the Spring AI `ChatClient` system message at runtime. Not chunked into the vector database.
* **Vector Knowledge Base (`RAG_VECTOR_DB`)**: Chunked, embedded, and stored in PostgreSQL (`pgvector`) with metadata filters (`status = APPROVED`) for semantic retrieval.
* **Internal Engineering & Ops (`INTERNAL_ONLY`)**: Used by developers, QA, and business owners for setup, testing, and governance. **Never ingested into customer-facing RAG.**

---

## 2. Master Document Table (41 Documents)

### A. Core AI System Instruction (1 Document)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `AI-00` | `AI-00-master-system-instruction.md` | Master System Instruction and Assistant Operating Manual | Core AI Control | `LLM_SYSTEM` & `INTERNAL_ONLY` | `DRAFT` |

### B. Group 1 — Store Policies and Purchase Rules (12 Documents)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `POL-01` | `POL-01-purchase-and-order-placement-policy.md` | Purchase and Order Placement Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |
| `POL-02` | `POL-02-pricing-discounts-and-promotions-policy.md` | Pricing, Discounts and Promotions Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |
| `POL-03` | `POL-03-payment-policy.md` | Payment Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |
| `POL-04` | `POL-04-shipping-and-delivery-policy.md` | Shipping and Delivery Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |
| `POL-05` | `POL-05-order-tracking-and-failed-delivery-policy.md` | Order Tracking and Failed Delivery Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |
| `POL-06` | `POL-06-order-cancellation-and-modification-policy.md` | Order Cancellation and Modification Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_LEGAL_REVIEW` |
| `POL-07` | `POL-07-return-policy.md` | Return Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_LEGAL_REVIEW` |
| `POL-08` | `POL-08-refund-policy.md` | Refund Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_LEGAL_REVIEW` |
| `POL-09` | `POL-09-exchange-policy.md` | Exchange Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |
| `POL-10` | `POL-10-warranty-and-repair-policy.md` | Warranty and Repair Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_LEGAL_REVIEW` |
| `POL-11` | `POL-11-damaged-defective-wrong-or-missing-item-policy.md` | Damaged, Defective, Wrong or Missing Item Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |
| `POL-12` | `POL-12-special-purchase-policy.md` | Special Purchase Policy | Store Policies | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |

### C. Group 2 — Customer Service and Dispute Handling (2 Documents)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `CS-01` | `CS-01-customer-support-and-contact-policy.md` | Customer Support and Contact Policy | Customer Service | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |
| `CS-02` | `CS-02-complaint-dispute-and-escalation-policy.md` | Complaint, Dispute and Escalation Policy | Customer Service | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |

### D. Group 3 — Product and Catalog Knowledge (4 Documents)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `CAT-01` | `CAT-01-product-information-and-catalog-policy.md` | Product Information and Catalog Policy | Product & Catalog | `RAG_VECTOR_DB` | `DRAFT` |
| `CAT-02` | `CAT-02-stock-and-availability-policy.md` | Stock and Availability Policy | Product & Catalog | `RAG_VECTOR_DB` | `DRAFT` |
| `CAT-03` | `CAT-03-product-recommendation-and-compatibility-guide.md` | Product Recommendation and Compatibility Guide | Product & Catalog | `RAG_VECTOR_DB` | `DRAFT` |
| `CAT-04` | `CAT-04-product-reviews-and-ratings-policy.md` | Product Reviews and Ratings Policy | Product & Catalog | `RAG_VECTOR_DB` | `DRAFT` |

### E. Group 4 — Order and Customer Operations (2 Documents)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `OPS-01` | `OPS-01-order-lifecycle-and-fulfillment-guide.md` | Order Lifecycle and Fulfillment Guide | Operations | `RAG_VECTOR_DB` | `NEEDS_BUSINESS_DECISION` |
| `OPS-02` | `OPS-02-customer-identity-verification-and-account-access-policy.md` | Customer Identity Verification and Account Access Policy | Operations | `RAG_VECTOR_DB` | `DRAFT` |

### F. Group 5 — AI Assistant Behavior and Knowledge Rules (4 Documents)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `AI-01` | `AI-01-ai-assistant-role-scope-and-responsibilities.md` | AI Assistant Role, Scope and Responsibilities | AI Behavior | `INTERNAL_ONLY` | `DRAFT` |
| `AI-02` | `AI-02-answering-refusal-and-escalation-rules.md` | Answering, Refusal and Escalation Rules | AI Behavior | `INTERNAL_ONLY` | `DRAFT` |
| `AI-03` | `AI-03-knowledge-retrieval-and-source-priority-rules.md` | Knowledge Retrieval and Source Priority Rules | AI Behavior | `INTERNAL_ONLY` | `DRAFT` |
| `AI-04` | `AI-04-response-style-and-communication-guidelines.md` | Response Style and Communication Guidelines | AI Behavior | `INTERNAL_ONLY` | `DRAFT` |

### G. Group 6 — Tool Usage and Integration (2 Documents)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `TOOL-01` | `TOOL-01-tool-catalog-and-capability-registry.md` | Tool Catalog and Capability Registry | Tool Integration | `INTERNAL_ONLY` | `NEEDS_BUSINESS_DECISION` |
| `TOOL-02` | `TOOL-02-tool-execution-authorization-and-confirmation-rules.md` | Tool Execution, Authorization and Confirmation Rules | Tool Integration | `INTERNAL_ONLY` | `DRAFT` |

### H. Group 7 — Conversation and Memory (1 Document)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `MEM-01` | `MEM-01-conversation-context-and-session-memory-policy.md` | Conversation Context and Session Memory Policy | Memory & Context | `INTERNAL_ONLY` | `NEEDS_BUSINESS_DECISION` |

### I. Group 8 — Security, Reliability and Governance (4 Documents)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `GOV-01` | `GOV-01-privacy-personal-data-and-retention-policy.md` | Privacy, Personal Data and Retention Policy | Security & Governance | `RAG_VECTOR_DB` (Public summary) / `INTERNAL_ONLY` | `NEEDS_LEGAL_REVIEW` |
| `GOV-02` | `GOV-02-ai-security-and-prompt-injection-defense-policy.md` | AI Security and Prompt Injection Defense Policy | Security & Governance | `INTERNAL_ONLY` | `DRAFT` |
| `GOV-03` | `GOV-03-error-handling-service-limitations-and-incident-policy.md` | Error Handling, Service Limitations and Incident Policy | Security & Governance | `INTERNAL_ONLY` | `DRAFT` |
| `GOV-04` | `GOV-04-policy-governance-versioning-and-testing-standard.md` | Policy Governance, Versioning and Testing Standard | Security & Governance | `INTERNAL_ONLY` | `DRAFT` |

### J. Governance, Matrices & QA Deliverables (10 Documents)
| Doc ID | Filename | Title | Group | Runtime Target | Initial Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `GOV-DISC-01` | `01-business-discovery-questionnaire.md` | Business Discovery Questionnaire | Governance & Intake | `INTERNAL_ONLY` | `PENDING_APPROVAL` |
| `GOV-REG-02` | `02-assumptions-and-decisions-register.md` | Assumptions and Unresolved Business Decisions Register | Governance & Intake | `INTERNAL_ONLY` | `NEEDS_BUSINESS_DECISION` |
| `GOV-INV-03` | `03-complete-document-inventory.md` | Complete Document Inventory and RAG Ingestion Registry | Governance & Intake | `INTERNAL_ONLY` | `APPROVED` |
| `GOV-DEP-04` | `04-document-dependency-matrix.md` | Document Dependency Matrix and Conflict Resolution Procedure | Governance & Intake | `INTERNAL_ONLY` | `APPROVED` |
| `GOV-GLOS-05` | `05-glossary.md` | Standardized E-Commerce & AI Domain Glossary | Knowledge Reference | `RAG_VECTOR_DB` & `INTERNAL_ONLY` | `APPROVED` |
| `GOV-MAT-06` | `06-customer-question-coverage-matrix.md` | Customer-Question Coverage Matrix | Architecture Matrix | `INTERNAL_ONLY` | `DRAFT` |
| `GOV-MAT-07` | `07-tool-decision-matrix.md` | Tool Decision Matrix | Architecture Matrix | `INTERNAL_ONLY` | `DRAFT` |
| `GOV-MAT-08` | `08-security-and-authorization-matrix.md` | Security and Authorization Matrix | Architecture Matrix | `INTERNAL_ONLY` | `DRAFT` |
| `GOV-QA-09` | `09-testing-and-validation-suite.md` | End-to-End Testing and Validation Package | Quality Assurance | `INTERNAL_ONLY` | `DRAFT` |
| `GOV-IMP-10` | `10-implementation-recommendations.md` | Final Spring AI Implementation Recommendations | Architecture Guide | `INTERNAL_ONLY` | `DRAFT` |