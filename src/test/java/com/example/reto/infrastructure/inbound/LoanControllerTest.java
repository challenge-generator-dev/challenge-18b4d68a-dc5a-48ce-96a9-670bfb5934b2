// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.infrastructure.inbound;


import com.example.reto.domain.Book;
import com.example.reto.application.LoanService;
import com.example.reto.infrastructure.inbound.dto.LoanRequestDTO;
import com.example.reto.infrastructure.inbound.dto.LoanResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LoanController.class)
@Disabled("Superficie de práctica - el estudiante debe implementar las pruebas")
class LoanControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LoanService loanService;

    private UUID loanId;
    private UUID bookId;
    private LoanResponseDTO loanResponseDTO;

    @BeforeEach
    void setUp() {
      throw new UnsupportedOperationException("TODO(reto): setUp");
    }

    @Test
    void testCreateLoan_Success() throws Exception {
      throw new UnsupportedOperationException("TODO(reto): testCreateLoan_Success");
    }

    @Test
    void testGetLoanById_Success() throws Exception {
      throw new UnsupportedOperationException("TODO(reto): testGetLoanById_Success");
    }

    @Test
    void testGetLoanById_NotFound() throws Exception {
      throw new UnsupportedOperationException("TODO(reto): testGetLoanById_NotFound");
    }

    @Test
    void testGetLoansByBorrower_Success() throws Exception {
      throw new UnsupportedOperationException("TODO(reto): testGetLoansByBorrower_Success");
    }

    @Test
    void testReturnLoan_Success() throws Exception {
      throw new UnsupportedOperationException("TODO(reto): testReturnLoan_Success");
    }

    @Test
    void testCreateLoan_ValidationError_BookIdNull() throws Exception {
      throw new UnsupportedOperationException("TODO(reto): testCreateLoan_ValidationError_BookIdNull");
    }

    @Test
    void testCreateLoan_ValidationError_BorrowerIdTooShort() throws Exception {
      throw new UnsupportedOperationException("TODO(reto): testCreateLoan_ValidationError_BorrowerIdTooShort");
    }
}