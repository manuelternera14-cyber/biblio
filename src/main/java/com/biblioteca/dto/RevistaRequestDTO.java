package com.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class RevistaRequestDTO {

    @NotBlank(message = "El título no puede estar vacío")
    private String titulo;

    private String codigoCatalogo;
    private LocalDate fechaPublicacion;
    private String editorial;
    private Integer numeroEdicion;
    private String issn;
    private String tematica;

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCodigoCatalogo() { return codigoCatalogo; }
    public void setCodigoCatalogo(String codigoCatalogo) { this.codigoCatalogo = codigoCatalogo; }
    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public void setFechaPublicacion(LocalDate fechaPublicacion) { this.fechaPublicacion = fechaPublicacion; }
    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public Integer getNumeroEdicion() { return numeroEdicion; }
    public void setNumeroEdicion(Integer numeroEdicion) { this.numeroEdicion = numeroEdicion; }
    public String getIssn() { return issn; }
    public void setIssn(String issn) { this.issn = issn; }
    public String getTematica() { return tematica; }
    public void setTematica(String tematica) { this.tematica = tematica; }
}
