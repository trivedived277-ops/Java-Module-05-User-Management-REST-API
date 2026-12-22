# User Management REST API

A Spring Boot REST API developed as part of Module 05 of my Java Development Internship at Codomax Digital Solutions.

## Project Overview

A database-driven backend application that enables users to perform CRUD operations through RESTful API endpoints. The application follows a layered architecture and implements input validation, persistent database storage and centralized exception handling.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Bean Validation
- Postman
- Git and GitHub

## Key Features

- Create new users
- Retrieve all users
- Retrieve users by ID
- Update existing users
- Delete users
- Persistent MySQL database storage
- Email and required-field validation
- Custom exception handling
- Standard HTTP status codes
- JSON request and response processing

## Application Architecture

Client (Postman) → Controller → Service → Repository → MySQL Database

The application follows a layered architecture to maintain separation of concerns, modularity and maintainability.

## API Endpoints

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| GET | /api/users | Retrieve all users | 200 |
| GET | /api/users/{id} | Retrieve user by ID | 200 |
| POST | /api/users | Create a user | 201 |
| PUT | /api/users/{id} | Update a user | 200 |
| DELETE | /api/users/{id} | Delete a user | 204 |
| GET | /health | Server health check | 200 |

## API Testing

All 10 manual API test scenarios were reported as passed using Postman.

- Retrieve all users
- Retrieve a specific user
- Create a user
- Update a user
- Delete a user
- Invalid email validation
- Missing name validation
- Missing course validation
- Nonexistent user exception
- Deleted user verification

## Error Handling

The application returns structured JSON error responses using centralized exception handling.

- 400 Bad Request — Invalid input
- 404 Not Found — User does not exist

## Running the Project

1. Clone the repository.
2. Install a compatible JDK and MySQL.
3. Create a MySQL database named `java_internship`.
4. Configure the database username in `application.properties`.
5. Set the `MYSQL_PASSWORD` environment variable.
6. Start the application using `.\mvnw.cmd spring-boot:run`.
7. Access the API at http://localhost:8080/api/users.

Database passwords should never be committed to version control.

## Learning Outcomes

- REST API development
- HTTP methods and status codes
- Layered backend architecture
- Database integration using JPA and Hibernate
- Dependency injection
- Input validation
- Global exception handling
- API testing using Postman
- Secure configuration management

## Author

**Ved Trivedi**

Computer Science Engineering Student | Java Development Intern

Developed as part of the Java Development Internship at Codomax Digital Solutions.

---

Module 05 — Java Web & REST API Development