package com.miapp.adapter.out.cosmos;

import com.azure.cosmos.CosmosClient;
import com.azure.cosmos.CosmosContainer;
import com.azure.cosmos.models.PartitionKey;
import com.miapp.domain.model.MfManifest;
import com.miapp.domain.port.out.MfConfigRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MfConfigCosmosAdapter implements MfConfigRepository {

    @Inject
    CosmosClient cosmosClient;

    @Override
    public MfManifest obtenerManifest(String tenantId) {
        CosmosContainer container = cosmosClient
                .getDatabase("app-config")
                .getContainer("mf-config");

        return container
                .readItem("mf-manifest", new PartitionKey(tenantId), MfManifest.class)
                .getItem();
    }
}
