package com.example.reto.application.exceptions;

/**
 * Excepción lanzada cuando se intenta realizar un préstamo de un libro que no está disponible.
 * Superficie de práctica: implementar el manejo de esta excepción en el servicio de préstamos.
 */
public class BookNotAvailableException extends RuntimeException {
    // TODO(reto): Implementar constructor y mensaje adecuado para la excepción
    public BookNotAvailableException(String message) {
        super(message);
    }
}