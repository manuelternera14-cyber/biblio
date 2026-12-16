package com.biblioteca.controller;

import com.biblioteca.dto.PrestamoRequestDTO;
import com.biblioteca.dto.PrestamoResponseDTO;
import com.biblioteca.service.PrestamoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para la gestión de Préstamos.
 * Expone el CRUD completo y operaciones de negocio en /api/prestamos.
 */
@RestController
@RequestMapping("/api/prestamos")
@Tag(name = "Préstamos", description = "Gestión de préstamos y devoluciones de ítems de la biblioteca")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    // ── GET ───────────────────────────────────────────────────────────────────

    @GetMapping
    @Operation(summary = "Listar todos los préstamos")
    public ResponseEntity<List<PrestamoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(prestamoService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un préstamo por ID")
    public ResponseEntity<PrestamoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(prestamoService.buscarPorId(id));
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Listar préstamos de un usuario específico")
    public ResponseEntity<List<PrestamoResponseDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(prestamoService.listarPorUsuario(usuarioId));
    }

    @GetMapping("/activos")
    @Operation(summary = "Listar préstamos activos (no devueltos)")
    public ResponseEntity<List<PrestamoResponseDTO>> listarActivos() {
        return ResponseEntity.ok(prestamoService.listarActivos());
    }

    @GetMapping("/vencidos")
    @Operation(summary = "Listar préstamos vencidos (fecha de devolución superada)")
    public ResponseEntity<List<PrestamoResponseDTO>> listarVencidos() {
        return ResponseEntity.ok(prestamoService.listarVencidos());
    }

    // ── POST ──────────────────────────────────────────────────────────────────

    @PostMapping
    @Operation(summary = "Registrar un nuevo préstamo")
    public ResponseEntity<PrestamoResponseDTO> crear(@Valid @RequestBody PrestamoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(prestamoService.crear(dto));
    }

    // ── PATCH ─────────────────────────────────────────────────────────────────

    @PatchMapping("/{id}/devolver")
    @Operation(summary = "Registrar la devolución de un ítem prestado")
    public ResponseEntity<PrestamoResponseDTO> registrarDevolucion(@PathVariable Long id) {
        return ResponseEntity.ok(prestamoService.registrarDevolucion(id));
    }

    @PostMapping("/actualizar-vencidos")
    @Operation(summary = "Marcar como VENCIDO todos los préstamos con fecha superada (admin)")
    public ResponseEntity<Map<String, Object>> actualizarVencidos() {
        int cantidad = prestamoService.actualizarPrestamosVencidos();
        return ResponseEntity.ok(Map.of(
                "mensaje", "Préstamos vencidos actualizados correctamente.",
                "cantidadActualizada", cantidad
        ));
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un préstamo (solo si no está activo)")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        prestamoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
