package com.miapp.domain.port.in;

import java.util.Map;
import java.util.Set;

public interface MfConfigUseCase {
    Map<String, Object> obtenerConfig(Set<String> userRoles);
}
