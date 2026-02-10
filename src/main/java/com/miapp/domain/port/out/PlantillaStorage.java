package com.miapp.domain.port.out;

import java.time.Duration;

public interface PlantillaStorage {
    String generarUrlTemporal(String ruta, Duration duracion);
}
