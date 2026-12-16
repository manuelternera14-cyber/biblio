package com.biblioteca.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * Entidad que representa un préstamo de un ítem a un usuario.
 *
 * Aplica ENCAPSULAMIENTO: atributos privados con getters/setters.
 * Tiene relación @ManyToOne con Usuario e ItemBiblioteca.
 */
@Entity
@Table(name = "prestamos")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El usuario es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @NotNull(message = "El ítem es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private ItemBiblioteca item;

    @Column(name = "fecha_prestamo", nullable = false)
    private LocalDate fechaPrestamo;

    @Column(name = "fecha_devolucion_esperada", nullable = false)
    private LocalDate fechaDevolucionEsperada;

    @Column(name = "fecha_devolucion_real")
    private LocalDate fechaDevolucionReal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPrestamo estado;

    @Column(length = 500)
    private String observaciones;

    // ── Constructores ──────────────────────────────────────────────────────────

    public Prestamo() {
        this.estado = EstadoPrestamo.ACTIVO;
        this.fechaPrestamo = LocalDate.now();
    }

    public Prestamo(Usuario usuario, ItemBiblioteca item) {
        this.usuario = usuario;
        this.item = item;
        this.fechaPrestamo = LocalDate.now();
        // La fecha de devolución se calcula automáticamente según el tipo de ítem
        this.fechaDevolucionEsperada = LocalDate.now().plusDays(item.getDiasMaximoPrestamo());
        this.estado = EstadoPrestamo.ACTIVO;
    }

    // ── Lógica de negocio ─────────────────────────────────────────────────────

    /**
     * Verifica si el préstamo está vencido (no fue devuelto a tiempo).
     */
    public boolean estaVencido() {
        return EstadoPrestamo.ACTIVO.equals(estado)
                && LocalDate.now().isAfter(fechaDevolucionEsperada);
    }

    /**
     * Registra la devolución del ítem.
     */
    public void registrarDevolucion() {
        this.fechaDevolucionReal = LocalDate.now();
        this.estado = EstadoPrestamo.DEVUELTO;
    }

    // ── Getters y Setters ─────────────────────────────────────────────────────

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public ItemBiblioteca getItem() {
        return item;
    }

    public void setItem(ItemBiblioteca item) {
        this.item = item;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucionEsperada() {
        return fechaDevolucionEsperada;
    }

    public void setFechaDevolucionEsperada(LocalDate fechaDevolucionEsperada) {
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    public void setFechaDevolucionReal(LocalDate fechaDevolucionReal) {
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    public EstadoPrestamo getEstado() {
        return estado;
    }

    public void setEstado(EstadoPrestamo estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        return String.format("Prestamo{id=%d, usuario='%s', item='%s', estado=%s, vencimiento=%s}",
                id,
                usuario != null ? usuario.getNombreCompleto() : "N/A",
                item != null ? item.getTitulo() : "N/A",
                estado,
                fechaDevolucionEsperada);
    }
}
