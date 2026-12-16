package com.biblioteca.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

/**
 * Entidad Libro — extiende ItemBiblioteca (HERENCIA).
 * Aplica POLIMORFISMO sobrescribiendo obtenerDescripcionCatalogo() y getDiasMaximoPrestamo().
 */
@Entity
@DiscriminatorValue("LIBRO")
public class Libro extends ItemBiblioteca {

    @Column(nullable = true)
    private String autor;

    @Column(unique = true)
    private String isbn;

    private String editorial;
    private Integer numeroPaginas;
    private String genero;

    public Libro() { super(); }

    public Libro(String titulo, String codigoCatalogo, LocalDate fechaPublicacion,
                 String autor, String isbn, String editorial, Integer numeroPaginas, String genero) {
        super(titulo, codigoCatalogo, fechaPublicacion);
        this.autor = autor;
        this.isbn = isbn;
        this.editorial = editorial;
        this.numeroPaginas = numeroPaginas;
        this.genero = genero;
    }

    @Override
    public String obtenerDescripcionCatalogo() {
        return String.format("Libro: \"%s\" de %s. Editorial: %s. %d páginas.",
                getTitulo(), autor,
                editorial != null ? editorial : "—",
                numeroPaginas != null ? numeroPaginas : 0);
    }

    @Override
    public String obtenerCategoria() { return "Libro"; }

    @Override
    public int getDiasMaximoPrestamo() { return 15; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public Integer getNumeroPaginas() { return numeroPaginas; }
    public void setNumeroPaginas(Integer n) { this.numeroPaginas = n; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
