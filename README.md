# 📚 Library Management System

A simple console-based Library Management System built using **Object-Oriented Programming (OOP)** in **Java**. This mini project allows users to manage books, users, and simulate issuing and returning of books.

---

## 🎯 Objective

To demonstrate core OOP concepts such as:
- Encapsulation
- Abstraction
- Object interaction
- Class design

---

## 🛠 Tools & Technologies

- **Language**: Java
- **IDE**: VS Code / IntelliJ / Eclipse
- **Execution**: Command Line / Terminal

---

## 📂 Project Structure

Library-Management-System/
│
├── Book.java # Book class definition
├── User.java # User class definition
├── Library.java # Library logic (manage books and users)
├── LibraryManagementSystem.java # Main class (entry point)
└── README.md # Project description

## 🧱 Class Overview

### 📘 Book.java
Represents a book with:
- Title
- Author
- Issue status (available/issued)

### 👤 User.java
Represents a user who can:
- Issue books
- Return books

### 🏛 Library.java
Handles core library functions:
- Add books and users
- Issue/return books
- View available/issued books

### 🚀 LibraryManagementSystem.java
The main driver class providing a **menu-based CLI** for interaction.

---

## 📋 Features

- ✅ Add books and users
- ✅ View available books
- ✅ View issued books
- ✅ Issue books to users
- ✅ Return books from users
- ✅ Menu-driven interface (console)

## ▶️ How to Run

1. Open terminal and navigate to project folder:
cd D:\Library-Management-System

2. Compile all .java files:
javac *.java

3. Run the main program:
java LibraryManagementSystem

4. Follow the on-screen menu to use the system.

📸 Sample Output

******** Library Management Menu ********
1. View Available Books
2. View Issued Books
3. Issue Book
4. Return Book
5. Add Book
6. Add User
7. Exit
Enter choice:

🧑‍💻 Author
Hemanth K R
B.E. in Computer Science

📌 Note
This project is for educational/demonstration purposes only and does not include file/database storage. All data is stored in-memory and will reset on program restart.

