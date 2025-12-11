# Hello World API

A simple Spring Boot REST API that returns a "Hello World" greeting with HTTPS support.

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Setup SSL Certificate (Required for HTTPS)

Before running the application, you need to generate a self-signed SSL certificate. Run the following command from the project root directory:

```bash
keytool -genkeypair \
  -alias hello-world-api \
  -keyalg RSA \
  -keysize 2048 \
  -storetype PKCS12 \
  -keystore src/main/resources/keystore.p12 \
  -validity 3650 \
  -dname "CN=localhost, OU=Dev, O=Example, L=City, ST=State, C=US" \
  -storepass changeit \
  -keypass changeit
```

This creates a self-signed certificate valid for 10 years. The keystore file is excluded from version control for security reasons.

## Running the Application

1. Navigate to the project directory:
   ```bash
   cd hello-world-api
   ```

2. Generate the SSL certificate (if not already done):
   ```bash
   keytool -genkeypair -alias hello-world-api -keyalg RSA -keysize 2048 -storetype PKCS12 -keystore src/main/resources/keystore.p12 -validity 3650 -dname "CN=localhost, OU=Dev, O=Example, L=City, ST=State, C=US" -storepass changeit -keypass changeit
   ```

3. Build and run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

   Or if you have Maven installed:
   ```bash
   mvn spring-boot:run
   ```

4. The application will start on port 8080 with HTTPS enabled.

## API Endpoints

### Hello World Endpoint

- **URL**: `https://localhost:8080/hello`
- **Method**: GET
- **Description**: Returns a simple "Hello World" greeting
- **Response**: `Hello World`

#### Example

```bash
curl -k https://localhost:8080/hello
```

Note: The `-k` flag is required because the certificate is self-signed and not trusted by default.

Response:
```
Hello World
```

## Swagger Documentation

Once the application is running, you can access the interactive API documentation:

- **Swagger UI**: [https://localhost:8080/swagger-ui.html](https://localhost:8080/swagger-ui.html)
- **OpenAPI JSON**: [https://localhost:8080/api-docs](https://localhost:8080/api-docs)

The Swagger UI provides an interactive interface to explore and test the API endpoints.

Note: Your browser may show a security warning because the certificate is self-signed. You can safely proceed to the page for local development.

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
│   │       ├── application.properties         # Application configuration
│   │       └── keystore.p12                   # SSL certificate (generated locally)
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
- HTTPS with self-signed certificate

## Troubleshooting

### Certificate not found error
If you see an error about the keystore not being found, make sure you've generated the SSL certificate using the keytool command above.

### Browser security warning
When accessing the Swagger UI or API endpoints in a browser, you'll see a security warning because the certificate is self-signed. Click "Advanced" and then "Proceed to localhost" (or similar option depending on your browser) to continue.

### curl certificate error
When using curl, add the `-k` or `--insecure` flag to skip certificate verification:
```bash
curl -k https://localhost:8080/hello
```
