package com.miapp.domain.exception;

public class ProductoYaExisteException extends RuntimeException {

    private final String codigo;

    public ProductoYaExisteException(String codigo) {
        super("Ya existe un producto con código " + codigo);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
