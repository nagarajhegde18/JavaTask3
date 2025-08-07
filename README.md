# Library Management System

A comprehensive Java-based Library Management System built using Object-Oriented Programming principles.

## Overview

This project demonstrates a complete library management system with the following features:
- Book management (add, display, track availability)
- User management (register, track borrowed books)
- Book issuing and returning functionality
- Interactive menu system
- Comprehensive error handling

## Class Structure

### 1. Book Class
- **Properties**: title, author, ISBN, availability status, borrowed by user
- **Methods**: 
  - `borrowBook(User user)` - Issues book to a user
  - `returnBook()` - Returns book to library
  - Getters and setters for all properties
  - `toString()` for formatted display

### 2. User Class
- **Properties**: name, user ID, list of borrowed books
- **Methods**:
  - `borrowBook(Book book)` - User borrows a book
  - `returnBook(Book book)` - User returns a book
  - `displayBorrowedBooks()` - Shows user's borrowed books
  - `getNumberOfBorrowedBooks()` - Returns count of borrowed books

### 3. Library Class
- **Properties**: name, list of books, list of users
- **Methods**:
  - `addBook(Book book)` - Adds book to library
  - `addUser(User user)` - Registers user
  - `issueBook(String isbn, String userId)` - Issues book to user
  - `returnBook(String isbn, String userId)` - Returns book from user
  - `findBookByIsbn(String isbn)` - Finds book by ISBN
  - `findUserById(String userId)` - Finds user by ID
  - Display methods for books, users, and statistics

### 4. LibraryManagementSystem Class (Main)
- **Features**:
  - Demonstrates all system functionality
  - Interactive menu system
  - Comprehensive testing scenarios
  - Error handling examples

## Features

### Core Functionality
1. **Book Management**
   - Add books to library
   - Display all books
   - Show available/borrowed books
   - Track book status

2. **User Management**
   - Register users
   - Display user information
   - Track user's borrowed books

3. **Book Issuing and Returning**
   - Issue books to users
   - Return books from users
   - Validate operations (book availability, user existence)
   - Prevent invalid operations

4. **Reporting and Statistics**
   - Library statistics
   - User borrowing history
   - Book availability status

### Error Handling
- Validates book availability before issuing
- Checks user existence
- Prevents duplicate operations
- Handles non-existent books/users

## How to Compile and Run

### Prerequisites
- Java JDK 8 or higher
- Terminal/Command Prompt

### Compilation
```bash
javac *.java
```

### Running the Program
```bash
java LibraryManagementSystem
```

## Sample Output

The program demonstrates:
1. Initial library setup with books and users
2. Book issuing operations
3. Book returning operations
4. Error handling scenarios
5. Interactive menu system

## Interactive Menu Options

1. **Display all books** - Shows all books in library
2. **Display available books** - Shows only available books
3. **Display borrowed books** - Shows currently borrowed books
4. **Display all users** - Shows all registered users
5. **Display library statistics** - Shows library overview
6. **Issue a book** - Issue book to user (requires ISBN and User ID)
7. **Return a book** - Return book from user (requires ISBN and User ID)
8. **Add a new book** - Add new book to library
9. **Add a new user** - Register new user
10. **Show user's borrowed books** - Display specific user's borrowed books

## OOP Principles Demonstrated

1. **Encapsulation**: Private fields with public getters/setters
2. **Inheritance**: Not used in this simple system but structure supports it
3. **Polymorphism**: Method overriding (toString methods)
4. **Abstraction**: Complex operations simplified through method calls

## File Structure
```
LibraryManagementSystem/
├── Book.java                    # Book class definition
├── User.java                    # User class definition
├── Library.java                 # Library class definition
├── LibraryManagementSystem.java # Main class with demo
└── README.md                   # This file
```

## Testing Scenarios

The program includes comprehensive testing:
- Valid book issuing and returning
- Invalid operations (already borrowed books, non-existent users/books)
- Edge cases and error conditions
- Interactive user testing

## Future Enhancements

Potential improvements:
- Database integration
- GUI interface
- Fine calculation for late returns
- Book categories and search functionality
- User authentication system
- Book reservation system
