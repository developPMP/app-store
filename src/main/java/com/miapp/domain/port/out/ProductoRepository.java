package com.miapp.domain.port.out;

import com.miapp.domain.model.Page;
import com.miapp.domain.model.Producto;

import java.util.Optional;

public interface ProductoRepository {
    Producto guardar(Producto producto);
    Optional<Producto> buscarPorCodigo(String codigo);
    Page<Producto> listar(int page, int size, String nombre);
    void eliminar(String codigo);
    String generarCodigo();
    boolean existePorCodigo(String codigo);
}
