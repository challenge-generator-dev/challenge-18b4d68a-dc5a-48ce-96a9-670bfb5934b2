# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/com/example/reto/infrastructure/outbound/LoanRepositoryImpl.java` — La fase "Implementación de validaciones y manejo de casos borde" se implementa aqui: este archivo es el ejercicio.
- `src/test/java/com/example/reto/application/LoanServiceTest.java` — El topic pide TDD/pruebas: este archivo es el ejercicio.
- `src/test/java/com/example/reto/infrastructure/inbound/LoanControllerTest.java` — El topic pide TDD/pruebas: este archivo es el ejercicio.
- `src/main/java/com/example/reto/application/exceptions/BookNotFoundException.java` — La practica elegida no tenia ningun cuerpo que implementar: este archivo alcanzable, con cuerpos, pasa a ser el ejercicio.

## Lo que le falta a este proyecto

Esto NO lo tenes que adivinar: salio de comparar el proyecto contra la arquitectura declarada del reto y de un analisis estatico del codigo. Completalo TODO.

### Boilerplate del stack que falta

Sin esto no compila ni arranca. Es andamiaje, no toca nada de lo pedagogico:

- **src/main/java/Application.java** — Sin la clase anotada con @SpringBootApplication, el contexto de Spring no arranca.

### Imports sin uso — no rompen la compilacion

Limpieza opcional: el proyecto compila igual con ellos:

- `src/test/java/com/example/reto/application/LoanServiceTest.java` — `Book`
- `src/test/java/com/example/reto/application/LoanServiceTest.java` — `Loan`
- `src/test/java/com/example/reto/application/LoanServiceTest.java` — `LoanRequestDTO`
- `src/test/java/com/example/reto/application/LoanServiceTest.java` — `LoanResponseDTO`
- `src/test/java/com/example/reto/infrastructure/inbound/LoanControllerTest.java` — `Book`
- `src/test/java/com/example/reto/infrastructure/inbound/LoanControllerTest.java` — `LoanRequestDTO`

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Junior L2

### Brecha de conocimiento
Construir un servicio REST con pruebas unitarias

### Reto
- Tema: API REST de biblioteca con prestamos
- Seniority: junior-l2
- Tipo: practical
- Título: Desarrollo de API REST para gestión de préstamos en biblioteca
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Implementación de la funcionalidad básica de préstamos — objetivo: Crear las endpoints REST para gestionar préstamos de libros. — entregable (NO resolver): Endpoints REST funcionales para gestionar préstamos de libros.
- Fase 2: Implementación de validaciones y manejo de casos borde — objetivo: Agregar validaciones y manejar casos borde en la gestión de préstamos. — entregable (NO resolver): Endpoints REST con validaciones y manejo de casos borde implementados.
- Fase 3: Implementación de pruebas unitarias — objetivo: Crear pruebas unitarias para validar el funcionamiento de las endpoints y la lógica de negocio. — entregable (NO resolver): Pruebas unitarias funcionales para las endpoints REST y la lógica de negocio.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>jakarta.persistence</groupId>
            <artifactId>jakarta.persistence-api</artifactId>
        </dependency>
        <dependency>
            <groupId>org.mockito</groupId>
            <artifactId>mockito-core</artifactId>
        </dependency>
        <dependency>
            <groupId>org.postgresql</groupId>
            <artifactId>postgresql</artifactId>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/com/example/reto/domain/Book.java ===
package com.example.reto.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Book {
    @Id
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false)
    private boolean available;

    @Column(nullable = false)
    private LocalDate registrationDate;

    public Book() {
        this.id = UUID.randomUUID();
        this.registrationDate = LocalDate.now();
    }

    public Book(String title, String author, String isbn) {
        this();
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
}

// === ARCHIVO: src/main/java/com/example/reto/domain/Loan.java ===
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

// === ARCHIVO: src/main/java/com/example/reto/application/ports/LoanRepository.java ===
package com.example.reto.application.ports;

import com.example.reto.domain.Loan;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanRepository {
    Loan save(Loan loan);
    Optional<Loan> findById(UUID id);
    List<Loan> findByBorrowerId(String borrowerId);
    List<Loan> findActiveLoansByBookId(UUID bookId);
    List<Loan> findOverdueLoans();
    void deleteById(UUID id);
}

// === ARCHIVO: src/main/java/com/example/reto/infrastructure/inbound/dto/LoanRequestDTO.java ===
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

// === ARCHIVO: src/main/java/com/example/reto/infrastructure/inbound/dto/LoanResponseDTO.java ===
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

// === ARCHIVO: src/main/java/com/example/reto/application/exceptions/BookNotAvailableException.java ===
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

// === ARCHIVO: src/main/java/com/example/reto/application/exceptions/BookNotFoundException.java ===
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

// === ARCHIVO: src/main/java/com/example/reto/infrastructure/outbound/LoanRepositoryImpl.java ===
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

// === ARCHIVO: src/main/resources/application.yml ===
spring:
  application:
    name: reto-biblioteca

  datasource:
    url: ${DATABASE_URL:jdbc:postgresql://localhost:5432/biblioteca}
    username: ${DATABASE_USERNAME:postgres}
    password: ${DATABASE_PASSWORD:postgres}
    driver-class-name: org.postgresql.Driver
    hikari:
      maximum-pool-size: 10
      minimum-idle: 5
      connection-timeout: 30000
      idle-timeout: 600000
      max-lifetime: 1800000

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true
        jdbc:
          batch_size: 20
        order_inserts: true
        order_updates: true

  sql:
    init:
      mode: never
      schema-locations: classpath:schema.sql
      data-locations: classpath:data.sql

server:
  port: ${SERVER_PORT:8080}
  servlet:
    context-path: /
    encoding:
      charset: UTF-8
      enabled: true
      force: true

logging:
  level:
    root: INFO
    com.example.reto: DEBUG
    org.springframework.web: DEBUG
    org.hibernate.SQL: DEBUG
    org.hibernate.type.descriptor.sql.BasicBinder: TRACE
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: when_authorized

// === ARCHIVO: src/main/java/com/example/reto/application/LoanService.java ===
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

// === ARCHIVO: src/main/java/com/example/reto/infrastructure/inbound/LoanController.java ===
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

// === ARCHIVO: src/test/java/com/example/reto/application/LoanServiceTest.java ===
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

// === ARCHIVO: src/test/java/com/example/reto/infrastructure/inbound/LoanControllerTest.java ===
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
```
