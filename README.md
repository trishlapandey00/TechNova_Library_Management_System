# 📚 TechNova Library Management System

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk)
![Build](https://github.com/trishlapandey00/TechNova_Library_Management_System/actions/workflows/java-ci.yml/badge.svg)
![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)

A console-based Library Management System built in core Java as part of the
**TechNova Java Programming Internship . It manages both books and
members, with a menu-driven interface and persistent file storage.

## ✨ Features

- Add new books to the catalog
- Register library members
- Issue a book to a registered member
- Return an issued book
- Display all available (not currently issued) books
- Display the full catalog with issue status
- **Bonus:** All data is persisted to `data/books.txt` and
  `data/members.txt`, so records survive between runs
- Input validation with exception handling for invalid entries

## 🛠️ Tech Stack

- **Language:** Java 17+ (uses `switch` expressions)
- **Concepts used:** Classes & Objects, Encapsulation, Collections (`ArrayList`),
  File I/O (`BufferedReader`/`PrintWriter`), Exception Handling

## 📂 Project Structure

```
TechNova_Library_Management_System/
├── src/
│   └── com/technova/lms/
│       ├── Book.java             # Book model
│       ├── Member.java           # Library member model
│       ├── LibraryManager.java   # Business logic + file persistence
│       └── Main.java             # Console menu / entry point
├── data/
│   ├── books.txt                 # Auto-created; stores book records
│   └── members.txt               # Auto-created; stores member records
├── .github/workflows/java-ci.yml # CI: compiles & smoke-tests on every push
├── .gitignore
├── LICENSE
└── README.md
```

## 🚀 Getting Started

### Prerequisites
- [JDK 17 or later](https://adoptium.net/) installed and on your `PATH`

### Clone the repository
```bash
git clone https://github.com/trishlapandey00/TechNova_Library_Management_System.git
cd TechNova_Library_Management_System
```

### Compile
```bash
javac -d bin src/com/technova/lms/*.java
```

### Run
```bash
java -cp bin com.technova.lms.Main
```

You'll see a menu:
```
===== TechNova Library Management System =====
1. Add Book
2. Display Available Books
3. Display All Books
4. Register Member
5. Issue Book
6. Return Book
7. Exit
Enter your choice:
```


## 📌 About This Project

Developed as part of the **TechNova Internship Program – Java Programming
Track (Task 3: Library Management System)**.

## 📄 License

This project is licensed under the [MIT License](LICENSE).
