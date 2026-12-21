# Day 30 – JWT Authentication & Authorization

A Spring Boot REST API demonstrating secure user authentication and role-based authorization using JSON Web Tokens (JWT), Spring Security, BCrypt password encoding, and MySQL.

## 1. Project Overview

This project extends the Day 29 Books API by replacing HTTP Basic authentication with JWT-based authentication.

Users can register, log in, receive an access token, and use that token to access protected API endpoints.

## 2. Technologies Used

- Java 21
- Spring Boot 4.1.3
- Spring Security
- Spring Data JPA
- MySQL
- JWT (JJWT 0.12.6)
- Lombok
- Maven
- Postman

## 3. Features

- User registration
- Password encryption using BCrypt
- JWT access-token generation
- JWT signature and expiration validation
- Custom JWT authentication filter using `OncePerRequestFilter`
- Stateless authentication
- Role-based authorization (USER and ADMIN)
- Custom JSON responses for 401 Unauthorized and 403 Forbidden
- CORS configuration

## 4. Authentication Flow

1. User submits username and password.
2. Spring Security's AuthenticationManager validates credentials.
3. JwtService generates a signed JWT access token.
4. The client receives the token.
5. The client sends the token in the Authorization header.
6. JwtAuthenticationFilter validates the token.
7. SecurityContextHolder stores the authenticated user's details.
8. Spring Security authorizes access based on the user's role.

## 5. JWT Structure

A JSON Web Token contains three parts:

`Header.Payload.Signature`

- Header: Contains token type and signing algorithm.
- Payload: Contains claims such as username and expiration.
- Signature: Verifies token integrity.

**Access-token expiration:** 5 minutes (300 seconds).

## 6. Project Structure

```text
books-api/
├── src/
│   ├── main/
│   │   ├── java/com/hcl/books_api/
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── controller/
│   │   │   │   └── AuthController.java
│   │   │   ├── dto/
│   │   │   │   ├── AuthResponse.java
│   │   │   │   ├── LoginRequest.java
│   │   │   │   ├── RegisterRequest.java
│   │   │   │   └── RegisterResponse.java
│   │   │   ├── entity/
│   │   │   │   ├── Role.java
│   │   │   │   └── User.java
│   │   │   ├── repository/
│   │   │   │   └── UserRepository.java
│   │   │   ├── security/
│   │   │   │   ├── JwtService.java
│   │   │   │   └── JwtAuthenticationFilter.java
│   │   │   └── service/
│   │   │       └── AuthService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## 7. API Endpoints

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| POST | `/api/auth/register` | Register a user | Public |
| POST | `/api/auth/login` | Authenticate and generate JWT | Public |
| GET | `/api/books` | Retrieve books | USER, ADMIN |
| POST | `/api/books` | Add a book | ADMIN |
| PUT | `/api/books/{id}` | Update a book | ADMIN |
| DELETE | `/api/books/{id}` | Delete a book | ADMIN |

## 8. Configuration

Configure MySQL in `application.properties`.

Configure the JWT secret using an environment variable.

Example PowerShell command:

```powershell
$env:JWT_SECRET = [Convert]::ToBase64String(
    [System.Text.Encoding]::UTF8.GetBytes(
        "MySuperSecretKeyForHCLDay30Project2026!"
    )
)
```

The decoded secret must contain at least 32 bytes for the HS256 signing key.

Never commit production secrets or passwords to GitHub.

## 9. Running the Project

### Step 1: Clone the repository

```bash
git clone <your-repository-url>
```

### Step 2: Navigate to the project

```bash
cd books-api
```

### Step 3: Build the project

```bash
mvn clean install
```

### Step 4: Run the application

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

## 10. Testing with Postman

### Register

POST `/api/auth/register`

```json
{
  "username": "testuser",
  "password": "Password@123"
}
```

### Login

POST `/api/auth/login`

```json
{
  "username": "testuser",
  "password": "Password@123"
}
```

### Expected login response

```json
{
  "accessToken": "<generated-jwt>",
  "tokenType": "Bearer",
  "expiresIn": 300
}
```

### Access a protected endpoint

Add this HTTP header:

```text
Authorization: Bearer <your-access-token>
```

## 11. HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 | Request successful |
| 201 | User registered |
| 400 | Invalid request |
| 401 | Missing or invalid authentication |
| 403 | Authenticated user lacks permission |
| 409 | Username already exists |

## 12. Implementation Status

- [x] JWT dependency configuration
- [x] JWT token generation
- [x] JWT signature and expiration validation
- [x] Custom JWT authentication filter
- [x] Stateless Spring Security configuration
- [x] User registration
- [x] Login authentication
- [ ] Refresh-token generation and rotation
- [ ] Logout and token revocation
- [ ] Tampered and expired token testing
- [ ] Ownership checks to prevent IDOR
- [ ] Authentication flow sequence diagram
- [ ] Complete Postman test collection

## 13. Learning Outcomes

- Understanding JWT authentication.
- Implementing Spring Security filters.
- Working with AuthenticationManager.
- Understanding stateless authentication.
- Implementing role-based authorization.
- Securing REST APIs using signed tokens.

---

**Project:** HCL Daily Task – Day 30  
**Module:** JWT Authentication & Authorization  
**Language:** Java  
**Framework:** Spring Boot