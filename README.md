# Supermart Management System

A supermart Management System built using Spring Boot, Spring Data JPA, Hibernate, and MySQL.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API

## Prerequisites

- JDK 17 or above
- MySQL Server
- Maven
- IntelliJ IDEA / Eclipse / VS Code
- Postman

## How to Run the Project

### 1. Create MySQL Database

Open MySQL and execute:

    CREATE DATABASE supermart_db;

### 2. Configure Database

Open `src/main/resources/application.properties`.

Add the following configuration:

    spring.datasource.url=jdbc:mysql://localhost:3306/supermart_db
    spring.datasource.username=root
    spring.datasource.password=YOUR_PASSWORD

    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true

    server.port=8080

Replace `YOUR_PASSWORD` with your MySQL password.

### 3. Build the Project

Run:

    mvn clean install

### 4. Start the Application

Run:

    mvn spring-boot:run

Alternatively, run the main Spring Boot application class from your IDE.

### 5. Access the Backend

    http://localhost:8080

## Project Structure

    supermart-management/
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── com/example/supermart/
    │   │   │       ├── controller/
    │   │   │       ├── service/
    │   │   │       ├── repository/
    │   │   │       ├── entity/
    │   │   │       └── supermartApplication.java
    │   │   └── resources/
    │   │       └── application.properties
    │   └── test/
    ├── pom.xml
    └── README.md

## Features

- Product Management
- Inventory Management
- Category Management
- Stock Management
- REST API Integration
- MySQL Database Integration

## API Testing

Use Postman to test the available REST API endpoints.

Base URL:

    http://localhost:8080

