# URL Shortener

A modern URL shortening service built with Clean Architecture using Java and Spring Boot.

This project was designed to go beyond a simple CRUD application by focusing on real backend engineering concepts such as caching, asynchronous processing, layered responsibilities, exception handling, containerization, and automated tests.

---

# Features

## Core Features

* Generate short URLs from original URLs
* Redirect users efficiently using short codes
* Update URL destination dynamically
* Enable or disable shortened URLs
* Detailed click tracking
* Redis cache integration
* Asynchronous click processing
* Global exception handling
* Unit tests with Mockito and JUnit
* Dockerized environment

---

# Technologies

## Backend

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* MariaDB
* Redis
* Swagger

## Testing

* JUnit 5
* Mockito

## DevOps

* Docker
* Docker Compose

---

# Architecture

This project follows a simplified version of Clean Architecture.

```text
Controller
   ↓
Use Case
   ↓
Repository Interface
   ↓
Infrastructure Implementation
   ↓
Database / Redis
```

## Layer Responsibilities

### Domain

Contains the business entities.

Examples:

* Url
* Click

---

### Application

Contains business rules and use cases.

Examples:

* CreateShortUrlUseCase
* RedirectUrlUseCase
* UpdateUrlUseCase
* SetActiveUrlStatusUseCase

---

### Infrastructure

Contains external implementations.

Examples:

* JPA repositories
* Redis cache implementation
* Database entities
* Async processing implementation

---

### Interfaces

Contains the HTTP layer.

Examples:

* Controllers
* Request/Response DTOs
* Exception handlers

---

# Redirect Flow

```text
Request
   ↓
Redis lookup
   ↓ HIT
Return cached URL

   ↓ MISS
Database lookup
   ↓
Save result into Redis
   ↓
Track click asynchronously
   ↓
Redirect user
```

---

# Click Tracking

Each redirect stores:

* Access date and time
* IP address
* User-Agent

This tracking is processed asynchronously to avoid slowing down redirects.

---

# Cache Strategy

This project uses Redis with a cache-aside strategy.

## Flow

### Cache HIT

The URL is returned directly from Redis.

### Cache MISS

The URL is fetched from MariaDB and then stored in Redis.

### Cache Invalidation

When a URL is updated, its cache entry is removed to avoid stale data.

---

# Running the Project

## Requirements

* Docker
* Docker Compose

---

## Run with Docker Compose

```bash
docker compose up --build
```

The following services will be started:

* App
* MariaDB
* Redis

---

# Environment Variables

| Variable                         | Default Value |
|----------------------------------|----------------|
| APP_PORT                         | 8080 |
| SERVER_SERVLET_CONTEXT_PATH      | /api |
| SPRING_APPLICATION_NAME          | url-shortener |
| DATABASE_HOST                    | mariadb |
| DATABASE_PORT                    | 3306 |
| DATABASE_EXTERNAL_PORT           | 3306 |
| DATABASE_NAME                    | url_shortener |
| DATABASE_USERNAME                | root |
| DATABASE_PASSWORD                | root |
| REDIS_HOST                       | redis |
| REDIS_PORT                       | 6379 |
| REDIS_EXTERNAL_PORT              | 6379 |
| DDL_AUTO                         | update |
| SHOW_SQL                         | true |
| FORMAT_SQL                       | true |
| HIBERNATE_SQL_LOG_LEVEL          | DEBUG |

---

# API Endpoints

| Method | Endpoint              | Description              |
| ------ | --------------------- | ------------------------ |
| POST   | /api/urls             | Create short URL         |
| GET    | /api/urls/{code}      | Redirect to original URL |
| PUT    | /api/urls/{id}        | Update original URL      |
| PATCH  | /api/urls/{id}/status | Enable or disable URL    |

# Swagger
/api/swagger-ui/index.html#/

---

# Exception Handling

The application uses a global exception handler with custom exceptions.

Examples:

* Resource not found

---

# Tests

Unit tests were implemented for the main business rules using:

* JUnit 5
* Mockito

Examples:

* Cache hit behavior
* Cache miss behavior
* URL update flow
* URL status update
* Exception scenarios

---

# Docker Volumes

Docker volumes are used to persist:

* MariaDB data
* Redis data

This allows containers to be recreated without losing data.

---

# Future Improvements

Possible future improvements:

* URL expiration
* Malicious URL detection
* Authentication and authorization
* Analytics dashboard
* Rate limiting
* QR code generation

---

# Learning Goals

This project was created to practice:

* Clean Architecture
* Backend design
* Caching strategies
* Asynchronous processing
* Automated testing
* Docker containerization
* API design

---
