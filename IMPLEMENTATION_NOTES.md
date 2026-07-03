# Book Review API

## Implementation Notes

---

# Overview

This project implements a RESTful API using Spring Boot that allows users to search books from the Gutendex API and manage local book reviews.

The application follows a layered architecture, separating controllers, services, repositories, mappers, clients, and DTOs in order to keep responsibilities isolated and the code maintainable.

Book metadata is always retrieved from the external Gutendex API, while reviews and ratings are stored locally using SQLite.

---

# Technologies

- Java 21
- Spring Boot 4
- Spring Web
- Spring Data JPA
- Hibernate ORM
- SQLite
- Maven
- Swagger / OpenAPI
- Docker
- Docker Compose
- Lombok

---

# Features

- Search books by title
- Retrieve detailed book information
- Create book reviews
- Calculate average rating
- View top-rated books
- View monthly rating statistics
- Global exception handling
- Bean validation
- Swagger/OpenAPI documentation
- Docker support
- In-memory caching

---

# Project Structure

```
bookreview
│
├── src
│   ├── main
│   │
│   ├── java
│   │   └── com.morotech.bookreview
│   │
│   │       ├── client
│   │       │     ├── GutendexApiClient
│   │       │     └── dto
│   │       │            ├── GutendexAuthorResponse
│   │       │            ├── GutendexBookResponse
│   │       │            └── GutendexSearchResponse
│   │       │
│   │       ├── config
│   │       │     ├── CacheConfig
│   │       │     ├── OpenApiConfig
│   │       │     └── RestClientConfig
│   │       │
│   │       ├── constant
│   │       │     ├── ApiMessages
│   │       │     └── ApiPaths
│   │       │
│   │       ├── controller
│   │       │     ├── BookController
│   │       │     └── ReviewController
│   │       │
│   │       ├── dto
│   │       │
│   │       │     ├── common
│   │       │     │     ├── ApiResponse
│   │       │     │     └── ApiErrorResponse
│   │       │     │
│   │       │     ├── request
│   │       │     │     └── CreateReviewRequest
│   │       │     │
│   │       │     └── response
│   │       │           ├── AuthorResponse
│   │       │           ├── BookSummaryResponse
│   │       │           ├── BookDetailsResponse
│   │       │           ├── BookSearchResultResponse
│   │       │           ├── MonthlyRatingResponse
│   │       │           ├── ReviewResponse
│   │       │           └── TopRatedBookResponse
│   │       │
│   │       ├── entity
│   │       │     └── Review
│   │       │
│   │       ├── exception
│   │       │     ├── ExternalApiException
│   │       │     ├── ResourceNotFoundException
│   │       │     └── GlobalExceptionHandler
│   │       │
│   │       ├── mapper
│   │       │     ├── BookMapper
│   │       │     └── ReviewMapper
│   │       │
│   │       ├── repository
│   │       │     └── ReviewRepository
│   │       │
│   │       ├── service
│   │       │     ├── BookCatalogService
│   │       │     └── ReviewService
│   │       │
│   │       └── BookReviewApplication
│   │
│   └── resources
│          └── application.properties
│
├── Dockerfile
├── docker-compose.yml
├── README.md
├── pom.xml
└── book-review.db
```

---

# Layer Responsibilities

# REST Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /api/books | Search books |
| GET | /api/books/{id} | Get book details |
| POST | /api/reviews | Create review |
| GET | /api/reviews/top-rated | Top rated books |
| GET | /api/books/{id}/monthly-ratings | Monthly ratings |

---

## Controller

Receives HTTP requests and returns API responses.

Classes:

- BookController
- ReviewController

---

## Service

Contains the business logic.

Responsibilities:

- communicate with Gutendex
- combine external data with local reviews
- calculate statistics
- validate business rules

Classes:

- BookCatalogService
- ReviewService

---

## Client

Responsible for calling the external Gutendex REST API.

Class:

- GutendexApiClient

---

## Repository

Provides database access through Spring Data JPA.

Class:

- ReviewRepository

---

## Mapper

Converts objects between external models, entities and API DTOs.

Classes:

- BookMapper
- ReviewMapper

---

## DTO

Defines the request and response objects exchanged with the API.

Request DTOs

- CreateReviewRequest

Response DTOs

- BookDetailsResponse
- BookSummaryResponse
- BookSearchResultResponse
- ReviewResponse
- TopRatedBookResponse
- MonthlyRatingResponse
- AuthorResponse

Common DTOs

- ApiResponse
- ApiErrorResponse

---

## Entity

Represents the database model.

Class:

- Review

---

## Exception Handling

Centralized exception handling using @RestControllerAdvice.

Custom Exceptions

- ResourceNotFoundException
- ExternalApiException

---

## Dependencies Diagram

```
Client
│
▼
Controllers
│
▼
Services
│
├──────────────► GutendexApiClient
│                     │
│                     ▼
│                Gutendex REST API
│
▼
Repositories
│
▼
SQLite
```

# High-Level Architecture

```
                Client
      (Swagger / Postman)

                │
                │ HTTP
                ▼

      Spring Boot REST API

 ┌───────────────────────────────┐
 │         Controllers           │
 ├───────────────────────────────┤
 │          Services             │
 ├───────────────────────────────┤
 │          Mappers              │
 ├───────────────────────────────┤
 │        Repositories           │
 └──────────────┬────────────────┘
                │
        ┌───────┴────────┐
        │                │
        ▼                ▼

   Gutendex API      SQLite Database
                     (Reviews only)
```

---

# Request Flow

## Search Books

```
Client

↓

BookController

↓

BookCatalogService

↓

GutendexApiClient

↓

Gutendex REST API
```

---

## Book Details

```
Client

↓

BookController

↓

BookCatalogService

↓

GutendexApiClient

↓

ReviewService

↓

ReviewRepository

↓

SQLite
```

---

## Create Review

```
Client

↓

ReviewController

↓

ReviewService

↓

GutendexApiClient
(validate book exists)

↓

ReviewRepository

↓

SQLite
```

---

# Database Design

Only reviews are stored locally.

Table:

```
reviews
```

Columns

| Column | Description |
|----------|-------------|
| id | Primary Key |
| book_id | Gutendex Book ID |
| rating | Rating (0-5) |
| review_text | User review |
| created_at | Creation timestamp |

---

# Technical Decisions

## Spring Boot

Chosen for rapid REST API development and dependency injection.

---

## Spring Data JPA

Used to simplify CRUD operations and database access.

---

## SQLite

Lightweight database suitable for this coding challenge.

---

## RestClient

Used for communication with the external Gutendex REST API.

---

## DTO + Mapper Pattern

External API models are isolated from the application's response models.

This prevents coupling with third-party APIs.

---

## Caching

Book searches and book details are cached in memory to reduce repeated API calls.

---

## Exception Handling

Centralized exception handling provides consistent API error responses.

---

# Docker Support

The application includes:

- Dockerfile
- docker-compose.yml

Run:

```bash
docker compose up --build
```

---

# Assumptions

- Authentication is outside the project scope.
- Gutendex is considered the source of truth.
- Only reviews are persisted locally.
- SQLite is used for simplicity.
- Monthly ratings are calculated in Java to avoid database-specific SQL functions.

---

# Future Improvements

Possible enhancements include:

- Authentication & Authorization
- User management
- PostgreSQL migration
- Integration tests
- Unit test coverage
- Logging improvements
- Pagination for reviews
- Review update/delete endpoints