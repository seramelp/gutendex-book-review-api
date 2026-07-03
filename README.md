# Book Review API

A Spring Boot REST API that integrates with the Gutendex API to search books and manage local book reviews using SQLite.

## Features

- Search books by title
- View detailed book information
- Create book reviews
- Calculate average ratings
- View top-rated books
- View monthly rating statistics
- Swagger/OpenAPI documentation
- Docker support

## Technologies

- Java 21
- Spring Boot 4
- Spring Data JPA
- SQLite
- Maven
- Swagger / OpenAPI
- Docker

## Running the Application

### Using Maven

```bash
./mvnw spring-boot:run
```

### Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

### Docker

```bash
docker compose up --build
```

## Project Documentation

For a detailed explanation of the application's architecture, project structure, design decisions, request flow, database design, and implementation details, please refer to:

[IMPLEMENTATION_NOTES.md](IMPLEMENTATION_NOTES.md)

This document includes:

- Project architecture
- Layer responsibilities
- Project structure
- Request flow
- Database design
- Technical decisions
- Docker support
- Assumptions
- Future improvements
