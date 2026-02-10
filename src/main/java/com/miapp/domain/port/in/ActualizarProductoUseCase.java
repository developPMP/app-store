package com.miapp.domain.port.in;

import com.miapp.domain.model.Producto;

public interface ActualizarProductoUseCase {
    Producto ejecutar(String codigo, String nombre, String descripcion);
}
