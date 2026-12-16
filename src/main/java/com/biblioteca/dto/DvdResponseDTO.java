package com.biblioteca.dto;

import com.biblioteca.model.Dvd;
import com.biblioteca.model.EstadoItem;

import java.time.LocalDate;

/**
 * DTO de respuesta para un DVD.
 */
public class DvdResponseDTO {

    private Long id;
    private String titulo;
    private String codigoCatalogo;
    private LocalDate fechaPublicacion;
    private EstadoItem estado;
    private String director;
    private Integer duracionMinutos;
    private String genero;
    private String clasificacionEdad;
    private String idioma;
    private String categoria;
    private int diasMaximoPrestamo;
    private String descripcionCatalogo;

    public static DvdResponseDTO from(Dvd dvd) {
        DvdResponseDTO dto = new DvdResponseDTO();
        dto.id = dvd.getId();
        dto.titulo = dvd.getTitulo();
        dto.codigoCatalogo = dvd.getCodigoCatalogo();
        dto.fechaPublicacion = dvd.getFechaPublicacion();
        dto.estado = dvd.getEstado();
        dto.director = dvd.getDirector();
        dto.duracionMinutos = dvd.getDuracionMinutos();
        dto.genero = dvd.getGenero();
        dto.clasificacionEdad = dvd.getClasificacionEdad();
        dto.idioma = dvd.getIdioma();
        dto.categoria = dvd.obtenerCategoria();
        dto.diasMaximoPrestamo = dvd.getDiasMaximoPrestamo();
        dto.descripcionCatalogo = dvd.obtenerDescripcionCatalogo();
        return dto;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getCodigoCatalogo() { return codigoCatalogo; }
    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public EstadoItem getEstado() { return estado; }
    public String getDirector() { return director; }
    public Integer getDuracionMinutos() { return duracionMinutos; }
    public String getGenero() { return genero; }
    public String getClasificacionEdad() { return clasificacionEdad; }
    public String getIdioma() { return idioma; }
    public String getCategoria() { return categoria; }
    public int getDiasMaximoPrestamo() { return diasMaximoPrestamo; }
    public String getDescripcionCatalogo() { return descripcionCatalogo; }
}
