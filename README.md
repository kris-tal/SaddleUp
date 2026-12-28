# SaddleUp

*Equestrian booking and stable management platform.*

## Overview

SaddleUp is a web application that simplifies riding lesson reservations and riding stable management. It allows riders to discover riding stables, manage their memberships, check horse availability, and book riding lessons, while providing stable owners with tools to manage their horses, members, and reservations.

## User Roles

| Role | Description |
| --- | --- |
| Rider | Discovers riding stables, manages memberships, and books riding lessons. |
| Stable Owner | Manages a riding stable, its horses, members, and reservations. |
| Administrator | Oversees user accounts and riding stable profiles. |

## Functional Requirements

1. **Authentication** - account registration, login, and logout for riders and stable owners.
2. **User Profile Management** - viewing and editing personal information, with role-based access restrictions.
3. **Stable Management** - managing a riding stable profile and accessing its horses, members, membership requests, and reservations.
4. **Horse Management** - adding, editing, and removing horses.
5. **Stable Discovery** - browsing and searching riding stables, with extended information available to stable members.
6. **Membership Management** - submitting, accepting, and rejecting membership requests, tracking their status, and managing stable members.
7. **Availability Calendar and Booking** - checking horse availability and booking 60-minute riding lessons, with automatic confirmation and prevention of overlapping reservations.
8. **Reservation Management** - viewing upcoming and historical reservations, cancelling upcoming reservations, and managing reservation visibility for stable owners.
9. **Administration** - viewing user accounts and riding stable profiles, and blocking user accounts.
10. **Horse Assignment** - specifying which horses individual stable members are permitted to book.
11. **Temporary Horse Unavailability** - marking horses as unavailable for specified periods.

## Tech Stack

| Backend | Frontend | Database |
| --- | --- | --- |
| Java 25 | TypeScript | PostgreSQL |
| Spring Boot 4 | React | Flyway |
| Gradle (Kotlin DSL) | Vite | |

## Testing

| Backend | Frontend |
| --- | --- |
| Kotlin | Vitest |
| JUnit | React Testing Library |
| Testcontainers | jsdom |

## Development Infrastructure

- Docker Compose for local database management.
