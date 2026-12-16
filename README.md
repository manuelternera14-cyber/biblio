# Sistema de Gestión de Biblioteca

API REST desarrollada con Java 21 y Spring Boot 3.3.5 como proyecto del **Plan de Mejoramiento de POO**.  
Aplica los cuatro pilares de la Programación Orientada a Objetos: abstracción, encapsulamiento, herencia y polimorfismo.

---

## Requisitos

| Herramienta | Versión mínima |
|-------------|---------------|
| Java JDK    | 21            |
| Maven       | 3.9+          |

> No se requiere instalar ninguna base de datos. El proyecto usa **H2 en memoria** por defecto.

---

## Ejecución

### 1. Clonar o descomprimir el proyecto

```bash
cd biblioteca
```

### 2. Compilar y ejecutar

```bash
./mvnw spring-boot:run
```

En Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

La aplicación arranca en **http://localhost:8080**.

---

## Interfaces disponibles

| Interfaz              | URL                                        |
|-----------------------|--------------------------------------------|
| Swagger UI            | http://localhost:8080/swagger-ui/index.html |
| OpenAPI JSON          | http://localhost:8080/v3/api-docs           |
| Consola H2 (BD)       | http://localhost:8080/h2-console            |

**Credenciales H2:**
- JDBC URL: `jdbc:h2:mem:biblioteca_db`
- Usuario: `sa`
- Contraseña: *(vacía)*

---

## Endpoints de la API

### Libros — `/api/libros`

| Método | Ruta                         | Descripción                        |
|--------|------------------------------|------------------------------------|
| GET    | `/api/libros`                | Listar todos los libros            |
| GET    | `/api/libros/{id}`           | Obtener libro por ID               |
| GET    | `/api/libros/isbn/{isbn}`    | Obtener libro por ISBN             |
| GET    | `/api/libros/disponibles`    | Listar libros disponibles          |
| GET    | `/api/libros/buscar/autor?autor=` | Buscar por autor              |
| GET    | `/api/libros/buscar/genero?genero=` | Buscar por género           |
| POST   | `/api/libros`                | Registrar nuevo libro              |
| PUT    | `/api/libros/{id}`           | Actualizar libro                   |
| PATCH  | `/api/libros/{id}/estado?estado=` | Cambiar estado              |
| DELETE | `/api/libros/{id}`           | Eliminar libro                     |

### Revistas — `/api/revistas`

| Método | Ruta                              | Descripción                   |
|--------|-----------------------------------|-------------------------------|
| GET    | `/api/revistas`                   | Listar todas las revistas     |
| GET    | `/api/revistas/{id}`              | Obtener revista por ID        |
| GET    | `/api/revistas/issn/{issn}`       | Obtener revista por ISSN      |
| GET    | `/api/revistas/disponibles`       | Listar revistas disponibles   |
| GET    | `/api/revistas/buscar/tematica?tematica=` | Buscar por temática  |
| POST   | `/api/revistas`                   | Registrar nueva revista       |
| PUT    | `/api/revistas/{id}`              | Actualizar revista            |
| PATCH  | `/api/revistas/{id}/estado?estado=` | Cambiar estado             |
| DELETE | `/api/revistas/{id}`              | Eliminar revista              |

### DVDs — `/api/dvds`

| Método | Ruta                             | Descripción               |
|--------|----------------------------------|---------------------------|
| GET    | `/api/dvds`                      | Listar todos los DVDs     |
| GET    | `/api/dvds/{id}`                 | Obtener DVD por ID        |
| GET    | `/api/dvds/disponibles`          | Listar DVDs disponibles   |
| GET    | `/api/dvds/buscar/director?director=` | Buscar por director  |
| GET    | `/api/dvds/buscar/genero?genero=` | Buscar por género        |
| POST   | `/api/dvds`                      | Registrar nuevo DVD       |
| PUT    | `/api/dvds/{id}`                 | Actualizar DVD            |
| PATCH  | `/api/dvds/{id}/estado?estado=`  | Cambiar estado            |
| DELETE | `/api/dvds/{id}`                 | Eliminar DVD              |

### Usuarios — `/api/usuarios`

| Método | Ruta                               | Descripción                       |
|--------|------------------------------------|-----------------------------------|
| GET    | `/api/usuarios`                    | Listar todos los usuarios         |
| GET    | `/api/usuarios/activos`            | Listar usuarios activos           |
| GET    | `/api/usuarios/{id}`               | Obtener usuario por ID            |
| GET    | `/api/usuarios/email/{email}`      | Obtener usuario por email         |
| GET    | `/api/usuarios/buscar?nombre=`     | Buscar por nombre o apellido      |
| POST   | `/api/usuarios`                    | Registrar nuevo usuario           |
| PUT    | `/api/usuarios/{id}`               | Actualizar usuario                |
| PATCH  | `/api/usuarios/{id}/desactivar`    | Desactivar usuario (baja lógica)  |
| PATCH  | `/api/usuarios/{id}/activar`       | Reactivar usuario                 |
| DELETE | `/api/usuarios/{id}`               | Eliminar usuario                  |

### Préstamos — `/api/prestamos`

| Método | Ruta                                   | Descripción                        |
|--------|----------------------------------------|------------------------------------|
| GET    | `/api/prestamos`                       | Listar todos los préstamos         |
| GET    | `/api/prestamos/{id}`                  | Obtener préstamo por ID            |
| GET    | `/api/prestamos/activos`               | Listar préstamos activos           |
| GET    | `/api/prestamos/vencidos`              | Listar préstamos vencidos          |
| GET    | `/api/prestamos/usuario/{usuarioId}`   | Listar préstamos de un usuario     |
| POST   | `/api/prestamos`                       | Registrar nuevo préstamo           |
| PATCH  | `/api/prestamos/{id}/devolver`         | Registrar devolución               |
| POST   | `/api/prestamos/actualizar-vencidos`   | Marcar vencidos (admin)            |
| DELETE | `/api/prestamos/{id}`                  | Eliminar préstamo no activo        |

---

## Ejemplos de uso con Postman / cURL

### Crear un usuario

```json
POST /api/usuarios
Content-Type: application/json

{
  "nombre": "Ana",
  "apellido": "García",
  "email": "ana@biblioteca.com",
  "numeroDocumento": "12345678",
  "telefono": "3001234567"
}
```

### Crear un libro

```json
POST /api/libros
Content-Type: application/json

{
  "titulo": "Clean Code",
  "codigoCatalogo": "LIB-001",
  "fechaPublicacion": "2008-08-01",
  "autor": "Robert C. Martin",
  "isbn": "978-0-13-235088-4",
  "editorial": "Prentice Hall",
  "numeroPaginas": 464,
  "genero": "Programación"
}
```

### Registrar un préstamo

```json
POST /api/prestamos
Content-Type: application/json

{
  "usuarioId": 1,
  "itemId": 1,
  "observaciones": "Préstamo normal"
}
```

### Registrar devolución

```
PATCH /api/prestamos/1/devolver
```

---

## Códigos HTTP utilizados

| Código | Significado                                          |
|--------|------------------------------------------------------|
| 200    | Operación exitosa                                    |
| 201    | Recurso creado correctamente                         |
| 204    | Eliminación exitosa (sin cuerpo)                     |
| 400    | Error de validación en los campos enviados           |
| 404    | Recurso no encontrado                                |
| 409    | Conflicto: recurso duplicado (ISBN, email, etc.)     |
| 422    | Regla de negocio violada (ítem no disponible, etc.)  |
| 500    | Error interno del servidor                           |

---

## Ejecutar las pruebas

```bash
./mvnw test
```

Genera el reporte de cobertura JaCoCo en:

```
target/site/jacoco/index.html
```

Para generar solo el reporte sin ejecutar el servidor:

```bash
./mvnw test jacoco:report
```

---

## Estructura del proyecto

```
src/
├── main/java/com/biblioteca/
│   ├── config/          → SwaggerConfig
│   ├── controller/      → REST controllers (5)
│   ├── dto/             → Request y Response DTOs (11)
│   ├── exception/       → Excepciones personalizadas + GlobalExceptionHandler
│   ├── model/           → Entidades JPA + interfaces + enums
│   ├── repository/      → JpaRepository (6)
│   └── service/         → Lógica de negocio (5)
├── main/resources/
│   └── application.properties
└── test/java/com/biblioteca/
    ├── model/           → ItemBibliotecaPolimorfismoTest
    └── service/         → LibroServiceTest, PrestamoServiceTest, UsuarioServiceTest
docs/
└── diagrama-uml.md      → Diagrama PlantUML + documentación de diseño
```

---

## Pilares de POO aplicados

| Pilar            | Implementación                                                                 |
|------------------|--------------------------------------------------------------------------------|
| Abstracción      | Clase abstracta `ItemBiblioteca`, interfaces `Catalogable` y `Prestable`       |
| Encapsulamiento  | Todos los atributos `private` con getters/setters en cada clase                |
| Herencia         | `Libro`, `Revista` y `Dvd` extienden `ItemBiblioteca` (JPA SINGLE_TABLE)      |
| Polimorfismo     | Cada subclase implementa `obtenerDescripcionCatalogo()` y `getDiasMaximoPrestamo()` de forma diferente |
