# Employee Management System

A RESTful backend application built with **Spring Boot**, **Spring Data JPA**, and **MySQL** to manage employees and departments with relational mapping.

## Tech Stack
* **Language:** Java
* **Framework:** Spring Boot (Spring Web, Spring Data JPA)
* **Database:** MySQL (`jpa_rel_emp`)
* **Build Tool:** Maven
* **API Testing:** Postman

## Project Architecture & Files

```text
src/main/java/com/cfs/Employee_Mngt_2
├── controller
│   ├── DepartmentController.java      # REST endpoints for Department operations
│   └── EmployeeController.java        # REST endpoints for Employee operations
├── entity
│   ├── Department.java                # Department JPA entity
│   └── Employee.java                  # Employee JPA entity with Department relationship
├── exception
│   └── ResourceNotFoundException.java # Custom exception for missing records
├── repository
│   ├── DepartmentRepository.java      # JPA repository for Department
│   └── EmployeeRepository.java        # JPA repository for Employee
├── service
│   ├── DepartmentService.java         # Department service interface
│   ├── DepartmentServiceImpl.java     # Department business logic implementation
│   ├── EmployeeService.java           # Employee service interface
│   └── EmployeeServiceImpl.java       # Employee business logic implementation
└── EmployeeMngt2Application.java      # Main Spring Boot entry point
```

## Key Features
* **Department Management:** Create, fetch, update, and delete departments.
* **Employee Management:** Add employees linked to specific departments, retrieve records, update employee details/departments, and delete employees.
* **Relational Mapping:** Connects `Employee` and `Department` entities using Spring Data JPA.
* **Custom Exception Handling:** Throws clear errors via `ResourceNotFoundException` when a requested ID does not exist.

## Database Configuration
Update `src/main/resources/application.properties` with your local MySQL credentials before running:

```properties
spring.application.name=Employee-Mngt-2

spring.datasource.url=jdbc:mysql://localhost:3306/jpa_rel_emp
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

## How to Run Locally

1. **Clone the repository**
   ```bash
   git clone https://github.com
   cd Employee-Management-System
   ```

2. **Create MySQL Database**
   Open MySQL Workbench or CLI and create the database:
   ```sql
   CREATE DATABASE jpa_rel_emp;
   ```

3. **Run the Application**
   Run `EmployeeMngt2Application.java` directly from IntelliJ IDEA, or use Maven in the terminal:
   ```bash
   ./mvnw spring-boot:run
   ```
   The API will be available at `http://localhost:8080`.
