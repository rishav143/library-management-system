package com.lms.service;

import com.lms.model.Book;
import com.lms.model.Patron;
import com.lms.repository.BookRepository;
import com.lms.repository.PatronRepository;
import com.lms.strategy.SearchStrategy;

import java.util.List;

public class LibraryService {

    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;

    public LibraryService(BookRepository bookRepository,
                          PatronRepository patronRepository) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
    }

// -------- Book Operations --------

    public void addBook(Book book) {
        bookRepository.save(book);
    }

    public void removeBook(String isbn) {
        bookRepository.deleteByIsbn(isbn);
    }

    public List<Book> searchBooks(SearchStrategy strategy, String keyword) {
        return strategy.search(bookRepository.findAll(), keyword);
    }

// -------- Patron Operations --------

    public void registerPatron(Patron patron) {
        patronRepository.save(patron);
    }

    public Patron getPatron(String patronId) {
        return patronRepository.findById(patronId)
                .orElseThrow(() -> new RuntimeException("Patron not found"));
    }

}
