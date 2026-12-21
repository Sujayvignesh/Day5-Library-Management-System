package com.example.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void shouldCreateBookSuccessfully() {
        Book book = new Book(1, "Java Programming", "James Gosling");

        assertEquals(1, book.getId());
        assertEquals("Java Programming", book.getTitle());
        assertEquals("James Gosling", book.getAuthor());
    }

    @Test
    void shouldRejectInvalidBookId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Book(0, "Java", "James"));
    }

    @Test
    void shouldRejectEmptyBookTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Book(1, "", "James"));
    }
}
