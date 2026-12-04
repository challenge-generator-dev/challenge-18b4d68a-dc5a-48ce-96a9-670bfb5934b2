// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.application;

import com.example.reto.application.exceptions.BookNotAvailableException;
import com.example.reto.application.exceptions.BookNotFoundException;
import com.example.reto.application.ports.LoanRepository;
import com.example.reto.domain.Book;
import com.example.reto.domain.Loan;
import com.example.reto.infrastructure.inbound.dto.LoanRequestDTO;
import com.example.reto.infrastructure.inbound.dto.LoanResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

    @Mock
    private LoanRepository loanRepository;

    private LoanService loanService;

    @BeforeEach
    void setUp() {
      throw new UnsupportedOperationException("TODO(reto): setUp");
    }

    @Test
    void createLoan_shouldCreateLoan_whenBookIsAvailable() throws BookNotFoundException, BookNotAvailableException {
      throw new UnsupportedOperationException("TODO(reto): createLoan_shouldCreateLoan_whenBookIsAvailable");
    }

    @Test
    void createLoan_shouldThrowException_whenBookNotFound() {
      throw new UnsupportedOperationException("TODO(reto): createLoan_shouldThrowException_whenBookNotFound");
    }

    @Test
    void createLoan_shouldThrowException_whenBookNotAvailable() throws BookNotFoundException {
      throw new UnsupportedOperationException("TODO(reto): createLoan_shouldThrowException_whenBookNotAvailable");
    }

    @Test
    void getLoanById_shouldReturnLoan_whenLoanExists() throws BookNotFoundException {
      throw new UnsupportedOperationException("TODO(reto): getLoanById_shouldReturnLoan_whenLoanExists");
    }

    @Test
    void getLoanById_shouldThrowException_whenLoanNotFound() {
      throw new UnsupportedOperationException("TODO(reto): getLoanById_shouldThrowException_whenLoanNotFound");
    }

    @Test
    void getLoansByBorrower_shouldReturnLoans_whenBorrowerHasLoans() {
      throw new UnsupportedOperationException("TODO(reto): getLoansByBorrower_shouldReturnLoans_whenBorrowerHasLoans");
    }

    @Test
    void returnBook_shouldMarkLoanAsReturned_whenLoanExists() throws BookNotFoundException {
      throw new UnsupportedOperationException("TODO(reto): returnBook_shouldMarkLoanAsReturned_whenLoanExists");
    }

    @Test
    void extendLoan_shouldExtendDueDate_whenLoanExists() throws BookNotFoundException {
      throw new UnsupportedOperationException("TODO(reto): extendLoan_shouldExtendDueDate_whenLoanExists");
    }

    @Test
    void getOverdueLoans_shouldReturnOverdueLoans() {
      throw new UnsupportedOperationException("TODO(reto): getOverdueLoans_shouldReturnOverdueLoans");
    }

    @Test
    void getActiveLoansByBook_shouldReturnActiveLoans() {
      throw new UnsupportedOperationException("TODO(reto): getActiveLoansByBook_shouldReturnActiveLoans");
    }
}