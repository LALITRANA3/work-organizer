# Work Organizer API

A Task Management REST API built using Java and Spring Boot for managing daily tasks with CRUD operations.

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- H2 Database
- Maven
- JUnit 5

## Features

- Create Tasks
- Update Tasks
- Delete Tasks
- Get All Tasks
- Get Task By ID
- Secure APIs using Spring Security

## API Endpoints

| Method | Endpoint | Description |
|--------|-----------|-------------|
| GET | /api/tasks | Get all tasks |
| GET | /api/tasks/{id} | Get task by ID |
| POST | /api/tasks | Create task |
| PUT | /api/tasks/{id} | Update task |
| DELETE | /api/tasks/{id} | Delete task |

## Run Locally

```bash
git clone https://github.com/LALITRANA3/work-organizer.git
cd work-organizer
./mvnw spring-boot:run