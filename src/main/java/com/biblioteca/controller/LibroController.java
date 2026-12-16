package com.biblioteca.controller;

import com.biblioteca.dto.LibroRequestDTO;
import com.biblioteca.dto.LibroResponseDTO;
import com.biblioteca.model.EstadoItem;
import com.biblioteca.service.LibroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de Libros.
 * Expone el CRUD completo en /api/libros.
 */
@RestController
@RequestMapping("/api/libros")
@Tag(name = "Libros", description = "Operaciones CRUD sobre libros de la biblioteca")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // ── GET ───────────────────────────────────────────────────────────────────

    @GetMapping
    @Operation(summary = "Listar todos los libros")
    public ResponseEntity<List<LibroResponseDTO>> listarTodos() {
        return ResponseEntity.ok(libroService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un libro por ID")
    public ResponseEntity<LibroResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.buscarPorId(id));
    }

    @GetMapping("/isbn/{isbn}")
    @Operation(summary = "Obtener un libro por ISBN")
    public ResponseEntity<LibroResponseDTO> buscarPorIsbn(@PathVariable String isbn) {
        return ResponseEntity.ok(libroService.buscarPorIsbn(isbn));
    }

    @GetMapping("/buscar/autor")
    @Operation(summary = "Buscar libros por autor")
    public ResponseEntity<List<LibroResponseDTO>> buscarPorAutor(@RequestParam String autor) {
        return ResponseEntity.ok(libroService.buscarPorAutor(autor));
    }

    @GetMapping("/buscar/genero")
    @Operation(summary = "Buscar libros por género")
    public ResponseEntity<List<LibroResponseDTO>> buscarPorGenero(@RequestParam String genero) {
        return ResponseEntity.ok(libroService.buscarPorGenero(genero));
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Listar libros disponibles para préstamo")
    public ResponseEntity<List<LibroResponseDTO>> listarDisponibles() {
        return ResponseEntity.ok(libroService.listarDisponibles());
    }

    // ── POST ──────────────────────────────────────────────────────────────────

    @PostMapping
    @Operation(summary = "Registrar un nuevo libro")
    public ResponseEntity<LibroResponseDTO> crear(@Valid @RequestBody LibroRequestDTO dto) {
        LibroResponseDTO creado = libroService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // ── PUT ───────────────────────────────────────────────────────────────────

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un libro existente")
    public ResponseEntity<LibroResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody LibroRequestDTO dto) {
        return ResponseEntity.ok(libroService.actualizar(id, dto));
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Cambiar el estado de un libro (DISPONIBLE, PRESTADO, EN_MANTENIMIENTO, DADO_DE_BAJA)")
    public ResponseEntity<LibroResponseDTO> cambiarEstado(
            @PathVariable Long id,
            @RequestParam EstadoItem estado) {
        return ResponseEntity.ok(libroService.cambiarEstado(id, estado));
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un libro por ID")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
