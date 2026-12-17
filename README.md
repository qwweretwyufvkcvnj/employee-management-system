# Employee Management System

![Java Tests](https://github.com/qwweretwyufvkcvnj/employee-management-system/actions/workflows/test.yml/badge.svg)
![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.8-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9+-C71A36?style=flat-square)
![Database](https://img.shields.io/badge/Database-H2%20%7C%20MySQL-blue?style=flat-square)

## 📌 Project Overview

A full-stack Employee Management System built using Java 21, Spring Boot, Spring Data JPA and REST APIs.

The application provides a responsive dashboard for managing employee records, performing CRUD operations, searching employees and filtering by department.

## 🚀 Features

- Add, view, update and delete employee records.
- Search employees by name, email or job title.
- Filter employees by department.
- View total employees, active employees and department counts.
- Input validation and global exception handling.
- Duplicate email detection.
- Persistent database storage.
- H2 database with optional MySQL support.
- Automated integration testing.
- GitHub Actions continuous integration.
- Responsive user interface.

## 🛠️ Technology Stack

| Category | Technology |
|---|---|
| Programming Language | Java 21 |
| Backend Framework | Spring Boot 3.5.8 |
| Data Access | Spring Data JPA, Hibernate |
| Database | H2, optional MySQL |
| Frontend | HTML, CSS, JavaScript |
| API | REST API |
| Testing | JUnit, Spring Boot Test, MockMvc |
| Build Tool | Maven |
| Version Control | Git, GitHub |
| CI | GitHub Actions |

## 🏗️ System Architecture

```mermaid
flowchart TD
    A[Frontend Dashboard] --> B[REST Controller]
    B --> C[Service Layer]
    C --> D[JPA Repository]
    D --> E[(Database)]
    B --> F[Global Exception Handler]
```

The application follows a layered architecture that separates presentation, business logic and database operations.

## 📂 Project Structure

```text
employee-management-system/
├── .github/
│   └── workflows/
│       └── test.yml
├── src/
│   ├── main/
│   │   ├── java/com/manireddy/employees/
│   │   │   ├── EmployeeApplication.java
│   │   │   ├── Employee.java
│   │   │   ├── EmployeeController.java
│   │   │   ├── EmployeeService.java
│   │   │   ├── EmployeeRepository.java
│   │   │   ├── EmployeeRequest.java
│   │   │   └── ApiExceptionHandler.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── index.html
│   │       │   ├── styles.css
│   │       │   └── app.js
│   │       ├── application.properties
│   │       └── application-mysql.properties
│   └── test/
│       └── java/com/manireddy/employees/
│           └── EmployeeApiTest.java
├── .gitignore
├── pom.xml
└── README.md
```

## 🔗 REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | /api/employees | Retrieve all employees |
| GET | /api/employees/{id} | Retrieve employee by ID |
| POST | /api/employees | Create a new employee |
| PUT | /api/employees/{id} | Update an existing employee |
| DELETE | /api/employees/{id} | Delete an employee |

### Search and Filter

```text
GET /api/employees?search=rahul
GET /api/employees?department=Engineering
```

### Sample JSON Request

```json
{
  "name": "Demo Employee",
  "email": "demo@example.com",
  "department": "Engineering",
  "jobTitle": "Java Developer",
  "hireDate": "2026-12-01",
  "status": "ACTIVE"
}
```

### HTTP Status Codes

| Status Code | Description |
|---|---|
| 200 | Successful request |
| 201 | Employee created successfully |
| 204 | Employee deleted successfully |
| 400 | Invalid input |
| 404 | Employee not found |
| 409 | Duplicate email or data conflict |

## ⚙️ Installation and Setup

### Prerequisites

- JDK 21
- Apache Maven 3.9 or later
- Git
- VS Code or IntelliJ IDEA

### Step 1: Clone the Repository

```bash
git clone https://github.com/qwweretwyufvkcvnj/employee-management-system.git
```

### Step 2: Navigate to the Project

```bash
cd employee-management-system
```

### Step 3: Verify Java and Maven

```bash
java -version
mvn -version
```

### Step 4: Run Automated Tests

```bash
mvn clean test
```

### Step 5: Start the Application

```bash
mvn spring-boot:run
```

Open your browser and navigate to:

http://localhost:8080

The application uses a persistent H2 database by default. No external database installation is required for the default configuration.

Database files are stored in the local `data/` directory and excluded from Git.

## 🗄️ Optional MySQL Configuration

Create the database:

```sql
CREATE DATABASE employee_management;
```

Create a dedicated MySQL account with appropriate database permissions.

Set your local database environment variables in PowerShell:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/employee_management"
$env:DB_USERNAME="your_local_username"
$env:DB_PASSWORD="your_local_password"
```

Run the application with the MySQL profile:

```powershell
mvn spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

Never commit database passwords or other credentials to GitHub.

The optional MySQL configuration has not yet been independently tested.

## 🧪 Testing and Verification

### Automated Test Results

| Verification | Result |
|---|---|
| Integration Tests | 3 Passed |
| Test Failures | 0 |
| Test Errors | 0 |
| Skipped Tests | 0 |
| GitHub Actions Workflow | Passed |
| Manual Functional Checks | 6 Passed |

### Manual Testing Checklist

- [x] Add employee records
- [x] Search employees
- [x] Filter by department
- [x] Update employee information
- [x] Verify database persistence after refreshing
- [x] Delete employee records

The automated integration tests cover CRUD operations, search, duplicate email handling and input validation.

## 🔄 Continuous Integration

GitHub Actions automatically builds and tests the application when code is pushed or a pull request is created.

The workflow uses Java 21 and Maven to execute:

```bash
mvn -B verify
```

[View GitHub Actions Workflow](https://github.com/qwweretwyufvkcvnj/employee-management-system/actions)

## 📚 Skills Demonstrated

- Java and Object-Oriented Programming
- Spring Boot application development
- REST API design
- Layered software architecture
- Dependency injection
- Spring Data JPA and Hibernate
- Database persistence
- Exception handling and input validation
- Automated integration testing
- Git and GitHub workflows
- Continuous integration

## 🔮 Future Improvements

- Spring Security authentication and authorization.
- Role-based access control.
- JWT authentication.
- Database-level pagination and searching.
- Employee audit history.
- Database migration management.
- Docker support.
- Cloud deployment.

## 📝 Project Scope

This application is a local learning and portfolio project, not a production HR platform.

Authentication, authorization, pagination and audit history are not currently implemented. Use fictional employee data when testing and do not expose the application publicly without appropriate security improvements.

## 👨‍💻 Author

**Tarigopula Manikanteswara Reddy**

B.Tech Computer Science and Engineering — Chandigarh University, 2026.

Java | Spring Boot | REST APIs | Backend Development

[GitHub Profile](https://github.com/qwweretwyufvkcvnj)

## Development Note

Created with AI-assisted development for hands-on learning, followed by local execution, automated integration testing, manual functional verification and GitHub Actions validation.

---

Built with Java, Spring Boot and a passion for backend development.
