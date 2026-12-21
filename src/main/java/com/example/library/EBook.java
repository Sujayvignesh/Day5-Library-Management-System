
package com.example.library;

public class EBook extends LibraryItem implements Borrowable {

    private double fileSize;
    private boolean borrowed;

    public EBook(int id, String title, double fileSize) {
        super(id, title);

        if (fileSize <= 0) {
            throw new IllegalArgumentException("File size must be positive.");
        }

        this.fileSize = fileSize;
        this.borrowed = false;
    }

    @Override
    public void borrowBook() {
        if (borrowed) {
            throw new IllegalStateException("EBook is already borrowed.");
        }

        borrowed = true;
        System.out.println(getTitle() + " downloaded successfully.");
    }

    @Override
    public void returnBook() {
        if (!borrowed) {
            throw new IllegalStateException("EBook is not borrowed.");
        }

        borrowed = false;
        System.out.println(getTitle() + " access returned.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("File Size: " + fileSize + " MB");
        System.out.println("Status: " + (borrowed ? "Borrowed" : "Available"));
    }
}
