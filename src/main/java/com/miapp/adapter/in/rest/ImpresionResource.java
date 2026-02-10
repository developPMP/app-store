package com.miapp.adapter.in.rest;

import com.miapp.adapter.in.rest.generated.ImpresionApi;
import com.miapp.adapter.in.rest.generated.dto.DatosImpresionResponse;
import com.miapp.domain.model.DatosImpresion;
import com.miapp.domain.port.in.ImpresionUseCase;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;

@Path("/api/impresion")
@RolesAllowed("**")
public class ImpresionResource implements ImpresionApi {

    @Inject
    ImpresionUseCase impresionUseCase;

    @Override
    public DatosImpresionResponse obtenerDatosImpresion(String tipo, Long id) {
        DatosImpresion datos = impresionUseCase.obtenerDatos(tipo, id);

        var response = new DatosImpresionResponse();
        response.setDatos(datos.datos());
        response.setPlantillaUrl(datos.plantillaUrl());
        return response;
    }
}
