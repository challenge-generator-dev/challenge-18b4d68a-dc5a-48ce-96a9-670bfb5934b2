package com.example.reto.application.ports;

import com.example.reto.domain.Loan;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanRepository {
    Loan save(Loan loan);
    Optional<Loan> findById(UUID id);
    List<Loan> findByBorrowerId(String borrowerId);
    List<Loan> findActiveLoansByBookId(UUID bookId);
    List<Loan> findOverdueLoans();
    void deleteById(UUID id);
}