package com.biblioteca.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

/**
 * Entidad que representa un DVD en la biblioteca.
 *
 * Aplica HERENCIA extendiendo ItemBiblioteca.
 * Aplica POLIMORFISMO sobrescribiendo obtenerDescripcionCatalogo() y getDiasMaximoPrestamo().
 */
@Entity
@DiscriminatorValue("DVD")
public class Dvd extends ItemBiblioteca {

    @NotBlank(message = "El director no puede estar vacío")
    @Column(nullable = true)
    private String director;

    @Positive(message = "La duración debe ser positiva")
    @Column(name = "duracion_minutos")
    private Integer duracionMinutos;

    private String genero;

    @Column(name = "clasificacion_edad")
    private String clasificacionEdad;

    private String idioma;

    // ── Constructores ──────────────────────────────────────────────────────────

    public Dvd() {
        super();
    }

    public Dvd(String titulo, String codigoCatalogo, LocalDate fechaPublicacion,
               String director, Integer duracionMinutos, String genero,
               String clasificacionEdad, String idioma) {
        super(titulo, codigoCatalogo, fechaPublicacion);
        this.director = director;
        this.duracionMinutos = duracionMinutos;
        this.genero = genero;
        this.clasificacionEdad = clasificacionEdad;
        this.idioma = idioma;
    }

    // ── POLIMORFISMO: sobrescritura de métodos abstractos ─────────────────────

    @Override
    public String obtenerDescripcionCatalogo() {
        return String.format("DVD: \"%s\" dirigida por %s. Duración: %d min. Género: %s. Clasificación: %s. Idioma: %s.",
                getTitulo(), director,
                duracionMinutos != null ? duracionMinutos : 0,
                genero != null ? genero : "No especificado",
                clasificacionEdad != null ? clasificacionEdad : "Sin clasificación",
                idioma != null ? idioma : "No especificado");
    }

    @Override
    public String obtenerCategoria() {
        return "DVD";
    }

    // ── Prestable ─────────────────────────────────────────────────────────────

    @Override
    public int getDiasMaximoPrestamo() {
        return 3; // Los DVDs se prestan hasta 3 días
    }

    // ── Getters y Setters ─────────────────────────────────────────────────────

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Integer getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(Integer duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getClasificacionEdad() {
        return clasificacionEdad;
    }

    public void setClasificacionEdad(String clasificacionEdad) {
        this.clasificacionEdad = clasificacionEdad;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
}
