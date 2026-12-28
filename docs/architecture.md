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