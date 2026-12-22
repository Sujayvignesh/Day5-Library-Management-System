
package com.example.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GenericRepositoryTest {

    @Test
    void shouldHandleEmptyRepository() {
        BookRepository repository = new BookRepository();

        assertEquals(0, repository.size());
        assertTrue(repository.getBooksSortedByTitle().isEmpty());
    }

    @Test
    void shouldHandleLargeNumberOfBooks() {
        BookRepository repository = new BookRepository();

        for (int i = 1; i <= 10000; i++) {
            repository.add(i, new Book(i, "Book " + i, "Author " + i));
        }

        assertEquals(10000, repository.size());
    }

    @Test
    @SuppressWarnings({"rawtypes", "unchecked"})
    void shouldRejectWrongTypeInput() {
        GenericRepository rawRepository = new GenericRepository();

        rawRepository.add(1, "Invalid book data");

        assertThrows(ClassCastException.class, () -> {
            Book book = (Book) rawRepository.findById(1);
        });
    }

    @Test
    void shouldRejectDuplicateId() {
        BookRepository repository = new BookRepository();

        repository.add(1, new Book(1, "Java", "James"));

        assertThrows(IllegalArgumentException.class,
                () -> repository.add(1, new Book(2, "Python", "John")));
    }
}
