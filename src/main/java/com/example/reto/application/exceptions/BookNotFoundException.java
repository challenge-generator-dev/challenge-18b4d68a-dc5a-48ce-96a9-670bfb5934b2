// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.application.exceptions;


import com.example.reto.domain.Book;
import java.util.UUID;

public class BookNotFoundException extends RuntimeException {

    private final UUID bookId;
    private final String isbn;

    public BookNotFoundException(String message) {
        super(message);
        this.bookId = null;
        this.isbn = null;
    }

    public BookNotFoundException(String message, Throwable cause) {
        super(message, cause);
        this.bookId = null;
        this.isbn = null;
    }

    public BookNotFoundException(UUID bookId) {
        super("Book not found with ID: " + bookId);
        this.bookId = bookId;
        this.isbn = null;
    }

    public BookNotFoundException(UUID bookId, Throwable cause) {
        super("Book not found with ID: " + bookId, cause);
        this.bookId = bookId;
        this.isbn = null;
    }

    public BookNotFoundException(String message, UUID bookId) {
        super(message);
        this.bookId = bookId;
        this.isbn = null;
    }

    public BookNotFoundException(String message, String isbn) {
        super(message);
        this.bookId = null;
        this.isbn = isbn;
    }

    public BookNotFoundException(String message, UUID bookId, Throwable cause) {
        super(message, cause);
        this.bookId = bookId;
        this.isbn = null;
    }

    public UUID getBookId() {
        return bookId;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getIdentifier() {
      throw new UnsupportedOperationException("TODO(reto): getIdentifier");
    }

    @Override
    public String toString() {
      throw new UnsupportedOperationException("TODO(reto): toString");
    }
}