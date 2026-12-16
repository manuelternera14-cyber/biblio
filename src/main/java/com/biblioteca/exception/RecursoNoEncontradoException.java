package com.biblioteca.exception;

/**
 * Excepción lanzada cuando un recurso solicitado no existe en la base de datos.
 * Corresponde a HTTP 404 Not Found.
 */
public class RecursoNoEncontradoException extends RuntimeException {

    private final String recurso;
    private final Object identificador;

    public RecursoNoEncontradoException(String recurso, Object identificador) {
        super(String.format("%s con identificador '%s' no fue encontrado.", recurso, identificador));
        this.recurso = recurso;
        this.identificador = identificador;
    }

    public String getRecurso() {
        return recurso;
    }

    public Object getIdentificador() {
        return identificador;
    }
}
