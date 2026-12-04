package com.example.reto.infrastructure.outbound;

import com.example.reto.application.ports.LoanRepository;
import com.example.reto.domain.Loan;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Adaptador de salida que implementa el puerto LoanRepository.
// Superficie de practica: los metodos quedan como stubs para que la persona
// implemente el acceso a datos. El contrato lo define la capa de aplicacion.
public class LoanRepositoryImpl implements LoanRepository {

    @Override
    public Loan save(Loan loan) {
        // TODO(reto): persistir el prestamo y devolver la entidad guardada
        throw new UnsupportedOperationException("TODO(reto)");
    }

    @Override
    public Optional<Loan> findById(UUID id) {
        // TODO(reto): buscar el prestamo por identificador
        throw new UnsupportedOperationException("TODO(reto)");
    }

    @Override
    public List<Loan> findByBorrowerId(String borrowerId) {
        // TODO(reto): listar los prestamos de un lector
        throw new UnsupportedOperationException("TODO(reto)");
    }

    @Override
    public List<Loan> findActiveLoansByBookId(UUID bookId) {
        // TODO(reto): listar los prestamos activos (no devueltos) de un libro
        throw new UnsupportedOperationException("TODO(reto)");
    }

    @Override
    public List<Loan> findOverdueLoans() {
        // TODO(reto): listar los prestamos vencidos y no devueltos
        throw new UnsupportedOperationException("TODO(reto)");
    }

    @Override
    public void deleteById(UUID id) {
        // TODO(reto): eliminar el prestamo por identificador
        throw new UnsupportedOperationException("TODO(reto)");
    }
}