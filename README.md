# CommunityPulse

CommunityPulse is a community issue reporting and resolution tracking application. Citizens can report problems in their neighborhoods, staff can work on assigned reports, and administrators can coordinate assignments and manage the system.

The project was built as a full-stack learning project to explore how a Spring Boot REST API, PostgreSQL database and React frontend work together. Its goal is to make local issues easier to report, track and resolve.

## Features

- Citizen registration and role-based authentication using JWT.
- Issue reporting, assignment and status updates.
- Citizen, staff and administrator workflows.
- Category management and issue comments.
- Status history showing who changed an issue, when and what the resolution was.
- A responsive React interface with a citizen dashboard, report creation, search, filters and editing using sample data. Staff and admin dashboards are under development.

The backend currently exposes 22 REST endpoints. The frontend uses sample data while its pages and interactions are being completed. Connecting the React interface to the real API is the next development phase.

## Technology stack

| Layer | Technologies |
| --- | --- |
| Frontend | React, Vite, JavaScript and CSS |
| Backend | Java 17, Spring Boot 4.1.1, Spring Web MVC |
| Database | PostgreSQL, Spring Data JPA |
| Authentication | Spring Security, JWT |
| Build tools | Maven Wrapper, npm |

## Project structure

```text
community-pulse/
  frontend/       React application
  src/main/java/  Spring Boot controllers, services, repositories, entities and DTOs
  src/main/resources/  Application configuration
  pom.xml         Maven project configuration
  mvnw.cmd        Maven Wrapper for Windows
```

## Getting started

Install JDK 17 or a compatible newer JDK, PostgreSQL, Git, and Node.js 22.12 or newer with npm.

### 1. Clone the repository

```powershell
git clone https://github.com/dejoiesangwa/community-pulse.git
cd community-pulse
```

### 2. Start the Spring Boot backend

Create a PostgreSQL database named `communitypulse`. Configure the connection in your terminal using environment variables. Replace the username and password placeholders with your own database credentials.

```powershell
$env:SPRING_DATASOURCE_URL = "jdbc:postgresql://localhost:5432/communitypulse"
$env:SPRING_DATASOURCE_USERNAME = "<your-postgresql-user>"
$env:SPRING_DATASOURCE_PASSWORD = "<your-postgresql-password>"
$env:JWT_SECRET = [Convert]::ToBase64String([Security.Cryptography.RandomNumberGenerator]::GetBytes(32))

.\mvnw.cmd spring-boot:run
```

The backend is configured to listen on `http://localhost:8382`. A fresh database allows Hibernate to create the required tables. Keep database credentials and JWT signing secrets in your local environment.

### 3. Start the React frontend

Open a second terminal at the repository root.

```powershell
cd frontend
npm ci
npm run dev
```

Open the development URL shown by Vite in the terminal, usually `http://localhost:5173`.

The current frontend preview runs independently using sample data. Visit the citizen dashboard at `/#/citizen`, or follow the dashboard preview link on the landing page.

## Build and verification

Backend compilation from the repository root:

```powershell
.\mvnw.cmd compile
```

Frontend checks from the frontend directory:

```powershell
npm run build
node --test src/data/dashboardData.test.js src/data/issueData.test.js
```

## Development progress

See the [frontend README](frontend/README.md) for the current roadmap and instructions. The issue lifecycle is `REPORTED → ASSIGNED → PROGRESS → RESOLVED → CLOSED`. The frontend displays PROGRESS as "In progress".
