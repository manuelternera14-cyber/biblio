package com.biblioteca.exception;

/**
 * Excepción lanzada cuando se intenta crear un recurso que ya existe (campo único duplicado).
 * Corresponde a HTTP 409 Conflict.
 */
public class RecursoDuplicadoException extends RuntimeException {

    private final String campo;
    private final Object valor;

    public RecursoDuplicadoException(String campo, Object valor) {
        super(String.format("Ya existe un registro con %s = '%s'.", campo, valor));
        this.campo = campo;
        this.valor = valor;
    }

    public String getCampo() {
        return campo;
    }

    public Object getValor() {
        return valor;
    }
}
