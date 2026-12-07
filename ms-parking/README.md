# ParkSlotPilot – Backend

REST API for ParkSlotPilot, a parking reservation application. It currently handles user registration, email activation and JWT authentication.

## Tech Stack

- Java 21
- Spring Boot 4.0.3 (Web MVC, Data JPA, Security)
- MySQL + Flyway
- JWT signed with RSA keys
- FreeMarker + Mailpit for emails

## Features

- User registration (`CLIENT` role)
- Account activation with a 6-digit code sent by email (valid 10 min)
- Login that returns a JWT (valid 1 h)
- Profile endpoints

## Run Locally

**Prerequisites:** Java 21, MySQL on `localhost:3306` with a `db-parking` database, Mailpit on `localhost:8025`.

Set your database credentials in `src/main/resources/application-local.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/db-parking
    username: <your-username>
    password: <your-password>
```

Then start the app:

```bash
cd ms-parking
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

The API listens on `http://localhost:8080/api`, and Flyway creates the schema at startup.

## Authentication Flow

1. `POST /api/sign-up` creates an inactive account and emails an activation code.
2. `POST /api/activate` with `{ email, code }` activates the account.
3. `POST /api/sign-in` with `{ email, password }` returns `{ "bearer": "<jwt>" }`.
4. Send `Authorization: Bearer <jwt>` on protected endpoints.

## API Endpoints

| Method | URL                 | Access    | Description                      |
|--------|---------------------|-----------|----------------------------------|
| POST   | `/api/sign-up`      | Public    | Register a new user              |
| POST   | `/api/activate`     | Public    | Activate an account              |
| POST   | `/api/sign-in`      | Public    | Log in and get a JWT             |
| GET    | `/api/profile/read` | Protected | Current user's profile           |
| GET    | `/api/profile`      | Protected | List all profiles                |
| GET    | `/api/profile/{id}` | Protected | Get a profile by id              |
| DELETE | `/api/profile/{id}` | Protected | Delete a profile                 |

## Project Structure

```
ms-parking/src/main/
├── java/tech/mavi/ms_parking/
│   ├── authentication/   # Sign-up, sign-in, activation
│   ├── profiles/         # Profiles, roles, permissions
│   ├── security/         # Security config, JWT, activation codes
│   ├── notifications/    # Email sending
│   └── configurations/   # Mailpit client
└── resources/
    ├── db/migration/     # Flyway migrations
    ├── templates/        # Email templates
    └── certs/            # RSA keys
```
