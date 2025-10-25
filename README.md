# Task Manager API

A RESTful Task Management service built with Spring Boot, featuring automated auditing, asynchronous notifications, and transaction management demonstrations.

## Tech Stack

- **Java 21** with Spring Boot 3.5.5
- **Spring Data JPA / Hibernate** for ORM
- **MySQL** for persistence
- **Spring AOP** for cross-cutting audit logging
- **Async Processing** for background notifications
- **Lombok** for boilerplate reduction
- **Maven** for build management

## Features

- **CRUD Operations**: Create, read, update, and delete tasks via REST API
- **Automated Auditing**: Every task change is automatically logged with action, entity, timestamp, and details using AOP
- **Transaction Management**: Demonstrates atomic vs. independent transaction propagation strategies
- **Async Notifications**: Background processing for non-critical notifications without blocking API responses
- **Audit Trail Visibility**: Dedicated endpoints to query audit logs for compliance and observability

## Architecture

- **Layered Design**: Controller → Service → Repository pattern
- **Domain Models**: `Task` (business entity), `AuditLog` (audit records)
- **AOP Aspects**: Intercept service methods to log changes transparently
- **Transaction Strategies**:
  - Atomic: Task and audit succeed/fail together
  - Independent: Task persists even if audit fails (REQUIRES_NEW propagation)

## API Endpoints

### Task Management
- `POST /api/task-manager/` - Create a task
- `GET /api/task-manager/getAllTasks` - List all tasks
- `PUT /api/task-manager/{id}` - Update a task
- `DELETE /api/task-manager/{id}` - Delete a task

### Transaction Demos
- `POST /api/tx-tasks/atomic` - Atomic create (task + audit)
- `POST /api/tx-tasks/independent` - Independent audit (task persists even if audit fails)

### Audit Logs
- `GET /api/audit-logs/getAllLogs` - List all audit entries
- `GET /api/audit-logs/{id}` - Get specific audit log

## Setup

### Prerequisites
- Java 21+
- MySQL 8.0+
- Maven 3.6+

### Database Setup
1. Create a MySQL database:
   ```sql
   CREATE DATABASE tasks;
   ```

2. Set environment variable for database password:
   ```bash
   # Windows (PowerShell)
   $env:DB_PASSWORD="yourpassword"
   
   # Linux/Mac
   export DB_PASSWORD="yourpassword"
   ```

   Or create `src/main/resources/application-local.properties` (git-ignored):
   ```properties
   spring.datasource.password=yourpassword
   ```

### Run the Application
```bash
# Build
./mvnw clean package

# Run
./mvnw spring-boot:run

# Or run the JAR
java -jar target/TaskManager-0.0.1-SNAPSHOT.jar
```

The API will be available at `http://localhost:8080`.

## Example Requests

### Create a Task
```bash
curl -X POST http://localhost:8080/api/task-manager/ \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring AOP","description":"Study aspect-oriented programming","status":"PENDING"}'
```

### List All Tasks
```bash
curl http://localhost:8080/api/task-manager/getAllTasks
```

### View Audit Logs
```bash
curl http://localhost:8080/api/audit-logs/getAllLogs
```

## Project Highlights

- **AOP in Action**: Audit aspect automatically captures all CRUD operations without coupling to business logic
- **Transaction Mastery**: Side-by-side comparison of atomic vs. resilient audit strategies
- **Async Best Practices**: Proper use of Spring's `@Async` via separate service beans (not self-invocation)
- **Clean Architecture**: Separation of concerns with clear boundaries between layers

## Planned Enhancements

- [ ] Input validation with Bean Validation and DTOs
- [ ] Global exception handling with `@ControllerAdvice`
- [ ] Spring Security for authentication and authorization
- [ ] Request/response interceptors for logging and metrics
- [ ] Pagination and filtering for list endpoints
- [ ] Docker Compose for local development environment
- [ ] Integration tests for transaction scenarios
- [ ] API documentation with OpenAPI/Swagger

## Learning Outcomes

This project demonstrates:
- RESTful API design and implementation
- Aspect-Oriented Programming for cross-cutting concerns
- Spring transaction management and propagation behaviors
- Asynchronous processing patterns
- JPA/Hibernate entity relationships and lifecycle
- Clean code principles and layered architecture

---

**Author**: Abhinesh Jha  
**License**: MIT
