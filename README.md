## Day 5 – Task 2: OOP Business Hierarchy

### OOP Concepts Demonstrated
- **Encapsulation:** Private fields with public getter methods.
- **Inheritance:** `PrintedBook` and `EBook` extend `LibraryItem`.
- **Polymorphism:** Different book types override `displayDetails()`.
- **Abstraction:** `Borrowable` interface defines borrowing and returning operations.

### Additional Features
- Book borrowing and returning operations.
- Input validation.
- Exception handling.
- Error logging using Java Logger.

### Project Classes
- `Borrowable.java`
- `LibraryItem.java`
- `PrintedBook.java`
- `EBook.java`
- `Book.java`
- `LibraryManagementSystem.java`
- `BookTest.java`

### Design Decisions
A common parent class avoids duplicate code. The interface defines shared borrowing behavior, while each book type implements its own behavior.