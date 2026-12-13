# Aujura Backend

A Java REST API for user and role management and for importing and querying health form records. The application uses Spring Boot, Spring Web, Spring Security, Spring Data JPA, MySQL, and OpenCSV.

## Features

- Register, view, update, and delete user records.
- Authenticate users and issue JSON Web Tokens (JWT).
- Store users, roles, and submitted form data through JPA repositories.
- Upload CSV files containing health form data, skip duplicate records, and retrieve or filter saved records.
- Initialize application roles and sample users when the database is empty.

## Requirements

- Java 17 or later
- MySQL server
- Maven (or use the included Maven wrapper)

## Configure and run

1. Create a MySQL database named `form` or adjust the datasource URL in `src/main/resources/application.properties`.
2. Set the database username and password for your local environment in that file. Do not commit real credentials.
3. From the repository root, run:

   ```bash
   ./mvnw spring-boot:run
   ```

   On Windows, use `mvnw.cmd spring-boot:run`.

The API starts on Spring Boot's default port, `8080`. Build a package with `./mvnw clean package` (Windows: `mvnw.cmd clean package`).

## Main endpoints

| Method | Path | Purpose |
| --- | --- | --- |
| `POST` | `/api/users` | Register a user |
| `POST` | `/api/users/login` | Log in and receive a JWT |
| `GET` | `/api/users` | List users (authentication required) |
| `GET`, `PUT`, `DELETE` | `/api/users/{id}` | Read, update, or remove a user |
| `GET` | `/api/roles` | List roles |
| `POST` | `/api/csv/upload` | Upload a CSV file using the `file` multipart field |
| `GET` | `/api/csv/recivedData` | Retrieve imported form records |
| `GET` | `/api/csv/filter` | Filter form records by supported query parameters |

Authentication and access rules are defined in `SecurityConfig`. The current CORS configuration allows `http://localhost:5173`.
