package com.biblioteca.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.LocalDate;

/**
 * Entidad Revista — extiende ItemBiblioteca (HERENCIA).
 * Aplica POLIMORFISMO sobrescribiendo obtenerDescripcionCatalogo() y getDiasMaximoPrestamo().
 */
@Entity
@DiscriminatorValue("REVISTA")
public class Revista extends ItemBiblioteca {

    private String editorial;
    private Integer numeroEdicion;

    @Column(unique = true)
    private String issn;

    private String tematica;

    public Revista() { super(); }

    public Revista(String titulo, String codigoCatalogo, LocalDate fechaPublicacion,
                   String editorial, Integer numeroEdicion, String issn, String tematica) {
        super(titulo, codigoCatalogo, fechaPublicacion);
        this.editorial = editorial;
        this.numeroEdicion = numeroEdicion;
        this.issn = issn;
        this.tematica = tematica;
    }

    @Override
    public String obtenerDescripcionCatalogo() {
        return String.format("Revista: \"%s\" — Edición %d. Editorial: %s. Temática: %s.",
                getTitulo(),
                numeroEdicion != null ? numeroEdicion : 1,
                editorial != null ? editorial : "—",
                tematica != null ? tematica : "General");
    }

    @Override
    public String obtenerCategoria() { return "Revista"; }

    @Override
    public int getDiasMaximoPrestamo() { return 7; }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public Integer getNumeroEdicion() { return numeroEdicion; }
    public void setNumeroEdicion(Integer n) { this.numeroEdicion = n; }
    public String getIssn() { return issn; }
    public void setIssn(String issn) { this.issn = issn; }
    public String getTematica() { return tematica; }
    public void setTematica(String tematica) { this.tematica = tematica; }
}
