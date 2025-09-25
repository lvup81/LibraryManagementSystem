# Library Management System

## Overview
This is a Java-based Library Management System that allows users to manage books and users, issue and return books, and enforce borrowing limits for different user types. The system demonstrates object-oriented principles such as inheritance, interfaces, and polymorphism.

## Features
- Add books and users to the library
- Issue and return books
- Enforce borrowing limits for students and faculty
- Track book availability and user borrowings
- Print inventory and user details
- Comprehensive JUnit 5 test coverage

## Technologies Used
- Java 21
- Maven for build management
- JUnit 5 for testing

## Project Structure
```
pom.xml
src/
  main/
    java/
      com/student/
        Book.java
        FacultyUser.java
        Library.java
        Main.java
        StudentUser.java
        interfaces/
          Borrowable.java
          User.java
  test/
    java/
      com/student/
        LibraryManagementSystemTest.java
```

## How to Build and Run
1. **Install Java 21 and Maven**
2. **Build the project:**
   ```bash
   mvn clean install
   ```
3. **Run the application:**
   ```bash
   mvn exec:java -Dexec.mainClass="com.student.Main"
   ```
   Or run Main.java from your IDE.

## How to Run Tests
JUnit 5 tests are provided in `LibraryManagementSystemTest.java`.
Run all tests with:
```bash
mvn test
```

## Main Classes Explained
- **Book**: Represents a book, implements `Borrowable` interface.
- **StudentUser** and **FacultyUser**: Represent users, inherit from `User` interface. Each has different borrowing limits.
- **Library**: Manages books and users, handles issuing and returning items, and prints inventory/user details.
- **Main**: Demonstrates sample usage, including adding items/users, issuing/returning books, and printing state.
- **interfaces/Borrowable.java**: Interface for items that can be borrowed.
- **interfaces/User.java**: Interface for library users.

## Example Usage
The `Main.java` file demonstrates:
- Adding books and users
- Issuing books to users (with borrow limits)
- Returning books
- Printing inventory and user details

## Testing
The test file `LibraryManagementSystemTest.java` covers:
- Adding and finding books/users
- Issuing and returning books
- Borrow limits for students and faculty
- Edge cases (invalid user/book, unavailable book, returning not-borrowed book)

## Contributing
Feel free to fork and submit pull requests. For issues, please open a ticket with details.

## Troubleshooting
- Ensure Java 21 and Maven are installed
- If tests fail, check that all dependencies are correctly set in `pom.xml`
- For any runtime errors, review the console output for details

---

**Created by following OOP principles and best practices in Java.**

