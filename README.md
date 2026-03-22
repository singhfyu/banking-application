Banking System API

Overview

This is a backend Banking System API built using Spring Boot. It provides core banking functionalities such as account management, deposits, withdrawals, and money transfers with transactional safety.

---

Features

- Account management (Create, Read, Delete)
- Deposit and Withdraw operations
- Money transfer between accounts using transactional consistency
- Transaction history with pagination and sorting
- Custom pagination response structure
- Global exception handling
- Input validation
- Logging using SLF4J
- Swagger API documentation

---

Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL / H2 Database
- Maven
- Lombok
- Swagger (OpenAPI)

---

Project Structure

- Controller: Handles HTTP requests
- Service: Contains business logic
- Repository: Handles database operations
- DTO: Request and response objects
- Exception: Global exception handling
- Config: Configuration classes

---

API Endpoints

Account APIs

- POST /api/accounts → Create account
- GET /api/accounts/{id} → Get account
- DELETE /api/accounts/{id} → Delete account

---

Transaction APIs

- POST /api/accounts/deposit
- POST /api/accounts/withdraw

---

Transfer API

- POST /api/accounts/transfer

---

Transaction History (Pagination)

GET /api/accounts/{accountId}/transactions?page=0&size=5&sort=createdAt,desc

---

Sample Response

{
"content": [
{
"id": 1,
"amount": 1000,
"type": "DEPOSIT"
}
],
"page": 0,
"size": 5,
"totalElements": 20,
"totalPages": 4,
"last": false
}

---

Key Concepts Implemented

- Pagination using Pageable
- DTO mapping using Page.map()
- Transaction management using @Transactional
- Password hashing using BCrypt
- Clean layered architecture

---

Swagger UI

After running the application, open:

http://localhost:8080/swagger-ui.html

---

How to Run

1. Clone the repository
2. Open in IntelliJ or Eclipse
3. Run the Spring Boot application
4. Access APIs via Swagger or Postman

---

Future Improvements

- JWT Authentication (Login and Register)
- Role-based authorization
- API security enhancements
- Cloud deployment

---

Author

Shubham Singh