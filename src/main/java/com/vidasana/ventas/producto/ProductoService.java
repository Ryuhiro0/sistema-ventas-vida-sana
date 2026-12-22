package com.vidasana.ventas.producto;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> listar() {
        return repo.findAllByOrderByNombreAsc().stream()
                .map(ProductoResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductoResponse obtener(Long id) {
        return ProductoResponse.de(buscar(id));
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest req) {
        String nombre = req.nombre().trim();
        if (repo.existsByNombreIgnoreCase(nombre)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un producto con ese nombre");
        }
        Producto p = new Producto(nombre);
        p.setFotoUrl(req.fotoUrl());
        Producto guardado = repo.save(p);
        repo.crearInventario(guardado.getId());
        return ProductoResponse.de(guardado);
    }

    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest req) {
        Producto p = buscar(id);
        String nombre = req.nombre().trim();
        if (repo.existsByNombreIgnoreCaseAndIdNot(nombre, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un producto con ese nombre");
        }
        p.setNombre(nombre);
        p.setFotoUrl(req.fotoUrl());
        return ProductoResponse.de(p);
    }

    @Transactional
    public void desactivar(Long id) {
        buscar(id).setActivo(false);
    }
    
    @Transactional
    public void activar(Long id) {
        buscar(id).setActivo(true);
    }
    
    @Transactional
    public void eliminar(Long id) {
        Producto p = buscar(id);
        if (repo.estaEnUso(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Este producto ya tiene movimientos o pedidos. Desactívalo en vez de eliminarlo.");
        }
        repo.borrarInventario(id);   // primero sus filas de inventario (una por sede)
        repo.delete(p);              // luego el producto
    }
    
    private Producto buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }
}