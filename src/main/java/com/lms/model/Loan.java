package com.lms.model;

import java.time.LocalDate;

public class Loan {

    private final String loanId;
    private final String isbn;
    private final String patronId;

    private final LocalDate issueDate;
    private LocalDate returnDate;

    public Loan(String loanId, String isbn, String patronId) {
        this.loanId = loanId;
        this.isbn = isbn;
        this.patronId = patronId;
        this.issueDate = LocalDate.now();
    }

// -------- Business Methods --------

    public void closeLoan() {
        this.returnDate = LocalDate.now();
    }

    public boolean isActive() {
        return returnDate == null;
    }

// -------- Getters --------

    public String getLoanId() { return loanId; }
    public String getIsbn() { return isbn; }
    public String getPatronId() { return patronId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getReturnDate() { return returnDate; }

}
