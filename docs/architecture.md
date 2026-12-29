# Architecture

## Architectural Overview

### Modular Monolith

The backend is divided into modules but runs as a single application. This keeps development, deployment, and database transactions simple. Microservices are not needed for the current project scope.

---

### Hexagonal Architecture

Business logic is separated from infrastructure, such as the database and REST API, using ports and adapters. JPA annotations are allowed in domain entities to avoid maintaining separate domain and database models.

---

### Package by Feature

Code is grouped by functionality rather than technical layers. This keeps related code together and makes individual features easier to find, understand, and maintain.

---

### Domain Model and Service Layer

Domain objects contain both data and business logic. Services coordinate application operations, manage transactions, and access repositories. This keeps business rules separate from the code responsible for executing application operations.

---

### Persistence

PostgreSQL stores application data and ensures data consistency through transactions and database constraints. Spring Data JPA and Hibernate handle database access and object-relational mapping. Flyway manages database schema changes, while Hibernate validates the schema.

---

### Frontend–Backend Communication

The React frontend communicates with the backend through a REST API using JSON. DTOs are used to exchange data without exposing domain entities. The backend is responsible for enforcing business rules and access control.

---

### Authentication and Session Management

Authentication is handled by Spring Security using server-side HTTP sessions. This simplifies session management, logout, and session invalidation when an account is blocked. JWT-based authentication is not needed for the current application.

---

## Module Design

### Module Boundaries

The backend is divided into five business modules.

| Module | Responsibility |
|---|---|
| `account` | User accounts, registration, profiles, and account blocking |
| `stable` | Stable profiles, discovery, and opening hours |
| `horse` | Horse management and temporary unavailability |
| `membership` | Membership requests, memberships, and horse booking permissions |
| `reservation` | Reservations, calendars, cancellations, and reservation history |

---

### Module Isolation

Business modules are implemented as separate packages within a single Gradle project. ArchUnit tests enforce module boundaries and dependency rules.

---

### Internal Module Structure

Each module is divided into domain, application, and adapter packages. Outgoing port interfaces are defined in `application.port`, while their implementations are placed in the corresponding adapter packages. Incoming adapters can access application services directly.

```text
module
├── domain
├── application
│   └── port
└── adapter
    ├── web
    └── persistence
```
---

### Dependency Rules

- The domain does not depend on application or adapter packages.
- The application does not depend on adapters.
- Adapters do not depend on each other.
- Adapters can access the domain model.
- JPA annotations in the domain and Spring annotations in the application layer are allowed.

---

### Inter-module Communication

Modules communicate through their public API, defined in the `api` package. Direct access to another module's domain model, repositories, and internal services is not allowed. Public APIs are introduced when needed.

---

### Cross-module Events

Synchronous Spring application events are used when an operation needs to trigger changes in another module without introducing circular dependencies. Event handling takes place within the same transaction. No external messaging infrastructure is required.

---

### Internal Library

Reusable components are placed in the `lib` package, which acts as an internal library. It does not depend on business modules or contain module-specific business logic. It remains part of the main Gradle project to avoid additional build and dependency management overhead.