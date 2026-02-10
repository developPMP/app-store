package com.miapp.domain.port.in;

import com.miapp.domain.model.Page;
import com.miapp.domain.model.Producto;

public interface ConsultarProductoUseCase {
    Producto porCodigo(String codigo);
    Page<Producto> listar(int page, int size, String nombre);
}
