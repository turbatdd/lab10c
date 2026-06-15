# eRegistrarWebAPI

A RESTful Web API for an online Student Registration System built with Spring Boot, Spring Data JPA, and PostgreSQL.

---

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven

---

## Project Structure

```
src/main/java/com/eregistrar/webapi/
├── ERegistrarWebApiApplication.java
├── controller/
│   └── StudentController.java       # REST endpoints
├── domain/
│   ├── Student.java                 # JPA entity
│   └── InternationalStatus.java     # Enum: YES / NO
├── dto/
│   ├── StudentRequestDTO.java       # Input with validation
│   └── StudentResponseDTO.java      # API response shape
├── repository/
│   └── StudentRepository.java       # Spring Data JPA
└── service/
    ├── StudentService.java          # Interface
    └── impl/
        └── StudentServiceImpl.java  # Implementation
```

---

## Prerequisites

- Java 17+
- Maven 3.8+
- PostgreSQL running on port `5433`

---

## Database Setup

```sql
CREATE DATABASE eregistrar_db;
```

Update `src/main/resources/application.properties` with your credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/eregistrar_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

JPA will auto-create the `students` table on first run (`ddl-auto=update`).

---

## Running the App

```bash
mvn clean package -DskipTests
java -jar target/eRegistrarWebAPI-0.0.1-SNAPSHOT.jar
```

Or directly with Maven:

```bash
mvn spring-boot:run
```

The server starts on **port 80** at context path `/eregistrar`.

---

## API Endpoints

Base URL: `http://localhost/eregistrar/api/student`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/list` | Get all students |
| POST | `/register` | Register a new student |
| GET | `/get/{id}` | Get student by ID |
| PUT | `/update/{id}` | Update student by ID |
| DELETE | `/delete/{id}` | Delete student by ID |

---

## Student JSON

### Request body (POST /register, PUT /update/{id})

```json
{
  "studentNumber": "000-61-0001",
  "firstName": "Anna",
  "middleName": "Marie",
  "lastName": "Smith",
  "cgpa": 3.78,
  "enrollmentDate": "2019-05-12",
  "isInternational": "Yes"
}
```

### Response body

```json
{
  "studentId": 1,
  "studentNumber": "000-61-0001",
  "firstName": "Anna",
  "middleName": "Marie",
  "lastName": "Smith",
  "cgpa": 3.78,
  "enrollmentDate": "2019-05-12",
  "isInternational": "Yes"
}
```

### Field Reference

| Field | Type | Required | Notes |
|-------|------|----------|-------|
| `studentId` | Long | — | Auto-generated, read-only |
| `studentNumber` | String | Yes | Format: `000-00-0000` |
| `firstName` | String | Yes | |
| `middleName` | String | No | |
| `lastName` | String | Yes | |
| `cgpa` | Double | No | e.g. `3.78` |
| `enrollmentDate` | Date | Yes | Format: `YYYY-MM-DD` |
| `isInternational` | String | Yes | `"Yes"` or `"No"` |

---

## Error Responses

**404 Not Found**
```json
{
  "error": "Student with ID 99 not found"
}
```

**400 Bad Request** (validation failure)
```json
{
  "studentNumber": "Student number must match format: 000-00-0000",
  "firstName": "First name is required"
}
```

---

## Postman Collection

Import `eRegistrarWebAPI.postman_collection.json` into Postman for pre-built requests covering all endpoints.
