package com.miapp.domain.port.in;

import com.miapp.domain.model.Producto;

public interface CrearProductoUseCase {
    Producto ejecutar(String nombre, String descripcion);
}
