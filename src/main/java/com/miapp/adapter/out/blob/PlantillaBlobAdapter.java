package com.miapp.adapter.out.blob;

import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import com.azure.storage.blob.sas.BlobSasPermission;
import com.azure.storage.blob.sas.BlobServiceSasSignatureValues;
import com.miapp.domain.port.out.PlantillaStorage;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.time.Duration;
import java.time.OffsetDateTime;

@ApplicationScoped
public class PlantillaBlobAdapter implements PlantillaStorage {

    @ConfigProperty(name = "azure.storage.connection-string")
    String connectionString;

    @ConfigProperty(name = "azure.storage.plantillas.container", defaultValue = "plantillas")
    String containerName;

    private BlobContainerClient container;

    @PostConstruct
    void init() {
        container = new BlobServiceClientBuilder()
                .connectionString(connectionString)
                .buildClient()
                .getBlobContainerClient(containerName);
    }

    @Override
    public String generarUrlTemporal(String ruta, Duration duracion) {
        BlobClient blob = container.getBlobClient(ruta);

        BlobSasPermission permisos = new BlobSasPermission().setReadPermission(true);
        OffsetDateTime expira = OffsetDateTime.now().plus(duracion);

        String sas = blob.generateSas(
                new BlobServiceSasSignatureValues(expira, permisos));

        return blob.getBlobUrl() + "?" + sas;
    }
}
