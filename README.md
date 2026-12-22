## Day 6 – Task 1: Collections Framework API

### Features
- Custom generic repository using Java Generics.
- Map implementation for storing books by ID.
- Set implementation for unique book records.
- Sorted List implementation for displaying books alphabetically.
- Duplicate ID validation.
- Empty repository handling.
- Support for 10,000 book records.
- Wrong-type input testing.
- Exception handling and error logging.

### Classes
- `GenericRepository.java` – Generic data repository.
- `BookRepository.java` – Book-specific repository.
- `Book.java` – Book model.
- `GenericRepositoryTest.java` – Edge-case unit tests.

### Testing
JUnit 5 tests cover:
1. Empty repository.
2. Large input (10,000 books).
3. Wrong-type input.
4. Duplicate ID.

### Design Decisions
Generics provide reusable repository functionality. HashMap supports ID-based lookup, HashSet maintains unique entries, and ArrayList supports sorted book listing.