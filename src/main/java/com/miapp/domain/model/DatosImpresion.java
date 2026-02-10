package com.miapp.domain.model;

import java.util.Map;

public record DatosImpresion(
    Map<String, Object> datos,
    String plantillaUrl
) {
}
