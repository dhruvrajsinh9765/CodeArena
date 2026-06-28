# 🚀 CodeArena - Competitive Coding Platform Backend

A production-inspired backend application for an online competitive programming platform built using **Java**, **Spring Boot**, **Spring Security**, **Hibernate**, and **MySQL**.

The project provides secure REST APIs for user management, problem management, contests, and code submissions while following a layered architecture widely used in enterprise backend applications.

---

## ✨ Features

### 👤 User Management

* User Registration
* Secure Login
* BCrypt Password Encryption
* Role-Based Access Control
* Active/Inactive User Management

### 📝 Problem Management

* Create Coding Problems
* Update Existing Problems
* Delete Problems
* View All Problems
* View Problem by ID
* Filter Problems by Difficulty

### 👨‍💻 Problem Setter

* Manage Coding Problems
* Track Total Problems Created

### 📤 Submission Management

* Submit Solutions
* Maintain Submission History
* Automatic Cleanup when Problems are Deleted

### ⚙️ Backend Features

* Layered Architecture
* RESTful APIs
* Spring Data JPA
* Transaction Management
* Global Exception Handling
* MySQL Database Integration

---

# 🏗️ Architecture

```text
                Client (Postman / Frontend)
                          │
                          ▼
                    REST Controller
                          │
                          ▼
                    Service Layer
                          │
                          ▼
                    Repository Layer
                          │
                          ▼
                         MySQL
```

---

# 🛠️ Tech Stack

| Category              | Technology                  |
| --------------------- | --------------------------- |
| Language              | Java 25                     |
| Framework             | Spring Boot 3               |
| Security              | Spring Security             |
| ORM                   | Hibernate / Spring Data JPA |
| Database              | MySQL                       |
| Build Tool            | Maven                       |
| Boilerplate Reduction | Lombok                      |
| API Style             | REST                        |

---

# 📂 Project Structure

```text
src
│
├── controller/
├── service/
├── repository/
├── entity/
├── security/
├── exception/
├── config/
└── CompetitiveCodingPlatformApplication.java
```

---

# 🗄️ Database Design

### Main Entities

* User
* Participant
* Problem Setter
* Problem
* Submission

### Relationships

```
Problem Setter
      │
      ├──────────► Problem
      │                 │
      │                 ▼
      │            Submission
      │                 ▲
      └────────── Participant
```

---

# 📌 REST API Overview

## Authentication

| Method | Endpoint  |
| ------ | --------- |
| POST   | `/login`  |
| POST   | `/logout` |

---

## Problems

| Method | Endpoint                                |
| ------ | --------------------------------------- |
| POST   | `/api/problems`                         |
| GET    | `/api/problems`                         |
| GET    | `/api/problems/{id}`                    |
| PUT    | `/api/problems/{id}`                    |
| DELETE | `/api/problems/{id}`                    |
| GET    | `/api/problems/difficulty/{difficulty}` |

---

## Participants

| Method | Endpoint            |
| ------ | ------------------- |
| POST   | `/api/participants` |
| GET    | `/api/participants` |

---

## Problem Setters

| Method | Endpoint               |
| ------ | ---------------------- |
| POST   | `/api/problem-setters` |
| GET    | `/api/problem-setters` |

---

## Submissions

| Method | Endpoint           |
| ------ | ------------------ |
| POST   | `/api/submissions` |
| GET    | `/api/submissions` |

---

# 🚀 Getting Started

## 1. Clone Repository

```bash
git clone https://github.com/<your-github-username>/CodeArena.git
```

---

## 2. Create Database

```sql
CREATE DATABASE codearena_db;
```

---

## 3. Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/codearena_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

## 4. Run Application

```bash
mvn spring-boot:run
```

Application will start on

```
http://localhost:8080
```

---

# 📈 Future Enhancements

* JWT Authentication
* Refresh Tokens
* Swagger / OpenAPI Documentation
* DTO Layer
* Request Validation
* Pagination & Sorting
* Search APIs
* Docker
* Unit Testing
* GitHub Actions CI/CD

---

# 🎯 Learning Outcomes

This project helped me gain practical experience in:

* Designing RESTful APIs
* Spring Boot Development
* Spring Security
* Hibernate ORM
* MySQL Database Design
* Layered Architecture
* Transaction Management
* Exception Handling
* Git & GitHub

---

# 👨‍💻 Author

**Dhruvrajsinh Ghariya**

If you found this project useful, feel free to ⭐ the repository.
