package com.lms.repository;

import com.lms.model.Loan;

import java.util.*;
import java.util.stream.Collectors;

public class InMemoryLoanRepository implements LoanRepository {

    private final Map<String, Loan> loans = new HashMap<>();

    @Override
    public void save(Loan loan) {
        loans.put(loan.getLoanId(), loan);
    }

    @Override
    public Optional<Loan> findActiveLoan(String isbn) {
        return loans.values().stream()
                .filter(l -> l.getIsbn().equals(isbn) && l.isActive())
                .findFirst();
    }

    @Override
    public List<Loan> findLoansByPatron(String patronId) {
        return loans.values().stream()
                .filter(l -> l.getPatronId().equals(patronId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(loans.values());
    }
}
