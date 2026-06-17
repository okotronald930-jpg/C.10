package com.mycompany.librarysystem;

import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    // Add a book to the library
    public void addBook(Book book) { books.add(book); }

    // Register a new member
    public void registerMember(Member member) { members.add(member); }

    // Lend a book to a member
    public boolean lendBook(Book book, Member member) {
        if (!book.isAvailable()) {
            System.out.println("Book already on loan!");
            return false;
        }
        Loan loan = new Loan(member, book, java.time.LocalDate.now(), java.time.LocalDate.now().plusDays(14));
        member.addLoan(loan);
        book.setAvailable(false);
        return true;
    }

    // Return a book
    public void returnBook(Book book, Member member) {
        book.setAvailable(true);
        member.getLoans().removeIf(l -> l.getBook().equals(book));
    }

    // Search for a book by title
    public Book searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) return b;
        }
        return null;
    }

    @Override
    public String toString() {
        return "Library[Books=" + books.size() + ", Members=" + members.size() + "]";
    }
}
