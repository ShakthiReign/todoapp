 <div align="center">

# ✅ To-Do Application

**Task Management REST API | Java Backend Project**

*A structured RESTful backend application for creating, managing, updating, and tracking tasks, built with Java 21, Spring Boot, and PostgreSQL.*

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.10-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Git](https://img.shields.io/badge/Git-Version_Control-F05032?style=for-the-badge&logo=git&logoColor=white)](https://git-scm.com/)

[![Version](https://img.shields.io/badge/Version-1.0.0-blue?style=flat-square)](https://github.com/ShakthiReign/todoapp)
[![Status](https://img.shields.io/badge/Project-Under_Development-orange?style=flat-square)](https://github.com/ShakthiReign/todoapp)

</div>

---

## 📌 Project Overview

The **To-Do Application** is a Java-based backend project designed to provide RESTful APIs for managing everyday tasks.

It allows clients to create tasks, retrieve task information, update existing tasks, and delete tasks through HTTP requests.

The application follows a layered architecture with clear separation between controllers, services, repositories, entities, and data transfer objects.

The project focuses on applying practical backend development concepts, including REST API design, object-relational mapping, input validation, exception handling, and relational database integration.

---

## ⚙️ Core Architecture & Features

* **RESTful API Development:** Implements HTTP-based CRUD operations for task management.
* **Layered Architecture:** Separates responsibilities across Controller, Service, and Repository layers.
* **Data Transfer Objects (DTOs):** Uses dedicated request and response DTOs to separate API data structures from database entities.
* **Task Status Management:** Uses Java enums to represent predefined task statuses.
* **Input Validation:** Implements request validation to prevent invalid task data.
* **Centralized Exception Handling:** Uses `@RestControllerAdvice` and a custom resource-not-found exception for consistent error handling.
* **Database Integration:** Uses Spring Data JPA and Hibernate to interact with PostgreSQL.
* **Entity Mapping:** Maps Java task entities to relational database records.
* **Configuration Management:** Keeps database credentials outside the Git repository using an example configuration file and `.gitignore`.

---

## 🛠️ Tech Stack

| Category | Technologies |
| :--- | :--- |
| **Language** | Java 21 |
| **Backend Framework** | Spring Boot 4.0.10 |
| **Web Layer** | Spring Web MVC |
| **Persistence** | Spring Data JPA, Hibernate |
| **Database** | PostgreSQL 18 |
| **Validation** | Jakarta Bean Validation |
| **Build Tool** | Apache Maven |
| **Version Control** | Git, GitHub |
| **API Testing** | Postman |

---

## 🏗️ Application Architecture

The application follows a layered architecture to maintain modularity, readability, and maintainability.

```text
src/main/java/com/shakthi/todoapp/
│
├── controller/
│   └── TaskController.java
│
├── service/
│   └── TaskService.java
│
├── repository/
│   └── TaskRepository.java
│
├── entity/
│   └── Task.java
│
├── dto/
│   ├── TaskRequestDTO.java
│   └── TaskResponseDTO.java
│
├── mapper/
│   └── TaskMapper.java
│
├── enums/
│   └── TaskStatus.java
│
└── exception/
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

### Request Processing Flow

```text
Client / Postman
       |
       v
TaskController
       |
       v
TaskService
       |
       v
TaskRepository
       |
       v
PostgreSQL Database
```

DTOs and the mapper handle the conversion between incoming/outgoing API data and entity objects.

---

## 🔌 REST API Operations

The application currently supports the following CRUD operations:

| HTTP Method | Operation | Description |
| :--- | :--- | :--- |
| `POST` | Create Task | Creates a new task |
| `GET` | Get All Tasks | Retrieves all available tasks |
| `GET` | Get Task by ID | Retrieves a specific task |
| `PUT` | Update Task | Updates an existing task |
| `DELETE` | Delete Task | Deletes a task |

**HTTP Response Codes**

| Status Code | Meaning |
| :--- | :--- |
| `200 OK` | Successful retrieval or update |
| `201 Created` | Task successfully created |
| `204 No Content` | Task successfully deleted |
| `400 Bad Request` | Invalid request data |
| `404 Not Found` | Requested task does not exist |

For exact endpoint paths and request/response structures, refer to `TaskController.java` and the DTO classes.

---

## 🚀 Getting Started (Local Development)

### 1. Prerequisites

Make sure the following tools are installed:

* JDK 21
* PostgreSQL 18 or compatible version
* Git
* Maven (optional — Maven Wrapper is included)

### 2. Clone the Repository

```bash
git clone https://github.com/ShakthiReign/todoapp.git
```

### 3. Navigate to the Project

```bash
cd todoapp
```

### 4. Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE todo_db;
```

### 5. Configure Database Connection

Navigate to:

```text
src/main/resources/
```

Copy `application.properties.example` and rename the copy to:

```text
application.properties
```

Configure your PostgreSQL connection details.

You can use the following environment variables:

```properties
DB_URL=jdbc:postgresql://localhost:5432/todo_db
DB_USERNAME=postgres
DB_PASSWORD=your_password
```

**Important:** Never commit actual database credentials to GitHub.

### 6. Run the Application

**Windows PowerShell:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

The backend application will start at:

```text
http://localhost:8080
```

---

## 🧪 API Testing & Verification

The REST API has been tested using Postman.

Verified operations include:

* Successful task creation.
* Retrieving all tasks.
* Retrieving a task by ID.
* Updating an existing task.
* Deleting a task.
* Handling requests for nonexistent task IDs.
* Rejecting invalid task titles through request validation.

---

## 🌿 Git & Version Control

This project uses Git for version control and GitHub for remote repository hosting.

### Branching Strategy

| Branch | Purpose |
| :--- | :--- |
| `main` | Stable application development |
| `feature/task-priority` | Task priority feature development |

### Version History

| Version | Description |
| :--- | :--- |
| `v1.0.0` | Initial CRUD implementation with DTOs, validation, and exception handling |

---

## 🗺️ Development Roadmap

- [x] Spring Boot project initialization
- [x] PostgreSQL database integration
- [x] Task entity and repository
- [x] REST API CRUD operations
- [x] Request and response DTOs
- [x] Entity-to-DTO mapping
- [x] Task status enum
- [x] Request validation
- [x] Global exception handling
- [x] Git and GitHub integration
- [ ] Task priority management (`LOW`, `MEDIUM`, `HIGH`)
- [ ] Search and filtering
- [ ] Pagination and sorting
- [ ] Automated unit and integration testing
- [ ] Swagger / OpenAPI documentation

---

## 👨‍💻 Developer

**Shakthi Gopinath**

Java Full Stack Developer | Backend Development Enthusiast

* **GitHub:** [ShakthiReign](https://github.com/ShakthiReign)
* **LinkedIn:** [Shakthi Gopinath](https://linkedin.com/in/shakthi-gopinath-29a11a339/)

---

<div align="center">

**Built with Java, Spring Boot, and a commitment to continuous learning.**

⭐ If you find this project interesting, consider giving it a star!

</div>
