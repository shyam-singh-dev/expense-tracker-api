# 💰 Expense Tracker REST API

A secure, full-featured expense tracking REST API built with Spring Boot 3,
featuring JWT authentication, JPA relationships, custom queries,
and Swagger/OpenAPI documentation.

[![Java](https://img.shields.io/badge/Java-17-orange)]()
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-brightgreen)]()
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)]()
[![JWT](https://img.shields.io/badge/JWT-Authentication-yellow)]()
[![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203.0-green)]()

---

## 🚀 Features

- ✅ **JWT Authentication** — Stateless security with BCrypt password hashing
- ✅ **User Management** — Register, Login, CRUD operations
- ✅ **Expense Tracking** — Create, filter, and manage expenses
- ✅ **Category System** — Organize expenses by categories
- ✅ **JPA Relationships** — @OneToMany & @ManyToOne mappings
- ✅ **Advanced Filtering** — By date range, category, monthly view
- ✅ **Analytics APIs** — Total expense, category-wise summary
- ✅ **DTO Pattern** — Clean input/output with @Valid validation
- ✅ **Global Exception Handler** — Consistent error responses
- ✅ **Swagger Documentation** — Interactive API testing interface

---

## 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| **Java 17** | Programming language |
| **Spring Boot 3.3.5** | Framework |
| **Spring Security** | Authentication |
| **Spring Data JPA** | ORM |
| **MySQL 8** | Database |
| **JWT (jjwt 0.12.3)** | Token-based auth |
| **BCrypt** | Password hashing |
| **Lombok** | Boilerplate reduction |
| **Swagger / OpenAPI 3** | API documentation |
| **Maven** | Build tool |

---

## 📋 API Endpoints

### 🔐 Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login & get JWT token |

### 👤 Users

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users` | Create user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |

### 📁 Categories

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/categories` | Create category |
| GET | `/api/categories` | Get all categories |
| GET | `/api/categories/{id}` | Get category by ID |

### 💰 Expenses

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/expenses` | Create expense |
| GET | `/api/expenses/{id}` | Get expense by ID |
| DELETE | `/api/expenses/{id}` | Delete expense |
| GET | `/api/expenses/user/{userId}` | Get user's expenses |
| GET | `/api/expenses/user/{userId}/category/{categoryId}` | Filter by category |
| GET | `/api/expenses/user/{userId}/date-range` | Filter by date range |
| GET | `/api/expenses/user/{userId}/monthly` | Monthly expenses |
| GET | `/api/expenses/user/{userId}/total` | Total expense amount |
| GET | `/api/expenses/user/{userId}/summary` | Category-wise summary |

---

## 🏗️ Architecture
Client → Controller → Service → Repository → MySQL Database 

  ↓ 

@Valid + ApiResponse

**Layered Architecture:**
- **Controller Layer** — REST endpoints with @Valid validation
- **Service Layer** — Business logic & DTO conversion
- **Repository Layer** — Spring Data JPA with custom queries
- **Entity Layer** — JPA entities with relationships

---

## 🔒 Security Flow

- **Register/Login →** Get JWT Token
- **Include token in Authorization header:**
Authorization:Bearer <your-token>
- **JwtAuthFilter validates token**
- **Access protected endpoints ✅**


---

## 🚀 Run Locally

### Prerequisites

- Java 17+
- MySQL 8+
- Maven 3.6+

### Setup Steps

**1. Clone the repository**
```bash
git clone https://github.com/shyam-singh-dev/expense-tracker-api.git
cd expense-tracker-api