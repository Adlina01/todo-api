# ✅ Todo API

A simple RESTful Todo API built with **Spring Boot** as my first hands-on project learning Java and backend development. Built and deployed step by step while learning core concepts from scratch.

---

## ✨ Features

- User registration and login
- JWT-based authentication
- Create, read, update, and delete (CRUD) todo tasks
- Secured endpoints — only authenticated users can access their tasks

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot |
| Security | Spring Security, JWT |
| Build Tool | Maven |

---

## 📚 What I Learned

This project was my introduction to Java and backend development. Through building it, I learned:

- Core Java & OOP concepts (classes, encapsulation, inheritance)
- The MVC pattern and how Spring Boot structures applications
- Building and testing REST API endpoints
- Database communication with JPA
- Implementing authentication with JWT
- Deploying a live backend service

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven

### Installation

```bash
git clone https://github.com/Adlina01/todo-api.git
cd todo-api
./mvnw spring-boot:run
```

### Example Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/register` | Register a new user |
| POST | `/auth/login` | Login and receive a JWT token |
| GET | `/tasks` | Get all tasks (requires token) |
| POST | `/tasks` | Create a new task (requires token) |
| PUT | `/tasks/{id}` | Update a task (requires token) |
| DELETE | `/tasks/{id}` | Delete a task (requires token) |

---

## 🙋‍♀️ Developer

**Adlina Amalin** — [@Adlina01](https://github.com/Adlina01)

> 💡 *This was my first Spring Boot project, built to learn Java fundamentals and REST API development before moving on to bigger full-stack projects.*
