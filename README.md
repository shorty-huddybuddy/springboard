# SpringBoard Microservice

A production-ready Java Spring Boot microservice with CRUD APIs, JWT authentication, validation, pagination, PostgreSQL integration, Docker containerization, and GitHub Actions CI/CD.

## Features
- CRUD APIs for User entity
- JWT authentication
- Request validation
- Pagination support
- PostgreSQL database
- Docker containerization
- Automated CI/CD with GitHub Actions

## Getting Started

### Prerequisites
- Java 17+
- Maven
- PostgreSQL
- Docker (for containerization)

### Configuration
Edit `src/main/resources/application.properties` for your PostgreSQL credentials.

### Build and Run
```sh
mvn clean package
java -jar target/springboard-0.0.1-SNAPSHOT.jar
```

### Docker
```sh
docker build -t springboard:latest .
docker run -p 8080:8080 springboard:latest
```

### API Endpoints
- `POST /api/auth/login` - Login and get JWT token
- `POST /api/users` - Create user
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users` - List users (pagination)
- `DELETE /api/users/{id}` - Delete user

## CI/CD
GitHub Actions workflow is set up in `.github/workflows/ci-cd.yml` for automated build and Docker image creation.

---
Replace credentials and add deployment steps as needed for your environment.
