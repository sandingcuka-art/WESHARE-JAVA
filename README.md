# WESHARE

WeShare is a Java expense-sharing application inspired by the concept of tracking shared expenses and settling balances between people.

This project was developed as an independent portfolio project to practice Java backend development, REST API design, database integration, automated testing, and deployment.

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
- Docker
- Swagger/OpenAPI

## Architecture

```text
Controller → Service → Repository → Database


API Endpoints
Method	Endpoint	Description
POST	/api/users	Create a user
GET	/api/users	Get users
POST	/api/expenses	Create an expense
GET	/api/expenses	Get expenses
POST	/api/payments	Record a payment

Project Goals
Practice clean REST API design
Apply layered application architecture
Test business logic with unit tests
Test HTTP endpoints with API integration tests
Document APIs with OpenAPI
Containerize the application
Roadmap
Authentication and authorization
Recurring expenses
Frontend interface
CI/CD pipeline
Cloud deployment
Currency conversion
License
This project is available under the MIT License. See the LICENSE file for details
