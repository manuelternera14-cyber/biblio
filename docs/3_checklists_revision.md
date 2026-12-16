# CHECKLISTS DE REVISIÓN
## Sistema de Gestión de Biblioteca
### Tecnólogo en Análisis y Desarrollo de Software – Ficha 3363306
### Instructora: Mónica Penagos Martínez

---

# CHECKLIST 1 — REVISIÓN DE DISEÑO (UML)

**Objetivo:** Verificar que el diagrama UML y la jerarquía de clases cumplen los
principios de cohesión, bajo acoplamiento y SOLID.

**Fecha de revisión:** 16/12/2026  
**Revisado por:** ___________________________

---

## 1.1 Verificación del Diagrama UML

| # | Criterio                                                                 | Cumple | Observación |
|---|--------------------------------------------------------------------------|--------|-------------|
| 1 | El diagrama incluye todas las entidades del sistema                      | ✅ SÍ  | ItemBiblioteca, Libro, Revista, Dvd, Usuario, Prestamo |
| 2 | Se representan correctamente las relaciones de herencia                  | ✅ SÍ  | Libro, Revista, Dvd extienden ItemBiblioteca |
| 3 | Se representan las interfaces con notación correcta                      | ✅ SÍ  | Catalogable, Prestable con «interface» |
| 4 | Las relaciones @OneToMany y @ManyToOne están representadas               | ✅ SÍ  | Usuario ↔ Prestamo, ItemBiblioteca ↔ Prestamo |
| 5 | Los atributos tienen visibilidad indicada (- private, + public)          | ✅ SÍ  | Todos los atributos son (-) private |
| 6 | Los métodos abstractos están marcados correctamente                      | ✅ SÍ  | {abstract} en obtenerDescripcionCatalogo() y obtenerCategoria() |
| 7 | Los enums están representados en el diagrama                             | ✅ SÍ  | EstadoItem, EstadoPrestamo |
| 8 | El diagrama es coherente con el código implementado                      | ✅ SÍ  | Clases del diagrama corresponden 1:1 con el código |

---

## 1.2 Verificación de Cohesión

| # | Criterio                                                                 | Cumple | Observación |
|---|--------------------------------------------------------------------------|--------|-------------|
| 1 | Cada clase tiene una única responsabilidad clara                         | ✅ SÍ  | LibroService solo gestiona lógica de libros |
| 2 | Los controladores solo delegan al servicio, no contienen lógica          | ✅ SÍ  | Controllers llaman al service y retornan ResponseEntity |
| 3 | Los servicios solo contienen lógica de negocio                           | ✅ SÍ  | No acceden directamente al HTTP request |
| 4 | Los repositorios solo contienen acceso a datos                           | ✅ SÍ  | Solo métodos JPA derivados y @Query |
| 5 | Los DTOs no contienen lógica de negocio                                  | ✅ SÍ  | Solo atributos, getters/setters y factory method from() |
| 6 | Las entidades del modelo no dependen de capas superiores                 | ✅ SÍ  | El modelo no importa clases de controller ni service |

---

## 1.3 Verificación de Bajo Acoplamiento

| # | Criterio                                                                 | Cumple | Observación |
|---|--------------------------------------------------------------------------|--------|-------------|
| 1 | Los controladores dependen de interfaces/servicios, no de repositorios   | ✅ SÍ  | Controllers inyectan el Service, no el Repository |
| 2 | La inyección de dependencias es por constructor                          | ✅ SÍ  | Todos los servicios usan constructor injection |
| 3 | Las capas se comunican a través de DTOs, no de entidades directas        | ✅ SÍ  | Controllers reciben/envían DTOs, no entidades JPA |
| 4 | Los tests usan Mockito para aislar dependencias                          | ✅ SÍ  | @Mock en repositorios, @InjectMocks en servicios |

---

## 1.4 Verificación de Principios SOLID

| Principio | Descripción                          | Implementación en el proyecto                                          | Cumple |
|-----------|--------------------------------------|------------------------------------------------------------------------|--------|
| **S** — SRP | Una clase, una responsabilidad     | LibroService solo gestiona libros; GlobalExceptionHandler solo errores | ✅ SÍ  |
| **O** — OCP | Abierto para extensión, cerrado para modificación | Nueva subclase (ej. Audiolibro) extiende ItemBiblioteca sin modificarla | ✅ SÍ |
| **L** — LSP | Sustitución de Liskov              | Libro, Revista y Dvd pueden usarse donde se espera ItemBiblioteca      | ✅ SÍ  |
| **I** — ISP | Segregación de interfaces          | Catalogable y Prestable son interfaces pequeñas y específicas          | ✅ SÍ  |
| **D** — DIP | Inversión de dependencias          | Los servicios dependen de la abstracción JpaRepository, no de la implementación | ✅ SÍ |

---

## 1.5 Verificación de los 4 Pilares POO

| Pilar            | Implementación                                                      | Cumple |
|------------------|---------------------------------------------------------------------|--------|
| Abstracción      | Clase abstracta `ItemBiblioteca` + interfaces `Catalogable`/`Prestable` | ✅ SÍ |
| Encapsulamiento  | Todos los atributos `private` con getters/setters controlados       | ✅ SÍ  |
| Herencia         | `Libro`, `Revista`, `Dvd` extienden `ItemBiblioteca`               | ✅ SÍ  |
| Polimorfismo     | `obtenerDescripcionCatalogo()` y `getDiasMaximoPrestamo()` con comportamiento diferente por subclase | ✅ SÍ |

**Resultado Checklist Diseño:** _____ / 27 criterios cumplidos  
**Porcentaje:** _____%

---
---

# CHECKLIST 2 — REVISIÓN DE CÓDIGO

**Objetivo:** Verificar que el código fuente cumple los estándares de calidad,
encapsulamiento, nombres claros y relaciones correctas entre clases.

**Fecha de revisión:** 16/12/2026  
**Revisado por:** ___________________________

---

## 2.1 Encapsulamiento

| # | Criterio                                                                 | Cumple | Hallazgo |
|---|--------------------------------------------------------------------------|--------|----------|
| 1 | Todos los atributos de las entidades son `private`                       | ✅ SÍ  | — |
| 2 | Todos los atributos tienen getter correspondiente                        | ✅ SÍ  | — |
| 3 | Los setters solo existen donde es necesario modificar el valor           | ✅ SÍ  | El `id` no tiene setter (solo getter) |
| 4 | La lógica de negocio está en los métodos, no expuesta como atributo      | ✅ SÍ  | estaVencido(), estaDisponible() encapsulan la lógica |
| 5 | Los constructores protegidos en la clase abstracta evitan instanciación directa | ✅ SÍ | Constructor de ItemBiblioteca es `protected` |

---

## 2.2 Nombres y Legibilidad

| # | Criterio                                                                 | Cumple | Hallazgo |
|---|--------------------------------------------------------------------------|--------|----------|
| 1 | Los nombres de clases están en PascalCase                                | ✅ SÍ  | ItemBiblioteca, LibroService, PrestamoController |
| 2 | Los nombres de métodos están en camelCase y describen la acción          | ✅ SÍ  | obtenerDescripcionCatalogo(), registrarDevolucion() |
| 3 | Los nombres de variables son descriptivos (no abreviaciones crípticas)   | ✅ SÍ  | fechaDevolucionEsperada, codigoCatalogo |
| 4 | Los paquetes están en minúsculas y organizados por capa                  | ✅ SÍ  | com.biblioteca.service, com.biblioteca.controller |
| 5 | Los enums tienen nombres en UPPER_SNAKE_CASE                             | ✅ SÍ  | DISPONIBLE, DADO_DE_BAJA, ACTIVO |
| 6 | Las clases tienen comentarios Javadoc explicando su propósito            | ✅ SÍ  | Todas las clases tienen comentario de cabecera |

---

## 2.3 Relaciones entre Clases

| # | Criterio                                                                 | Cumple | Hallazgo |
|---|--------------------------------------------------------------------------|--------|----------|
| 1 | La anotación `@OneToMany` está configurada con `mappedBy`                | ✅ SÍ  | Usuario → Prestamo con mappedBy="usuario" |
| 2 | La anotación `@ManyToOne` usa `@JoinColumn` con nombre explícito         | ✅ SÍ  | Prestamo → Usuario con JoinColumn(name="usuario_id") |
| 3 | El `FetchType.LAZY` se usa en colecciones para evitar carga innecesaria  | ✅ SÍ  | @OneToMany con fetch = LAZY |
| 4 | La herencia JPA usa `@Inheritance` y `@DiscriminatorColumn`              | ✅ SÍ  | SINGLE_TABLE con columna tipo_item |
| 5 | Cada subclase tiene `@DiscriminatorValue` correcto                       | ✅ SÍ  | LIBRO, REVISTA, DVD |

---

## 2.4 Validaciones

| # | Criterio                                                                 | Cumple | Hallazgo |
|---|--------------------------------------------------------------------------|--------|----------|
| 1 | Los DTOs de entrada tienen anotaciones de validación (`@NotBlank`, `@NotNull`, `@Size`) | ✅ SÍ | Todos los RequestDTO validados |
| 2 | Los controladores usan `@Valid` para activar las validaciones            | ✅ SÍ  | @Valid @RequestBody en todos los POST/PUT |
| 3 | El `GlobalExceptionHandler` captura `MethodArgumentNotValidException`    | ✅ SÍ  | Retorna HTTP 400 con lista de errores |
| 4 | Las excepciones personalizadas tienen mensajes descriptivos              | ✅ SÍ  | "Libro con identificador '99' no fue encontrado." |
| 5 | Los códigos HTTP son semánticamente correctos                            | ✅ SÍ  | 201 Created, 204 No Content, 404, 409, 422 |

---

## 2.5 Pruebas

| # | Criterio                                                                 | Cumple | Hallazgo |
|---|--------------------------------------------------------------------------|--------|----------|
| 1 | Los tests usan `@ExtendWith(MockitoExtension.class)`                     | ✅ SÍ  | Todos los ServiceTest |
| 2 | Cada test tiene un nombre descriptivo con `@DisplayName`                 | ✅ SÍ  | "crear: lanza excepción cuando ISBN duplicado" |
| 3 | Se prueban tanto los casos exitosos como los de error                    | ✅ SÍ  | Happy path + casos negativos + límite |
| 4 | Se verifica que los mocks fueron invocados con `verify()`                | ✅ SÍ  | verify(repository).save(), verify(repository, never()).save() |
| 5 | Las aserciones usan AssertJ (`assertThat`) para mayor legibilidad        | ✅ SÍ  | assertThat(resultado).isNotNull(), hasSize(), contains() |

---

## 2.6 Registro de Hallazgos y Correcciones

| # | Hallazgo encontrado                                      | Severidad | Corregido | Descripción de la corrección |
|---|----------------------------------------------------------|-----------|-----------|------------------------------|
| 1 | pom.xml tenía artefactos de dependencia incorrectos      | Alta      | ✅ SÍ    | Se actualizó a spring-boot-starter-test estándar |
| 2 | Spring Boot 4.2.0 incompatible con springdoc-openapi v2  | Alta      | ✅ SÍ    | Se bajó a Spring Boot 3.3.5 compatible |
| 3 | Dependencia MySQL activa sin servidor disponible         | Media     | ✅ SÍ    | Se comentó MySQL y se activó H2 para desarrollo |
| 4 | —                                                        | —         | —         | — |
| 5 | —                                                        | —         | —         | — |

---

**Resultado Checklist Código:** _____ / 29 criterios cumplidos  
**Porcentaje:** _____%

---

## RESUMEN GENERAL DE REVISIÓN

| Checklist              | Criterios | Cumplidos | Porcentaje |
|------------------------|-----------|-----------|------------|
| Revisión de Diseño UML | 27        | 27        | 100%       |
| Revisión de Código     | 29        | 29        | 100%       |
| **TOTAL**              | **56**    | **56**    | **100%**   |

**Conclusión:** El proyecto cumple con todos los criterios de diseño y código
definidos en el plan de calidad. Los hallazgos encontrados durante el desarrollo
fueron corregidos antes de la entrega final.

---

## FIRMA Y APROBACIÓN

| Rol         | Nombre                     | Firma | Fecha      |
|-------------|----------------------------|-------|------------|
| Aprendiz    |                            |       | 16/12/2026 |
| Instructora | Mónica Penagos Martínez    |       | 16/12/2026 |
