# WESHARE

WeShare is a Java expense-sharing application inspired by tracking shared expenses and settling balances between people. This repository presents the project as a personal portfolio piece for Java backend development, REST API testing, GUI automation, and test reporting.

## Project Structure

The repository is planned as a Java application with separate automated test areas:

```text
WESHARE-JAVA/
├── src/
│   ├── main/
│   │   ├── java/             # Spring application source code
│   │   └── resources/        # Configuration and database settings
│   └── test/
│       └── java/             # Unit and integration tests
├── api-tests/                # REST API test project
├── gui-tests/                # Selenium or Playwright GUI test project
├── .github/                  # GitHub configuration and workflows
├── pom.xml or build.gradle   # Maven or Gradle build configuration
└── README.md
```

The source and test folders can be added as the application is implemented. The API and GUI tests should remain separate so that they can be run independently.

## Running the Application Without Docker

Docker is not required. The application can run directly with Java and either Maven or Gradle.

### Prerequisites

- JDK 17 or later
- Maven or Gradle
- PostgreSQL, or H2 for local development and tests

### Start with H2

For a simple local setup, configure Spring Boot to use an embedded H2 database and run:

```bash
./mvnw spring-boot:run
```

For a Gradle project:

```bash
./gradlew bootRun
```

If the project is using Maven without the wrapper:

```bash
mvn spring-boot:run
```

The application will normally be available at `http://localhost:8080`, while Swagger/OpenAPI may be available at `http://localhost:8080/swagger-ui.html` depending on the Spring configuration.

### Start with PostgreSQL

For PostgreSQL, configure `spring.datasource.url`, `spring.datasource.username`, and `spring.datasource.password` through environment variables or `application.properties`.

For example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/weshare
spring.datasource.username=weshare
spring.datasource.password=weshare
spring.jpa.hibernate.ddl-auto=update
```

## Optional Docker Setup

Docker can be used to package or run the application, but it is not required for local Java development.

```bash
docker build -t weshare-java .
docker run -p 8080:8080 weshare-java
```

## Features

- Create and manage users
- Record shared expenses
- Track payments and balances
- Split expenses between participants
- Request and settle payments
- REST API for application operations

## Tech Stack

- Java
- Spring Boot
- Maven or Gradle
- PostgreSQL or H2
- Spring Data JPA
- JUnit 5
- Mockito
- REST Assured
- Selenium WebDriver or Playwright for Java
- Docker
- Swagger/OpenAPI

## Architecture

```text
Controller → Service → Repository → Database
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users` | Create a user |
| GET | `/api/users` | Get users |
| POST | `/api/expenses` | Create an expense |
| GET | `/api/expenses` | Get expenses |
| POST | `/api/payments` | Record a payment |

## Test Automation

There are distinct differences between manual testing and automated testing.

Manual testing requires a tester's physical time and effort, including manually recording findings. Performing tests and reporting their findings can be time-consuming and repetitive.

Automated testing executes tests through automation tools. It usually requires less effort for repeated test execution and more investment in maintaining test scripts, while increasing overall test coverage.

Manual testing remains valuable because human testers can discover unexpected behavior and draw insights that an automated test may miss. Automated testing is especially useful for non-trivial systems that require repeated, consistent testing.

### Initial questions

A test automation project raises important questions:

- Is test automation really a testing effort, or is it more a development effort?
- Does the project need a tester, a developer, or both?
- If automation logic tests and validates software, how is the automation code itself tested?
- Do automated tests need tests of their own?

Test automation should be treated as an ongoing engineering effort rather than a one-time activity.

### Clarity

A battle plan is needed for a successful test automation effort. It should include:

- Discipline
- Organization
- A clear plan and strategy
- Structured execution

### Value of Test Automation

Test automation:

- Increases test coverage alongside manual testing
- Frees testers from mundane and repetitive tasks
- Helps improve the quality of the system
- Reduces testing time and cost over the long term
- Makes non-functional testing possible, including resource usage, performance, concurrency, and scalability

### Test Automation Pyramid

Tests should be distributed across multiple levels:

```text
        UI / End-to-End Tests
      API / Integration Tests
  Unit / Component Tests
```

- **Unit tests** form the broad base of the pyramid and use JUnit 5 and Mockito to verify classes and business rules in isolation.
- **Integration tests** verify interactions between application components, databases, and other dependencies.
- **API tests** verify REST endpoints and HTTP behavior using REST Assured or Spring's test support.
- **End-to-end tests** verify complete user workflows and should remain small in number because they are more expensive and less stable.

For this project, Testcontainers can be used to run integration tests against real PostgreSQL instances, while H2 can provide a fast option for selected test scenarios.

### Vision

Example test automation vision statements:

- Automate repetitive happy-path scenarios
- Free more time for exploratory testing of complex, unusual, and negative scenarios
- Integrate design, implementation, testing, and maintenance into one development process
- Test more with the resources available
- Continuously verify behavior during development and delivery

### Goals

Goals should be measurable. Examples for this project include:

- Test at least 80% of critical shared-expense and balance-calculation scenarios
- Automate the setup and teardown of test databases
- Automate test execution and reporting in CI
- Ensure every REST endpoint has positive and negative API tests
- Integrate unit, integration, and API tests into the build pipeline
- Detect regressions before deployment

### Java Test Strategy

The recommended Java test stack for this project is:

- **JUnit 5** for test definitions
- **Mockito** for isolated unit tests
- **Spring Boot Test** for application-context and integration tests
- **REST Assured** or Spring MVC Test for REST API tests
- **Selenium WebDriver** or Playwright for Java GUI tests
- **Testcontainers** for PostgreSQL integration tests
- **JaCoCo** for code coverage reports
- **Surefire** or **Gradle Test** for build and test execution

Example test commands:

```bash
mvn test
mvn verify
```

For Gradle:

```bash
./gradlew test
./gradlew check
```

### Strategy

- Treat automation as a development effort
- Allocate developers or engineers to implement and maintain test automation
- Design, version, review, and refactor test code with the same care as production code
- Avoid relying on a single tool or silver-bullet solution
- Maintain reusable test data, fixtures, and helpers
- Make tests deterministic, independent, and easy to diagnose
- Run fast tests locally and more comprehensive tests in CI
- Complete and monitor the continuous delivery pipeline

### API Tests

API tests verify WeShare's REST endpoints as HTTP interfaces. They should cover both response behavior and application state, including:

- Valid and invalid request payloads
- Successful and unsuccessful HTTP status codes
- Response headers and JSON response bodies
- Authentication and authorization rules
- Database updates caused by a request
- Validation errors and API error responses
- Idempotency and repeated requests where relevant

Use JUnit 5 and REST Assured or Spring MVC Test. Spring Boot test slices can isolate controller behavior, while Testcontainers can provide PostgreSQL-backed integration tests.

```java
// Example: verify the create-expense API response
given()
    .contentType(ContentType.JSON)
    .body(expenseJson)
.when()
    .post("/api/expenses")
.then()
    .statusCode(201)
    .body("description", equalTo("Dinner"));
```

### GUI Tests

GUI tests verify that the user interface works with the backend and presents the correct information. When a frontend is added, Selenium WebDriver or Playwright for Java can automate browser workflows such as:

- Signing in and signing out
- Creating a user
- Creating and splitting an expense
- Viewing balances and payment status
- Requesting and settling a payment
- Validating empty, invalid, and error states

GUI tests should follow Page Object or Screen Play patterns so UI locators and browser interactions remain maintainable. Keep these tests at the end of the test pyramid and prefer API or unit tests for fast business-rule validation.

```text
Test data → Browser action → UI assertion → Backend/API verification
```

## Personal Portfolio Scope

This is a personal Java portfolio project for demonstrating practical software testing and automation skills.

### Goals

- Automate the complete public API
- Automate critical user journeys through the GUI
- Apply clean, maintainable test architecture
- Generate local HTML test reports
- Document defects with reproducible evidence
- Demonstrate unit, integration, API, and GUI testing

### Proposed Project Structure

```text
weshare-java/
├── src/
│   ├── main/java/
│   └── test/java/
├── weshare-api-tests/
├── weshare-gui-tests/
└── README.md
```

### API Test Coverage

Use JUnit 5 and REST Assured or Spring's test client to cover:

- HTTP status codes and response headers
- JSON response bodies
- Validation and error responses
- Authentication and authorization
- Database side effects
- Invalid input and negative scenarios
- Complete API operation coverage

### GUI Test Coverage

Use Selenium WebDriver or Playwright for Java to cover:

- Login and logout
- Creating users
- Creating and splitting expenses
- Viewing balances
- Requesting payments
- Settling payments
- Empty, invalid, and error states

Use Page Objects or the Screen Play pattern to keep browser locators and workflows maintainable.

### Test Reports

Generate local HTML reports using Maven Surefire, Gradle Test reports, Allure Report, or Extent Reports. Reports should include test names, statuses, execution time, GUI screenshots, and relevant failure details.

## Project Goals

- Practice clean REST API design
- Apply layered application architecture
- Test business logic with unit tests
- Test HTTP endpoints with API integration tests
- Document APIs with OpenAPI
- Containerize the application

## Roadmap

- Authentication and authorization
- Recurring expenses
- Frontend interface
- CI/CD pipeline
- Cloud deployment
- Currency conversion

## License

This project is available under the MIT License. See the `LICENSE` file for details.
