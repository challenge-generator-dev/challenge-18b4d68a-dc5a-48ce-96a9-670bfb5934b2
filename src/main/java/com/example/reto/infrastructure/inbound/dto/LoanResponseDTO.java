package com.example.reto.infrastructure.inbound.dto;

import com.example.reto.domain.Book;
import com.example.reto.domain.Loan;
import java.time.LocalDate;
import java.util.UUID;

public record LoanResponseDTO(
    UUID loanId,
    UUID bookId,
    String bookTitle,
    String borrowerId,
    LocalDate startDate,
    LocalDate dueDate,
    boolean returned,
    String status
) {
    public LoanResponseDTO {
        if (loanId == null) {
            throw new IllegalArgumentException("Loan ID cannot be null");
        }
        if (bookId == null) {
            throw new IllegalArgumentException("Book ID cannot be null");
        }
        if (bookTitle == null || bookTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be null or empty");
        }
        if (borrowerId == null || borrowerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower ID cannot be null or empty");
        }
        if (startDate == null || dueDate == null) {
            throw new IllegalArgumentException("Dates cannot be null");
        }
    }

    public static LoanResponseDTO fromLoan(Loan loan) {
        Book book = loan.getBook();
        String status = loan.isReturned() ? "RETURNED" :
                       loan.getDueDate().isBefore(LocalDate.now()) ? "OVERDUE" : "ACTIVE";

        return new LoanResponseDTO(
            loan.getId(),
            book.getId(),
            book.getTitle(),
            loan.getBorrowerId(),
            loan.getStartDate(),
            loan.getDueDate(),
            loan.isReturned(),
            status
        );
    }

    public UUID getLoanId() {
        return loanId;
    }

    public UUID getBookId() {
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getBorrowerId() {
        return borrowerId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public String getStatus() {
        return status;
    }
}