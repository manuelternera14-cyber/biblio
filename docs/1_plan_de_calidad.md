# PLAN DE CALIDAD
## Sistema de Gestión de Biblioteca
### Tecnólogo en Análisis y Desarrollo de Software – Ficha 3363306
### Instructora: Mónica Penagos Martínez

---

## 1. INFORMACIÓN GENERAL

| Campo               | Detalle                                      |
|---------------------|----------------------------------------------|
| Proyecto            | Sistema Web de Gestión de Biblioteca         |
| Tecnología          | Java 21 + Spring Boot 3.3.5                  |
| Base de datos       | H2 (desarrollo) / MySQL (producción)         |
| Fecha de inicio     | 09/12/2026                                   |
| Fecha de entrega    | 16/12/2026                                   |
| Metodología         | Desarrollo incremental por capas             |

---

## 2. OBJETIVO DEL PLAN

Definir los estándares, herramientas y criterios de aceptación que garantizan la calidad
del software desarrollado, aplicando los cuatro pilares de la POO y las buenas prácticas
de la industria.

---

## 3. ESTÁNDARES DE CODIFICACIÓN (Convenciones Java)

| Elemento              | Convención aplicada                                      |
|-----------------------|----------------------------------------------------------|
| Nombres de clases     | PascalCase → `ItemBiblioteca`, `LibroService`            |
| Nombres de métodos    | camelCase → `obtenerDescripcionCatalogo()`, `crearPrestamo()` |
| Nombres de variables  | camelCase → `codigoCatalogo`, `fechaPublicacion`         |
| Nombres de paquetes   | minúsculas → `com.biblioteca.service`                   |
| Constantes / Enums    | UPPER_SNAKE_CASE → `DISPONIBLE`, `DADO_DE_BAJA`         |
| Indentación           | 4 espacios por nivel                                     |
| Longitud de línea     | Máximo 120 caracteres                                    |
| Comentarios           | Javadoc en clases y métodos públicos                     |
| Atributos             | Siempre `private` (encapsulamiento)                      |
| Inyección             | Por constructor (no por campo con @Autowired)            |

---

## 4. ARQUITECTURA POR CAPAS

```
Controller  →  Service  →  Repository  →  Model
   (HTTP)    (Negocio)      (JPA/BD)     (Entidades)
```

Cada capa solo se comunica con la inmediatamente inferior. Los controladores
nunca acceden directamente al repositorio.

---

## 5. ESTRATEGIA DE RAMAS EN GIT

| Rama          | Propósito                                              |
|---------------|--------------------------------------------------------|
| `main`        | Código estable y listo para producción                 |
| `develop`     | Integración de funcionalidades en desarrollo           |
| `feature/*`   | Desarrollo de una nueva funcionalidad específica       |

**Ejemplos de ramas feature:**
- `feature/modelo-entidades`
- `feature/crud-libros`
- `feature/prestamos-logica-negocio`
- `feature/validaciones-excepciones`

---

## 6. FORMATO DE COMMITS

```
tipo(alcance): descripción breve en presente

Ejemplos:
feat(modelo): agregar clase abstracta ItemBiblioteca con herencia
feat(service): implementar reglas de negocio en PrestamoService
fix(controller): corregir código HTTP en respuesta de creación
test(service): agregar pruebas unitarias para LibroService
docs(readme): agregar instrucciones de ejecución
refactor(dto): separar DTOs de request y response
```

---

## 7. HERRAMIENTAS DE CALIDAD

| Herramienta        | Versión   | Propósito                                      |
|--------------------|-----------|------------------------------------------------|
| JUnit 5            | 5.11.x    | Pruebas unitarias                              |
| Mockito            | 5.x       | Simulación de dependencias en pruebas          |
| JaCoCo             | 0.8.12    | Reporte de cobertura de pruebas                |
| SonarLint          | Plugin IDE| Análisis estático de código en tiempo real     |
| Springdoc OpenAPI  | 2.6.0     | Documentación automática de la API (Swagger)   |
| H2 Console         | Integrado | Inspección de la base de datos en desarrollo   |
| Spring Validation  | Integrado | Validación de datos de entrada (@Valid)        |

---

## 8. CRITERIOS DE ACEPTACIÓN

### 8.1 Funcionales
- [ ] Todos los endpoints CRUD responden correctamente (GET, POST, PUT, DELETE)
- [ ] Las reglas de negocio se aplican correctamente (ítem disponible, usuario activo)
- [ ] Las validaciones rechazan datos inválidos con HTTP 400
- [ ] Los recursos no encontrados retornan HTTP 404
- [ ] Los duplicados retornan HTTP 409
- [ ] Las violaciones de reglas de negocio retornan HTTP 422

### 8.2 No Funcionales
- [ ] Cobertura de pruebas ≥ 70% en la capa de servicio (JaCoCo)
- [ ] Cero errores de compilación
- [ ] Código sin alertas críticas de SonarLint
- [ ] Respuesta de la API < 500 ms en operaciones normales
- [ ] Arquitectura por capas respetada (sin saltar capas)

### 8.3 POO
- [ ] Clase abstracta `ItemBiblioteca` correctamente implementada
- [ ] Interfaces `Catalogable` y `Prestable` implementadas
- [ ] Herencia aplicada en `Libro`, `Revista` y `Dvd`
- [ ] Polimorfismo demostrado en `obtenerDescripcionCatalogo()` y `getDiasMaximoPrestamo()`
- [ ] Encapsulamiento: todos los atributos son `private`

---

## 9. PROCESO DE REVISIÓN DE CÓDIGO

Antes de fusionar cualquier rama `feature/*` a `develop`:

1. El desarrollador ejecuta `mvn test` y verifica que todos los tests pasen.
2. Se revisa el checklist de código (encapsulamiento, nombres, relaciones).
3. Se ejecuta SonarLint y se corrigen alertas críticas.
4. Se registran los hallazgos y correcciones.

---

## 10. MÉTRICAS DE CALIDAD

| Métrica                              | Meta       | Herramienta |
|--------------------------------------|------------|-------------|
| Cobertura de pruebas (servicio)      | ≥ 70%      | JaCoCo      |
| Casos de prueba aprobados / total    | 100%       | JUnit       |
| Alertas estáticas críticas           | 0          | SonarLint   |
| Defectos encontrados vs corregidos   | 100%       | Manual      |
| Cumplimiento checklist diseño        | ≥ 90%      | Checklist   |
| Cumplimiento checklist código        | ≥ 90%      | Checklist   |

---

## 11. FIRMA Y APROBACIÓN

| Rol         | Nombre                     | Fecha      |
|-------------|----------------------------|------------|
| Aprendiz    |                            | 16/12/2026 |
| Instructora | Mónica Penagos Martínez    | 16/12/2026 |
