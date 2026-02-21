package com.lms.service;

import com.lms.model.*;
import com.lms.repository.BookRepository;
import com.lms.repository.LoanRepository;
import com.lms.repository.PatronRepository;

import java.util.UUID;

public class LendingService {

    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;
    private final LoanRepository loanRepository;

    public LendingService(BookRepository bookRepository,
                          PatronRepository patronRepository,
                          LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.loanRepository = loanRepository;
    }

// -------- Checkout --------

    public void checkoutBook(String isbn, String patronId) {

        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new RuntimeException("Patron not found"));

        if (!book.isAvailable())
            throw new RuntimeException("Book already borrowed");

        // update book
        book.borrow(patronId);

        // update patron
        patron.borrowBook(isbn);

        // create loan
        Loan loan = new Loan(UUID.randomUUID().toString(), isbn, patronId);
        loanRepository.save(loan);
    }

// -------- Return --------

    public void returnBook(String isbn, String patronId) {

        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new RuntimeException("Patron not found"));

        Loan loan = loanRepository.findActiveLoan(isbn)
                .orElseThrow(() -> new RuntimeException("Active loan not found"));

        // update states
        book.returnBook();
        patron.returnBook(isbn);
        loan.closeLoan();
    }

}
