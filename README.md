# 📋 List API

A simple and clean RESTful API for managing tasks, built with **Java 21** and **Spring Boot 3**.  
This project was designed to demonstrate backend development skills using modern Java practices, including DTOs, layered architecture, Swagger documentation, and automated testing.

---

## 🚀 Features

- ✅ Create, list, filter and delete tasks  
- 📦 DTO-based request and response structure  
- 🧠 Service layer with business logic  
- 🗃️ H2 in-memory database for local testing  
- 📄 Swagger UI for API documentation  
- 🧪 Unit and integration tests with JUnit and Mockito

---

## 🧱 Technologies Used

| Layer        | Technology             |
|--------------|------------------------|
| Language     | Java 21                |
| Framework    | Spring Boot 3.2.x      |
| Database     | H2 (in-memory)         |
| ORM          | Spring Data JPA        |
| Testing      | JUnit 5, Mockito       |
| Docs         | Swagger (SpringDoc)    |
| Build Tool   | Maven                  |

---

## 📁 Project Structure

The project follows a clean layered architecture, separating concerns across packages:

Each layer is responsible for a specific part of the application:

- **Model**: Defines the structure of the data stored in the database.
- **Repository**: Interfaces that communicate with the database using Spring Data JPA.
- **Service**: Contains the core logic for creating, retrieving, filtering, and deleting tasks.
- **Controller**: Maps HTTP requests to service methods and handles responses.
- **DTO**: Ensures that only necessary data is exposed or accepted via the API.
- **Config**: Custom configurations for documentation and cross-origin access.
