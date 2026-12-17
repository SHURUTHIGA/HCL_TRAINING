# Apartment Society Management

A Spring Boot REST API for managing apartment society operations, including residents, flats, amenities, bookings, bills, expenses, complaints, notices, and visitors.

## Technology

- Java 17
- Spring Boot 3.5
- Spring Web, Spring Data JPA, and Jakarta Bean Validation
- MySQL for local development; H2 is also available
- Maven

## Prerequisites

- Java 17 or later
- MySQL 8 or later for the default configuration

## Run locally

The default Spring configuration connects to a local MySQL database named `apartment_society`. The JDBC URL creates the database if it does not already exist. Set your database credentials with environment variables:

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your-mysql-password"
.\mvnw.cmd spring-boot:run
```

To run with the in-memory H2 database instead:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=h2"
```

The API starts at `http://localhost:8080`. The SQL schema is in `src/main/resources/schema.sql`; additional migration scripts are in `database/`.

## Swagger UI

Open `http://localhost:8080/swagger-ui.html` while the application is running to explore and try the REST API endpoints. The OpenAPI specification is available at `http://localhost:8080/v3/api-docs`.

## API resources

| Resource | Base path |
| --- | --- |
| Residents | `/residents` |
| Flats | `/flats` |
| Amenities | `/amenities` |
| Bookings | `/bookings` |
| Bills | `/billing` |
| Expenses | `/expenses` |
| Complaints | `/complaints` |
| Notices | `/notices` |
| Visitors | `/visitors` |

Most resources support listing, retrieving by ID, creating, updating, and deleting records. Some have additional routes, such as `GET /billing/pending` and `GET /notices/active`. Request and response fields are defined in the corresponding DTO classes. A Postman collection is provided at `postman/Apartment-Society-Management.postman_collection.json`.

The residents list endpoint supports pagination. For example, `GET /residents?page=0&size=5` returns the first five residents along with page metadata. Page numbering starts at `0`; the default page size is `10`. These query parameters are available in Swagger UI.

## Tests

Run the test suite with:

```powershell
.\mvnw.cmd test
```
