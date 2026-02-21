package com.lms.model;

import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

public class Book {

    private final String isbn;
    private String title;
    private String author;
    private int publicationYear;

    private BookStatus status;
    private String borrowedByPatronId; // null if available

    // Reservation waitlist (Observer usage)
    private Queue<String> reservationQueue = new LinkedList<>();

    public Book(String isbn, String title, String author, int publicationYear) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.status = BookStatus.AVAILABLE;
    }

// ---------- Business Methods ----------

    public boolean isAvailable() {
        return status == BookStatus.AVAILABLE;
    }

    public void borrow(String patronId) {
        this.status = BookStatus.BORROWED;
        this.borrowedByPatronId = patronId;
    }

    public void returnBook() {
        this.status = BookStatus.AVAILABLE;
        this.borrowedByPatronId = null;
    }

    public void addReservation(String patronId) {
        reservationQueue.add(patronId);
    }

    public String nextReservation() {
        return reservationQueue.poll();
    }

// ---------- Getters ----------

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPublicationYear() { return publicationYear; }
    public BookStatus getStatus() { return status; }
    public String getBorrowedByPatronId() { return borrowedByPatronId; }

// ---------- Equality (identity = ISBN) ----------

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return isbn.equals(book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

}
