# SOFTWARE REQUIREMENTS SPECIFICATION (SRS)
## Insurance Management Platform - General Insurance (GI)

**Version:** 1.0  
**Date:** November 21, 2025  
**Status:** Draft  
**Target Technologies:** Java Microservices, Next.js Frontend, Kubernetes Deployment

---

## TABLE OF CONTENTS

1. [Introduction](#1-introduction)
2. [Overall Description](#2-overall-description)
3. [Specific Requirements](#3-specific-requirements)
4. [System Architecture](#4-system-architecture)
5. [API Specifications](#5-api-specifications)
6. [Data Models](#6-data-models)
7. [Security Requirements](#7-security-requirements)
8. [Non-Functional Requirements](#8-non-functional-requirements)
9. [Technology Stack](#9-technology-stack)
10. [Deployment & DevOps](#10-deployment--devops)
11. [Testing Strategy](#11-testing-strategy)
12. [Future Enhancements](#12-future-enhancements)

---

## 1. INTRODUCTION

### 1.1 Purpose

This Software Requirement Specification (SRS) defines the functional and non-functional requirements for an insurance management platform specializing in General Insurance (GI) products. The system is designed to enable insurers, brokers, and agents to manage the complete lifecycle of insurance policies, including product configuration, quotation, policy issuance, endorsements, renewals, and claims processing.

### 1.2 Scope

The insurance management platform will include:

- **Product Management:** Configuration and management of general insurance products (motor, property, liability, etc.)
- **Quote Management:** Generate and manage insurance quotes with dynamic premium calculation
- **Policy Administration:** Create, update, renew, and cancel insurance policies
- **Endorsement Processing:** Apply amendments and changes to active policies
- **Claims Management:** Submit, track, and process insurance claims
- **User Management:** Multi-role access control (Admin, Broker, Agent, Customer)
- **Reporting & Analytics:** Sales reports, policy statistics, claims metrics
- **Notifications:** Email and SMS alerts for policy and claim updates
- **API Gateway:** Secure integration with external partners and channels
- **Audit & Logging:** Complete transaction audit trails and system logs

### 1.3 Definitions and Acronyms

| Term | Definition |
|------|-----------|
| GI | General Insurance |
| SRS | Software Requirements Specification |
| API | Application Programming Interface |
| JWT | JSON Web Token |
| RBAC | Role-Based Access Control |
| ER | Endorsement Request |
| KYC | Know Your Customer |
| POS | Point of Sale |
| TLS | Transport Layer Security |
| SSR | Server-Side Rendering |

### 1.4 References

- InsureMO Platform Documentation
- OpenAPI 3.0 Specification
- IEEE Standard for Software Requirements Specifications (IEEE 830-1998)
- Thai Insurance Regulatory Requirements

---

## 2. OVERALL DESCRIPTION

### 2.1 Product Perspective

The Insurance Management Platform is a standalone middleware system that operates between:
- **Frontend:** Customer and broker-facing web applications (Next.js)
- **Backend:** Modular microservices handling business logic (Java Spring Boot)
- **External Systems:** Legacy insurance systems, payment gateways, partner APIs

The system follows a microservices architecture to allow independent scaling and deployment of components.

### 2.2 Product Functions

#### Core Modules

1. **User & Authentication Module**
   - User registration and login
   - Multi-role authorization (Admin, Broker, Agent, Customer)
   - JWT token management
   - KYC verification

2. **Product Management Module**
   - Create and manage insurance products
   - Define coverage options and exclusions
   - Configure premium calculation rules
   - Manage product versioning

3. **Quote Management Module**
   - Generate real-time insurance quotes
   - Apply risk assessment and rule engines
   - Store quote history for audit trail
   - Support quote expiration

4. **Policy Administration Module**
   - Issue policies from accepted quotes
   - Generate policy documents (PDF)
   - Track policy lifecycle (active, lapsed, cancelled)
   - Manage renewal cycles

5. **Endorsement Module**
   - Process policy amendments
   - Track endorsement history
   - Manage coverage changes
   - Calculate adjustment premiums

6. **Claims Management Module**
   - Submit insurance claims
   - Validate claims against policy terms
   - Track claim status (submitted, under review, approved, rejected)
   - Generate claim settlement documents

7. **Reporting & Analytics Module**
   - Sales dashboards (premium volume, policy count)
   - Claims analytics (loss ratio, claim processing time)
   - User activity reports
   - Export functionality (PDF, Excel)

8. **Notification Module**
   - Email notifications for policy and claim events
   - SMS alerts for urgent updates
   - Push notifications for mobile apps (future)
   - Notification history and preferences

### 2.3 User Classes and Characteristics

| User Class | Characteristics | Primary Functions |
|-----------|-----------------|-------------------|
| System Administrator | Full system access, manages configuration | User management, product setup, system configuration |
| Broker | Sells insurance on behalf of insurer | Generate quotes, issue policies, track commissions |
| Agent | Sells insurance policies directly | Generate quotes, issue policies, manage customers |
| End Customer | Individual or business purchasing insurance | Request quotes, purchase policies, file claims |
| Claims Adjuster | Reviews and processes claims | Validate claims, update status, approve/reject |
| Finance Officer | Manages financial aspects | Premium reconciliation, commission settlement |
| Auditor | Reviews system transactions | View audit logs, generate compliance reports |

### 2.4 Operating Environment

- **Backend Environment:** Java 11+, Spring Boot 2.7+, deployed on Kubernetes
- **Frontend Environment:** Node.js 16+, Next.js 12+, React 18+
- **Databases:** PostgreSQL for relational data, MongoDB for logs and analytics
- **Message Queue:** Apache Kafka for async event processing
- **Cloud Infrastructure:** AWS/Azure/GCP with container orchestration
- **Web Browsers:** Chrome, Firefox, Safari, Edge (latest versions)
- **Mobile:** iOS Safari, Android Chrome (future mobile app)

### 2.5 Constraints

- System must comply with Thai insurance regulatory requirements
- Data residency requirements for Thailand-based deployments
- Performance SLAs: Quote generation < 2 seconds, API response < 1 second
- Availability requirement: 99.5% uptime SLA
- All communications must use TLS 1.2+
- Data must be encrypted at rest and in transit

### 2.6 Assumptions & Dependencies

**Assumptions:**
- Users have stable internet connectivity
- Browsers support modern JavaScript frameworks
- External payment gateway is available and reliable
- Email and SMS services are operational
- User devices have adequate storage for PDF downloads

**Dependencies:**
- Third-party payment gateway integration
- Email service provider (AWS SES, SendGrid)
- SMS service provider (Twilio, AWS SNS)
- KYC verification service
- External policy document generation service

---

## 3. SPECIFIC REQUIREMENTS

### 3.1 Functional Requirements

#### FR-1: User Authentication & Authorization

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-1.1 | User registration with email verification | High | New |
| FR-1.2 | Login with username/password and 2FA support | High | New |
| FR-1.3 | Role-based access control (RBAC) implementation | High | New |
| FR-1.4 | JWT token generation and validation | High | New |
| FR-1.5 | Session management with auto-logout after 30 minutes | High | New |
| FR-1.6 | Password reset functionality via email | High | New |
| FR-1.7 | Audit logging for all user authentication events | High | New |

**Acceptance Criteria:**
- User can register with valid email and password (min 8 characters, mixed case, numbers)
- Login succeeds with valid credentials and JWT token is returned
- Invalid login attempts are logged and account is locked after 5 failures
- Each role has defined permissions matrix
- Session expires after 30 minutes of inactivity
- Password reset email contains secure token valid for 24 hours

---

#### FR-2: Product Management

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-2.1 | Create new insurance products with coverage details | High | New |
| FR-2.2 | Define product coverage options and exclusions | High | New |
| FR-2.3 | Configure premium calculation rules and tables | High | New |
| FR-2.4 | Update product details and versioning | High | New |
| FR-2.5 | Manage product status (active, inactive, archived) | Medium | New |
| FR-2.6 | Search and filter products by type and characteristics | Medium | New |

**Acceptance Criteria:**
- Product can be created with name, description, coverage details, premium rules
- Product rules support dynamic calculation based on customer inputs
- Product versions are tracked for audit purposes
- Only admin users can create/modify products
- Products can be filtered by type (motor, property, liability, etc.)

---

#### FR-3: Quote Management

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-3.1 | Generate insurance quotes based on customer input | High | New |
| FR-3.2 | Apply risk assessment rules to calculate premium | High | New |
| FR-3.3 | Support dynamic coverage and add-on selection | High | New |
| FR-3.4 | Store quote history for customer review | High | New |
| FR-3.5 | Quote validity period (e.g., 7 days expiration) | Medium | New |
| FR-3.6 | Generate quote documents (PDF) | High | New |

**Acceptance Criteria:**
- Quote generation takes < 2 seconds end-to-end
- Premium calculation applies all relevant risk factors
- Customer can customize coverage and add-ons
- Quote can be retrieved and reviewed within validity period
- Expired quotes are clearly marked in the system
- PDF quote document includes all coverage and premium details

---

#### FR-4: Policy Administration

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-4.1 | Create policy from accepted quote | High | New |
| FR-4.2 | Generate policy document (PDF) and bind policies | High | New |
| FR-4.3 | Track policy lifecycle (active, lapsed, cancelled) | High | New |
| FR-4.4 | Support policy renewal with updated terms | High | New |
| FR-4.5 | Cancel policies with effective date tracking | Medium | New |
| FR-4.6 | Generate policy certificate/proof of insurance | High | New |
| FR-4.7 | Support premium payment tracking | High | New |

**Acceptance Criteria:**
- Policy is created automatically from accepted quote with all details
- Policy document is generated and stored for retrieval
- Policy status transitions are tracked (pending, active, lapsed, cancelled)
- Renewal quotes are generated 30 days before expiration
- Policy cancellation is logged with effective date
- Certificate of insurance can be downloaded anytime
- Premium payment status is tracked and updated

---

#### FR-5: Endorsement Processing

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-5.1 | Request policy amendment/endorsement | Medium | New |
| FR-5.2 | Calculate adjustment premium for changes | Medium | New |
| FR-5.3 | Approve/reject endorsement requests | Medium | New |
| FR-5.4 | Track endorsement history | Medium | New |
| FR-5.5 | Generate endorsement document | Medium | New |

**Acceptance Criteria:**
- Customer or agent can request policy changes
- System calculates pro-rata premium adjustments
- Endorsement can be submitted for approval workflow
- Approved endorsements update active policy
- All endorsements are tracked with effective dates
- Endorsement certificate is generated and stored

---

#### FR-6: Claims Management

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-6.1 | Submit insurance claim with supporting documents | High | New |
| FR-6.2 | Validate claim against policy terms | High | New |
| FR-6.3 | Track claim status and processing workflow | High | New |
| FR-6.4 | Assign claim to adjuster for review | High | New |
| FR-6.5 | Approve/reject claims with detailed reasons | High | New |
| FR-6.6 | Generate settlement documents | High | New |
| FR-6.7 | Support partial claim approvals | Medium | New |

**Acceptance Criteria:**
- Claim can be submitted by policy holder with policy number and incident details
- System validates claim is within policy coverage period and limits
- Claim status moves through workflow: submitted → assigned → under review → approved → settled
- Adjuster can add notes and request additional documents
- Approved claim generates settlement instruction
- Customer is notified at each status change
- Partial approvals are clearly documented

---

#### FR-7: Reporting & Analytics

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-7.1 | Generate sales dashboard with KPIs | Medium | New |
| FR-7.2 | Generate claims analytics and loss ratios | Medium | New |
| FR-7.3 | Generate user activity and audit reports | Medium | New |
| FR-7.4 | Export reports in PDF and Excel formats | Medium | New |
| FR-7.5 | Support scheduled report generation and email | Low | Future |

**Acceptance Criteria:**
- Dashboard shows premium volume, policy count, new policies this month
- Claims report shows claim count, settlement rate, average claim amount
- Audit report shows user activities with timestamps and details
- Reports can be filtered by date range, product type, user, etc.
- PDF and Excel export includes all selected data and formatting

---

#### FR-8: Notification Service

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-8.1 | Send email notifications for policy events | High | New |
| FR-8.2 | Send SMS notifications for urgent updates | Medium | New |
| FR-8.3 | Track notification delivery status | Medium | New |
| FR-8.4 | Support notification preferences per user | Medium | New |
| FR-8.5 | Maintain notification history | Medium | New |

**Acceptance Criteria:**
- Email sent for policy issuance, renewal reminder, claim updates
- SMS sent for urgent claim decisions and payment reminders
- Notification delivery status is tracked (sent, delivered, failed)
- Users can manage notification preferences (opt-in/out)
- All notifications are logged for audit purposes

---

#### FR-9: API Gateway & Integration

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-9.1 | Provide RESTful APIs for all core services | High | New |
| FR-9.2 | Support OAuth2/JWT authentication for APIs | High | New |
| FR-9.3 | Rate limiting and API throttling | High | New |
| FR-9.4 | API documentation with Swagger/OpenAPI | High | New |
| FR-9.5 | Support webhook notifications for external systems | Medium | New |

**Acceptance Criteria:**
- All services accessible via REST API endpoints
- API authentication using JWT tokens
- Rate limiting is 1000 requests per minute per API key
- Swagger documentation is auto-generated and accessible
- Webhooks support policy and claim status changes

---

#### FR-10: Audit & Compliance

| ID | Requirement | Priority | Status |
|----|-------------|----------|--------|
| FR-10.1 | Log all transactions and user activities | High | New |
| FR-10.2 | Generate audit reports | High | New |
| FR-10.3 | Maintain transaction immutability | High | New |
| FR-10.4 | Support data retention policies | High | New |
| FR-10.5 | Compliance reporting (regulatory requirements) | High | New |

**Acceptance Criteria:**
- Every transaction is logged with user, timestamp, action, and changes
- Audit logs are immutable once written
- Audit reports can be generated for any date range
- Data retention follows regulatory requirements (minimum 5 years)
- Compliance report shows adherence to Thai insurance regulations

---

### 3.2 Non-Functional Requirements

#### NFR-1: Performance

| ID | Requirement | Threshold | Metric |
|----|-------------|-----------|--------|
| NFR-1.1 | Quote generation response time | < 2 seconds | API response time |
| NFR-1.2 | General API response time | < 1 second | API response time (p95) |
| NFR-1.3 | Page load time | < 3 seconds | Frontend rendering time |
| NFR-1.4 | Database query response time | < 500ms | Query execution time (p95) |
| NFR-1.5 | System throughput | 1000 concurrent users | Active connections |

**Measurement:**
- Performance metrics collected via APM tools (New Relic, DataDog)
- Regular load testing conducted monthly
- Performance regression testing in CI/CD pipeline

---

#### NFR-2: Availability & Reliability

| ID | Requirement | Target | Metric |
|----|-------------|--------|--------|
| NFR-2.1 | System availability | 99.5% | Monthly uptime |
| NFR-2.2 | Mean time to recovery (MTTR) | < 15 minutes | Incident resolution time |
| NFR-2.3 | Backup frequency | Daily | Data backup schedule |
| NFR-2.4 | Disaster recovery RTO | 4 hours | Recovery time objective |
| NFR-2.5 | Disaster recovery RPO | 1 hour | Recovery point objective |

**Implementation:**
- Multi-region deployment with automatic failover
- Daily automated backups with weekly full backups
- Disaster recovery tested quarterly
- Health checks every 30 seconds
- Automatic instance restart on failure

---

#### NFR-3: Security

| ID | Requirement | Specification |
|----|-------------|---------------|
| NFR-3.1 | Data encryption in transit | TLS 1.2+ (HTTPS) |
| NFR-3.2 | Data encryption at rest | AES-256 encryption |
| NFR-3.3 | Password security | PBKDF2 or bcrypt hashing |
| NFR-3.4 | API authentication | OAuth2 + JWT tokens |
| NFR-3.5 | SQL injection prevention | Parameterized queries |
| NFR-3.6 | Cross-site scripting (XSS) prevention | Input sanitization, CSP headers |
| NFR-3.7 | Cross-site request forgery (CSRF) protection | CSRF tokens, SameSite cookies |
| NFR-3.8 | Rate limiting | 1000 req/min per user |
| NFR-3.9 | Penetration testing | Annual security audit |
| NFR-3.10 | Vulnerability scanning | Continuous scanning in CI/CD |

---

#### NFR-4: Scalability

| ID | Requirement | Target |
|----|-------------|--------|
| NFR-4.1 | Horizontal scalability | 10x growth in users |
| NFR-4.2 | Database scalability | Sharding support for large datasets |
| NFR-4.3 | Cache scalability | Redis cluster for distributed caching |
| NFR-4.4 | Message queue scalability | Kafka for high-volume events |

---

#### NFR-5: Usability

| ID | Requirement | Specification |
|----|-------------|---------------|
| NFR-5.1 | Responsive design | Mobile, tablet, desktop support |
| NFR-5.2 | Accessibility | WCAG 2.1 Level AA compliance |
| NFR-5.3 | Multi-language support | Thai, English minimum |
| NFR-5.4 | UI consistency | Design system with component library |
| NFR-5.5 | User guidance | In-app help, tooltips, documentation |

---

#### NFR-6: Maintainability

| ID | Requirement | Specification |
|----|-------------|---------------|
| NFR-6.1 | Code coverage | Minimum 80% unit test coverage |
| NFR-6.2 | Code quality | SonarQube grade A minimum |
| NFR-6.3 | Documentation | API docs, architecture docs, deployment guides |
| NFR-6.4 | Logging | Structured logging with ELK stack |
| NFR-6.5 | Monitoring | Real-time dashboards with alerts |

---

#### NFR-7: Compliance & Regulatory

| ID | Requirement | Specification |
|----|-------------|---------------|
| NFR-7.1 | Data privacy | PDPA compliance (Thailand) |
| NFR-7.2 | Insurance regulations | Compliance with Thai insurance regulations |
| NFR-7.3 | Audit trails | Complete transaction audit logs |
| NFR-7.4 | Data residency | Data stored within Thailand |
| NFR-7.5 | PCI compliance | If handling payment cards |

---

## 4. SYSTEM ARCHITECTURE

### 4.1 Architecture Overview

The system uses a microservices architecture with the following layers:

```
┌─────────────────────────────────────────────────────┐
│           Frontend Layer (Next.js)                   │
│  - Web Portal for Admin, Broker, Agent, Customer    │
│  - Responsive UI, SSR, Real-time updates            │
└─────────────────────┬───────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────┐
│         API Gateway / Load Balancer                  │
│  - Request routing, rate limiting, authentication   │
│  - SSL/TLS termination, CORS handling               │
└─────────────────────┬───────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────┐
│        Microservices Layer (Java Spring Boot)       │
│                                                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────┐ │
│  │ User Service │  │Product Service│  │Quote Svc │ │
│  └──────────────┘  └──────────────┘  └──────────┘ │
│                                                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────┐ │
│  │Policy Svc    │  │Claims Service │  │Notif Svc │ │
│  └──────────────┘  └──────────────┘  └──────────┘ │
│                                                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────┐ │
│  │Report Svc    │  │Endorsement Svc│  │Payment  │ │
│  └──────────────┘  └──────────────┘  └──────────┘ │
│                                                      │
└─────────────────────┬───────────────────────────────┘
                      │
    ┌─────────────────┼─────────────────┐
    │                 │                 │
┌───▼────┐  ┌────────▼──────┐  ┌────────▼──────┐
│ Data   │  │  Message      │  │ External      │
│ Layer  │  │  Queue        │  │ Integrations  │
│        │  │  (Kafka)      │  │               │
└───┬────┘  └────────┬──────┘  └────────┬──────┘
    │                │                 │
┌───▼────────────────▼──────────────────▼────┐
│  Databases & Caches                         │
│  - PostgreSQL (Primary data)                │
│  - MongoDB (Logs, analytics)                │
│  - Redis (Cache, sessions)                  │
└─────────────────────────────────────────────┘
```

### 4.2 Microservices Description

#### 4.2.1 User Service
- Manages user registration, authentication, authorization
- JWT token generation and validation
- Role and permission management
- User profile management

#### 4.2.2 Product Service
- Product CRUD operations
- Product versioning and lifecycle management
- Coverage and exclusion management
- Premium calculation rule engine

#### 4.2.3 Quote Service
- Quote generation from customer requests
- Risk assessment and rule application
- Premium calculation
- Quote validity tracking
- Quote document generation

#### 4.2.4 Policy Service
- Policy creation from accepted quotes
- Policy lifecycle management
- Policy document generation
- Premium and payment tracking
- Policy status transitions

#### 4.2.5 Claims Service
- Claim submission and validation
- Claim processing workflow
- Settlement calculation and approval
- Claim status tracking
- Claims documentation

#### 4.2.6 Endorsement Service
- Endorsement request processing
- Premium adjustment calculation
- Endorsement approval workflow
- Endorsement document generation

#### 4.2.7 Notification Service
- Email notification sending
- SMS notification sending
- Notification delivery tracking
- User notification preferences
- Notification history and logging

#### 4.2.8 Reporting Service
- Report generation (sales, claims, audit)
- Dashboard data aggregation
- Export functionality (PDF, Excel)
- Analytics and metrics calculation

#### 4.2.9 Payment Service
- Payment processing integration
- Premium collection
- Refund processing
- Payment reconciliation

#### 4.2.10 Integration Service
- External API integrations
- Webhook management
- Partner channel integration
- Data synchronization

---

### 4.3 Communication Patterns

**Synchronous Communication:**
- REST APIs for direct service-to-service calls
- Request-response pattern for immediate results

**Asynchronous Communication:**
- Kafka message broker for event-driven architecture
- Event topics: policy.created, claim.submitted, payment.completed, etc.
- Event consumers subscribe to relevant topics

**API Gateway Routing:**
- Routes requests to appropriate microservices
- Handles authentication and rate limiting
- Provides unified API endpoint

---

## 5. API SPECIFICATIONS

### 5.1 Base URL
```
https://api.insuremo.com/v1/
```

### 5.2 Authentication
All API requests require JWT token in Authorization header:
```
Authorization: Bearer <jwt_token>
```

### 5.3 Core Endpoints

#### 5.3.1 Authentication Endpoints

**POST /auth/register**
```json
Request:
{
  "email": "user@example.com",
  "password": "securePassword123",
  "firstName": "John",
  "lastName": "Doe",
  "role": "customer"
}

Response (200):
{
  "userId": "USR-12345",
  "email": "user@example.com",
  "role": "customer",
  "createdAt": "2025-11-21T10:00:00Z"
}
```

**POST /auth/login**
```json
Request:
{
  "email": "user@example.com",
  "password": "securePassword123"
}

Response (200):
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "expiresIn": 3600,
  "user": {
    "userId": "USR-12345",
    "email": "user@example.com",
    "role": "customer"
  }
}
```

---

#### 5.3.2 Product Endpoints

**GET /products**
```json
Response (200):
{
  "data": [
    {
      "productId": "PRD-001",
      "name": "Motor Insurance",
      "description": "Comprehensive motor vehicle insurance",
      "coverage": ["Third Party", "Comprehensive", "Own Damage"],
      "status": "active",
      "createdAt": "2025-01-15T08:00:00Z"
    }
  ],
  "total": 10,
  "page": 1,
  "pageSize": 10
}
```

**POST /products**
```json
Request:
{
  "name": "Property Insurance",
  "description": "Commercial property coverage",
  "coverage": ["Fire", "Theft", "Natural Disaster"],
  "premiumRules": {
    "basePremium": 5000,
    "riskFactors": {
      "location": 1.1,
      "buildingAge": 1.2
    }
  }
}

Response (201):
{
  "productId": "PRD-002",
  "name": "Property Insurance",
  "status": "active",
  "createdAt": "2025-11-21T10:00:00Z"
}
```

---

#### 5.3.3 Quote Endpoints

**POST /quotes**
```json
Request:
{
  "productId": "PRD-001",
  "customerInfo": {
    "name": "Jane Smith",
    "email": "jane@example.com",
    "phone": "+66812345678"
  },
  "vehicleInfo": {
    "registrationNumber": "กข-1234",
    "make": "Toyota",
    "model": "Camry",
    "year": 2020,
    "value": 800000
  },
  "coverageType": "comprehensive"
}

Response (201):
{
  "quoteId": "QT-20251121-001",
  "productId": "PRD-001",
  "premiumAmount": 12500,
  "taxAmount": 875,
  "totalAmount": 13375,
  "validUntil": "2025-11-28T23:59:59Z",
  "status": "pending_review",
  "createdAt": "2025-11-21T10:00:00Z"
}
```

**GET /quotes/{quoteId}**
```json
Response (200):
{
  "quoteId": "QT-20251121-001",
  "productId": "PRD-001",
  "customerInfo": {...},
  "premiumAmount": 12500,
  "taxAmount": 875,
  "totalAmount": 13375,
  "coverage": [...],
  "validUntil": "2025-11-28T23:59:59Z",
  "status": "pending_review",
  "documentUrl": "https://cdn.insuremo.com/quotes/QT-20251121-001.pdf"
}
```

**PUT /quotes/{quoteId}/accept**
```json
Response (200):
{
  "quoteId": "QT-20251121-001",
  "status": "accepted",
  "policyId": "POL-20251121-001",
  "acceptedAt": "2025-11-21T11:30:00Z"
}
```

---

#### 5.3.4 Policy Endpoints

**POST /policies**
```json
Request:
{
  "quoteId": "QT-20251121-001",
  "paymentMethod": "credit_card",
  "paymentStatus": "pending"
}

Response (201):
{
  "policyId": "POL-20251121-001",
  "quoteId": "QT-20251121-001",
  "policyNumber": "POL/2025/001",
  "customerName": "Jane Smith",
  "productName": "Motor Insurance",
  "premiumAmount": 13375,
  "startDate": "2025-11-21",
  "endDate": "2026-11-20",
  "status": "active",
  "documentUrl": "https://cdn.insuremo.com/policies/POL-20251121-001.pdf",
  "certificateUrl": "https://cdn.insuremo.com/certificates/POL-20251121-001.pdf",
  "createdAt": "2025-11-21T11:35:00Z"
}
```

**GET /policies/{policyId}**
```json
Response (200):
{
  "policyId": "POL-20251121-001",
  "policyNumber": "POL/2025/001",
  "customerName": "Jane Smith",
  "productName": "Motor Insurance",
  "coverage": [
    {
      "coverageName": "Third Party",
      "limit": 1000000,
      "deductible": 5000
    }
  ],
  "premiumAmount": 13375,
  "startDate": "2025-11-21",
  "endDate": "2026-11-20",
  "renewalDate": "2026-09-21",
  "status": "active",
  "paymentStatus": "paid",
  "documentUrl": "https://cdn.insuremo.com/policies/POL-20251121-001.pdf"
}
```

**PUT /policies/{policyId}/renew**
```json
Request:
{
  "renewalDate": "2026-11-21"
}

Response (200):
{
  "policyId": "POL-20251121-001",
  "renewalQuoteId": "QT-20261121-001",
  "renewalAmount": 13895,
  "status": "renewal_pending",
  "validUntil": "2026-12-05T23:59:59Z"
}
```

---

#### 5.3.5 Claim Endpoints

**POST /claims**
```json
Request:
{
  "policyId": "POL-20251121-001",
  "incidentDate": "2025-11-20",
  "incidentType": "accident",
  "claimDescription": "Motor vehicle accident on highway",
  "claimAmount": 150000,
  "documents": [
    {
      "type": "police_report",
      "url": "https://cdn.insuremo.com/claims/police_report.pdf"
    }
  ]
}

Response (201):
{
  "claimId": "CLM-20251121-001",
  "policyId": "POL-20251121-001",
  "claimNumber": "CLM/2025/001",
  "claimAmount": 150000,
  "status": "submitted",
  "submittedAt": "2025-11-21T12:00:00Z",
  "estimatedSettlementDate": "2025-12-05"
}
```

**GET /claims/{claimId}**
```json
Response (200):
{
  "claimId": "CLM-20251121-001",
  "claimNumber": "CLM/2025/001",
  "policyId": "POL-20251121-001",
  "claimAmount": 150000,
  "status": "under_review",
  "statusHistory": [
    {
      "status": "submitted",
      "timestamp": "2025-11-21T12:00:00Z",
      "notes": "Claim received"
    },
    {
      "status": "assigned",
      "timestamp": "2025-11-21T13:00:00Z",
      "notes": "Assigned to adjuster John Smith"
    }
  ],
  "adjusterName": "John Smith",
  "nextReviewDate": "2025-11-28",
  "attachments": [...]
}
```

**PUT /claims/{claimId}/update**
```json
Request:
{
  "status": "approved",
  "approvedAmount": 145000,
  "notes": "Approved after document review",
  "settlementDate": "2025-11-30"
}

Response (200):
{
  "claimId": "CLM-20251121-001",
  "status": "approved",
  "approvedAmount": 145000,
  "settlementDate": "2025-11-30",
  "updatedAt": "2025-11-21T14:30:00Z"
}
```

---

#### 5.3.6 Endorsement Endpoints

**POST /endorsements**
```json
Request:
{
  "policyId": "POL-20251121-001",
  "endorsementType": "coverage_change",
  "description": "Add comprehensive coverage",
  "effectiveDate": "2025-12-01",
  "premiumAdjustment": 1500
}

Response (201):
{
  "endorsementId": "END-20251121-001",
  "policyId": "POL-20251121-001",
  "endorsementNumber": "END/2025/001",
  "type": "coverage_change",
  "status": "submitted",
  "premiumAdjustment": 1500,
  "submittedAt": "2025-11-21T15:00:00Z"
}
```

---

#### 5.3.7 Reporting Endpoints

**GET /reports/sales**
```json
Response (200):
{
  "period": "2025-11",
  "metrics": {
    "totalPremium": 5000000,
    "totalPolicies": 450,
    "newPolicies": 120,
    "renewals": 80,
    "avgPremium": 11111.11,
    "conversionRate": 0.35
  },
  "byProduct": [
    {
      "productName": "Motor Insurance",
      "premium": 3000000,
      "policies": 250,
      "percentage": 0.60
    }
  ]
}
```

---

### 5.4 Error Handling

All error responses follow standard format:
```json
Response (4xx/5xx):
{
  "error": {
    "code": "ERR_001",
    "message": "Invalid request parameters",
    "details": {
      "field": "email",
      "issue": "Email format is invalid"
    },
    "timestamp": "2025-11-21T10:00:00Z"
  }
}
```

**Common Error Codes:**
- 400: Bad Request
- 401: Unauthorized
- 403: Forbidden
- 404: Not Found
- 429: Too Many Requests (Rate Limited)
- 500: Internal Server Error

---

## 6. DATA MODELS

### 6.1 Entity Relationship Diagram (ERD)

```
User
├── userId (PK)
├── email
├── passwordHash
├── firstName
├── lastName
├── phone
├── role
├── kycStatus
├── createdAt
└── updatedAt

Product
├── productId (PK)
├── name
├── description
├── coverageOptions (JSON)
├── exclusions (JSON)
├── premiumRules (JSON)
├── status
├── createdAt
└── updatedAt

Quote
├── quoteId (PK)
├── productId (FK)
├── userId (FK)
├── customerInfo (JSON)
├── riskInfo (JSON)
├── premiumAmount
├── taxAmount
├── totalAmount
├── validUntil
├── status
├── documentUrl
├── createdAt
└── updatedAt

Policy
├── policyId (PK)
├── policyNumber
├── quoteId (FK)
├── userId (FK)
├── productId (FK)
├── coverageDetails (JSON)
├── premiumAmount
├── paymentStatus
├── startDate
├── endDate
├── renewalDate
├── status
├── documentUrl
├── certificateUrl
├── createdAt
└── updatedAt

Claim
├── claimId (PK)
├── claimNumber
├── policyId (FK)
├── userId (FK)
├── incidentDate
├── claimDescription
├── claimAmount
├── approvedAmount
├── status
├── assignedAdjuster (FK: User)
├── submittedAt
├── settledAt
└── updatedAt

Endorsement
├── endorsementId (PK)
├── endorsementNumber
├── policyId (FK)
├── type
├── description
├── effectiveDate
├── premiumAdjustment
├── status
├── submittedAt
├── approvedAt
└── updatedAt

Notification
├── notificationId (PK)
├── userId (FK)
├── type (email/sms)
├── subject
├── message
├── recipientAddress
├── status (sent/delivered/failed)
├── sentAt
└── updatedAt

AuditLog
├── auditId (PK)
├── userId (FK)
├── action
├── entityType
├── entityId
├── changes (JSON)
├── ipAddress
├── timestamp
└── details (JSON)

Payment
├── paymentId (PK)
├── policyId (FK)
├── paymentMethod
├── amount
├── transactionId
├── status
├── processedAt
└── updatedAt
```

### 6.2 Database Schema (PostgreSQL)

```sql
CREATE TABLE users (
  user_id UUID PRIMARY KEY,
  email VARCHAR(255) UNIQUE NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  first_name VARCHAR(100),
  last_name VARCHAR(100),
  phone VARCHAR(20),
  role VARCHAR(50) NOT NULL,
  kyc_status VARCHAR(20) DEFAULT 'pending',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE products (
  product_id UUID PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  description TEXT,
  coverage_options JSONB,
  exclusions JSONB,
  premium_rules JSONB NOT NULL,
  status VARCHAR(20) DEFAULT 'active',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE quotes (
  quote_id UUID PRIMARY KEY,
  product_id UUID NOT NULL REFERENCES products(product_id),
  user_id UUID NOT NULL REFERENCES users(user_id),
  customer_info JSONB,
  risk_info JSONB,
  premium_amount DECIMAL(12, 2),
  tax_amount DECIMAL(12, 2),
  total_amount DECIMAL(12, 2),
  valid_until TIMESTAMP,
  status VARCHAR(20) DEFAULT 'pending_review',
  document_url VARCHAR(500),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_product_id (product_id),
  INDEX idx_user_id (user_id),
  INDEX idx_status (status)
);

CREATE TABLE policies (
  policy_id UUID PRIMARY KEY,
  policy_number VARCHAR(50) UNIQUE NOT NULL,
  quote_id UUID NOT NULL REFERENCES quotes(quote_id),
  user_id UUID NOT NULL REFERENCES users(user_id),
  product_id UUID NOT NULL REFERENCES products(product_id),
  coverage_details JSONB,
  premium_amount DECIMAL(12, 2),
  payment_status VARCHAR(20) DEFAULT 'pending',
  start_date DATE,
  end_date DATE,
  renewal_date DATE,
  status VARCHAR(20) DEFAULT 'active',
  document_url VARCHAR(500),
  certificate_url VARCHAR(500),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_policy_number (policy_number),
  INDEX idx_user_id (user_id),
  INDEX idx_status (status)
);

CREATE TABLE claims (
  claim_id UUID PRIMARY KEY,
  claim_number VARCHAR(50) UNIQUE NOT NULL,
  policy_id UUID NOT NULL REFERENCES policies(policy_id),
  user_id UUID NOT NULL REFERENCES users(user_id),
  incident_date DATE,
  claim_description TEXT,
  claim_amount DECIMAL(12, 2),
  approved_amount DECIMAL(12, 2),
  status VARCHAR(20) DEFAULT 'submitted',
  assigned_adjuster UUID REFERENCES users(user_id),
  submitted_at TIMESTAMP,
  settled_at TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_policy_id (policy_id),
  INDEX idx_status (status)
);

CREATE TABLE endorsements (
  endorsement_id UUID PRIMARY KEY,
  endorsement_number VARCHAR(50) UNIQUE NOT NULL,
  policy_id UUID NOT NULL REFERENCES policies(policy_id),
  type VARCHAR(50),
  description TEXT,
  effective_date DATE,
  premium_adjustment DECIMAL(12, 2),
  status VARCHAR(20) DEFAULT 'submitted',
  submitted_at TIMESTAMP,
  approved_at TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_policy_id (policy_id),
  INDEX idx_status (status)
);

CREATE TABLE notifications (
  notification_id UUID PRIMARY KEY,
  user_id UUID NOT NULL REFERENCES users(user_id),
  type VARCHAR(20),
  subject VARCHAR(255),
  message TEXT,
  recipient_address VARCHAR(255),
  status VARCHAR(20) DEFAULT 'pending',
  sent_at TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_user_id (user_id),
  INDEX idx_status (status)
);

CREATE TABLE audit_logs (
  audit_id UUID PRIMARY KEY,
  user_id UUID REFERENCES users(user_id),
  action VARCHAR(100),
  entity_type VARCHAR(50),
  entity_id UUID,
  changes JSONB,
  ip_address VARCHAR(50),
  timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  details JSONB,
  INDEX idx_user_id (user_id),
  INDEX idx_timestamp (timestamp)
);

CREATE TABLE payments (
  payment_id UUID PRIMARY KEY,
  policy_id UUID NOT NULL REFERENCES policies(policy_id),
  payment_method VARCHAR(50),
  amount DECIMAL(12, 2),
  transaction_id VARCHAR(100),
  status VARCHAR(20) DEFAULT 'pending',
  processed_at TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_policy_id (policy_id),
  INDEX idx_status (status)
);
```

---

## 7. SECURITY REQUIREMENTS

### 7.1 Authentication & Authorization

- **Authentication Method:** JWT (JSON Web Tokens) with OAuth2 flow
- **Token Expiration:** 1 hour access token, 7 days refresh token
- **Password Policy:** Minimum 8 characters, uppercase, lowercase, numbers, special characters
- **Multi-Factor Authentication:** Optional 2FA via email/SMS OTP

### 7.2 Data Protection

- **Encryption in Transit:** TLS 1.2+ with perfect forward secrecy
- **Encryption at Rest:** AES-256 for sensitive data in databases
- **Password Hashing:** PBKDF2 with 100,000 iterations or bcrypt with cost 12+
- **Sensitive Data:** PII, payment info masked in logs and UI

### 7.3 API Security

- **Rate Limiting:** 1000 requests/minute per API key, 100 requests/minute per IP for login
- **Input Validation:** All inputs sanitized and validated
- **SQL Injection Prevention:** Parameterized queries, ORM frameworks
- **XSS Prevention:** Output encoding, Content Security Policy headers
- **CSRF Protection:** CSRF tokens, SameSite cookie attribute
- **Dependency Scanning:** Regular vulnerability scanning with OWASP tools

### 7.4 Access Control

- **RBAC Implementation:** Role-based access to features and data
- **Principle of Least Privilege:** Users only have required permissions
- **Audit Logging:** All privileged actions logged
- **Session Management:** Secure session cookies with HttpOnly, Secure flags

### 7.5 Compliance

- **PDPA Compliance:** Personal data collection, usage, and deletion per Thai PDPA
- **Insurance Regulations:** Compliance with Thai Department of Insurance regulations
- **Data Residency:** All data stored within Thailand
- **Backup Security:** Encrypted backups, separate access controls

---

## 8. NON-FUNCTIONAL REQUIREMENTS

### 8.1 Performance Requirements

| Metric | Target | Measurement |
|--------|--------|-------------|
| Quote Generation | < 2 seconds | API response time |
| Page Load Time | < 3 seconds | Frontend rendering |
| API Response Time | < 1 second (p95) | Average response time |
| Database Query | < 500ms (p95) | Query execution time |
| System Throughput | 1000 concurrent users | Load testing |
| Cache Hit Ratio | > 80% | Redis metrics |

### 8.2 Availability & Reliability

| Metric | Target | Implementation |
|--------|--------|-----------------|
| Uptime | 99.5% | Multi-region deployment, auto-failover |
| MTTR | < 15 minutes | Monitoring + alerting + runbooks |
| Backup Frequency | Daily | Automated backups |
| RTO | 4 hours | Disaster recovery infrastructure |
| RPO | 1 hour | Frequent database snapshots |

### 8.3 Scalability

- **Horizontal Scaling:** Microservices can scale independently
- **Database Scaling:** Read replicas for reporting, sharding for large datasets
- **Caching Layer:** Redis cluster for distributed caching
- **Message Queue:** Kafka for handling high-volume events
- **Load Balancing:** Kubernetes ingress with round-robin and health checks

### 8.4 Usability

- **Responsive Design:** Mobile-first approach, works on all screen sizes
- **Accessibility:** WCAG 2.1 Level AA compliance
- **Multi-Language:** Thai and English interfaces
- **UI Consistency:** Design system with reusable component library
- **User Support:** In-app help, tooltips, documentation

---

## 9. TECHNOLOGY STACK

### 9.1 Frontend

| Component | Technology | Version |
|-----------|-----------|---------|
| Framework | Next.js | 14.0+ |
| Library | React | 18.0+ |
| Language | TypeScript | 5.0+ |
| Styling | Tailwind CSS | 3.0+ |
| State Management | Redux Toolkit | 1.9+ |
| HTTP Client | Axios | 1.6+ |
| Form Management | React Hook Form | 7.0+ |
| UI Components | Material-UI or Ant Design | Latest |
| Testing | Jest + React Testing Library | Latest |

### 9.2 Backend (Microservices)

| Component | Technology | Version |
|-----------|-----------|---------|
| Language | Java | 11+ / 17+ |
| Framework | Spring Boot | 2.7+ / 3.0+ |
| Build Tool | Maven | 3.8+ |
| API Gateway | Spring Cloud Gateway | 3.0+ |
| Service Registry | Eureka | 2.0+ |
| Config Server | Spring Cloud Config | 3.0+ |
| Testing | JUnit 5 + Mockito | Latest |
| Logging | SLF4J + Logback | Latest |
| Monitoring | Micrometer | Latest |

### 9.3 Data & Storage

| Component | Technology | Version |
|-----------|-----------|---------|
| Primary Database | PostgreSQL | 13.0+ |
| NoSQL Database | MongoDB | 5.0+ / 6.0+ |
| Cache | Redis | 6.0+ / 7.0+ |
| Message Queue | Apache Kafka | 2.8+ / 3.0+ |
| Search Engine | Elasticsearch | 8.0+ |
| Object Storage | AWS S3 / Azure Blob | Latest |

### 9.4 DevOps & Infrastructure

| Component | Technology | Purpose |
|-----------|-----------|---------|
| Containerization | Docker | Container images |
| Orchestration | Kubernetes | Container management |
| CI/CD | Jenkins / GitHub Actions | Automated deployment |
| Configuration | Terraform / CloudFormation | Infrastructure as Code |
| Monitoring | Prometheus + Grafana | Metrics and dashboards |
| Logging | ELK Stack (Elasticsearch, Logstash, Kibana) | Centralized logging |
| Tracing | Jaeger / Zipkin | Distributed tracing |
| Security Scanning | SonarQube + Trivy | Code quality and vulnerability |

---

## 10. DEPLOYMENT & DEVOPS

### 10.1 CI/CD Pipeline

```
Code Commit
    ↓
[Stage 1] Unit Testing & Code Quality
    - Run unit tests (80%+ coverage)
    - SonarQube analysis (Grade A minimum)
    - Dependency vulnerability scan
    ↓
[Stage 2] Build & Artifact Creation
    - Build Docker images
    - Push to container registry
    - Generate API documentation
    ↓
[Stage 3] Integration Testing
    - Deploy to staging environment
    - Run integration tests
    - Run API tests
    - Run E2E tests
    ↓
[Stage 4] Security Testing
    - SAST (static application security testing)
    - DAST (dynamic application security testing)
    - Container vulnerability scan
    ↓
[Stage 5] Performance Testing
    - Load testing (1000 concurrent users)
    - Performance regression testing
    ↓
[Stage 6] Production Deployment
    - Blue-green deployment strategy
    - Canary testing (5% traffic)
    - Full rollout
    - Health checks and monitoring
```

### 10.2 Environment Setup

**Development Environment:**
- Local Kubernetes cluster (Docker Desktop / Minikube)
- PostgreSQL and MongoDB locally
- Redis locally for caching
- Kafka for local testing

**Staging Environment:**
- Replica of production infrastructure
- Full data volume testing
- Pre-production security validation

**Production Environment:**
- Multi-region deployment
- Auto-scaling enabled
- Backup and disaster recovery setup
- Full monitoring and alerting

### 10.3 Deployment Strategy

- **Blue-Green Deployment:** Zero-downtime updates
- **Canary Releases:** Gradual rollout to subset of users
- **Feature Flags:** Runtime control of feature releases
- **Automated Rollback:** Automatic rollback on health check failure

---

## 11. TESTING STRATEGY

### 11.1 Unit Testing

- **Coverage Target:** 80% minimum
- **Framework:** JUnit 5 (backend), Jest (frontend)
- **Execution:** Every commit via pre-commit hooks
- **Mocking:** Mockito (backend), Jest mocks (frontend)

### 11.2 Integration Testing

- **Scope:** Service-to-service interactions
- **Database:** Test container databases
- **API Testing:** Postman / REST Assured
- **Execution:** As part of CI/CD pipeline

### 11.3 End-to-End Testing

- **Tools:** Selenium / Cypress / Playwright
- **Scenarios:** Critical user journeys (quote → policy → claim)
- **Environments:** Staging environment
- **Execution:** Daily scheduled tests

### 11.4 Performance Testing

- **Load Testing:** JMeter / Locust
- **Target:** 1000 concurrent users
- **Metrics:** Response time, throughput, error rate
- **Execution:** Weekly in staging

### 11.5 Security Testing

- **SAST:** SonarQube, Checkmarx
- **DAST:** OWASP ZAP, Burp Suite
- **Dependency Scanning:** Snyk, OWASP Dependency-Check
- **Execution:** Pre-production phase

### 11.6 User Acceptance Testing (UAT)

- **Duration:** 2 weeks before production
- **Participants:** Business stakeholders, end users
- **Scenarios:** Business-critical workflows
- **Sign-off:** Formal approval before release

---

## 12. FUTURE ENHANCEMENTS

### 12.1 Phase 2 Features (Q2 2026)

- Mobile application (iOS/Android)
- Advanced AI-based fraud detection
- Real-time chat support
- Automated document verification
- Integration with government systems

### 12.2 Phase 3 Features (Q4 2026)

- Blockchain-based policy verification
- IoT sensor integration for claims
- Machine learning pricing optimization
- Peer-to-peer insurance marketplace
- Cryptocurrency payment support

### 12.3 Long-term Roadmap

- Expansion to other insurance types (life, health)
- International expansion
- API marketplace for partners
- Advanced analytics and predictive modeling

---

## APPENDIX A: GLOSSARY

| Term | Definition |
|------|-----------|
| Endorsement | Amendment or modification to an existing insurance policy |
| Premium | Amount charged for insurance coverage |
| Deductible | Amount the policyholder pays before insurance covers the rest |
| Claim Settlement | Payment made by insurance to settle an approved claim |
| Policy Lapse | Termination of policy due to non-payment of premium |
| Risk Assessment | Process of evaluating insurance risk |
| Coverage | Areas or types of loss covered by insurance |
| Exclusion | Specific situations or items not covered by insurance |

---

## APPENDIX B: ACRONYMS

| Acronym | Full Form |
|---------|-----------|
| API | Application Programming Interface |
| JWT | JSON Web Token |
| RBAC | Role-Based Access Control |
| ORM | Object-Relational Mapping |
| CI/CD | Continuous Integration / Continuous Deployment |
| SAST | Static Application Security Testing |
| DAST | Dynamic Application Security Testing |
| RTO | Recovery Time Objective |
| RPO | Recovery Point Objective |
| KPI | Key Performance Indicator |
| TAM | Total Addressable Market |

---

## APPENDIX C: REFERENCES

- InsureMO Platform Documentation
- OpenAPI 3.0 Specification
- IEEE Standard for Software Requirements Specifications
- Thai Department of Insurance Regulatory Requirements
- OWASP Security Guidelines
- Kubernetes Best Practices
- Java Spring Boot Documentation
- Next.js Documentation

---

**Document Version:** 1.0  
**Last Updated:** November 21, 2025  
**Next Review:** December 21, 2025  
**Document Owner:** Product Management  
**Approved By:** [Project Sponsor]
