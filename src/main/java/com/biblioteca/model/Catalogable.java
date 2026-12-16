package com.biblioteca.model;

/**
 * Interfaz que define el comportamiento de catalogación de un ítem de biblioteca.
 * Aplica el pilar de ABSTRACCIÓN mediante contrato de interfaz.
 */
public interface Catalogable {

    /**
     * Retorna la descripción completa del ítem para el catálogo.
     */
    String obtenerDescripcionCatalogo();

    /**
     * Retorna la categoría del ítem (Libro, Revista, DVD, etc.).
     */
    String obtenerCategoria();
}
