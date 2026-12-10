package com.vidasana.ventas.sede;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SedeService {

    private final SedeRepository repo;

    public SedeService(SedeRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<SedeResponse> listar() {
        return repo.findAllByOrderByNombreAsc().stream()
                .map(SedeResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public SedeResponse obtener(Long id) {
        return SedeResponse.de(buscar(id));
    }

    @Transactional
    public SedeResponse crear(SedeRequest req) {
        String nombre = req.nombre().trim();
        if (repo.existsByNombreIgnoreCase(nombre)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una sede con ese nombre");
        }
        Sede sede = new Sede(nombre, req.ciudad().trim());
        sede.setDireccion(req.direccion());
        sede.setTelefono(req.telefono());
        Sede guardada = repo.save(sede);
        repo.crearInventario(guardada.getId());
        return SedeResponse.de(guardada);
    }

    @Transactional
    public SedeResponse actualizar(Long id, SedeRequest req) {
        Sede sede = buscar(id);
        String nombre = req.nombre().trim();
        if (repo.existsByNombreIgnoreCaseAndIdNot(nombre, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una sede con ese nombre");
        }
        sede.setNombre(nombre);
        sede.setCiudad(req.ciudad().trim());
        sede.setDireccion(req.direccion());
        sede.setTelefono(req.telefono());
        return SedeResponse.de(sede);
    }

    @Transactional
    public SedeResponse cambiarPermisoPagos(Long id, boolean permitido) {
        Sede sede = buscar(id);
        sede.setGestionaPagos(permitido);
        return SedeResponse.de(sede);
    }

    @Transactional
    public void desactivar(Long id) {
        Sede sede = buscar(id);
        if (sede.isEsPrincipal()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La sede principal no se puede desactivar");
        }
        sede.setActivo(false);
    }

    private Sede buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sede no encontrada"));
    }
}