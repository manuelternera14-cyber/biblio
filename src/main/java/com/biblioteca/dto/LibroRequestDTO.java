package com.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class LibroRequestDTO {

    @NotBlank(message = "El título no puede estar vacío")
    private String titulo;

    private String codigoCatalogo;
    private LocalDate fechaPublicacion;

    @NotBlank(message = "El autor no puede estar vacío")
    private String autor;

    private String isbn;
    private String editorial;
    private Integer numeroPaginas;
    private String genero;

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCodigoCatalogo() { return codigoCatalogo; }
    public void setCodigoCatalogo(String codigoCatalogo) { this.codigoCatalogo = codigoCatalogo; }
    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public void setFechaPublicacion(LocalDate fechaPublicacion) { this.fechaPublicacion = fechaPublicacion; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public Integer getNumeroPaginas() { return numeroPaginas; }
    public void setNumeroPaginas(Integer numeroPaginas) { this.numeroPaginas = numeroPaginas; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
