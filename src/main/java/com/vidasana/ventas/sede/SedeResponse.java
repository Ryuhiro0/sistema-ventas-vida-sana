package com.vidasana.ventas.sede;

public record SedeResponse(
        Long id,
        String nombre,
        String ciudad,
        String direccion,
        String telefono,
        boolean esPrincipal,
        boolean gestionaPagos,
        boolean activo
) {

    public static SedeResponse de(Sede s) {
        return new SedeResponse(s.getId(), s.getNombre(), s.getCiudad(), s.getDireccion(),
                s.getTelefono(), s.isEsPrincipal(), s.isGestionaPagos(), s.isActivo());
    }
}