# hello-spring

A minimal Spring Boot 3 application (Java 25, Maven) exposing a single REST endpoint.

| Method | Path     | Response        |
|--------|----------|-----------------|
| GET    | `/hello` | `Hello, World!` |

## Prerequisites

- JDK 25 (`java -version` should report 25)
- No Maven install needed: the Maven Wrapper (`mvnw` / `mvnw.cmd`) downloads the right version.

## Run the tests

```bash
./mvnw test          # macOS / Linux / Git Bash
.\mvnw.cmd test      # Windows PowerShell / cmd
```

## Run the application

```bash
./mvnw spring-boot:run
```

Then, in another terminal:

```bash
curl http://localhost:8080/hello
# Hello, World!
```

## API documentation (Swagger / OpenAPI)

While the app is running ([springdoc-openapi](https://springdoc.org/)):

- Swagger UI: <http://localhost:8080/swagger-ui.html>
- OpenAPI 3 spec (JSON): <http://localhost:8080/v3/api-docs>
- OpenAPI 3 spec (YAML): <http://localhost:8080/v3/api-docs.yaml>

API title/version are set in `OpenApiConfig`; endpoint docs come from the
`@Tag` / `@Operation` / `@ApiResponse` annotations on `HelloController`.

## Build an executable JAR

```bash
./mvnw clean package
java -jar target/hello-spring-0.0.1-SNAPSHOT.jar
```

To use a different port, add `--server.port=9090` (JAR) or
`-Dspring-boot.run.arguments=--server.port=9090` (`spring-boot:run`).
