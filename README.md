# OpsPulse

**Operations Management Platform**  
**Status: MVP in development**

OpsPulse is a full-stack operations management platform being developed to organize users, warehouses, products, inventory, equipment, maintenance, and operational analytics.

This README separates work already implemented and tested from work that is still in progress or planned. It is intended to give reviewers and interviewers an accurate view of the project.

## Goals

- Build a maintainable full-stack operations platform.
- Provide REST APIs for operational resources.
- Implement user registration, authentication, and authorization.
- Store application data in a relational database with version-controlled migrations.
- Provide a repeatable local development environment.
- Establish a foundation for future cloud deployment and intelligent analytics.

## Technology stack

| Area | Technology | Purpose / status |
|---|---|---|
| Frontend | React, TypeScript | User interface; integration is pending |
| Backend | Java 21, Spring Boot | REST API and business logic |
| Database | MySQL 8.4 | Persistent relational data |
| Persistence | Hibernate, Spring Data JPA | ORM and data access |
| Migrations | Flyway | Version-controlled schema changes |
| Security | Spring Security, JWT | Authentication and endpoint protection; still being completed |
| Supporting service | Redis 7.4 | Available in local Docker Compose environment |
| Containers | Docker, Docker Compose | Local development services |
| ML / AI | Python, LLM API | Planned extension |
| Cloud | AWS EC2, later ECS Fargate | Planned deployment targets |

## Architecture

The backend uses a **modular monolith**: one Spring Boot application organized into business modules. This keeps the MVP straightforward to develop and deploy while preserving clear boundaries between domains.

```text
React + TypeScript frontend (integration pending)
                  |
               HTTP/REST
                  |
          Spring Boot API
               Java 21
                  |
   +--------------+----------------+
   |              |                |
  Auth           User           Warehouse
 Product       Inventory         Equipment
 Maintenance   Analytics       Common / Config
                  |
          Hibernate / JPA
                  |
                MySQL

       Redis: local supporting service

 Future extension: Python ML / LLM service
```

The Python ML service and complete frontend integration are future work, not completed components.

### Backend request flow

```text
HTTP request
    -> Controller
    -> Service (business logic)
    -> Repository (data access)
    -> Entity / Hibernate / JPA
    -> MySQL
```

DTOs define API request and response structures, separating the API contract from persistence entities.

## Repository structure

The monorepo is organized approximately as follows:

```text
opspulse/
├── .env.example
├── .github/workflows/
├── README.md
├── backend/
│   └── opspulse-api/
│       ├── mvnw
│       ├── pom.xml
│       └── src/main/
│           ├── java/com/opspulse/
│           │   ├── auth/
│           │   ├── user/
│           │   ├── warehouse/
│           │   ├── product/
│           │   ├── inventory/
│           │   ├── equipment/
│           │   ├── maintenance/
│           │   ├── analytics/
│           │   ├── common/
│           │   └── config/
│           └── resources/db/migration/
├── frontend/
├── ml-service/
├── infrastructure/
│   ├── aws/
│   ├── docker/
│   └── monitoring/
├── docs/
│   ├── api/
│   ├── architecture/
│   ├── database/
│   └── deployment/
└── docker-compose.yml
```

Some directories are scaffolding for planned work and do not necessarily contain completed features.

## Implemented so far

The following work has been completed or exercised in local development:

- [x] Established the monorepo and Maven backend project.
- [x] Configured Java 21 and Spring Boot.
- [x] Created backend packages for the main business domains.
- [x] Configured MySQL 8.4 and Redis 7.4 in Docker Compose.
- [x] Configured persistent Docker volumes for local services.
- [x] Integrated Flyway and successfully applied the initial `V1` migration.
- [x] Created the initial User and Role persistence model and JPA relationships.
- [x] Implemented and tested user registration; the test returned `HTTP 201 Created`.
- [x] Tested the users API endpoint; the test returned `HTTP 200 OK`.
- [x] Confirmed the backend starts and connects to MySQL locally.

## In progress

- [ ] Complete `JwtService` for token generation, validation, and claim extraction.
- [ ] Complete Spring Security configuration and protected endpoint integration.
- [ ] Finish role-based authorization.
- [ ] Complete authentication workflows and related tests.
- [ ] Continue implementing the operational domain modules.
- [ ] Integrate the React/TypeScript frontend with the backend API.

## Planned roadmap

### Phase 1 — Backend foundation and security
- [x] Spring Boot project foundation
- [x] MySQL connection and initial Flyway migration
- [x] Initial user registration endpoint
- [ ] JWT access-token workflow
- [ ] Protected endpoints and role-based authorization
- [ ] Automated backend tests

### Phase 2 — Core operations
- [ ] Warehouse management
- [ ] Product catalog
- [ ] Inventory management and stock transactions
- [ ] Equipment management
- [ ] Maintenance workflows
- [ ] Validation, error handling, and API documentation

### Phase 3 — Frontend
- [ ] React and TypeScript application foundation
- [ ] Login and registration screens
- [ ] Protected routes and session handling
- [ ] Warehouse, product, inventory, and equipment screens
- [ ] Maintenance and analytics views
- [ ] Frontend/backend integration tests

### Phase 4 — Analytics and intelligent features
- [ ] Operational dashboards and reporting
- [ ] Define data requirements for forecasting
- [ ] Develop a separate Python ML service
- [ ] Evaluate suitable ML and LLM API use cases
- [ ] Integrate the ML service through a defined API

### Phase 5 — Cloud deployment and production readiness
- [ ] Deploy the application initially to AWS EC2
- [ ] Configure environment-specific secrets and settings
- [ ] Add CI/CD automation
- [ ] Add logging, monitoring, and health checks
- [ ] Review security, backups, and recovery
- [ ] Evaluate migration to AWS ECS Fargate

## Local development

### Prerequisites

- Java 21
- Docker and Docker Compose
- Git

Node.js is also required for frontend development. Python will be required when the ML service is implemented.

### 1. Clone the repository

```bash
git clone <your-repository-url>
cd opspulse
```

### 2. Configure environment variables

```bash
cp .env.example .env
```

Set the values required by your local configuration. Keep `.env` out of source control. Never commit passwords, JWT secrets, or API keys.

Spring Boot does not automatically load a root-level `.env` file. When running the backend from `backend/opspulse-api`, load the root variables into that terminal session if needed:

```bash
set -a
source ../../.env
set +a
```

### 3. Start local services

From the repository root:

```bash
docker compose up -d
docker compose ps
```

### 4. Run the backend

From the backend application directory:

```bash
cd backend/opspulse-api
chmod +x mvnw
./mvnw spring-boot:run
```

The backend has been run locally on port `8080`.

### 5. Stop local services

From the repository root:

```bash
docker compose down
```

To also delete persisted local database and Redis data:

```bash
docker compose down -v
```

## API examples

### Register a user

The registration endpoint was tested during development:

```bash
curl -i -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Example",
    "lastName": "User",
    "email": "example@example.com",
    "password": "Use-A-Local-Development-Password"
  }'
```

The successful test returned `201 Created`. Use test credentials only in a local development environment.

### List users

The users endpoint was tested and returned `200 OK`:

```bash
curl -i http://localhost:8080/api/v1/users
```

Authentication requirements may change as Spring Security configuration is completed.

## Engineering decisions

### Why a modular monolith?

For an MVP, one deployable backend reduces the operational complexity of independently deployed microservices. Organizing the code into business modules still provides separation of responsibilities. Modules could be extracted later if scaling, deployment, or team boundaries justify that complexity.

### Why MySQL?

The operational domain contains related entities and benefits from relational data modeling, constraints, and transactions.

### Why Flyway?

Flyway records schema changes as version-controlled migrations, making database setup and evolution more repeatable.

### Why Docker Compose?

It provides a consistent local environment for supporting services without requiring each service to be installed directly on the host.

### Why a separate ML service?

A separate Python service would allow machine-learning capabilities to evolve independently from the Java backend. This is a planned architectural direction, not a completed integration.

## Current limitations

OpsPulse is an MVP under active development, not a production-ready platform.

- Several business modules are scaffolding or planned functionality.
- JWT and complete authorization workflows are still being implemented.
- The React frontend is not yet fully integrated with the backend.
- Redis is available locally; its application-level use is still being developed.
- The Python ML / LLM service is planned.
- AWS deployment, CI/CD, production monitoring, and hardening remain roadmap items.

## Project status summary

| Area | Status |
|---|---|
| Backend foundation | Implemented |
| Local MySQL / Redis environment | Configured |
| Initial database migration | Applied |
| User registration | Implemented and tested |
| JWT / complete security workflow | In progress |
| Operational domain functionality | In progress / planned |
| React frontend integration | Planned / in progress |
| Python ML service | Planned |
| AWS deployment | Planned |
| Production monitoring and hardening | Planned |

---

**OpsPulse is being developed iteratively**, with an emphasis on maintainable backend design, clear domain boundaries, and a path toward cloud deployment.
