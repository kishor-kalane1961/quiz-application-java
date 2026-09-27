# 🎯 Terminal-Based Quiz Application

A **terminal-based Quiz Application** developed using **Java, JDBC, and MySQL**. The application provides separate functionality for **Admin** and **User** roles, including quiz management, question management, access requests, quiz attempts, score calculation, and leaderboard functionality.

---

## 📌 Overview

The Quiz Application is designed to provide a simple and structured platform for conducting quizzes through a command-line interface.

The project follows a layered architecture using **Model, DAO, and Service** components and uses **MySQL** for persistent data storage.

---

## 🚀 Features

### 👨‍💼 Admin Features

* Admin Login
* View available quizzes
* Create new quizzes
* Add questions to quizzes
* Delete questions
* Delete quizzes
* View user quiz access requests
* Approve quiz access requests
* View quiz leaderboard
* Manage quiz content

### 👨‍🎓 User Features

* User Registration
* User Login
* View available quizzes
* Request access to a quiz
* Start an approved quiz
* Answer multiple-choice questions
* Automatic score calculation
* View previous attempts
* View leaderboard
* Logout

---

## 🔄 Application Flow

```text
                    QUIZ APPLICATION
                           │
             ┌─────────────┴─────────────┐
             │                           │
           ADMIN                        USER
             │                           │
          Login                      Register
             │                           │
       Create Quiz                     Login
             │                           │
       Add Questions              View Quizzes
             │                           │
       View Requests            Request Access
             │                           │
      Approve Request                  │
             │                           │
             └──────────────┬────────────┘
                            │
                       Access Granted
                            │
                            ▼
                       Start Quiz
                            │
                            ▼
                    Answer Questions
                            │
                            ▼
                     Calculate Score
                            │
                            ▼
                      Save Attempt
                            │
                  ┌─────────┴─────────┐
                  │                   │
            Attempt History      Leaderboard
```

---

## 🛠️ Technology Stack

| Technology             | Purpose                 |
| ---------------------- | ----------------------- |
| ☕ Java                 | Application development |
| 🗄️ MySQL              | Database                |
| 🔌 JDBC                | Database connectivity   |
| 🖥️ Terminal / Console | User interface          |
| 🏗️ DAO Pattern        | Database operations     |
| 🧩 Model Layer         | Data representation     |
| ⚙️ Service Layer       | Business logic          |
| 💻 IntelliJ IDEA       | Development environment |
| 🔧 Git & GitHub        | Version control         |

---

## 🏗️ Project Structure

```text
quiz-application-java/
│
├── src/
│   │
│   ├── Main.java
│   │
│   ├── dao/
│   │   ├── AttemptDAO.java
│   │   ├── QuestionDAO.java
│   │   ├── QuizDAO.java
│   │   ├── RequestDAO.java
│   │   └── UserDAO.java
│   │
│   ├── db/
│   │   └── DBConnection.java
│   │
│   ├── model/
│   │   ├── Question.java
│   │   ├── Quiz.java
│   │   └── User.java
│   │
│   └── service/
│       └── AuthService.java
│
├── database/
│   └── schema.sql
│
├── screenshots/
│   ├── admin-menu.png
│   ├── user-menu.png
│   ├── quiz-in-progress.png
│   └── quiz-result.png
│
├── .gitignore
├── README.md
└── pom.xml
```

---

## 🗄️ Database

The application uses **MySQL** to store application data.

The database contains information related to:

* Users
* Quizzes
* Questions
* Quiz access requests
* Quiz attempts
* Scores
* Leaderboard data

The database setup script is available in:

```text
database/schema.sql
```

---

## ⚙️ Setup & Installation

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/quiz-application-java.git
```

### 2. Open the Project

Open the cloned project in **IntelliJ IDEA**.

### 3. Create the Database

Open MySQL Workbench and execute:

```text
database/schema.sql
```

This will create the required database and tables.

### 4. Configure MySQL

Open:

```text
src/db/DBConnection.java
```

Update your MySQL username and password.

Example:

```java
return DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/quiz_app",
        "root",
        "YOUR_MYSQL_PASSWORD"
);
```

> **Note:** Do not commit your actual database password to GitHub.

### 5. Run the Application

Run:

```text
src/Main.java
```

The application will start in the terminal.

---

## 🔐 Default Admin Account

If the database script contains the default admin account, use:

```text
Email: admin@gmail.com
Password: admin123
```

If you change the credentials in `schema.sql`, use the credentials defined there.

---

## 🖥️ Terminal Interface

### Main Menu

```text
======================================
          QUIZ APPLICATION
======================================
1. Login
2. Register
3. Exit
======================================
```

### Admin Menu

```text
======================================
             ADMIN MENU
======================================
1. View Quizzes
2. Create Quiz
3. Add Question
4. Delete Question
5. Delete Quiz
6. View Pending Requests
7. Approve Request
8. View Leaderboard
9. Logout
======================================
```

### User Menu

```text
======================================
              USER MENU
======================================
1. View Quizzes
2. Request Quiz Access
3. Start Quiz
4. View My Attempts
5. View Leaderboard
6. Logout
======================================
```

---

## 📸 Screenshots

### Admin Menu

![Admin Menu](screenshots/admin-menu.png)

### User Menu

![User Menu](screenshots/user-menu.png)

### Quiz in Progress

![Quiz in Progress](screenshots/quiz-in-progress.png)

### Quiz Result

![Quiz Result](screenshots/quiz-result.png)

---

## 🧠 Concepts Practiced

This project helped in practicing:

* Object-Oriented Programming
* Classes and Objects
* Encapsulation
* Exception Handling
* Java Collections
* JDBC
* SQL Queries
* CRUD Operations
* Authentication
* Role-Based Access
* DAO Pattern
* Service Layer
* Database Relationships
* Input Validation
* Git & GitHub

---

## 🔮 Future Improvements

Possible future enhancements include:

* ⏱️ Real-time quiz countdown timer
* 🔐 Password hashing
* 📊 Advanced performance analytics
* 🏆 Global leaderboard
* 🎲 Randomized questions
* 📚 Multiple quiz categories
* 🔍 Search and filter quizzes
* 📈 Admin statistics
* 🌐 Web-based interface using Spring Boot and React
* 🔑 Environment-based database configuration

---

## 👨‍💻 Author

**Kishor Kalane**

Computer Engineering Student

Interested in **Java Backend Development, Spring Boot, MySQL, and Software Development**.

---

## 📄 License

This project is created for **educational and learning purposes**.
