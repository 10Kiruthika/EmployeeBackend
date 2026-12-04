# Employee Management System

## Project Overview
A RESTful Employee Management System developed using Spring Boot, Spring Data JPA, Hibernate, and MySQL.

The application supports employee CRUD operations with input validation and global exception handling.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Bean Validation
- Swagger / OpenAPI
- Postman

## Features
- Create employee
- Get all employees
- Get employee by ID
- Update employee
- Delete employee
- Employee name validation using @NotBlank
- Email validation using @Email
- Salary validation using @NotNull and @Positive
- Duplicate email prevention
- Custom EmployeeNotFoundException
- Global exception handling using @RestControllerAdvice

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /employees | Create employee |
| GET | /employees | Get all employees |
| GET | /employees/{id} | Get employee by ID |
| PUT | /employees/{id} | Update employee |
| DELETE | /employees/{id} | Delete employee |

## Validation Rules
- Employee name cannot be blank.
- Email must have a valid format.
- Salary cannot be null.
- Salary must be positive.
- Duplicate email addresses are not allowed.

## Exception Handling
- 400 – Bad Request
- 404 – Employee Not Found
- 409 – Duplicate Email Conflict
- 500 – Internal Server Error

## How to Run the Project

1. Clone the repository.
2. Configure MySQL database credentials in application.properties.
3. Create the required database.
4. Run the application using IntelliJ IDEA or Maven.

## API Documentation

Swagger UI:
http://localhost:8080/swagger-ui/index.html

## Testing
All positive and negative API scenarios are tested using Postman.