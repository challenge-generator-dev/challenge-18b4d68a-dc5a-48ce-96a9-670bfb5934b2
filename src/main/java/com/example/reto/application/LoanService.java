package com.example.reto.application;

import com.example.reto.application.exceptions.BookNotAvailableException;
import com.example.reto.application.exceptions.BookNotFoundException;
import com.example.reto.infrastructure.inbound.dto.LoanRequestDTO;
import com.example.reto.infrastructure.inbound.dto.LoanResponseDTO;
import java.util.List;
import java.util.UUID;

public interface LoanService {
    
    LoanResponseDTO createLoan(LoanRequestDTO request) throws BookNotFoundException, BookNotAvailableException;
    
    LoanResponseDTO getLoanById(UUID loanId);
    
    List<LoanResponseDTO> getLoansByBorrower(String borrowerId);
    
    LoanResponseDTO returnBook(UUID loanId) throws BookNotFoundException;
    
    LoanResponseDTO extendLoan(UUID loanId, int days) throws BookNotFoundException;
    
    List<LoanResponseDTO> getOverdueLoans();
    
    List<LoanResponseDTO> getActiveLoansByBook(UUID bookId);
}