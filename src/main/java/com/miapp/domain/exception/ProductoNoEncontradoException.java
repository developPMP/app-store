package com.miapp.domain.exception;

public class ProductoNoEncontradoException extends RuntimeException {

    private final String codigo;

    public ProductoNoEncontradoException(String codigo) {
        super("Producto con código " + codigo + " no encontrado");
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
