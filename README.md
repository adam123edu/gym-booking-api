# Gym Class Booking API

A REST API for a gym: admins manage classes, members book spots. It is built with Spring Boot and Spring Security, uses JWT for authentication and role-based access, and enforces class capacity.

## Tech stack

- Java 21, Spring Boot 4
- Spring Web, Spring Data JPA, Bean Validation
- Spring Security with JWT and roles (`ADMIN`, `USER`)
- H2 in-memory database, seeded via `data.sql`
- JUnit 5, Mockito, MockMvc
- OpenAPI / Swagger UI

## Features

- CRUD for gym classes, with search and pagination
- Booking participants into classes
- Capacity limit: a full class returns `409 Conflict`
- Validation and a global exception handler that returns consistent error responses
- Layered design: controller, service, repository, DTOs

## Security

`POST /auth/login` returns a JWT. Send it as `Authorization: Bearer <token>`.

| Endpoint | Access |
|---|---|
| `GET /classes/**` | Public |
| `POST /classes`, `PUT /classes/{id}`, `DELETE /classes/{id}` | ADMIN |
| `POST /classes/{id}/bookings` | USER, ADMIN |
| `DELETE /bookings/{id}` | ADMIN |

Seeded test users: `admin` / `password` (ADMIN). New users can register via `POST /auth/register`.

## API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/register` | Register a user |
| POST | `/auth/login` | Log in, receive a JWT |
| GET | `/classes` | List classes (paginated) |
| GET | `/classes/{id}` | Get one class |
| GET | `/classes/search` | Search classes |
| POST | `/classes` | Create a class |
| PUT | `/classes/{id}` | Update a class |
| DELETE | `/classes/{id}` | Delete a class |
| POST | `/classes/{id}/bookings` | Book a spot |
| GET | `/classes/{id}/bookings` | List bookings for a class |
| DELETE | `/bookings/{id}` | Cancel a booking |

Example requests are in [generated-requests.http](generated-requests.http).

## Run

```bash
./mvnw spring-boot:run
```

The API runs on http://localhost:8080. Swagger UI is at `/swagger-ui/index.html` and the H2 console at `/h2-console`.

## Test

```bash
./mvnw test
```

## Background

Built individually in the Enterprise Java course of the Agile Java Developer program at Edugrade. The JWT secret in `application.properties` is a local development value only.
