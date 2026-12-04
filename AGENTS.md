# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Desarrollo de API REST para gestión de préstamos en biblioteca**.

| | |
|---|---|
| Tema | API REST de biblioteca con prestamos |
| Nivel | junior-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | capas estándar |
| Tiempo estimado | 10 horas |

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- jakarta.persistence:jakarta.persistence-api
- org.mockito:mockito-core
- org.postgresql:postgresql
- org.projectlombok:lombok
- org.springframework.boot:spring-boot-starter-data-jpa
- org.springframework.boot:spring-boot-starter-validation

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Implementación de la funcionalidad básica de préstamos**: Endpoints REST funcionales para gestionar préstamos de libros.
- **Fase 2 — Implementación de validaciones y manejo de casos borde**: Endpoints REST con validaciones y manejo de casos borde implementados.
- **Fase 3 — Implementación de pruebas unitarias**: Pruebas unitarias funcionales para las endpoints REST y la lógica de negocio.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/com/example/reto/infrastructure/outbound/LoanRepositoryImpl.java` — La fase "Implementación de validaciones y manejo de casos borde" se implementa aqui: este archivo es el ejercicio.
- [ ] `src/test/java/com/example/reto/application/LoanServiceTest.java` — El topic pide TDD/pruebas: este archivo es el ejercicio.
- [ ] `src/test/java/com/example/reto/infrastructure/inbound/LoanControllerTest.java` — El topic pide TDD/pruebas: este archivo es el ejercicio.
- [ ] `src/main/java/com/example/reto/application/exceptions/BookNotFoundException.java` — La practica elegida no tenia ningun cuerpo que implementar: este archivo alcanzable, con cuerpos, pasa a ser el ejercicio.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de la funcionalidad básica de préstamos | Implementación de endpoints REST | — | Los endpoints REST para préstamos deben responder con los códigos HTTP adecuados (200, 201, 404); Debe ser posible crear un préstamo y consultar su estado | — | — |
| f1 — Implementación de la funcionalidad básica de préstamos | Lógica de negocio para préstamos | — | Los endpoints REST para préstamos deben responder con los códigos HTTP adecuados (200, 201, 404); Debe ser posible crear un préstamo y consultar su estado | — | — |
| f2 — Implementación de validaciones y manejo de casos borde | Validación de reglas de negocio | — | Los endpoints deben validar que el libro exista y no esté ya prestado; Deben retornar códigos HTTP 400 y 404 para casos inválidos | — | — |
| f3 — Implementación de pruebas unitarias | Pruebas unitarias para lógica de negocio | — | Todas las piezas de lógica de negocio y endpoints deben tener pruebas unitarias; Las pruebas deben cubrir casos de éxito y error | — | — |
| f3 — Implementación de pruebas unitarias | Pruebas unitarias para endpoints REST | — | Todas las piezas de lógica de negocio y endpoints deben tener pruebas unitarias; Las pruebas deben cubrir casos de éxito y error | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Usar DTOs para la comunicación entre capas | chequeo estatico (code): exige `LoanRequestDTO`, `LoanResponseDTO` | Verificada |
| Validar que el libro exista antes de procesar el préstamo | sin ubicar | Restriccion no verificada en sin ubicar |

## Lo que falta y tenes que completar

### 1. Boilerplate del stack (1)

Sin esto el proyecto no compila ni arranca. **Es tu trabajo crearlo**, y no toca nada de lo pedagogico: es andamiaje del stack.

- [ ] **src/main/java/Application.java** — Sin la clase anotada con @SpringBootApplication, el contexto de Spring no arranca.

### Imports sin uso (6) — no rompen la compilacion

Limpieza opcional: el proyecto compila igual con ellos.

- `src/test/java/com/example/reto/application/LoanServiceTest.java` — `Book`
- `src/test/java/com/example/reto/application/LoanServiceTest.java` — `Loan`
- `src/test/java/com/example/reto/application/LoanServiceTest.java` — `LoanRequestDTO`
- `src/test/java/com/example/reto/application/LoanServiceTest.java` — `LoanResponseDTO`
- `src/test/java/com/example/reto/infrastructure/inbound/LoanControllerTest.java` — `Book`
- `src/test/java/com/example/reto/infrastructure/inbound/LoanControllerTest.java` — `LoanRequestDTO`

### Presentes (14)

- `pom.xml`
- `src/main/java/com/example/reto/domain/Book.java`
- `src/main/java/com/example/reto/domain/Loan.java`
- `src/main/java/com/example/reto/application/ports/LoanRepository.java`
- `src/main/java/com/example/reto/infrastructure/inbound/dto/LoanRequestDTO.java`
- `src/main/java/com/example/reto/infrastructure/inbound/dto/LoanResponseDTO.java`
- `src/main/java/com/example/reto/application/exceptions/BookNotAvailableException.java`
- `src/main/java/com/example/reto/application/exceptions/BookNotFoundException.java`
- `src/main/java/com/example/reto/infrastructure/outbound/LoanRepositoryImpl.java`
- `src/main/resources/application.yml`
- `src/main/java/com/example/reto/application/LoanService.java`
- `src/main/java/com/example/reto/infrastructure/inbound/LoanController.java`
- `src/test/java/com/example/reto/application/LoanServiceTest.java`
- `src/test/java/com/example/reto/infrastructure/inbound/LoanControllerTest.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/library/application` (ausente)
- `src/main/java/com/library/domain` (ausente)
- `src/main/java/com/library/infrastructure/inbound` (ausente)
- `src/main/java/com/library/infrastructure/outbound` (ausente)
- `src/main/resources` (presente)
- `src/test/java/com/library/application` (ausente)
- `src/test/java/com/library/infrastructure/inbound` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **capas estándar**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Junior L2
- Brecha que el reto ataca: Construir un servicio REST con pruebas unitarias

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
