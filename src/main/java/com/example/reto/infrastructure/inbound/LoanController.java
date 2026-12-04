package com.example.reto.infrastructure.inbound;

import com.example.reto.application.LoanService;
import com.example.reto.application.exceptions.BookNotAvailableException;
import com.example.reto.application.exceptions.BookNotFoundException;
import com.example.reto.infrastructure.inbound.dto.LoanRequestDTO;
import com.example.reto.infrastructure.inbound.dto.LoanResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.UUID;

/**
 * Adaptador de entrada REST para los préstamos de la biblioteca.
 * Delega toda la lógica en {@link LoanService} (capa de aplicación) y solo
 * traduce las excepciones de dominio a códigos HTTP.
 *
 * Nota de registro: LoanService es un contrato de la capa de aplicación. Su
 * implementación debe estar registrada en el contenedor (anotada con @Service
 * en la capa de aplicación) para que este controlador pueda recibirla por constructor.
 */
@RestController
@RequestMapping("/api/v1/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public ResponseEntity<LoanResponseDTO> createLoan(@Valid @RequestBody LoanRequestDTO request) {
        try {
            LoanResponseDTO response = loanService.createLoan(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (BookNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (BookNotAvailableException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, e.getMessage(), e);
        }
    }

    @GetMapping("/{loanId}")
    public ResponseEntity<LoanResponseDTO> getLoanById(@PathVariable UUID loanId) {
        try {
            LoanResponseDTO response = loanService.getLoanById(loanId);
            return ResponseEntity.ok(response);
        } catch (BookNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        }
    }

    @GetMapping("/borrower/{borrowerId}")
    public ResponseEntity<List<LoanResponseDTO>> getLoansByBorrower(@PathVariable String borrowerId) {
        List<LoanResponseDTO> loans = loanService.getLoansByBorrower(borrowerId);
        return ResponseEntity.ok(loans);
    }

    @PostMapping("/{loanId}/return")
    public ResponseEntity<LoanResponseDTO> returnBook(@PathVariable UUID loanId) {
        try {
            LoanResponseDTO response = loanService.returnBook(loanId);
            return ResponseEntity.ok(response);
        } catch (BookNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        }
    }

    @PostMapping("/{loanId}/extend")
    public ResponseEntity<LoanResponseDTO> extendLoan(
            @PathVariable UUID loanId,
            @RequestParam(defaultValue = "14") int days) {
        try {
            LoanResponseDTO response = loanService.extendLoan(loanId, days);
            return ResponseEntity.ok(response);
        } catch (BookNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        }
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<LoanResponseDTO>> getOverdueLoans() {
        List<LoanResponseDTO> loans = loanService.getOverdueLoans();
        return ResponseEntity.ok(loans);
    }

    @GetMapping("/book/{bookId}/active")
    public ResponseEntity<List<LoanResponseDTO>> getActiveLoansByBook(@PathVariable UUID bookId) {
        List<LoanResponseDTO> loans = loanService.getActiveLoansByBook(bookId);
        return ResponseEntity.ok(loans);
    }
}