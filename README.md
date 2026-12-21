# Library Management System

## Overview
A simple Java-based Library Management System built using Maven and Java 25.

## Features
- Create book records.
- Store books using an ArrayList.
- Display book ID, title, and author.
- Validate book details.
- Handle invalid input without crashing.
- Log errors using Java Logging.
- Unit tests using JUnit 5.

## Technologies
- Java 25
- Maven
- IntelliJ IDEA
- JUnit 5
- Git

## Project Structure
- `Book.java` – Book model with input validation.
- `LibraryManagementSystem.java` – Main application entry point.
- `BookTest.java` – Unit tests for book creation and validation.

## Design Decisions
- Used a separate `Book` class to represent book details.
- Used `ArrayList` to store books in memory.
- Used constructor validation to reject invalid book details.
- Used Java Logging to record errors.
- Used JUnit to test valid and invalid book creation.

## Run the Application
Run `LibraryManagementSystem.java` from IntelliJ IDEA.

## Run Tests
Execute `mvn test` from the project terminal.

## Author
Sujay Vignesh