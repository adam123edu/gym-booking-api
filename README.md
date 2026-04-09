# Gym Class Booking API

A Rest Api for managing gym classes and bookings with Spring Boot

## Includes
- Java 21
- Spring Boot 4
- Spring Web
- Spring Data JPA
- Spring Security
- H2 in memory Database
- Validation
- Junit, Mockito

## Features
# Notes API

A REST API for managing notes with Spring Boot.

## Includes
- Java 21
- Spring Boot 4
- Spring Web
- Spring Data Jpa
- Spring Security
- H2 in memory
- Validation
- JUNIT 5, Mock, Mockito

## Features
- Create, read, update and delete gym classes
- Book participants to classes
- Capacity limit (409 Conflict)
- Pagination support
- Validation and global exception handling
- JWT authentication with roles

## Security
Authentication is done with BearerTokens

Flow:
- POST /auth/login → returns JWT token
- Token is sent in header: `Authorization: Bearer <token>`

Users:
- admin / password → ROLE_ADMIN
- user / password → ROLE_USER (register via API)

Access rules:
- GET /classes/** → public
- POST /classes → ADMIN
- POST /classes/{id}/bookings → USER, ADMIN
- DELETE /bookings/{id} → ADMIN

## Run Application

```bash
mvn spring-boot:run
```
## Run Tests
```bash
mvn test
```