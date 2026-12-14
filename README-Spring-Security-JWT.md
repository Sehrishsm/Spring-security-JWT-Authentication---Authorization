# Spring Security JWT Authentication & Authorization

A Spring Boot application demonstrating authentication and authorization using Spring Security and JSON Web Tokens (JWT), with MySQL persistence through Spring Data JPA.

> **Configuration warning:** The repository screenshot shows database credentials and a JWT signing secret stored directly in `application.yml`. Treat any values committed to a public repository as exposed. Rotate the database password and JWT secret, then move both into environment variables or another secret store. Do not commit real credentials.

## Technology Stack

| Technology | Version / Details |
|---|---|
| Java | 17 |
| Spring Boot | 3.5.3 |
| Build tool | Maven |
| Spring Web | Spring Boot Starter Web |
| Spring Security | Spring Boot Starter Security |
| Persistence | Spring Data JPA / Hibernate |
| Database | MySQL |
| JWT | JJWT 0.11.5 (`jjwt-api`, `jjwt-impl`, `jjwt-jackson`) |
| Testing | Spring Boot Starter Test, Spring Security Test |
| Additional dependency | JAXB API 2.3.1 |

## Project Structure

The visible repository tree shows these application packages under `src/main/java/com/smgraphics/`:

```text
src/
├── main/
│   ├── java/com/smgraphics/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── filter/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── service/
│   │   └── Application.java
│   └── resources/
│       └── application.yml
└── test/
    └── java/com/smgraphics/
```

The repository also contains the Maven wrapper (`mvnw` and `.mvn/`).

## Prerequisites

- JDK 17
- MySQL Server
- A MySQL database named `spring_jwt`
- Maven Wrapper (included in the repository)

## Database Setup

Create the database before starting the application:

```sql
CREATE DATABASE spring_jwt;
```

Configure the database connection using environment variables or your local, uncommitted configuration. The checked-in configuration currently identifies a local MySQL instance and the `spring_jwt` database; do not publish actual usernames or passwords.

## Configuration

The supplied `application.yml` defines:

| Setting | Configured value |
|---|---|
| Application name | `Spring-security-JWT-Authentication--Authorization` |
| Database | MySQL |
| Database name | `spring_jwt` |
| Hibernate schema mode | `create-drop` |
| SQL logging | Enabled |
| Access-token expiration | `86400000` ms (24 hours) |
| Refresh-token expiration | `604800000` ms (7 days) |

### Important: Hibernate schema mode

The current setting is `spring.jpa.hibernate.ddl-auto: create-drop`. This is suitable only for disposable development/testing data. Hibernate creates the schema when the application starts and drops it when the session factory closes. **Do not use this setting when you need to preserve database data.** Choose a safer schema-management strategy before using persistent or production data.

### Important: JWT secret

The screenshot contains a Base64-encoded JWT signing secret. Base64 is an encoding, not encryption. Replace the exposed value with a newly generated, sufficiently strong secret and load it from an environment variable or secret manager. Never commit signing secrets to Git.

## Run the Application

Clone the repository:

```bash
git clone https://github.com/Sehrishsm/Spring-security-JWT-Authentication---Authorization.git
cd Spring-security-JWT-Authentication---Authorization
```

Make sure MySQL is running, create the `spring_jwt` database, and configure your local database credentials and JWT secret.

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

To run the tests:

```bash
.\mvnw.cmd test
```

On macOS/Linux:

```bash
./mvnw test
```

The application port and exact API base path were not visible in the supplied files, so they are not specified here.

## JWT Configuration

The supplied configuration defines two token lifetimes:

- **Access token:** 24 hours (`86400000` milliseconds)
- **Refresh token:** 7 days (`604800000` milliseconds)

The repository name and dependencies indicate a Spring Security/JWT authentication and authorization project. The exact login flow, refresh-token handling, token claims, endpoint paths, and authorization rules need to be confirmed from the implementation before documenting them.

## API Endpoints

Endpoint paths, HTTP methods, request/response examples, and role requirements were not included in the supplied `pom.xml` or `application.yml` screenshot. Add this section after reviewing the controller and security configuration classes rather than guessing endpoint names.

| Feature | Method | Endpoint | Access |
|---|---|---|---|
| To be confirmed from source | — | — | — |

## Tests

The project includes:

- `spring-boot-starter-test`
- `spring-security-test`

Run the test suite with the Maven Wrapper command shown above.

## Security and Production Checklist

- [ ] Rotate the database password if the committed value was real.
- [ ] Replace the exposed JWT signing secret.
- [ ] Read credentials and secrets from environment variables or a secret manager.
- [ ] Ensure secrets and local configuration are excluded from Git.
- [ ] Replace `create-drop` before using data that must persist.
- [ ] Review token validation, expiration, refresh, and revocation behavior.
- [ ] Review password hashing and authorization rules in the source code.
- [ ] Add documented API endpoints and example requests after inspecting the controllers.

## Author

**Sehrishsm**  
GitHub: [https://github.com/Sehrishsm](https://github.com/Sehrishsm)

## Repository

[Spring Security JWT Authentication & Authorization](https://github.com/Sehrishsm/Spring-security-JWT-Authentication---Authorization)
