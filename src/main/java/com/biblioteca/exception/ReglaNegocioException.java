package com.biblioteca.exception;

/**
 * Excepción lanzada cuando se viola una regla de negocio.
 * Por ejemplo: intentar prestar un ítem que ya está prestado,
 * o devolver un préstamo que no está activo.
 * Corresponde a HTTP 422 Unprocessable Entity.
 */
public class ReglaNegocioException extends RuntimeException {

    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
