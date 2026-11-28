# Employee Management System

A console-based Employee Management System built with **Java**, **JDBC** and **MySQL**, using the **DAO (Data Access Object) pattern**. Employee records are stored permanently in a MySQL database.

## Features

- Add a new employee (with input validation for name, email, department and salary)
- View all employees
- Search an employee by ID
- Update an employee's details
- Delete an employee
- Search employees by department (case-insensitive)
- Sort employees by salary (highest to lowest)

## Tech Stack

- Java
- JDBC (MySQL Connector/J)
- MySQL
- Maven
- IntelliJ IDEA

## Project Structure

| File | Responsibility |
|------|----------------|
| `Main.java` | Menu, user input, validation and output |
| `Employee.java` | Model class holding employee data (id, name, email, department, salary) |
| `EmployeeDAO.java` | All database operations (insert, select, update, delete) |
| `DBConnection.java` | Creates the connection to the MySQL database |

## Key Concepts Used

- **DAO pattern**: database logic is kept in `EmployeeDAO`, separate from user interaction in `Main`
- **PreparedStatement**: parameterized queries to prevent SQL injection
- **try-with-resources**: connections, statements and result sets are closed automatically
- **Input validation**: regex checks for name, email and department; safe number input handling
- **Exception handling**: `SQLException` and `InputMismatchException` are handled

## Database Setup

Run this in MySQL:

```sql
CREATE DATABASE emp_mngmnt;
USE emp_mngmnt;

CREATE TABLE emp (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    salary DOUBLE NOT NULL
);
```

## How to Run

1. Clone the repository.
2. Open it in IntelliJ IDEA (Maven will download the MySQL connector).
3. Open `DBConnection.java` and set your MySQL username and password.
4. Run `Main.java`.

## Sample Menu

```
===== EMPLOYEE MANAGEMENT SYSTEM =====
1. Add Employee
2. View All Employees
3. Search Employee
4. Update Employee
5. Delete Employee
6. Search Department
7. Sort Employee by Salary
8. Exit
```

## Future Improvements

- Move database credentials to a config file or environment variables
- Add a GUI or a REST API layer
- Add unit tests
