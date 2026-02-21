package com.lms.repository;

import com.lms.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    void save(Book book);

    Optional<Book> findByIsbn(String isbn);

    List<Book> findAll();

    void deleteByIsbn(String isbn);
}
