This project is a backend REST API built using Spring Boot.
It provides secure and scalable APIs for managing users, authentication, and business data.
The API follows REST principles and is designed to be consumed by frontend or mobile applications.

- Java
- Spring Boot
- Spring Security
- JWT Authentication
- Hibernate / JPA
- MySQL
- Maven

- User registration and login
- JWT-based authentication and authorization
- Role-based access control
- CRUD operations on resources
- Global exception handling
- Input validation

POST   /api/auth/register   → Register new user  
POST   /api/auth/login      → Authenticate user  
GET    /api/users           → Get all users  
GET    /api/users/{id}      → Get user by ID  
PUT    /api/users/{id}      → Update user  
DELETE /api/users/{id}      → Delete user
