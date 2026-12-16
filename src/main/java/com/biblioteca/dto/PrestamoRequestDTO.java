package com.biblioteca.dto;

import jakarta.validation.constraints.NotNull;

/**
 * DTO para crear un Préstamo.
 */
public class PrestamoRequestDTO {

    @NotNull(message = "El ID del usuario es obligatorio")
    private Long usuarioId;

    @NotNull(message = "El ID del ítem es obligatorio")
    private Long itemId;

    private String observaciones;

    // ── Getters y Setters ─────────────────────────────────────────────────────

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
