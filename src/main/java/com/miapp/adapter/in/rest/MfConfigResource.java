package com.miapp.adapter.in.rest;

import com.miapp.adapter.in.rest.generated.MfConfigApi;
import com.miapp.adapter.in.rest.generated.dto.MfConfigResponse;
import com.miapp.adapter.in.rest.generated.dto.MfEntry;
import com.miapp.domain.port.in.MfConfigUseCase;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.HashSet;
import java.util.Map;

@Path("/api/mf-config")
@RolesAllowed("**")
public class MfConfigResource implements MfConfigApi {

    @Inject
    MfConfigUseCase mfConfigUseCase;

    @Inject
    JsonWebToken jwt;

    @Override
    @SuppressWarnings("unchecked")
    public MfConfigResponse obtenerMfConfig() {
        var config = mfConfigUseCase.obtenerConfig(new HashSet<>(jwt.getGroups()));

        var response = new MfConfigResponse();
        response.setVersion((String) config.get("version"));
        response.setFeatureFlags((Map<String, Boolean>) config.get("featureFlags"));

        var mfs = (Map<String, ?>) config.get("microfrontends");
        var mfEntries = new java.util.HashMap<String, MfEntry>();
        mfs.forEach((key, value) -> {
            var src = (com.miapp.domain.model.MfManifest.MfEntry) value;
            var entry = new MfEntry();
            entry.setRemoteEntry(src.remoteEntry);
            entry.setExposedModule(src.exposedModule);
            entry.setDisplayName(src.displayName);
            entry.setRoutePath(src.routePath);
            entry.setEnabled(src.enabled);
            entry.setRoles(src.roles);
            entry.setIcon(src.icon);
            entry.setOrder(src.order);
            mfEntries.put(key, entry);
        });
        response.setMicrofrontends(mfEntries);

        return response;
    }
}
