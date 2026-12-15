
# Library Management System

## 1. Project Overview

A console-based Library Management System built using Java and Object-Oriented Programming.

It manages books, patrons, borrowing, returning, inventory, notifications and recommendations.

## 2. OOP Concepts

### Encapsulation
Entity fields are private and accessed through getters and setters.

### Inheritance
Patron and Librarian extend the Person class.

### Abstraction
Interfaces such as NotificationObserver and RecommendationStrategy define contracts.

### Polymorphism
Different notification and recommendation implementations can be used through their common interfaces.

## 3. Design Patterns

### Observer Pattern
NotificationManager notifies registered observers when a book is returned.

### Strategy Pattern
RecommendationService supports different recommendation algorithms, such as SameAuthorStrategy and SameYearStrategy.

### Factory Pattern
NotificationFactory creates notification implementations.

## 4. SOLID Principles

- Single Responsibility: Each class has a focused responsibility.
- Open/Closed: Recommendation strategies can be extended with new implementations.
- Liskov Substitution: Patron and Librarian can be used as Person objects.
- Interface Segregation: Small interfaces define specific contracts.
- Dependency Inversion: Services receive repository dependencies through constructors.

## 5. Java Collections

- List: Stores books, patrons and loans.
- Set: Stores unique ISBN values.
- Map: Stores book counts grouped by author.

## 6. Logging

Java's built-in java.util.logging records important application events.

## 7. Architecture

Entity → Repository → Service → User Interface

Repositories manage in-memory collections, while services implement application logic.


# Library Management System

## Project Overview
A console-based Library Management System developed using Java and Object-Oriented Programming.

## Features
- Book management
- Patron management
- Borrowing and returning books
- Borrowing history
- Inventory management
- Book reservations
- Book recommendations
- Notification system

## Technologies
- Java
- Object-Oriented Programming
- Collections Framework
- IntelliJ IDEA

## Design Patterns
- Observer Pattern
- Factory Pattern
- Strategy Pattern