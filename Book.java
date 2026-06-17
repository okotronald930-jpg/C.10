package com.mycompany.librarysystem;

public class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    // Constructor with ISBN and Title
    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
        this.available = true;
    }

    // Overloaded constructor with ISBN, Title, and Author
    public Book(String isbn, String title, String author) {
        this(isbn, title);
        this.author = author;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }

    // Setter
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "Book[ISBN=" + isbn + ", Title=" + title + ", Author=" + author + ", Available=" + available + "]";
    }
}
