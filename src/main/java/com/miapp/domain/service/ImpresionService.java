package com.miapp.domain.service;

import com.miapp.domain.exception.ProductoNoEncontradoException;
import com.miapp.domain.model.DatosImpresion;
import com.miapp.domain.model.Producto;
import com.miapp.domain.port.in.ImpresionUseCase;
import com.miapp.domain.port.out.PlantillaStorage;
import com.miapp.domain.port.out.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.Duration;
import java.util.Map;

@ApplicationScoped
public class ImpresionService implements ImpresionUseCase {

    @Inject
    ProductoRepository productoRepository;

    @Inject
    PlantillaStorage plantillaStorage;

    @Override
    public DatosImpresion obtenerDatos(String tipo, Long id) {
        Producto producto = productoRepository.buscarPorCodigo("P" + String.format("%02d", id))
                .orElseThrow(() -> new ProductoNoEncontradoException("P" + String.format("%02d", id)));

        Map<String, Object> datos = Map.of(
                "codigo", producto.getCodigo(),
                "nombre", producto.getNombre(),
                "descripcion", producto.getDescripcion() != null ? producto.getDescripcion() : ""
        );

        String url = plantillaStorage.generarUrlTemporal(
                tipo + "/" + tipo + "-v1.txt", Duration.ofMinutes(5));

        return new DatosImpresion(datos, url);
    }
}
