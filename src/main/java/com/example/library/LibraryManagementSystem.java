
package com.example.library;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class LibraryManagementSystem {

    private static final Logger logger =
            Logger.getLogger(LibraryManagementSystem.class.getName());

    private static final List<Book> books = new ArrayList<>();

    public static void main(String[] args) {

        try {
            books.add(new Book(1, "Java Programming", "James Gosling"));
            books.add(new Book(2, "Clean Code", "Robert C. Martin"));

            System.out.println("LIBRARY MANAGEMENT SYSTEM");
            System.out.println("-------------------------");

            for (Book book : books) {
                System.out.println(
                        book.getId() + " | " +
                                book.getTitle() + " | " +
                                book.getAuthor()
                );
            }

        } catch (IllegalArgumentException e) {
            logger.severe("Invalid book details: " + e.getMessage());
        } catch (Exception e) {
            logger.severe("Unexpected error: " + e.getMessage());
        }
    }
}
