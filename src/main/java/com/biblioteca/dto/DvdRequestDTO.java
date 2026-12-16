package com.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class DvdRequestDTO {

    @NotBlank(message = "El título no puede estar vacío")
    private String titulo;

    private String codigoCatalogo;
    private LocalDate fechaPublicacion;

    @NotBlank(message = "El director no puede estar vacío")
    private String director;

    private Integer duracionMinutos;
    private String genero;
    private String clasificacionEdad;
    private String idioma;

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCodigoCatalogo() { return codigoCatalogo; }
    public void setCodigoCatalogo(String codigoCatalogo) { this.codigoCatalogo = codigoCatalogo; }
    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public void setFechaPublicacion(LocalDate fechaPublicacion) { this.fechaPublicacion = fechaPublicacion; }
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    public Integer getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(Integer duracionMinutos) { this.duracionMinutos = duracionMinutos; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getClasificacionEdad() { return clasificacionEdad; }
    public void setClasificacionEdad(String clasificacionEdad) { this.clasificacionEdad = clasificacionEdad; }
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
}
