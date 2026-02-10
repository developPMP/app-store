package com.miapp.domain.service;

import com.miapp.domain.model.MfManifest;
import com.miapp.domain.port.in.MfConfigUseCase;
import com.miapp.domain.port.out.MfConfigRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@ApplicationScoped
public class MfConfigService implements MfConfigUseCase {

    @Inject
    MfConfigRepository mfConfigRepository;

    @Override
    public Map<String, Object> obtenerConfig(Set<String> userRoles) {
        MfManifest manifest = mfConfigRepository.obtenerManifest("default");

        var filteredMfs = manifest.microfrontends.entrySet().stream()
                .filter(e -> e.getValue().enabled)
                .filter(e -> e.getValue().roles.stream().anyMatch(userRoles::contains))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        return Map.of(
                "microfrontends", filteredMfs,
                "featureFlags", manifest.featureFlags,
                "version", manifest.version
        );
    }
}
