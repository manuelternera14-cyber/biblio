package com.biblioteca.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO estándar para respuestas de error de la API.
 * Garantiza que todos los errores tengan el mismo formato JSON.
 */
public class ErrorResponseDTO {

    private int status;
    private String error;
    private String mensaje;
    private String ruta;
    private LocalDateTime timestamp;
    private List<String> detalles;

    public ErrorResponseDTO() {
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponseDTO(int status, String error, String mensaje, String ruta) {
        this();
        this.status = status;
        this.error = error;
        this.mensaje = mensaje;
        this.ruta = ruta;
    }

    // ── Getters y Setters ─────────────────────────────────────────────────────

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getRuta() { return ruta; }
    public void setRuta(String ruta) { this.ruta = ruta; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public List<String> getDetalles() { return detalles; }
    public void setDetalles(List<String> detalles) { this.detalles = detalles; }
}
