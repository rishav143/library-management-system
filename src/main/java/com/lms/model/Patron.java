package com.lms.model;

import java.util.HashSet;
import java.util.Set;

public class Patron {

    private final String patronId;
    private String name;
    private String email;

    // currently borrowed books
    private Set<String> borrowedBooks = new HashSet<>();

    // history
    private Set<String> borrowingHistory = new HashSet<>();

    public Patron(String patronId, String name, String email) {
        this.patronId = patronId;
        this.name = name;
        this.email = email;
    }

// ---------- Business Methods ----------

    public void borrowBook(String isbn) {
        borrowedBooks.add(isbn);
        borrowingHistory.add(isbn);
    }

    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }

    public boolean hasBorrowed(String isbn) {
        return borrowedBooks.contains(isbn);
    }

// ---------- Getters ----------

    public String getPatronId() { return patronId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Set<String> getBorrowedBooks() { return borrowedBooks; }
    public Set<String> getBorrowingHistory() { return borrowingHistory; }

}
