package com.miapp.domain.port.out;

import com.miapp.domain.model.MfManifest;

public interface MfConfigRepository {
    MfManifest obtenerManifest(String tenantId);
}
