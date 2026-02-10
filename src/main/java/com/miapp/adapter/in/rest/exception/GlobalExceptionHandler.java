package com.miapp.adapter.in.rest.exception;

import com.miapp.domain.exception.ProductoNoEncontradoException;
import com.miapp.domain.exception.ProductoYaExisteException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.OffsetDateTime;
import java.util.Map;

@Provider
public class GlobalExceptionHandler implements ExceptionMapper<RuntimeException> {

    @Override
    public Response toResponse(RuntimeException exception) {
        if (exception instanceof ProductoNoEncontradoException e) {
            return buildResponse(Response.Status.NOT_FOUND, e.getMessage());
        }

        if (exception instanceof ProductoYaExisteException e) {
            return buildResponse(Response.Status.CONFLICT, e.getMessage());
        }

        return buildResponse(Response.Status.INTERNAL_SERVER_ERROR, "Error interno del servidor");
    }

    private Response buildResponse(Response.Status status, String message) {
        var error = Map.of(
                "status", status.getStatusCode(),
                "error", status.getReasonPhrase(),
                "message", message,
                "timestamp", OffsetDateTime.now().toString()
        );
        return Response.status(status).entity(error).build();
    }
}
