package com.lms.repository;

import com.lms.model.Loan;

import java.util.List;
import java.util.Optional;

public interface LoanRepository {

    void save(Loan loan);

    Optional<Loan> findActiveLoan(String isbn);

    List<Loan> findLoansByPatron(String patronId);

    List<Loan> findAll();

}
