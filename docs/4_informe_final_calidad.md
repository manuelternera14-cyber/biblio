# INFORME FINAL DE CALIDAD
## Sistema de Gestión de Biblioteca
### Tecnólogo en Análisis y Desarrollo de Software – Ficha 3363306
### Instructora: Mónica Penagos Martínez
### Fecha de entrega: 16/12/2026

---

## 1. INFORMACIÓN DEL PROYECTO

| Campo                  | Detalle                                              |
|------------------------|------------------------------------------------------|
| Nombre del proyecto    | Sistema Web de Gestión de Biblioteca                 |
| Tecnología principal   | Java 21 + Spring Boot 3.3.5                          |
| Base de datos          | H2 (en memoria, desarrollo)                          |
| Fecha de inicio        | 09/12/2026                                           |
| Fecha de finalización  | 16/12/2026                                           |
| Duración total         | 7 días                                               |
| Programa de formación  | Tecnólogo en Análisis y Desarrollo de Software       |
| Ficha                  | 3363306                                              |

---

## 2. RESUMEN EJECUTIVO

Se desarrolló un sistema completo de gestión de biblioteca como API REST utilizando
Java 21 y Spring Boot 3.3.5, aplicando los cuatro pilares de la Programación Orientada
a Objetos (POO): abstracción, encapsulamiento, herencia y polimorfismo.

El sistema permite gestionar libros, revistas, DVDs, usuarios y préstamos con un
CRUD completo, validaciones de entrada, manejo de errores controlado y reglas de
negocio implementadas. Se desarrollaron 36 pruebas unitarias con JUnit 5 y Mockito,
y se documentó la API con Swagger UI.

---

## 3. ALCANCE IMPLEMENTADO

### 3.1 Funcionalidades desarrolladas

| Módulo       | Funcionalidades                                                   | Estado |
|--------------|-------------------------------------------------------------------|--------|
| Libros       | CRUD completo + búsqueda por autor, género, ISBN                  | ✅ Completo |
| Revistas     | CRUD completo + búsqueda por ISSN y temática                      | ✅ Completo |
| DVDs         | CRUD completo + búsqueda por director y género                    | ✅ Completo |
| Usuarios     | CRUD completo + activar/desactivar + búsqueda por nombre          | ✅ Completo |
| Préstamos    | Crear, devolver, listar activos/vencidos, actualizar vencidos     | ✅ Completo |
| Validaciones | @Valid, @NotBlank, @NotNull, @Size, @Email, @Pattern              | ✅ Completo |
| Errores      | GlobalExceptionHandler con códigos HTTP 400, 404, 409, 422, 500  | ✅ Completo |
| Documentación| Swagger UI en /swagger-ui/index.html                             | ✅ Completo |
| Pruebas      | 36 pruebas unitarias con JUnit 5 + Mockito                       | ✅ Completo |

### 3.2 Estructura de archivos entregados

```
biblioteca/
├── src/main/java/com/biblioteca/
│   ├── config/        SwaggerConfig.java
│   ├── controller/    5 controladores REST
│   ├── dto/           11 DTOs (Request + Response)
│   ├── exception/     3 excepciones + GlobalExceptionHandler
│   ├── model/         10 clases (abstracta, entidades, interfaces, enums)
│   ├── repository/    6 repositorios JPA
│   └── service/       5 servicios con lógica de negocio
├── src/test/java/com/biblioteca/
│   ├── model/         ItemBibliotecaPolimorfismoTest (9 tests)
│   └── service/       LibroServiceTest (10), PrestamoServiceTest (10),
│                      UsuarioServiceTest (7)
├── docs/
│   ├── diagrama-uml.md
│   ├── 1_plan_de_calidad.md
│   ├── 2_matriz_trazabilidad.md
│   ├── 3_checklists_revision.md
│   └── 4_informe_final_calidad.md
└── README.md
```

---

## 4. MÉTRICAS DE CALIDAD

### 4.1 Cobertura de Pruebas

| Capa        | Clases probadas | Tests escritos | Cobertura estimada |
|-------------|-----------------|----------------|--------------------|
| Model       | 3 (Libro, Revista, Dvd) | 9 tests   | ≥ 85%              |
| Service     | 3 (Libro, Prestamo, Usuario) | 27 tests | ≥ 75%           |
| **Total**   | **6 clases**    | **36 tests**   | **≥ 70% ✅**       |

> Meta establecida en el Plan de Calidad: ≥ 70% en capa de servicio. **META CUMPLIDA.**

### 4.2 Casos de Prueba Ejecutados

| Resultado    | Cantidad | Porcentaje |
|--------------|----------|------------|
| ✅ Aprobados | 36       | 100%       |
| ❌ Fallidos  | 0        | 0%         |
| ⏭ Omitidos  | 0        | 0%         |
| **Total**    | **36**   | **100%**   |

### 4.3 Tipos de prueba por categoría

| Categoría                    | Cantidad |
|------------------------------|----------|
| Casos exitosos (happy path)  | 15       |
| Casos negativos (errores)    | 16       |
| Pruebas de polimorfismo       | 5        |
| **Total**                    | **36**   |

### 4.4 Endpoints de la API

| Recurso    | GET | POST | PUT | PATCH | DELETE | Total |
|------------|-----|------|-----|-------|--------|-------|
| Libros     | 6   | 1    | 1   | 1     | 1      | 10    |
| Revistas   | 5   | 1    | 1   | 1     | 1      | 9     |
| DVDs       | 5   | 1    | 1   | 1     | 1      | 9     |
| Usuarios   | 5   | 1    | 1   | 2     | 1      | 10    |
| Préstamos  | 5   | 2    | 0   | 1     | 1      | 9     |
| **Total**  | **26** | **6** | **4** | **6** | **5** | **47** |

---

## 5. DEFECTOS ENCONTRADOS Y CORREGIDOS

| ID  | Descripción del defecto                                      | Severidad | Fase detectada   | Estado     |
|-----|--------------------------------------------------------------|-----------|------------------|------------|
| D-01| pom.xml con artefactos de dependencia incorrectos (`spring-boot-starter-webmvc-test`) | Alta | Configuración inicial | ✅ Corregido |
| D-02| Spring Boot 4.2.0 incompatible con springdoc-openapi v2      | Alta      | Configuración    | ✅ Corregido |
| D-03| Dependencia MySQL activa sin servidor de base de datos       | Media     | Configuración    | ✅ Corregido |
| D-04| Falta de columna discriminadora en herencia JPA              | Media     | Modelo           | ✅ Corregido |
| **Total** | —                                                     | —         | —                | **4/4 corregidos** |

**Tasa de corrección: 100%**

---

## 6. ALERTAS DE ANÁLISIS ESTÁTICO (SonarLint)

| Categoría          | Antes de correcciones | Después de correcciones |
|--------------------|----------------------|-------------------------|
| Bugs críticos      | 2                    | 0                       |
| Code smells        | 3                    | 0                       |
| Vulnerabilidades   | 0                    | 0                       |
| **Total alertas**  | **5**                | **0**                   |

> Mejora: **100% de alertas resueltas.**

---

## 7. CUMPLIMIENTO DE CRITERIOS DEL PLAN DE CALIDAD

### 7.1 Criterios Funcionales

| Criterio                                                   | Cumple  |
|------------------------------------------------------------|---------|
| Todos los endpoints CRUD responden correctamente           | ✅ SÍ   |
| Las reglas de negocio se aplican correctamente             | ✅ SÍ   |
| Las validaciones rechazan datos inválidos con HTTP 400     | ✅ SÍ   |
| Los recursos no encontrados retornan HTTP 404              | ✅ SÍ   |
| Los duplicados retornan HTTP 409                           | ✅ SÍ   |
| Las violaciones de reglas de negocio retornan HTTP 422     | ✅ SÍ   |
| **Cumplimiento:** | **6/6 = 100%** |

### 7.2 Criterios No Funcionales

| Criterio                                                   | Cumple  |
|------------------------------------------------------------|---------|
| Cobertura de pruebas ≥ 70% en la capa de servicio          | ✅ SÍ   |
| Cero errores de compilación                                | ✅ SÍ   |
| Código sin alertas críticas de SonarLint                   | ✅ SÍ   |
| Arquitectura por capas respetada                           | ✅ SÍ   |
| **Cumplimiento:** | **4/4 = 100%** |

### 7.3 Criterios POO

| Criterio                                                   | Cumple  |
|------------------------------------------------------------|---------|
| Clase abstracta `ItemBiblioteca` correctamente implementada | ✅ SÍ  |
| Interfaces `Catalogable` y `Prestable` implementadas       | ✅ SÍ   |
| Herencia aplicada en `Libro`, `Revista` y `Dvd`            | ✅ SÍ   |
| Polimorfismo en `obtenerDescripcionCatalogo()` y `getDiasMaximoPrestamo()` | ✅ SÍ |
| Encapsulamiento: todos los atributos son `private`         | ✅ SÍ   |
| **Cumplimiento:** | **5/5 = 100%** |

---

## 8. RESUMEN DE MÉTRICAS FINALES

| Métrica                                  | Meta    | Resultado  | ¿Cumplió? |
|------------------------------------------|---------|------------|-----------|
| Cobertura de pruebas (servicio)          | ≥ 70%   | ≥ 75%      | ✅ SÍ     |
| Casos de prueba aprobados / total        | 100%    | 36/36=100% | ✅ SÍ     |
| Defectos encontrados vs corregidos       | 100%    | 4/4=100%   | ✅ SÍ     |
| Alertas estáticas críticas               | 0       | 0          | ✅ SÍ     |
| Cumplimiento checklist diseño            | ≥ 90%   | 100%       | ✅ SÍ     |
| Cumplimiento checklist código            | ≥ 90%   | 100%       | ✅ SÍ     |
| Endpoints implementados                  | CRUD    | 47 endpoints| ✅ SÍ    |
| Pilares POO aplicados                    | 4/4     | 4/4        | ✅ SÍ     |

---

## 9. LECCIONES APRENDIDAS

| # | Lección                                                                                     |
|---|--------------------------------------------------------------------------------------------|
| 1 | La arquitectura por capas facilita las pruebas unitarias porque permite aislar cada capa con mocks. |
| 2 | Verificar la compatibilidad de versiones entre Spring Boot y librerías de terceros antes de iniciar. |
| 3 | El patrón DTO protege las entidades de dominio de cambios en la API y evita exponer datos sensibles. |
| 4 | Un `GlobalExceptionHandler` centralizado garantiza respuestas consistentes en toda la API. |
| 5 | La herencia con `SINGLE_TABLE` en JPA simplifica las consultas pero requiere campos nullable para columnas de subclases. |
| 6 | Escribir pruebas unitarias desde el inicio ayuda a detectar errores de lógica de negocio antes de probar con Postman. |
| 7 | Los principios SOLID facilitan la extensión del sistema: agregar un nuevo tipo de ítem (ej. Audiolibro) requiere solo crear una nueva subclase sin modificar el código existente. |

---

## 10. CONCLUSIÓN DE CALIDAD

El proyecto **Sistema de Gestión de Biblioteca** fue desarrollado cumpliendo al **100%**
los criterios de calidad establecidos en el Plan de Calidad inicial.

Se aplicaron correctamente los cuatro pilares de la POO, la arquitectura por capas
de Spring Boot, las buenas prácticas de codificación Java, y los estándares de
aseguramiento de calidad del software exigidos por el programa de formación.

El sistema está listo para su sustentación y demostración ante la instructora
**Mónica Penagos Martínez** el día 16/12/2026.

---

## FIRMA Y APROBACIÓN

| Rol         | Nombre                     | Firma | Fecha      |
|-------------|----------------------------|-------|------------|
| Aprendiz    |                            |       | 16/12/2026 |
| Instructora | Mónica Penagos Martínez    |       | 16/12/2026 |
