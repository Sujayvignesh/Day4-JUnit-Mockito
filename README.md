# Day 4 – JUnit Test Suites with Mockito

## Overview
A Java Spring Boot project demonstrating service-layer unit testing using JUnit and Mockito.

## Technologies Used
- Java 25
- Spring Boot 4.2.1
- Spring Data JPA
- H2 Database
- JUnit
- Mockito
- Maven

## Features
- Employee entity and repository.
- Service-layer business logic.
- Mock database responses using Mockito.
- Unit tests for employee retrieval and saving.
- Input validation for employee name and salary.
- Verification of repository interactions.

## Design Choices
Mockito is used to mock the repository so service methods can be tested independently without depending on a real database. JUnit is used to verify expected results and exceptions. Input validation prevents invalid employee data from reaching the repository.

## Automated Tests
- Retrieve all employees.
- Retrieve employee by ID.
- Handle employee not found.
- Save valid employee.
- Reject empty employee name.
- Reject invalid salary.

## Run the Tests
```bash
mvn test
```

## Run the Application
```bash
mvn spring-boot:run
```

## Author
Sujay Vignesh Ravi