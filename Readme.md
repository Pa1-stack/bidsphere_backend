# BidSphere – AI-Enabled Online Auction Platform

## Project Overview

BidSphere is a backend application designed to facilitate online auctions, product management, secure authentication, bidding and payment processing.

The project is being developed incrementally using Java and Spring Boot, with the goal of implementing a scalable microservices-based architecture.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Application framework |
| Maven | Build and dependency management |
| Spring Web | REST API development |
| Spring Data JPA | Data persistence |
| Hibernate | Object-relational mapping |
| MySQL | Development database |
| HikariCP | Database connection pooling |
| Spring Security | Authentication and authorization |
| JWT (HS256) | Stateless authentication |
| BCrypt | Password hashing |
| Jakarta Validation | Request validation |
| Postman | API testing |

## Current Features

- Product CRUD operations
- Seller registration and login
- Request and response DTOs
- Request validation
- Global exception handling using RestControllerAdvice
- Database connection pooling using HikariCP
- BCrypt password hashing
- JWT generation and validation
- Custom JWT authentication filter (under development)
- Role-based access control (under development)

## Application Architecture

Client → Controller → Service → Repository → MySQL

## Project Structure

```text
src/main/java/com/bidsphere/bidsphere_backend/
├── config/
├── controller/
├── dto/
├── entity/
├── enums/
├── exception/
├── filter/
├── repository/
├── service/
└── BidsphereBackendApplication.java
```

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register seller |
| POST | /api/auth/login | Authenticate user |
| GET | /api/products | Retrieve products |
| GET | /api/products/{id} | Retrieve product |
| POST | /api/products | Create product |
| PUT | /api/products/{id} | Update product |
| DELETE | /api/products/{id} | Delete product |

## Getting Started

Prerequisites: Java 21, Maven, MySQL and Git.

Create the database:

```sql
CREATE DATABASE bidsphere;
```

Configure the DB_URL, DB_USERNAME, DB_PASSWORD and JWT_SECRET environment variables.

Run the application:

```bash
mvn spring-boot:run
```

Base URL: http://localhost:8080

## Development Roadmap

- Resource ownership authorization
- Pagination and sorting
- Redis caching
- Microservices architecture
- PostgreSQL
- REST-based inter-service communication
- Eureka service discovery
- Spring Cloud Gateway
- API rate limiting
- Apache Kafka
- WebSocket-based real-time bidding
- Payment integration
- AI-powered auction services
- Automated testing

## Project Status

Under active development. The current implementation is a backend learning project. JWT filter integration and RBAC require further debugging. The planned distributed architecture has not yet been implemented.

## Author

Pavan Madhavrao Gorade
