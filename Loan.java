package com.mycompany.librarysystem;

import java.time.LocalDate;

public class Loan {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    // Constructor
    public Loan(Member member, Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    // Getters
    public Book getBook() { return book; }
    public Member getMember() { return member; }

    @Override
    public String toString() {
        return "Loan[Book=" + book.getTitle() + ", Member=" + member.getName() + ", Due=" + dueDate + "]";
    }
}
