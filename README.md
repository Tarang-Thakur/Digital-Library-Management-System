<div align="center">

# 📚 Digital Library Management System

A comprehensive, robust, and modern Digital Library Management System built with **Spring Boot** and **Thymeleaf**. This application simplifies the management of books, users, and library operations with a seamless interface and role-based access control.

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen.svg?logo=spring)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-orange.svg?logo=java)](https://www.oracle.com/java/)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Template-green.svg?logo=thymeleaf)](https://www.thymeleaf.org/)
[![SQLite](https://img.shields.io/badge/SQLite-Database-blue.svg?logo=sqlite)](https://www.sqlite.org/)

</div>

---

## ✨ Key Features

### 🛡️ Role-Based Access
- **Admin**: Full control over library inventory, user management, and operational records.
- **User**: Browse books, issue requests, make reservations, and submit queries.

### 👨‍💼 Admin Features
- **Book Management**: Add, update, delete, and view books.
- **User Management**: Monitor and manage registered users.
- **Issue Records**: Track issued books, manage return dates, and view issue history.
- **Queries**: Respond to user queries effectively.

### 👤 User Features
- **Book Catalog**: Browse and search through the library's collection.
- **Reservations**: Reserve books that are currently unavailable.
- **My Dashboard**: View currently issued books, past records, and fine status.
- **Support**: Submit queries directly to the administration.

---

## 🛠️ Technology Stack

- **Backend Framework**: Spring Boot (3.2.5)
- **Language**: Java 17
- **Security**: Spring Security 6
- **Frontend Template Engine**: Thymeleaf (with Spring Security Dialect)
- **Database**: SQLite
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven

---

## 🚀 Getting Started

### Prerequisites

Ensure you have the following installed on your local machine:
- **Java Development Kit (JDK) 17** or higher
- **Maven** (optional if using the included Maven wrapper)
- An IDE of your choice (IntelliJ IDEA, Eclipse, VS Code)

### Installation & Setup

1. **Clone the repository** (if applicable) or open the project folder:
   ```bash
   git clone https://github.com/Tarang-Thakur/Digital-Library-Management-System.git
   cd Digital_Library_Management_System
   ```

2. **Database Configuration**
   The project uses **SQLite** as its database. No separate database server installation is required. A `library.db` file will be automatically created/used in the root directory.

3. **Build the Application**
   Run the following command to download dependencies and build the project:
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   You can run the application using Maven:
   ```bash
   mvn spring-boot:run
   ```
   *Alternatively, you can run the `LibraryApplication.java` class directly from your IDE.*

5. **Access the Application**
   Once the application starts, open your web browser and navigate to:
   ```
   http://localhost:8080
   ```

---

## 📁 Project Structure

```text
src/main/java/com/infobyte/library
├── config/       # Configuration classes (Security, MVC)
├── controller/   # Web controllers (AdminController, UserController, AuthController)
├── model/        # JPA Entities (Book, User, IssueRecord, Reservation, Query)
├── repository/   # Spring Data JPA Repositories
├── security/     # Custom security implementations (UserDetailsService)
└── service/      # Business logic layer
```

---

## 🤝 Contributing

Contributions are always welcome! Feel free to fork the repository, make changes, and submit a pull request. 

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📝 License

This project is open-source and available for educational and personal use. 

<div align="center">
  <p>Made with ❤️ using Spring Boot</p>
</div>
