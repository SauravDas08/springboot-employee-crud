# 🧩 Spring Boot Employee CRUD (Validation + Exception Handling)

A simple and professional **Spring Boot 2.7 + JPA** project demonstrating:
- CRUD operations on Employee entity
- Input validation using `@Valid`
- Global exception handling with `@ControllerAdvice`
- Clean `APIResponse<T>` response structure

---

## ⚙️ Tech Stack
- Java 17
- Spring Boot 2.7
- Spring Data JPA
- H2 / MySQL
- Lombok
- Maven


| Method | Endpoint              | Description         |
| ------ | --------------------- | ------------------- |
| POST   | `/api/employees`      | Create new employee |
| GET    | `/api/employees`      | List all employees  |
| GET    | `/api/employees/{id}` | Get employee by ID  |
| PUT    | `/api/employees/{id}` | Update employee     |
| DELETE | `/api/employees/{id}` | Delete employee     |

Request-
{
"name": "Ravi Kumar",
"email": "ravi@example.com",
"salary": 42000.0
}

Response-
{
"recordCount": 1,
"response": {
"id": 1,
"name": "Ravi Kumar",
"email": "ravi@example.com",
"salary": 42000.0
},
"message": "Employee created",
"status": "CREATED",
"timestamp": "2025-10-25T19:45:12.123"
}

---
