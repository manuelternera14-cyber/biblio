package com.biblioteca.dto;

import com.biblioteca.model.EstadoItem;
import com.biblioteca.model.Revista;

import java.time.LocalDate;

/**
 * DTO de respuesta para una Revista.
 */
public class RevistaResponseDTO {

    private Long id;
    private String titulo;
    private String codigoCatalogo;
    private LocalDate fechaPublicacion;
    private EstadoItem estado;
    private String editorial;
    private Integer numeroEdicion;
    private String issn;
    private String tematica;
    private String categoria;
    private int diasMaximoPrestamo;
    private String descripcionCatalogo;

    public static RevistaResponseDTO from(Revista revista) {
        RevistaResponseDTO dto = new RevistaResponseDTO();
        dto.id = revista.getId();
        dto.titulo = revista.getTitulo();
        dto.codigoCatalogo = revista.getCodigoCatalogo();
        dto.fechaPublicacion = revista.getFechaPublicacion();
        dto.estado = revista.getEstado();
        dto.editorial = revista.getEditorial();
        dto.numeroEdicion = revista.getNumeroEdicion();
        dto.issn = revista.getIssn();
        dto.tematica = revista.getTematica();
        dto.categoria = revista.obtenerCategoria();
        dto.diasMaximoPrestamo = revista.getDiasMaximoPrestamo();
        dto.descripcionCatalogo = revista.obtenerDescripcionCatalogo();
        return dto;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getCodigoCatalogo() { return codigoCatalogo; }
    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public EstadoItem getEstado() { return estado; }
    public String getEditorial() { return editorial; }
    public Integer getNumeroEdicion() { return numeroEdicion; }
    public String getIssn() { return issn; }
    public String getTematica() { return tematica; }
    public String getCategoria() { return categoria; }
    public int getDiasMaximoPrestamo() { return diasMaximoPrestamo; }
    public String getDescripcionCatalogo() { return descripcionCatalogo; }
}
