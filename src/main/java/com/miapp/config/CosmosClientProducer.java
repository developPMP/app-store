package com.miapp.config;

import com.azure.cosmos.CosmosClient;
import com.azure.cosmos.CosmosClientBuilder;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
public class CosmosClientProducer {

    @ConfigProperty(name = "azure.cosmos.endpoint")
    String endpoint;

    @ConfigProperty(name = "azure.cosmos.key")
    String key;

    @Produces
    @ApplicationScoped
    public CosmosClient cosmosClient() {
        return new CosmosClientBuilder()
                .endpoint(endpoint)
                .key(key)
                .buildClient();
    }
}
