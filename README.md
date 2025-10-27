# 📚 RESTful Bookstore API

### 🚀 Developed as part of Internship at **Elevate Labs**

---

## 📖 Abstract
The **RESTful Bookstore API** is a backend system designed to manage books and authors efficiently. Built using **Java Spring Boot** with a **PostgreSQL** database, it provides endpoints for creating, reading, updating, and deleting (CRUD) books and authors. The API follows RESTful architecture principles and includes features like pagination, filtering, and sorting to improve data management. Additionally, **Swagger UI** is integrated for interactive API documentation, and **Postman** was used for testing all endpoints.

---

## 🧩 Objective
To design and implement a **backend API** that performs CRUD operations for managing books and authors while following best practices of RESTful architecture and documentation.

---

## 🛠️ Tools & Technologies
- **Language:** Java
- **Framework:** Spring Boot
- **Database:** PostgreSQL
- **Testing Tool:** Postman
- **Documentation:** Swagger UI
- **Build Tool:** Maven
- **IDE Used:** IntelliJ IDEA / Eclipse

---

## 🗂️ Project Structure
```
BookStore/
│
├── src/main/java/com/abdullah/bookstore/
│   ├── controller/
│   ├── model/
│   ├── repository/
│   └── service/
│
├── src/main/resources/
│   ├── application.properties
│
├── pom.xml
└── README.md
```

---

## 🧠 Features
✅ Create, Read, Update, and Delete (CRUD) operations for books and authors  
✅ Search books by title or category  
✅ Filter and sort results with pagination  
✅ PostgreSQL database integration  
✅ Swagger UI documentation  
✅ Tested thoroughly with Postman  
✅ Exception handling for invalid requests  

---

## ⚙️ API Endpoints

| Method | Endpoint | Description |
|--------|-----------|-------------|
| **POST** | `/api/books` | Create a new book |
| **GET** | `/api/books` | Retrieve all books |
| **GET** | `/api/books/{id}` | Retrieve book by ID |
| **PUT** | `/api/books/{id}` | Update book details |
| **DELETE** | `/api/books/{id}` | Delete a book |
| **GET** | `/api/books/search?title={title}` | Search book by title |
| **GET** | `/api/books/byCategory/{category}` | Get books by category |
| **GET** | `/api/authors` | Retrieve all authors |
| **POST** | `/api/authors` | Add a new author |

---

## 🧾 Example JSON Request (Create Book)
```json
{
  "title": "Spring Boot Essentials",
  "authorId": 1,
  "price": 499.99,
  "category": "Programming",
  "publishedDate": "2025-01-10"
}
```

---

## 🧪 Testing & Validation
All endpoints were tested using **Postman**, and results were verified through the **Swagger UI** interface.  
Each successful request returns JSON data with appropriate HTTP status codes (`200 OK`, `201 Created`, etc.).

---

## 🧩 Database Schema (PostgreSQL)
**Tables:**  
- `books`  
- `authors`  

Each book record is linked to an author via a foreign key relationship.

---

## 🧠 Internship Details
- **Organization:** Elevate Labs  
- **Internship Duration:** 1 Month  
- **Project Title:** RESTful Bookstore API  
- **Role:** Backend Developer Intern  
- **Supervisor:** Team Elevate Labs  

---

## 🧾 Conclusion
This project successfully demonstrates the development of a RESTful backend using **Spring Boot** and **PostgreSQL**, integrating modern API practices such as pagination, filtering, and Swagger documentation. It served as an excellent learning experience during my internship with **Elevate Labs**, enhancing my skills in backend development and RESTful API design.

🔗 **GitHub Repository:** [https://github.com/Abdullah-hub-dotcom/BookStore]

---

## 👨‍💻 Author
**Abdullah A**  
Backend Developer | Java & Spring Boot Enthusiast  
📧 abdullahaffan2021@gmail.com
