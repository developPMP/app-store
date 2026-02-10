package com.miapp.domain.port.in;

import com.miapp.domain.model.DatosImpresion;

public interface ImpresionUseCase {
    DatosImpresion obtenerDatos(String tipo, Long id);
}
