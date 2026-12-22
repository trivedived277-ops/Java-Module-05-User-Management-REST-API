# Module 05 — Java Web & REST API Development

**Student:** Ved Trivedi  
**Organization:** Codomax Digital Solutions  
**Project:** User Management REST API  
**Module:** 05 — Java Development Internship

## 1. Introduction to Spring Boot

Learned how Spring Boot simplifies Java backend development through automatic configuration, dependency management and an embedded web server.

Developed and executed a Spring Boot application using the Maven Wrapper.

## 2. HTTP Methods and REST APIs

Explored RESTful web services and implemented the following HTTP methods:

| Method | Purpose |
|---|---|
| GET | Retrieve resources |
| POST | Create resources |
| PUT | Update resources |
| DELETE | Remove resources |

## 3. HTTP Status Codes

- 200 OK — Successful request
- 201 Created — Resource successfully created
- 204 No Content — Successful deletion
- 400 Bad Request — Invalid input
- 404 Not Found — Resource does not exist

## 4. Layered Architecture

Implemented a structured backend architecture consisting of:

- Controller — Handles HTTP requests and responses.
- Service — Manages business logic.
- Repository — Handles database operations.
- Model — Represents application entities.
- Exception — Manages application errors.

This architecture improves modularity, maintainability and separation of concerns.

## 5. Spring Boot Annotations

Explored and implemented important Java and Spring Boot annotations:

- @SpringBootApplication
- @RestController
- @RequestMapping
- @GetMapping
- @PostMapping
- @PutMapping
- @DeleteMapping
- @RequestBody
- @PathVariable
- @Service
- @Entity
- @Id
- @GeneratedValue
- @Valid
- @NotBlank
- @Email
- @RestControllerAdvice
- @ExceptionHandler

## 6. MySQL Database Integration

Connected the Spring Boot application to MySQL using Spring Data JPA and Hibernate.

Learned about database connectivity, entity mapping, persistent storage, primary keys and repository-based database operations.

## 7. Input Validation

Implemented Jakarta Bean Validation to prevent invalid data from entering the database.

Validation included:

- Required user name
- Valid email address
- Required email address
- Required course name

## 8. Custom Exception Handling

Created UserNotFoundException and GlobalExceptionHandler classes to handle application errors and return meaningful JSON responses with appropriate HTTP status codes.

## 9. Major Project — User Management REST API

Developed a functional backend application supporting:

- User creation
- User retrieval
- User updates
- User deletion
- Persistent MySQL storage
- Input validation
- Centralized exception handling
- JSON request and response processing

## 10. API Testing Using Postman

Performed 10 manual API testing scenarios.

| Test | Expected Status | Reported Result |
|---|---|---|
| Retrieve all users | 200 | Passed |
| Retrieve user by ID | 200 | Passed |
| Create user | 201 | Passed |
| Update user | 200 | Passed |
| Delete user | 204 | Passed |
| Invalid email | 400 | Passed |
| Missing name | 400 | Passed |
| Missing course | 400 | Passed |
| Nonexistent user | 404 | Passed |
| Verify deleted user | 404 | Passed |

## 11. Git and GitHub

Learned how to initialize a Git repository, configure file exclusions, stage files, create commits, connect a remote repository and push source code to GitHub.

## 12. Challenges and Solutions

- Maven configuration — Used Maven Wrapper.
- Database connectivity — Configured MySQL and its JDBC driver.
- API connectivity — Verified Spring Boot server availability.
- Invalid user input — Implemented validation annotations.
- Missing resources — Implemented custom exception handling.
- Git repository management — Configured .gitignore and removed unnecessary files.

## 13. Technologies and Tools

Java, Spring Boot, Spring Data JPA, Hibernate, MySQL, Maven, Postman, VS Code, Git and GitHub.

## 14. Conclusion

Module 05 strengthened my understanding of Java backend development and RESTful web services. Through practical implementation, I gained experience in building database-driven applications, designing API endpoints, handling exceptions, validating input and testing backend functionality.

This module established a strong foundation for developing larger, multi-tier Java applications in the upcoming Capstone Project.