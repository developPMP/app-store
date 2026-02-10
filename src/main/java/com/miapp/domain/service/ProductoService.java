package com.miapp.domain.service;

import com.miapp.domain.exception.ProductoNoEncontradoException;
import com.miapp.domain.exception.ProductoYaExisteException;
import com.miapp.domain.model.Page;
import com.miapp.domain.model.Producto;
import com.miapp.domain.port.in.ActualizarProductoUseCase;
import com.miapp.domain.port.in.ConsultarProductoUseCase;
import com.miapp.domain.port.in.CrearProductoUseCase;
import com.miapp.domain.port.in.EliminarProductoUseCase;
import com.miapp.domain.port.out.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ProductoService implements
        CrearProductoUseCase,
        ConsultarProductoUseCase,
        ActualizarProductoUseCase,
        EliminarProductoUseCase {

    @Inject
    ProductoRepository productoRepository;

    @Override
    @Transactional
    public Producto ejecutar(String nombre, String descripcion) {
        String codigo = productoRepository.generarCodigo();

        if (productoRepository.existePorCodigo(codigo)) {
            throw new ProductoYaExisteException(codigo);
        }

        var producto = new Producto(codigo, nombre, descripcion);
        return productoRepository.guardar(producto);
    }

    @Override
    public Producto porCodigo(String codigo) {
        return productoRepository.buscarPorCodigo(codigo)
                .orElseThrow(() -> new ProductoNoEncontradoException(codigo));
    }

    @Override
    public Page<Producto> listar(int page, int size, String nombre) {
        return productoRepository.listar(page, size, nombre);
    }

    @Override
    @Transactional
    public Producto ejecutar(String codigo, String nombre, String descripcion) {
        var producto = productoRepository.buscarPorCodigo(codigo)
                .orElseThrow(() -> new ProductoNoEncontradoException(codigo));

        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);

        return productoRepository.guardar(producto);
    }

    @Override
    @Transactional
    public void ejecutar(String codigo) {
        if (!productoRepository.existePorCodigo(codigo)) {
            throw new ProductoNoEncontradoException(codigo);
        }
        productoRepository.eliminar(codigo);
    }
}
