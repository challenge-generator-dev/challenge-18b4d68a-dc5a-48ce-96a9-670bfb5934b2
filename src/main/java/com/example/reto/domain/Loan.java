package com.example.reto.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Loan {
    @Id
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(nullable = false)
    private String borrowerId;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate dueDate;

    @Column(nullable = false)
    private boolean returned;

    public Loan() {
        this.id = UUID.randomUUID();
        this.startDate = LocalDate.now();
        this.dueDate = LocalDate.now().plusDays(14);
        this.returned = false;
    }

    public Loan(Book book, String borrowerId) {
        this();
        this.book = book;
        this.borrowerId = borrowerId;
    }

    public UUID getId() {
        return id;
    }

    public Book getBook() {
        return book;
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

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public void extendDueDate(int days) {
        this.dueDate = this.dueDate.plusDays(days);
    }
}