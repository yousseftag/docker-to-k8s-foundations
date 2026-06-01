# Spring Boot Demo Application

This is the core application used to demonstrate Docker and Kubernetes orchestration.

## 🛠️ Features
*   **Java 17 & Spring Boot 3**
*   **MySQL Integration:** Uses Spring Data JPA for data persistence.
*   **REST Endpoints:**
    *   `HelloController`: Provides instance information for load balancing verification.
    *   `HealthController`: Verifies database connectivity.
    *   `EntityController`: Simple CRUD operations for testing persistence.

## 💻 Local Development
To run the application locally (requires a running MySQL instance):
```bash
./mvnw clean install
./mvnw spring-boot:run
```

To run tests:
```bash
./mvnw test
```

## 🐳 Dockerization
The `Dockerfile` uses a **multi-stage build**:
1.  **Build Stage:** Uses Maven to compile and package the `.jar` file.
2.  **Runtime Stage:** Uses a lightweight JRE image to run the application.
