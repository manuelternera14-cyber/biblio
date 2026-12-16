# Diagrama UML – Sistema de Gestión de Biblioteca

## Jerarquía de clases (PlantUML)

```plantuml
@startuml Sistema_Biblioteca

skinparam classAttributeIconSize 0
skinparam classFontStyle Bold
skinparam ArrowColor #333333
skinparam ClassBorderColor #555555

' ══════════════════════════════════════════════
'  INTERFACES
' ══════════════════════════════════════════════

interface Catalogable {
  + obtenerDescripcionCatalogo() : String
  + obtenerCategoria() : String
}

interface Prestable {
  + estaDisponible() : Boolean
  + getDiasMaximoPrestamo() : int
}

' ══════════════════════════════════════════════
'  ENUMS
' ══════════════════════════════════════════════

enum EstadoItem {
  DISPONIBLE
  PRESTADO
  EN_MANTENIMIENTO
  DADO_DE_BAJA
}

enum EstadoPrestamo {
  ACTIVO
  DEVUELTO
  VENCIDO
}

' ══════════════════════════════════════════════
'  CLASE ABSTRACTA BASE (HERENCIA + ABSTRACCIÓN)
' ══════════════════════════════════════════════

abstract class ItemBiblioteca {
  - id : Long
  - titulo : String
  - codigoCatalogo : String
  - fechaPublicacion : LocalDate
  - estado : EstadoItem
  --
  + estaDisponible() : Boolean
  + {abstract} obtenerDescripcionCatalogo() : String
  + {abstract} obtenerCategoria() : String
  + {abstract} getDiasMaximoPrestamo() : int
}

' ══════════════════════════════════════════════
'  SUBCLASES (HERENCIA + POLIMORFISMO)
' ══════════════════════════════════════════════

class Libro {
  - autor : String
  - isbn : String
  - editorial : String
  - numeroPaginas : Integer
  - genero : String
  --
  + obtenerDescripcionCatalogo() : String
  + obtenerCategoria() : String
  + getDiasMaximoPrestamo() : int  «15 días»
}

class Revista {
  - editorial : String
  - numeroEdicion : Integer
  - issn : String
  - tematica : String
  --
  + obtenerDescripcionCatalogo() : String
  + obtenerCategoria() : String
  + getDiasMaximoPrestamo() : int  «7 días»
}

class Dvd {
  - director : String
  - duracionMinutos : Integer
  - genero : String
  - clasificacionEdad : String
  - idioma : String
  --
  + obtenerDescripcionCatalogo() : String
  + obtenerCategoria() : String
  + getDiasMaximoPrestamo() : int  «3 días»
}

' ══════════════════════════════════════════════
'  ENTIDADES DE NEGOCIO
' ══════════════════════════════════════════════

class Usuario {
  - id : Long
  - nombre : String
  - apellido : String
  - email : String
  - numeroDocumento : String
  - telefono : String
  - activo : Boolean
  --
  + getNombreCompleto() : String
}

class Prestamo {
  - id : Long
  - fechaPrestamo : LocalDate
  - fechaDevolucionEsperada : LocalDate
  - fechaDevolucionReal : LocalDate
  - estado : EstadoPrestamo
  - observaciones : String
  --
  + estaVencido() : Boolean
  + registrarDevolucion() : void
}

' ══════════════════════════════════════════════
'  RELACIONES
' ══════════════════════════════════════════════

' Implementación de interfaces
ItemBiblioteca ..|> Catalogable
ItemBiblioteca ..|> Prestable

' Herencia (HERENCIA)
Libro       --|> ItemBiblioteca
Revista     --|> ItemBiblioteca
Dvd         --|> ItemBiblioteca

' Asociaciones
ItemBiblioteca --> EstadoItem
Prestamo       --> EstadoPrestamo
Prestamo       "muchos" --> "1" Usuario
Prestamo       "muchos" --> "1" ItemBiblioteca
Usuario        "1" --> "0..*" Prestamo

@enduml
```

---

## Descripción de los pilares de POO aplicados

### 1. Abstracción
- La clase abstracta `ItemBiblioteca` modela el concepto genérico de un ítem de biblioteca,
  ocultando los detalles específicos de cada tipo.
- Las interfaces `Catalogable` y `Prestable` definen contratos de comportamiento sin implementación.

### 2. Encapsulamiento
- Todos los atributos de todas las clases son **privados** (`private`).
- El acceso se realiza exclusivamente a través de **getters y setters** controlados.
- La lógica de negocio (ej. `estaVencido()`, `registrarDevolucion()`) está encapsulada
  dentro de la entidad que la posee.

### 3. Herencia
- `Libro`, `Revista` y `Dvd` **extienden** `ItemBiblioteca`, heredando:
  - `id`, `titulo`, `codigoCatalogo`, `fechaPublicacion`, `estado`
  - El método `estaDisponible()` ya implementado
  - La obligación de implementar los métodos abstractos
- La estrategia de herencia en JPA es **SINGLE_TABLE** con columna discriminadora `tipo_item`.

### 4. Polimorfismo
Cada subclase **sobrescribe** (`@Override`) los métodos abstractos de forma diferente:

| Método                       | Libro                    | Revista                 | DVD                    |
|------------------------------|--------------------------|-------------------------|------------------------|
| `obtenerDescripcionCatalogo` | Incluye autor, ISBN      | Incluye ISSN, edición   | Incluye director       |
| `obtenerCategoria`           | `"Libro"`                | `"Revista"`             | `"DVD"`                |
| `getDiasMaximoPrestamo`      | `15`                     | `7`                     | `3`                    |

---

## Arquitectura por capas

```
com.biblioteca
├── config/          → Configuración (Swagger)
├── controller/      → Capa de presentación (REST endpoints)
│   ├── LibroController
│   ├── RevistaController
│   ├── DvdController
│   ├── UsuarioController
│   └── PrestamoController
├── service/         → Capa de lógica de negocio
│   ├── LibroService
│   ├── RevistaService
│   ├── DvdService
│   ├── UsuarioService
│   └── PrestamoService
├── repository/      → Capa de acceso a datos (JPA)
│   ├── ItemBibliotecaRepository
│   ├── LibroRepository
│   ├── RevistaRepository
│   ├── DvdRepository
│   ├── UsuarioRepository
│   └── PrestamoRepository
├── model/           → Capa de dominio (entidades JPA)
│   ├── ItemBiblioteca  (abstracta)
│   ├── Libro
│   ├── Revista
│   ├── Dvd
│   ├── Usuario
│   ├── Prestamo
│   ├── EstadoItem
│   ├── EstadoPrestamo
│   ├── Catalogable     (interface)
│   └── Prestable       (interface)
├── dto/             → Objetos de transferencia de datos
│   ├── *RequestDTO  → entrada (validaciones)
│   ├── *ResponseDTO → salida (datos expuestos)
│   └── ErrorResponseDTO
└── exception/       → Manejo de errores
    ├── RecursoNoEncontradoException   (404)
    ├── RecursoDuplicadoException      (409)
    ├── ReglaNegocioException          (422)
    └── GlobalExceptionHandler
```

---

## Reglas de negocio implementadas

| # | Regla                                                             | Excepción           | HTTP |
|---|-------------------------------------------------------------------|---------------------|------|
| 1 | No se puede prestar un ítem que no está DISPONIBLE               | ReglaNegocioException | 422 |
| 2 | No se puede prestar a un usuario inactivo                        | ReglaNegocioException | 422 |
| 3 | Un ítem solo puede tener un préstamo ACTIVO a la vez             | ReglaNegocioException | 422 |
| 4 | Solo se puede devolver un préstamo ACTIVO                        | ReglaNegocioException | 422 |
| 5 | Al crear un préstamo el ítem pasa a estado PRESTADO              | —                   | —   |
| 6 | Al devolver, el ítem vuelve a estado DISPONIBLE                  | —                   | —   |
| 7 | No se puede desactivar un usuario con préstamos activos          | ReglaNegocioException | 422 |
| 8 | No se puede eliminar un préstamo activo                          | ReglaNegocioException | 422 |
