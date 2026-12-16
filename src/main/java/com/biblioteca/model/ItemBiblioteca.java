package com.biblioteca.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Clase abstracta base para todos los ítems de la biblioteca.
 *
 * Aplica los pilares de POO:
 * - ABSTRACCIÓN: clase abstracta con método abstracto obtenerDescripcionCatalogo()
 * - ENCAPSULAMIENTO: atributos privados con getters/setters
 * - HERENCIA: Libro, Revista y DVD extienden esta clase
 *
 * Usa herencia de tabla única (@Inheritance SINGLE_TABLE) con
 * una columna discriminadora para identificar el tipo de ítem.
 */
@Entity
@Table(name = "items_biblioteca")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_item", discriminatorType = DiscriminatorType.STRING)
public abstract class ItemBiblioteca implements Catalogable, Prestable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título no puede estar vacío")
    @Size(min = 1, max = 255, message = "El título debe tener entre 1 y 255 caracteres")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "El código de catálogo no puede estar vacío")
    @Column(name = "codigo_catalogo", nullable = false, unique = true)
    private String codigoCatalogo;

    @NotNull(message = "El año de publicación es obligatorio")
    @Column(name = "fecha_publicacion")
    private LocalDate fechaPublicacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoItem estado;

    // ── Constructor protegido para uso exclusivo de subclases ──────────────────

    protected ItemBiblioteca() {
        this.estado = EstadoItem.DISPONIBLE;
    }

    protected ItemBiblioteca(String titulo, String codigoCatalogo, LocalDate fechaPublicacion) {
        this.titulo = titulo;
        this.codigoCatalogo = codigoCatalogo;
        this.fechaPublicacion = fechaPublicacion;
        this.estado = EstadoItem.DISPONIBLE;
    }

    // ── Implementaciones de Prestable ──────────────────────────────────────────

    @Override
    public boolean estaDisponible() {
        return EstadoItem.DISPONIBLE.equals(this.estado);
    }

    // ── Métodos abstractos que cada subclase debe implementar (POLIMORFISMO) ───

    @Override
    public abstract String obtenerDescripcionCatalogo();

    @Override
    public abstract String obtenerCategoria();

    // ── Getters y Setters (ENCAPSULAMIENTO) ───────────────────────────────────

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCodigoCatalogo() {
        return codigoCatalogo;
    }

    public void setCodigoCatalogo(String codigoCatalogo) {
        this.codigoCatalogo = codigoCatalogo;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public EstadoItem getEstado() {
        return estado;
    }

    public void setEstado(EstadoItem estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (Código: %s) - Estado: %s",
                obtenerCategoria(), titulo, codigoCatalogo, estado);
    }
}
