package com.biblioteca.model;

/**
 * Interfaz que define el comportamiento de préstamo de un ítem.
 * Aplica el pilar de ABSTRACCIÓN mediante contrato de interfaz.
 */
public interface Prestable {

    /**
     * Verifica si el ítem está disponible para préstamo.
     */
    boolean estaDisponible();

    /**
     * Retorna la cantidad máxima de días permitidos para el préstamo de este ítem.
     */
    int getDiasMaximoPrestamo();
}
