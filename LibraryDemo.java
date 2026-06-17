  package com.mycompany.librarysystem;

public class LibraryDemo {
    public static void main(String[] args) {
        Library lib = new Library();

        // Create books
        Book b1 = new Book("001", "Java Basics", "Smith");
        Book b2 = new Book("002", "OOP Concepts", "Johnson");
        Book b3 = new Book("003", "Data Structures", "Lee");

        // Create members
        Member m1 = new Member("M01", "Alice");
        Member m2 = new Member("M02", "Bob");

        // Add books and members to library
        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);
        lib.registerMember(m1);
        lib.registerMember(m2);

        // Show library state
        System.out.println(lib);

        // Lend and return books
        lib.lendBook(b1, m1);
        lib.lendBook(b1, m2); // rejected because already on loan
        lib.returnBook(b1, m1);

        // Updated library state
        System.out.println(lib);
    }
}
