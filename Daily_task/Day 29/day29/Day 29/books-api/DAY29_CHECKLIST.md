# Day 29 completion checklist

- [x] User entity persisted with JPA
- [x] Role enum: USER and ADMIN
- [x] Lombok getters/setters/no-args constructor
- [x] UserRepository username lookup
- [x] BCrypt PasswordEncoder bean
- [x] Custom UserDetailsService
- [x] Registration endpoint (USER role only)
- [x] HTTP Basic authentication
- [x] URL-based authorization rules
- [x] Method security with @PreAuthorize
- [x] Custom JSON 401 and 403 responses
- [x] CORS configuration and CSRF rationale
- [x] Optional environment-configured ADMIN seeding
- [x] README and Postman collection

Note: Run `mvn clean compile` and test against your local MySQL instance. This generated project has not been executed in your local Windows environment.
