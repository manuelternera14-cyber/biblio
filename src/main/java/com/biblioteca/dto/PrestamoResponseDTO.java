package com.biblioteca.dto;

import com.biblioteca.model.EstadoPrestamo;
import com.biblioteca.model.Prestamo;

import java.time.LocalDate;

/**
 * DTO de respuesta para un Préstamo.
 */
public class PrestamoResponseDTO {

    private Long id;
    private Long usuarioId;
    private String nombreUsuario;
    private Long itemId;
    private String tituloItem;
    private String categoriaItem;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal;
    private EstadoPrestamo estado;
    private boolean vencido;
    private String observaciones;

    public static PrestamoResponseDTO from(Prestamo prestamo) {
        PrestamoResponseDTO dto = new PrestamoResponseDTO();
        dto.id = prestamo.getId();
        dto.usuarioId = prestamo.getUsuario().getId();
        dto.nombreUsuario = prestamo.getUsuario().getNombreCompleto();
        dto.itemId = prestamo.getItem().getId();
        dto.tituloItem = prestamo.getItem().getTitulo();
        dto.categoriaItem = prestamo.getItem().obtenerCategoria();
        dto.fechaPrestamo = prestamo.getFechaPrestamo();
        dto.fechaDevolucionEsperada = prestamo.getFechaDevolucionEsperada();
        dto.fechaDevolucionReal = prestamo.getFechaDevolucionReal();
        dto.estado = prestamo.getEstado();
        dto.vencido = prestamo.estaVencido();
        dto.observaciones = prestamo.getObservaciones();
        return dto;
    }

    public Long getId() { return id; }
    public Long getUsuarioId() { return usuarioId; }
    public String getNombreUsuario() { return nombreUsuario; }
    public Long getItemId() { return itemId; }
    public String getTituloItem() { return tituloItem; }
    public String getCategoriaItem() { return categoriaItem; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucionEsperada() { return fechaDevolucionEsperada; }
    public LocalDate getFechaDevolucionReal() { return fechaDevolucionReal; }
    public EstadoPrestamo getEstado() { return estado; }
    public boolean isVencido() { return vencido; }
    public String getObservaciones() { return observaciones; }
}
