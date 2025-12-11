# Hello World API

A simple Spring Boot REST API that returns a "Hello World" greeting.

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Running the Application

1. Navigate to the project directory:
   ```bash
   cd hello-world-api
   ```

2. Build and run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

   Or if you have Maven installed:
   ```bash
   mvn spring-boot:run
   ```

3. The application will start on port 8080.

## API Endpoints

### Hello World Endpoint

- **URL**: `http://localhost:8080/hello`
- **Method**: GET
- **Description**: Returns a simple "Hello World" greeting
- **Response**: `Hello World`

#### Example

```bash
curl http://localhost:8080/hello
```

Response:
```
Hello World
```

## Swagger Documentation

Once the application is running, you can access the interactive API documentation:

- **Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **OpenAPI JSON**: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

The Swagger UI provides an interactive interface to explore and test the API endpoints.

## Project Structure

```
hello-world-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/helloworld/
│   │   │   ├── HelloWorldApiApplication.java  # Main application class
│   │   │   └── controller/
│   │   │       └── HelloController.java       # REST controller with /hello endpoint
│   │   └── resources/
│   │       └── application.properties         # Application configuration
│   └── test/
│       └── java/com/example/helloworld/
│           └── HelloWorldApiApplicationTests.java
├── pom.xml                                    # Maven dependencies
└── README.md
```

## Technologies Used

- Spring Boot 3.2.0
- Spring Web
- SpringDoc OpenAPI (Swagger)
- Java 17
