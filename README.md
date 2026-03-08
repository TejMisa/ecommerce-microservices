# 🛒 E-Commerce Microservices

A production-style microservices e-commerce system built with Java 21 + Spring Boot.

## Architecture

User Service ←──── Order Service ────→ Product Service
   (8081)              (8083)               (8082)


## Services
| Service | Port | Description |
|---------|------|-------------|
| User Service | 8081 | Registration, Login, User CRUD |
| Product Service | 8082 | Product CRUD, Search, Filter |
| Order Service | 8083 | Order placement, Status management |

## Tech Stack
- Java 21
- Spring Boot 3.4.3
- Spring Cloud OpenFeign (inter-service communication)
- Spring Security
- Spring Data JPA
- H2 Database
- Lombok
- Maven

## Features
- ✅ User registration and login with BCrypt password encoding
- ✅ Product management with category and price filtering
- ✅ Order placement with stock validation
- ✅ Auto price calculation
- ✅ Cross service communication via FeignClient
- ✅ Global exception handling
- ✅ Input validation

## Running Locally

### Start all services:
```bash
# Terminal 1
cd user-service && mvnw spring-boot:run

# Terminal 2
cd product-service && mvnw spring-boot:run

# Terminal 3
cd order-service && mvnw spring-boot:run
```

## Roadmap
- Phase 2 — Docker + Kafka + JWT + AOP
- ⬜ Phase 3 — Kubernetes + API Gateway + Monitoring