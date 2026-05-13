# API Gateway Simulation System

Spring Boot application that simulates an API Gateway with routing, request logging, and API key validation.

---

# Features

- API Gateway Routing Simulation
- User Service Simulation
- Order Service Simulation
- Product Service Simulation
- API Key Validation
- Request Logging
- Database Integration
- Swagger Documentation
- Exception Handling

---

# Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Lombok
- Swagger OpenAPI

---

# Project Architecture

- Controller Layer
- Service Layer
- Repository Layer
- Entity Layer
- Filter Layer
- Exception Layer

---

# API Endpoints

## Users API
GET /api/users

## Orders API
GET /api/orders

## Products API
GET /api/products

## Logs API
GET /api/logs

---

# API Key Validation

All APIs require:

Header:
X-API-KEY: kiran123

---

# Database

Database Name:

api_gateway_db

---

# Swagger

http://localhost:8080/swagger-ui.html

---

# Run Project

## Maven

```bash
mvn spring-boot:run
```

---

# Developed By

Shanmuga Sri Udaykiran M S