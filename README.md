# Employee Management System

![Java Tests](https://github.com/qwweretwyufvkcvnj/employee-management-system/actions/workflows/test.yml/badge.svg)

An original, AI-assisted learning project for employee record management using Java 21 and Spring Boot. Includes a REST API and a responsive browser dashboard.

## Features

- Add, view, update and delete employees.
- Search by name, email or job title; filter by department.
- View employee counts, active employees and departments.
- Validate input, handle missing records and prevent duplicate email addresses.
- Persist records in H2 by default; optional MySQL connection.
- Automated integration tests and a GitHub Actions workflow.

## Requirements

- JDK 21
- Apache Maven 3.9+
- MySQL only if using the optional MySQL profile

## Run locally

Open the folder containing `pom.xml` in VS Code. In the terminal:

```powershell
java -version
mvn -version
mvn clean test
mvn spring-boot:run
```

Open http://localhost:8080 in a browser. Start with **Add employee**. Data is saved in the local `data/` folder, which Git ignores. Stop the application with Ctrl+C.

## Architecture

Browser → REST controller → service → Spring Data JPA repository → database.

| Method | Endpoint | Purpose |
| --- | --- | --- |
| GET | /api/employees | List records; optional search and department parameters |
| GET | /api/employees/{id} | View one record |
| POST | /api/employees | Create a record |
| PUT | /api/employees/{id} | Update a record |
| DELETE | /api/employees/{id} | Delete a record |

Example POST JSON:

```json
{"name":"Demo Employee","email":"demo@example.com","department":"Engineering","jobTitle":"Developer","hireDate":"2020-01-01","status":"ACTIVE"}
```

The API returns 201 for a successful creation, 204 for deletion, 400 for validation errors, 404 for missing records and 409 for duplicate email addresses.

## Optional MySQL setup

Create a database named `employee_management` and a dedicated MySQL account with rights to that database. Set these environment variables in PowerShell (replace the placeholders locally):

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/employee_management"
$env:DB_USERNAME="your_local_username"
$env:DB_PASSWORD="your_local_password"
mvn spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

Never commit credentials. The application uses automatic schema updates for local learning, not production migrations.

## Tests

Run `mvn clean verify`. The integration tests use a separate in-memory H2 database and cover CRUD, search, duplicate email and validation. Test execution and MySQL behavior should be verified on your machine before claiming successful results.

## Scope and next steps

This is a local portfolio demo, not a production HR system: no login or authorization, no pagination, and no audit history. Do not enter real employee personal information or expose the application publicly. Search filtering is in memory for simplicity; a future version should use database queries and pagination. Add Spring Security and proper database migrations before any hosted deployment.

## Development note

Created with AI assistance as a starting project for hands-on learning. Review the code, run and test it locally, and document your own improvements before presenting it in interviews.
