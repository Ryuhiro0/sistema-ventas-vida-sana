package com.vidasana.ventas.auth;

public record LoginResponse(
        String token,
        long expiraEnSegundos,
        Long usuarioId,
        String nombre,
        String rol,
        Long sedeId
) {
}