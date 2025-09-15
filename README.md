# Student Service

The **Student Service** is a Spring Boot–based microservice designed to manage student records.  
It provides RESTful APIs to create, read, update, delete, and upload student information.  
This project demonstrates how to build a backend service using **Spring Boot**, **MongoDB**, and **Swagger UI** for API testing and documentation.  

---

## 📌 Overview
This service allows you to:
- Upload student details from a file (CSV or TXT).
- Store and retrieve data from a MongoDB database.
- Test and explore APIs easily through Swagger UI.
- Perform basic CRUD operations on student data.

It’s a great starting point for learning how to:
- Build **microservices** with Spring Boot.
- Work with **MongoDB** as a database.
- Expose and document APIs with **Swagger**.
- Handle **file uploads** in a REST API.

---

## 🚀 Features
- **Upload student data** using a file import API.
- **CRUD operations**: Create, Read, Update, Delete students.
- **Swagger UI integration**: Test APIs in your browser.
- **MongoDB integration**: Store student information in a NoSQL database.
- Clean separation of **Controller, Service, and Repository layers**.

---

## 🛠️ Tech Stack
- **Java 17**
- **Spring Boot** (REST APIs, validation, dependency injection)
- **MongoDB** (Database)
- **Maven** (Build tool)
- **Swagger UI** (API documentation & testing)

---

## 📂 Endpoints
| HTTP Method | Endpoint | Description |
|-------------|----------|-------------|
| `POST` | `/api/students/upload` | Uploads a student data file (CSV/TXT) |
| `GET` | `/api/students` | Retrieves all students |
| `GET` | `/api/students/{id}` | Retrieves a student by ID |
| `PUT` | `/api/students/{id}` | Updates a student by ID |
| `DELETE` | `/api/students/{id}` | Deletes a student by ID |

---

## 📋 Requirements
Before running the project, ensure you have:
- [Java 17+](https://adoptopenjdk.net/) installed
- [Maven](https://maven.apache.org/) installed
- [MongoDB](https://www.mongodb.com/try/download/community) running locally  
  (Default: `mongodb://127.0.0.1:27017`)

---

## ▶️ Running the Project

1. Clone the repository:
   ```bash
   git clone https://github.com/sreeja23ed/student-service.git
   cd student-service
