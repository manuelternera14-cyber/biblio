package com.biblioteca.dto;

import com.biblioteca.model.EstadoItem;
import com.biblioteca.model.Libro;

import java.time.LocalDate;

/**
 * DTO de respuesta para un Libro.
 * Expone solo los datos necesarios hacia el cliente.
 */
public class LibroResponseDTO {

    private Long id;
    private String titulo;
    private String codigoCatalogo;
    private LocalDate fechaPublicacion;
    private EstadoItem estado;
    private String autor;
    private String isbn;
    private String editorial;
    private Integer numeroPaginas;
    private String genero;
    private String categoria;
    private int diasMaximoPrestamo;
    private String descripcionCatalogo;

    // ── Factory method ────────────────────────────────────────────────────────

    public static LibroResponseDTO from(Libro libro) {
        LibroResponseDTO dto = new LibroResponseDTO();
        dto.id = libro.getId();
        dto.titulo = libro.getTitulo();
        dto.codigoCatalogo = libro.getCodigoCatalogo();
        dto.fechaPublicacion = libro.getFechaPublicacion();
        dto.estado = libro.getEstado();
        dto.autor = libro.getAutor();
        dto.isbn = libro.getIsbn();
        dto.editorial = libro.getEditorial();
        dto.numeroPaginas = libro.getNumeroPaginas();
        dto.genero = libro.getGenero();
        dto.categoria = libro.obtenerCategoria();
        dto.diasMaximoPrestamo = libro.getDiasMaximoPrestamo();
        dto.descripcionCatalogo = libro.obtenerDescripcionCatalogo();
        return dto;
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getCodigoCatalogo() { return codigoCatalogo; }
    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public EstadoItem getEstado() { return estado; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public String getEditorial() { return editorial; }
    public Integer getNumeroPaginas() { return numeroPaginas; }
    public String getGenero() { return genero; }
    public String getCategoria() { return categoria; }
    public int getDiasMaximoPrestamo() { return diasMaximoPrestamo; }
    public String getDescripcionCatalogo() { return descripcionCatalogo; }
}
