package com.example.library;

public class LibraryItem {

    private int id;
    private String title;

    public LibraryItem(int id, String title) {
        if (id <= 0 || title == null || title.isBlank()) {
            throw new IllegalArgumentException("Invalid library item details.");
        }

        this.id = id;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void displayDetails() {
        System.out.println("ID: " + id + ", Title: " + title);
    }
}
