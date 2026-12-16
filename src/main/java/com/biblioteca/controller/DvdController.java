package com.biblioteca.controller;

import com.biblioteca.dto.DvdRequestDTO;
import com.biblioteca.dto.DvdResponseDTO;
import com.biblioteca.model.EstadoItem;
import com.biblioteca.service.DvdService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de DVDs.
 * Expone el CRUD completo en /api/dvds.
 */
@RestController
@RequestMapping("/api/dvds")
@Tag(name = "DVDs", description = "Operaciones CRUD sobre DVDs de la biblioteca")
public class DvdController {

    private final DvdService dvdService;

    public DvdController(DvdService dvdService) {
        this.dvdService = dvdService;
    }

    // ── GET ───────────────────────────────────────────────────────────────────

    @GetMapping
    @Operation(summary = "Listar todos los DVDs")
    public ResponseEntity<List<DvdResponseDTO>> listarTodos() {
        return ResponseEntity.ok(dvdService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un DVD por ID")
    public ResponseEntity<DvdResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(dvdService.buscarPorId(id));
    }

    @GetMapping("/buscar/director")
    @Operation(summary = "Buscar DVDs por director")
    public ResponseEntity<List<DvdResponseDTO>> buscarPorDirector(@RequestParam String director) {
        return ResponseEntity.ok(dvdService.buscarPorDirector(director));
    }

    @GetMapping("/buscar/genero")
    @Operation(summary = "Buscar DVDs por género")
    public ResponseEntity<List<DvdResponseDTO>> buscarPorGenero(@RequestParam String genero) {
        return ResponseEntity.ok(dvdService.buscarPorGenero(genero));
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Listar DVDs disponibles para préstamo")
    public ResponseEntity<List<DvdResponseDTO>> listarDisponibles() {
        return ResponseEntity.ok(dvdService.listarDisponibles());
    }

    // ── POST ──────────────────────────────────────────────────────────────────

    @PostMapping
    @Operation(summary = "Registrar un nuevo DVD")
    public ResponseEntity<DvdResponseDTO> crear(@Valid @RequestBody DvdRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dvdService.crear(dto));
    }

    // ── PUT ───────────────────────────────────────────────────────────────────

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un DVD existente")
    public ResponseEntity<DvdResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody DvdRequestDTO dto) {
        return ResponseEntity.ok(dvdService.actualizar(id, dto));
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Cambiar el estado de un DVD")
    public ResponseEntity<DvdResponseDTO> cambiarEstado(
            @PathVariable Long id,
            @RequestParam EstadoItem estado) {
        return ResponseEntity.ok(dvdService.cambiarEstado(id, estado));
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un DVD por ID")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        dvdService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
