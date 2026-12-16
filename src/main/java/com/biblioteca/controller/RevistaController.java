package com.biblioteca.controller;

import com.biblioteca.dto.RevistaRequestDTO;
import com.biblioteca.dto.RevistaResponseDTO;
import com.biblioteca.model.EstadoItem;
import com.biblioteca.service.RevistaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de Revistas.
 * Expone el CRUD completo en /api/revistas.
 */
@RestController
@RequestMapping("/api/revistas")
@Tag(name = "Revistas", description = "Operaciones CRUD sobre revistas de la biblioteca")
public class RevistaController {

    private final RevistaService revistaService;

    public RevistaController(RevistaService revistaService) {
        this.revistaService = revistaService;
    }

    // ── GET ───────────────────────────────────────────────────────────────────

    @GetMapping
    @Operation(summary = "Listar todas las revistas")
    public ResponseEntity<List<RevistaResponseDTO>> listarTodas() {
        return ResponseEntity.ok(revistaService.listarTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una revista por ID")
    public ResponseEntity<RevistaResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(revistaService.buscarPorId(id));
    }

    @GetMapping("/issn/{issn}")
    @Operation(summary = "Obtener una revista por ISSN")
    public ResponseEntity<RevistaResponseDTO> buscarPorIssn(@PathVariable String issn) {
        return ResponseEntity.ok(revistaService.buscarPorIssn(issn));
    }

    @GetMapping("/buscar/tematica")
    @Operation(summary = "Buscar revistas por temática")
    public ResponseEntity<List<RevistaResponseDTO>> buscarPorTematica(@RequestParam String tematica) {
        return ResponseEntity.ok(revistaService.buscarPorTematica(tematica));
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Listar revistas disponibles para préstamo")
    public ResponseEntity<List<RevistaResponseDTO>> listarDisponibles() {
        return ResponseEntity.ok(revistaService.listarDisponibles());
    }

    // ── POST ──────────────────────────────────────────────────────────────────

    @PostMapping
    @Operation(summary = "Registrar una nueva revista")
    public ResponseEntity<RevistaResponseDTO> crear(@Valid @RequestBody RevistaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(revistaService.crear(dto));
    }

    // ── PUT ───────────────────────────────────────────────────────────────────

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una revista existente")
    public ResponseEntity<RevistaResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody RevistaRequestDTO dto) {
        return ResponseEntity.ok(revistaService.actualizar(id, dto));
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Cambiar el estado de una revista")
    public ResponseEntity<RevistaResponseDTO> cambiarEstado(
            @PathVariable Long id,
            @RequestParam EstadoItem estado) {
        return ResponseEntity.ok(revistaService.cambiarEstado(id, estado));
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una revista por ID")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        revistaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
