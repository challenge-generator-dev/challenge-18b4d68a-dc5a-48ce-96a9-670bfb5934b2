# Desarrollo de API REST para gestión de préstamos en biblioteca

El sistema gestiona préstamos de libros en una biblioteca. Los actores son Bibliotecarios y Lectores. Los flujos son: Bibliotecario agrega libros al catálogo, Lector solicita préstamo, Bibliotecario aprueba o rechaza préstamo. El sistema debe registrar préstamos con fecha de inicio y fin, y manejar casos borde como préstamos vencidos o solicitudes duplicadas. La razón de negocio es optimizar la gestión de préstamos y mejorar la experiencia del usuario.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | API REST de biblioteca con prestamos |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Implementación de la funcionalidad básica de préstamos

**Objetivo:** Crear las endpoints REST para gestionar préstamos de libros.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Diseña y crea las endpoints REST para agregar libros al catálogo, solicitar préstamos y aprobar/rechazar préstamos.
- Implementa la lógica básica para registrar préstamos con fecha de inicio y fin.

**Entregable:** Endpoints REST funcionales para gestionar préstamos de libros.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo estructurar la información de los préstamos.
- Piensa en cómo manejar las solicitudes de los lectores.

</details>

### Fase 2: Implementación de validaciones y manejo de casos borde

**Objetivo:** Agregar validaciones y manejar casos borde en la gestión de préstamos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa validaciones para evitar préstamos con fechas inválidas o solicitudes duplicadas.
- Maneja casos borde como préstamos vencidos o solicitudes rechazadas.

**Entregable:** Endpoints REST con validaciones y manejo de casos borde implementados.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo comunicar errores al usuario de manera clara.
- Piensa en cómo manejar situaciones excepcionales como préstamos vencidos.

</details>

### Fase 3: Implementación de pruebas unitarias

**Objetivo:** Crear pruebas unitarias para validar el funcionamiento de las endpoints y la lógica de negocio.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Diseña y escribe pruebas unitarias para las endpoints REST y la lógica de negocio.
- Asegúrate de cubrir casos normales y casos borde.

**Entregable:** Pruebas unitarias funcionales para las endpoints REST y la lógica de negocio.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo estructurar tus pruebas para cubrir todos los casos posibles.
- Piensa en cómo simular diferentes escenarios de uso.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son las endpoints REST y cuál es su propósito en este sistema?
- **paraQueSirve**: ¿Para qué sirven las validaciones en la gestión de préstamos?
- **comoSeUsa**: ¿Cómo se usan las pruebas unitarias para validar el funcionamiento del sistema?
- **erroresComunes**: ¿Cuáles son los errores comunes que pueden ocurrir en la gestión de préstamos y cómo se manejan?
- **queDecisionesImplica**: ¿Qué decisiones implica el diseño de las endpoints REST y las pruebas unitarias?

## Criterios de Evaluacion

- Implementación de endpoints REST para gestionar préstamos de libros.
- Implementación de validaciones y manejo de casos borde en la gestión de préstamos.
- Creación de pruebas unitarias para validar el funcionamiento de las endpoints y la lógica de negocio.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de la funcionalidad básica de préstamos | Implementación de endpoints REST | — | Los endpoints REST para préstamos deben responder con los códigos HTTP adecuados (200, 201, 404); Debe ser posible crear un préstamo y consultar su estado | — | — |
| f1 — Implementación de la funcionalidad básica de préstamos | Lógica de negocio para préstamos | — | Los endpoints REST para préstamos deben responder con los códigos HTTP adecuados (200, 201, 404); Debe ser posible crear un préstamo y consultar su estado | — | — |
| f2 — Implementación de validaciones y manejo de casos borde | Validación de reglas de negocio | — | Los endpoints deben validar que el libro exista y no esté ya prestado; Deben retornar códigos HTTP 400 y 404 para casos inválidos | — | — |
| f3 — Implementación de pruebas unitarias | Pruebas unitarias para lógica de negocio | — | Todas las piezas de lógica de negocio y endpoints deben tener pruebas unitarias; Las pruebas deben cubrir casos de éxito y error | — | — |
| f3 — Implementación de pruebas unitarias | Pruebas unitarias para endpoints REST | — | Todas las piezas de lógica de negocio y endpoints deben tener pruebas unitarias; Las pruebas deben cubrir casos de éxito y error | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Usar DTOs para la comunicación entre capas | chequeo estatico (code): exige `LoanRequestDTO`, `LoanResponseDTO` | Verificada |
| Validar que el libro exista antes de procesar el préstamo | sin ubicar | Restriccion no verificada en sin ubicar |

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
