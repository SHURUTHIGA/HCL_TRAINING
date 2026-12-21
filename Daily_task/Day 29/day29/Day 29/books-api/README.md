# Day 29 – Authentication & Authorization (Books API)

Spring Boot 4.1.3 / Java 21 sample implementing database-backed users, BCrypt password hashing, HTTP Basic authentication, USER/ADMIN role authorization, URL rules, `@PreAuthorize`, and JSON 401/403 responses.

## Important design notes

- Users are stored in MySQL (`users` table).
- `Role` is an enum (`USER`, `ADMIN`) stored as text in the `role` column.
- Public registration creates **USER only**. A request cannot choose ADMIN.
- An initial ADMIN can be seeded using environment variables; no default password is hard-coded.
- Books are held in memory to preserve the original Books API style. They reset when the application restarts.
- Authentication uses HTTP Basic (not JWT). Supply the username/password on each request.
- CSRF is disabled because this is a stateless REST API using HTTP Basic. For browser session/cookie authentication, enable CSRF protection.
- CORS allows localhost ports 3000 and 5173; adjust allowed origins for your frontend.

## Requirements

- JDK 21+
- Maven 3.9+
- MySQL 8+

## 1. Create the database

The JDBC URL includes `createDatabaseIfNotExist=true`, so MySQL creates `day29_books_db` when the configured account has permission. Alternatively, run:

```sql
CREATE DATABASE day29_books_db;
```

## 2. Configure database credentials

Default configuration:
- host: `localhost:3306`
- database: `day29_books_db`
- username: `root`
- password: empty

Recommended: set environment variables in PowerShell before running:

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your_mysql_password"
```

## 3. (Optional) Create the initial ADMIN

Set both values before starting the application:

```powershell
$env:ADMIN_USERNAME = "admin"
$env:ADMIN_PASSWORD = "ChooseAStrongPassword123!"
```

The application creates this ADMIN only if the username does not already exist. Clear these environment variables after the first successful startup if desired. Do not commit real credentials.

## 4. Build and run

From the `books-api` directory:

```powershell
mvn clean compile
mvn spring-boot:run
```

Base URL: `http://localhost:8080`

## Registration

`POST /api/auth/register` – no authentication required.

```json
{
  "username": "user1",
  "password": "UserPass123"
}
```

Expected: `201 Created`; response includes username and `USER` role. Password is stored as a BCrypt hash.

## API access rules

| Method | Endpoint | USER | ADMIN |
|---|---|---:|---:|
| GET | `/api/books` | Allow | Allow |
| GET | `/api/books/{id}` | Allow | Allow |
| GET | `/api/books/search?title=Java` | Allow | Allow |
| POST | `/api/books` | Deny (403) | Allow |
| PUT | `/api/books/{id}` | Deny (403) | Allow |
| DELETE | `/api/books/{id}` | Deny (403) | Allow |

All book endpoints require authentication. Unauthenticated requests receive JSON `401`; authenticated users without the required role receive JSON `403`.

## Postman test sequence

1. Register `user1` at `POST /api/auth/register`.
2. In Postman, open Authorization → Basic Auth and enter `user1` / `UserPass123`.
3. `GET http://localhost:8080/api/books` should return `200`.
4. `POST http://localhost:8080/api/books` as USER should return `403`.
5. Set Basic Auth to the seeded ADMIN credentials.
6. Repeat POST; it should return `201`.
7. Remove Basic Auth and call GET; it should return `401`.

Example POST body:

```json
{
  "title": "Spring Security in Action",
  "author": "Laurentiu Spilca"
}
```

## Security concepts covered

- Authentication: verifying who the user is.
- Authorization: deciding what an authenticated user may do.
- `UserDetailsService`: loads a user from MySQL by username.
- `PasswordEncoder`: BCrypt hashes and verifies passwords.
- `SecurityFilterChain`: request-level authorization and HTTP Basic setup.
- `@EnableMethodSecurity` + `@PreAuthorize`: method-level role checks.
- `ROLE_USER` / `ROLE_ADMIN`: authorities built from the `Role` enum.
- JSON `AuthenticationEntryPoint` (401) and `AccessDeniedHandler` (403).
