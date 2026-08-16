# Library Management System

A backend application developed with Java and Spring Boot as part of the DevJoint Internship Program.

The project implements a layered RESTful architecture for managing books, authors, members, and loans. During Week 4, the application was extended with advanced Spring Boot features focused on data access, file management, background processing, asynchronous execution, caching, configuration management, and API documentation.

---

## Author

**Xədicə Əhmədova**

Java Backend Developer

---

## Project Overview

The Library Management System provides a REST API for managing library resources and demonstrates practical implementation of commonly used backend development patterns and Spring Boot features.

The Week 4 implementation focuses on extending the existing application with the following capabilities:

- Advanced Spring Data JPA queries
- Pagination and sorting
- Search and dynamic filtering
- JPQL and native SQL queries
- EntityGraph-based data fetching
- Multipart file upload and download
- File type and size validation
- Scheduled file cleanup
- Asynchronous notification processing
- Application-level caching
- Cache invalidation
- Externalized application configuration
- Environment-based configuration
- Swagger/OpenAPI documentation

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Spring Boot | Application framework |
| Spring Web | REST API implementation |
| Spring Data JPA | Data access layer |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Maven | Build and dependency management |
| Lombok | Boilerplate code reduction |
| MapStruct | DTO and Entity mapping |
| Spring Validation | Request validation |
| Spring Cache | Application caching |
| Spring Scheduling | Scheduled background tasks |
| Spring Async | Asynchronous processing |
| Springdoc OpenAPI | API documentation |
| Git | Version control |
| GitHub | Source code management |

---

# Architecture

The project follows a layered architecture in order to maintain separation of concerns and make the application easier to maintain and extend.

```text
Client
   |
   v
Controller Layer
   |
   v
Service Layer
   |
   v
Repository Layer
   |
   v
PostgreSQL





Controller
    |
    +---- DTO
    |
    v
Service
    |
    +---- Mapper
    |
    +---- Specification
    |
    +---- Notification Service
    |
    +---- File Storage Service
    |
    v
Repository
    |
    v
PostgreSQL




@Scheduled
    |
    v
ScheduledCleanupService
    |
    v
File System
