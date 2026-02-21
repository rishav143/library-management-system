package com.lms.strategy;

import com.lms.model.Book;

import java.util.List;
import java.util.stream.Collectors;

public class SearchByISBN implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String keyword) {
        return books.stream()
                .filter(b -> b.getIsbn().equalsIgnoreCase(keyword))
                .collect(Collectors.toList());
    }
}
