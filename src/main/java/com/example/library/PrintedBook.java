
package com.example.library;

public class PrintedBook extends LibraryItem implements Borrowable {

    private String author;
    private boolean borrowed;

    public PrintedBook(int id, String title, String author) {
        super(id, title);

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }

        this.author = author;
        this.borrowed = false;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public void borrowBook() {
        if (borrowed) {
            throw new IllegalStateException("Book is already borrowed.");
        }

        borrowed = true;
        System.out.println(getTitle() + " borrowed successfully.");
    }

    @Override
    public void returnBook() {
        if (!borrowed) {
            throw new IllegalStateException("Book is not currently borrowed.");
        }

        borrowed = false;
        System.out.println(getTitle() + " returned successfully.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Author: " + author);
        System.out.println("Status: " + (borrowed ? "Borrowed" : "Available"));
    }
}
