# Task 2: REST API Application using Spring Boot

### Description
This is a REST API application designed to manage products using standard http methods.
It supports creating, retrieving, updating, deleting and listing all products with the use of a database.

## Technologies used:
Java 17

Spring boot

Spring web

Spring Data JPA

H2 Database

Maven

IntelliJ

Postman 

## Architecture:

Controller layer – handles HTTP requests

Service layer – contains business logic

Repository layer – handles database operations

Domain layer – represents entities

Support layer – mapping and exception handling

## Endpoints:

### 1. Create product

Creates products using POST method and assigns it an ID.

![POST](screenshots/post.png)

### 2. Retrieve product(s)

Retrieves all products and a specific one using its ID using the GET method.

![GET](screenshots/get-all.png)

![GET](screenshots/get.png)

### 3. Update product

Updates an existing product using the PUT method

![PUT](screenshots/put.png)

### 4. Deletes product

Deletes chosen product using its ID and the DELETE method

![DEL](screenshots/delete1.png)

![DEL](screenshots/delete2.png)

## Database

As mentioned, this application uses an H2 database stored only while the app is running and being created on startup

Console URL: http://localhost:8080/console

JDBC URL: jdbc:h2:mem:testdb

### Screenshots of the console login window and the database functionality

![H2](screenshots/h2login.png)

![H2](screenshots/h2data.png)

## Setup guide
1. Open the project in IntelliJ.
2. Build the project with Maven and download dependencies.
3. Run the application.
4. Use Postman and the console URL to test.

## Swagger UI

The Swagger UI can be accesed at http://localhost:8080/swagger-ui/index.html after running the application

![UI](screenshots/swagger.png)




