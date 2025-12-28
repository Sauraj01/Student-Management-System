# Student Management System 🎓

A **Student Management System** built using **Java, Spring Boot, and MySQL** that performs complete **CRUD operations** for managing student records.  
This project demonstrates **backend development fundamentals**, clean architecture, and real-world application design using Spring Boot.

---

## 📌 Project Overview

The Student Management System is a backend-driven web application that allows users to:

- Add new students
- View all students
- Update existing student details
- Delete student records
- Persist data securely in a relational database

This project is designed to strengthen **Spring Boot, REST API, and database integration skills**, making it suitable for **entry-level backend roles**.

---

## 🛠️ Tech Stack

- **Backend:** Java, Spring Boot  
- **Database:** MySQL  
- **ORM:** Spring Data JPA / Hibernate  
- **Build Tool:** Maven  
- **IDE:** IntelliJ IDEA  
- **Frontend:** HTML, CSS (basic UI)  

---

## ⚙️ Features

- RESTful CRUD APIs
- Layered architecture (Controller, Service, Repository)
- Database persistence using JPA
- Input validation
- Clean and readable code structure
- Easy to extend for future features

---

## 🧱 Project Architecture

Student-Management-System/
│
├── src/main/java/
│ ├── controller/
│ ├── service/
│ ├── repository/
│ ├── entity/
│ └── StudentManagementApplication.java
│
├── src/main/resources/
│ ├── application.properties
│ └── templates/
│
└── pom.xml


---

## 🗄️ Database Schema (Student)

| Field        | Type        |
|-------------|-------------|
| id          | Long (PK)   |
| name        | String      |
| email       | String      |
| course      | String      |
| age         | Integer     |

---


Configure MySQL in application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=your_password
