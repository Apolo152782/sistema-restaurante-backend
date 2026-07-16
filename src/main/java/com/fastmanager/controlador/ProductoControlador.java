package com.fastmanager.controlador;

import com.fastmanager.entidad.Producto;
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
    public List<Producto> listar() {

        return productoServicio.listar();

    }

    @GetMapping("/{id}")
    public Producto obtenerPorId(@PathVariable UUID id) {

        return productoServicio.obtenerPorId(id);

    }

    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {

        return productoServicio.guardar(producto);

    }

    @PutMapping("/{id}")
    public Producto actualizar(
            @PathVariable UUID id,
            @RequestBody Producto producto) {

        return productoServicio.actualizar(id, producto);

    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable UUID id) {

        productoServicio.eliminar(id);

    }

}