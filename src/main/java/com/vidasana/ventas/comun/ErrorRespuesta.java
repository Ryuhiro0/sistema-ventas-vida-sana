package com.vidasana.ventas.comun;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorRespuesta(
        int status,
        String mensaje,
        Map<String, String> errores,
        LocalDateTime fecha
) {
}