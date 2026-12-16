# MATRIZ DE TRAZABILIDAD
## Sistema de Gestión de Biblioteca
### Tecnólogo en Análisis y Desarrollo de Software – Ficha 3363306
### Instructora: Mónica Penagos Martínez

---

## ¿Qué es la Matriz de Trazabilidad?

Documento que conecta cada **requisito funcional** del sistema con la
**clase/servicio** que lo implementa y el **caso de prueba** que lo verifica.
Garantiza que ningún requisito quede sin implementar ni sin probar.

---

## REQUISITOS FUNCIONALES

### RF-01 — Gestión de Libros

| ID Req. | Descripción del Requisito                        | Clase / Servicio                     | Caso de Prueba                                      | Estado |
|---------|--------------------------------------------------|--------------------------------------|-----------------------------------------------------|--------|
| RF-01-1 | Registrar un nuevo libro con ISBN único          | `LibroService.crear()`               | `LibroServiceTest.crear_guardaLibroCorrectamente()` | ✅     |
| RF-01-2 | No permitir ISBN duplicado                       | `LibroService.crear()`               | `LibroServiceTest.crear_lanzaExcepcionCuandoIsbnDuplicado()` | ✅ |
| RF-01-3 | Listar todos los libros                          | `LibroService.listarTodos()`         | `LibroServiceTest.listarTodos_retornaListaLibros()` | ✅     |
| RF-01-4 | Buscar libro por ID                              | `LibroService.buscarPorId()`         | `LibroServiceTest.buscarPorId_retornaLibroExistente()` | ✅  |
| RF-01-5 | Buscar libro por ISBN                            | `LibroService.buscarPorIsbn()`       | Postman TC-05                                       | ✅     |
| RF-01-6 | Buscar libros por autor                          | `LibroService.buscarPorAutor()`      | Postman TC-06                                       | ✅     |
| RF-01-7 | Actualizar datos de un libro existente           | `LibroService.actualizar()`          | `LibroServiceTest.actualizar_modificaLibroExistente()` | ✅  |
| RF-01-8 | Eliminar un libro por ID                         | `LibroService.eliminar()`            | `LibroServiceTest.eliminar_eliminaLibroExistente()` | ✅     |
| RF-01-9 | Cambiar estado de un libro                       | `LibroService.cambiarEstado()`       | `LibroServiceTest.cambiarEstado_actualizaEstadoCorrectamente()` | ✅ |
| RF-01-10| Retornar 404 si el libro no existe               | `GlobalExceptionHandler`             | `LibroServiceTest.buscarPorId_lanzaExcepcionCuandoNoExiste()` | ✅ |

---

### RF-02 — Gestión de Revistas

| ID Req. | Descripción del Requisito                        | Clase / Servicio                     | Caso de Prueba           | Estado |
|---------|--------------------------------------------------|--------------------------------------|--------------------------|--------|
| RF-02-1 | Registrar una nueva revista con ISSN único       | `RevistaService.crear()`             | Postman TC-10            | ✅     |
| RF-02-2 | No permitir ISSN duplicado                       | `RevistaService.crear()`             | Postman TC-11            | ✅     |
| RF-02-3 | Listar todas las revistas                        | `RevistaService.listarTodas()`       | Postman TC-12            | ✅     |
| RF-02-4 | Buscar revista por ID                            | `RevistaService.buscarPorId()`       | Postman TC-13            | ✅     |
| RF-02-5 | Actualizar datos de una revista                  | `RevistaService.actualizar()`        | Postman TC-14            | ✅     |
| RF-02-6 | Eliminar una revista                             | `RevistaService.eliminar()`          | Postman TC-15            | ✅     |

---

### RF-03 — Gestión de DVDs

| ID Req. | Descripción del Requisito                        | Clase / Servicio                     | Caso de Prueba           | Estado |
|---------|--------------------------------------------------|--------------------------------------|--------------------------|--------|
| RF-03-1 | Registrar un nuevo DVD                           | `DvdService.crear()`                 | Postman TC-20            | ✅     |
| RF-03-2 | Listar todos los DVDs                            | `DvdService.listarTodos()`           | Postman TC-21            | ✅     |
| RF-03-3 | Buscar DVD por director                          | `DvdService.buscarPorDirector()`     | Postman TC-22            | ✅     |
| RF-03-4 | Actualizar un DVD                                | `DvdService.actualizar()`            | Postman TC-23            | ✅     |
| RF-03-5 | Eliminar un DVD                                  | `DvdService.eliminar()`              | Postman TC-24            | ✅     |

---

### RF-04 — Gestión de Usuarios

| ID Req. | Descripción del Requisito                        | Clase / Servicio                      | Caso de Prueba                                              | Estado |
|---------|--------------------------------------------------|---------------------------------------|-------------------------------------------------------------|--------|
| RF-04-1 | Registrar un usuario con email único             | `UsuarioService.crear()`              | `UsuarioServiceTest.crear_registraUsuarioCorrectamente()`   | ✅     |
| RF-04-2 | No permitir email duplicado                      | `UsuarioService.crear()`              | `UsuarioServiceTest.crear_lanzaExcepcionEmailDuplicado()`   | ✅     |
| RF-04-3 | No permitir documento duplicado                  | `UsuarioService.crear()`              | `UsuarioServiceTest.crear_lanzaExcepcionDocumentoDuplicado()` | ✅   |
| RF-04-4 | Listar todos los usuarios                        | `UsuarioService.listarTodos()`        | Postman TC-31                                               | ✅     |
| RF-04-5 | Listar solo usuarios activos                     | `UsuarioService.listarActivos()`      | `UsuarioServiceTest.listarActivos_retornaSoloActivos()`     | ✅     |
| RF-04-6 | Actualizar datos de un usuario                   | `UsuarioService.actualizar()`         | Postman TC-33                                               | ✅     |
| RF-04-7 | Desactivar usuario sin préstamos activos         | `UsuarioService.desactivar()`         | `UsuarioServiceTest.desactivar_desactivaUsuarioSinPrestamosActivos()` | ✅ |
| RF-04-8 | No desactivar usuario con préstamos activos      | `UsuarioService.desactivar()`         | `UsuarioServiceTest.desactivar_lanzaExcepcionConPrestamosActivos()` | ✅ |

---

### RF-05 — Gestión de Préstamos

| ID Req. | Descripción del Requisito                              | Clase / Servicio                          | Caso de Prueba                                                        | Estado |
|---------|--------------------------------------------------------|-------------------------------------------|-----------------------------------------------------------------------|--------|
| RF-05-1 | Registrar préstamo si ítem está DISPONIBLE             | `PrestamoService.crear()`                 | `PrestamoServiceTest.crear_registraPrestamoCorrectamente()`           | ✅     |
| RF-05-2 | Calcular fecha de devolución según tipo de ítem        | `PrestamoService.crear()`                 | `PrestamoServiceTest.crear_calculaFechaDevolucionSegunTipoItem()`     | ✅     |
| RF-05-3 | No prestar a usuario inactivo                          | `PrestamoService.crear()`                 | `PrestamoServiceTest.crear_lanzaExcepcionCuandoUsuarioInactivo()`     | ✅     |
| RF-05-4 | No prestar ítem no disponible                          | `PrestamoService.crear()`                 | `PrestamoServiceTest.crear_lanzaExcepcionCuandoItemNoDIsponible()`    | ✅     |
| RF-05-5 | No permitir dos préstamos activos del mismo ítem       | `PrestamoService.crear()`                 | `PrestamoServiceTest.crear_lanzaExcepcionCuandoYaExistePrestamoActivo()` | ✅  |
| RF-05-6 | Cambiar estado del ítem a PRESTADO al crear préstamo   | `PrestamoService.crear()`                 | `PrestamoServiceTest.crear_registraPrestamoCorrectamente()`           | ✅     |
| RF-05-7 | Registrar devolución y devolver ítem a DISPONIBLE      | `PrestamoService.registrarDevolucion()`   | `PrestamoServiceTest.registrarDevolucion_procesaDevolucionCorrectamente()` | ✅ |
| RF-05-8 | No devolver un préstamo ya devuelto                    | `PrestamoService.registrarDevolucion()`   | `PrestamoServiceTest.registrarDevolucion_lanzaExcepcionSiYaFueDevuelto()` | ✅ |
| RF-05-9 | Listar préstamos vencidos                              | `PrestamoService.listarVencidos()`        | `PrestamoServiceTest.listarVencidos_retornaListaVencidos()`           | ✅     |
| RF-05-10| No eliminar un préstamo activo                         | `PrestamoService.eliminar()`              | `PrestamoServiceTest.eliminar_lanzaExcepcionAlEliminarPrestamoActivo()` | ✅   |

---

### RF-06 — Validaciones y Errores

| ID Req. | Descripción del Requisito                           | Clase / Servicio                        | Código HTTP | Estado |
|---------|-----------------------------------------------------|-----------------------------------------|-------------|--------|
| RF-06-1 | Rechazar campos vacíos o nulos                      | `GlobalExceptionHandler` + `@Valid`     | 400         | ✅     |
| RF-06-2 | Retornar 404 para recursos no encontrados           | `RecursoNoEncontradoException`          | 404         | ✅     |
| RF-06-3 | Retornar 409 para duplicados                        | `RecursoDuplicadoException`             | 409         | ✅     |
| RF-06-4 | Retornar 422 para violaciones de regla de negocio   | `ReglaNegocioException`                 | 422         | ✅     |
| RF-06-5 | Retornar 500 para errores inesperados               | `GlobalExceptionHandler`                | 500         | ✅     |

---

## REQUISITOS NO FUNCIONALES

| ID Req. | Descripción                                       | Implementación                            | Estado |
|---------|---------------------------------------------------|-------------------------------------------|--------|
| RNF-01  | Cobertura de pruebas ≥ 70% en capa servicio       | JaCoCo + 36 pruebas unitarias             | ✅     |
| RNF-02  | Arquitectura por capas respetada                  | controller → service → repository → model | ✅     |
| RNF-03  | Código limpio con nombres claros                  | Convenciones Java aplicadas               | ✅     |
| RNF-04  | Documentación de la API disponible                | Swagger UI en /swagger-ui/index.html      | ✅     |
| RNF-05  | Aplicación de los 4 pilares de POO                | Abstracción, encapsulamiento, herencia, polimorfismo | ✅ |
| RNF-06  | Base de datos persistente                         | H2 en memoria (dev) / MySQL (producción)  | ✅     |

---

## RESUMEN DE COBERTURA

| Módulo              | Requisitos | Implementados | Con Prueba | % Cobertura |
|---------------------|------------|---------------|------------|-------------|
| Libros              | 10         | 10            | 10         | 100%        |
| Revistas            | 6          | 6             | 6          | 100%        |
| DVDs                | 5          | 5             | 5          | 100%        |
| Usuarios            | 8          | 8             | 8          | 100%        |
| Préstamos           | 10         | 10            | 10         | 100%        |
| Validaciones/Errores| 5          | 5             | 5          | 100%        |
| **TOTAL**           | **44**     | **44**        | **44**     | **100%**    |

---

## FIRMA Y APROBACIÓN

| Rol         | Nombre                     | Fecha      |
|-------------|----------------------------|------------|
| Aprendiz    |                            | 16/12/2026 |
| Instructora | Mónica Penagos Martínez    | 16/12/2026 |
