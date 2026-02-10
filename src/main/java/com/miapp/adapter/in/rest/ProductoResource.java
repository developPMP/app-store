package com.miapp.adapter.in.rest;

import com.miapp.adapter.in.rest.generated.ProductosApi;
import com.miapp.adapter.in.rest.generated.dto.ActualizarProductoRequest;
import com.miapp.adapter.in.rest.generated.dto.CrearProductoRequest;
import com.miapp.adapter.in.rest.generated.dto.ProductoPageResponse;
import com.miapp.adapter.in.rest.generated.dto.ProductoResponse;
import com.miapp.adapter.in.rest.mapper.ProductoRestMapper;
import com.miapp.domain.model.Page;
import com.miapp.domain.model.Producto;
import com.miapp.domain.port.in.ActualizarProductoUseCase;
import com.miapp.domain.port.in.ConsultarProductoUseCase;
import com.miapp.domain.port.in.CrearProductoUseCase;
import com.miapp.domain.port.in.EliminarProductoUseCase;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;

@Path("/api/productos")
@RolesAllowed("**")
public class ProductoResource implements ProductosApi {

    @Inject
    CrearProductoUseCase crearProducto;

    @Inject
    ConsultarProductoUseCase consultarProducto;

    @Inject
    ActualizarProductoUseCase actualizarProducto;

    @Inject
    EliminarProductoUseCase eliminarProducto;

    @Inject
    ProductoRestMapper mapper;

    @Override
    public ProductoResponse crearProducto(CrearProductoRequest request) {
        Producto producto = crearProducto.ejecutar(
                request.getNombre(),
                request.getDescripcion());
        return mapper.toResponse(producto);
    }

    @Override
    public ProductoResponse obtenerProducto(String codigo) {
        Producto producto = consultarProducto.porCodigo(codigo);
        return mapper.toResponse(producto);
    }

    @Override
    public ProductoPageResponse listarProductos(Integer page, Integer size, String nombre) {
        Page<Producto> resultado = consultarProducto.listar(
                page != null ? page : 0,
                size != null ? size : 20,
                nombre);
        return mapper.toPageResponse(resultado);
    }

    @Override
    public ProductoResponse actualizarProducto(String codigo, ActualizarProductoRequest request) {
        Producto producto = actualizarProducto.ejecutar(
                codigo,
                request.getNombre(),
                request.getDescripcion());
        return mapper.toResponse(producto);
    }

    @Override
    public void eliminarProducto(String codigo) {
        eliminarProducto.ejecutar(codigo);
    }
}
