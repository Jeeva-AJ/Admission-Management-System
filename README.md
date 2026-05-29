# KSR Admission Management System

A Spring Boot web application for managing student admissions at KSR College. It allows students to register for departments, view available departments, and enables admin-level lookup of registered students.

## Tech Stack

- **Backend:** Java 21, Spring Boot 3.5, Spring Data JPA, Spring MVC
- **Frontend:** HTML, JavaScript (Thymeleaf templates + static pages)
- **Database:** MySQL
- **Build Tool:** Maven

## Features

- View available departments
- Student registration with auto-generated unique registration number
- Search student by registration number
- View all registered students
- Department validation before registration

## Project Structure

```
src/
├── main/
│   ├── java/com/example/KSRAdmissionManagement/
│   │   ├── Controller/       # REST controllers (AdmissionController, SearchControl)
│   │   ├── Model/            # JPA entities (StudentRegister, DepartmentsList)
│   │   ├── Repository/       # Spring Data JPA repositories
│   │   └── Service/          # Business logic (AdmissionService)
│   └── resources/
│       ├── static/           # HTML pages and assets
│       ├── templates/        # Thymeleaf templates
│       └── application.properties.template
```

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+
- MySQL 8+

### Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/<your-username>/KSR-Admission-Management.git
   cd KSR-Admission-Management/KSRAdmissionManagement
   ```

2. Create the MySQL database:
   ```sql
   CREATE DATABASE admissionDB;
   ```

3. Copy the properties template and fill in your credentials:
   ```bash
   cp src/main/resources/application.properties.template src/main/resources/application.properties
   ```

4. Edit `application.properties` with your MySQL username and password.

5. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

6. Open your browser at `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/departments` | List all available departments |
| GET | `/departments/registered` | List all registered students |
| POST | `/departments/register` | Register a student to a department |
| GET | `/Students/{regNo}` | Get student details by registration number |

## Notes

- `application.properties` is excluded from version control to protect database credentials. Use `application.properties.template` as a reference.
- The `target/` build directory is also excluded.
