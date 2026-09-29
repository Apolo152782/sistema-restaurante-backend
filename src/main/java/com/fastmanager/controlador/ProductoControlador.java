package com.fastmanager.controlador;

import com.fastmanager.dto.producto.ProductoRespuesta;
import com.fastmanager.dto.producto.RegistrarProductoPeticion;
import com.fastmanager.servicio.ProductoServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoControlador {

    private final ProductoServicio productoServicio;

    @GetMapping
    public List<ProductoRespuesta> listar() {
        return productoServicio.listar();
    }

    @GetMapping("/{id}")
    public ProductoRespuesta obtenerPorId(@PathVariable UUID id) {
        return productoServicio.obtenerPorId(id);
    }

    @PostMapping
    public ProductoRespuesta guardar(
            @RequestBody RegistrarProductoPeticion peticion) {

        return productoServicio.guardar(peticion);
    }

    @PutMapping("/{id}")
    public ProductoRespuesta actualizar(
            @PathVariable UUID id,
            @RequestBody RegistrarProductoPeticion peticion) {

        return productoServicio.actualizar(id, peticion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable UUID id) {
        productoServicio.eliminar(id);
    }
}