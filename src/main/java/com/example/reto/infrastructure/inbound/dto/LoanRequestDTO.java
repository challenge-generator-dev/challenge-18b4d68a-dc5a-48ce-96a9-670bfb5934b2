package com.example.reto.infrastructure.inbound.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;
import com.example.reto.domain.Book;

public record LoanRequestDTO(
    @NotNull(message = "Book ID cannot be null")
    UUID bookId,

    @NotNull(message = "Borrower ID cannot be null")
    @Size(min = 3, max = 50, message = "Borrower ID must be between 3 and 50 characters")
    String borrowerId,

    @Size(max = 200, message = "Notes cannot exceed 200 characters")
    String notes
) {
    public LoanRequestDTO {
        if (bookId == null) {
            throw new IllegalArgumentException("Book ID cannot be null");
        }
        if (borrowerId == null || borrowerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower ID cannot be null or empty");
        }
        if (borrowerId.length() < 3 || borrowerId.length() > 50) {
            throw new IllegalArgumentException("Borrower ID must be between 3 and 50 characters");
        }
        if (notes != null && notes.length() > 200) {
            throw new IllegalArgumentException("Notes cannot exceed 200 characters");
        }
    }

    public static LoanRequestDTO from(UUID bookId, String borrowerId, String notes) {
        return new LoanRequestDTO(bookId, borrowerId, notes);
    }

    public UUID getBookId() {
        return bookId;
    }

    public String getBorrowerId() {
        return borrowerId;
    }

    public String getNotes() {
        return notes;
    }
}