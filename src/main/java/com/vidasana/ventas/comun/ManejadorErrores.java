package com.vidasana.ventas.comun;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class ManejadorErrores {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorRespuesta> manejarEstado(ResponseStatusException ex) {
        int status = ex.getStatusCode().value();
        ErrorRespuesta cuerpo = new ErrorRespuesta(status, ex.getReason(), Map.of(), LocalDateTime.now());
        return ResponseEntity.status(status).body(cuerpo);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorRespuesta> manejarValidacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> errores.putIfAbsent(e.getField(), e.getDefaultMessage()));
        ErrorRespuesta cuerpo = new ErrorRespuesta(400, "Hay datos inválidos", errores, LocalDateTime.now());
        return ResponseEntity.badRequest().body(cuerpo);
    }
}