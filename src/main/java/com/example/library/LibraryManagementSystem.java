
package com.example.library;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class LibraryManagementSystem {

    private static final Logger logger =
            Logger.getLogger(LibraryManagementSystem.class.getName());

    public static void main(String[] args) {

        try {
            List<LibraryItem> items = new ArrayList<>();

            items.add(new PrintedBook(1, "Java Programming", "James Gosling"));
            items.add(new EBook(2, "Clean Code", 5.5));

            System.out.println("LIBRARY MANAGEMENT SYSTEM");
            System.out.println("-------------------------");


            BookRepository repository = new BookRepository();

            repository.add(1, new Book(1, "Java Programming", "James Gosling"));
            repository.add(2, new Book(2, "Clean Code", "Robert C. Martin"));
            repository.add(3, new Book(3, "Advanced Java", "Herbert Schildt"));

            System.out.println("\nBOOKS SORTED BY TITLE:");
            for (Book book : repository.getBooksSortedByTitle()) {
                System.out.println(book.getId() + " - " + book.getTitle());
            }

            System.out.println("\nTotal books: " + repository.size());
            System.out.println("Unique books: " + repository.getUniqueBooks().size());


            for (LibraryItem item : items) {
                item.displayDetails();
                System.out.println("-------------------------");
            }
            PrintedBook book = new PrintedBook(3, "Effective Java", "Joshua Bloch");

            book.borrowBook();
            book.returnBook();



        } catch (IllegalArgumentException | IllegalStateException e) {
            logger.severe("Library error: " + e.getMessage());
        } catch (Exception e) {
            logger.severe("Unexpected error: " + e.getMessage());
        }
    }
}
