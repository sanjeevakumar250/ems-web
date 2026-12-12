# Employee Management System

A web application to manage employees (Managers and Developers), built with Spring Boot, MySQL, HTML, CSS and JavaScript.

## Features

- View all employees in a table
- Search an employee by ID
- Add a Manager or a Developer
- Delete an employee
- Input validation (email, phone, salary, joining date) with clear error messages
- Salary is calculated differently for each employee type (OOP polymorphism)

## Technologies

- Java 17
- Spring Boot (REST API, validation)
- Spring JDBC (JdbcTemplate)
- MySQL
- HTML, CSS, JavaScript

## Project Structure

```
controller  -> receives web requests
service     -> business logic
repository  -> SQL queries
model       -> Employee, Manager, Developer, Department
dto         -> request classes with validation
exception   -> custom exceptions and global error handler
static      -> index.html, style.css, app.js
```

## How to Run

1. Install Java 17 and MySQL.
2. Create the database and table (SQL below).
3. Copy `src/main/resources/application.properties.example` and rename the copy to `application.properties`.
4. Write your MySQL username and password in `application.properties`.
5. Run `EmsWebApplication` (in STS or with `mvnw spring-boot:run`).
6. Open `http://localhost:8080` in your browser.

## Database Script

```sql
CREATE DATABASE ems_db;
USE ems_db;

CREATE TABLE employees (
    id INT PRIMARY KEY,
    emp_type VARCHAR(10) NOT NULL,
    name VARCHAR(100) NOT NULL,
    salary DOUBLE NOT NULL,
    department VARCHAR(20) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    joining_date DATE NOT NULL,
    team_size INT,
    language VARCHAR(30),
    overtime_hours INT
);
```

## REST API

| Method | URL | Action |
|---|---|---|
| GET | /api/employees | Get all employees |
| GET | /api/employees/{id} | Get one employee |
| POST | /api/employees/manager | Add a Manager |
| POST | /api/employees/developer | Add a Developer |
| DELETE | /api/employees/{id} | Delete an employee |

## Author

Sanjay - [GitHub](https://github.com/sanjeevakumar250)
