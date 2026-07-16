package com.fastmanager.controlador;

import com.fastmanager.entidad.Ingrediente;
import com.fastmanager.servicio.IngredienteServicio;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/ingredientes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class IngredienteControlador {

    private final IngredienteServicio ingredienteServicio;

    @GetMapping
    public List<Ingrediente> listar() {

        return ingredienteServicio.listar();

    }

    @GetMapping("/{id}")
    public Ingrediente obtenerPorId(
            @PathVariable UUID id) {

        return ingredienteServicio.obtenerPorId(id);

    }

    @PostMapping
    public Ingrediente guardar(
            @RequestBody Ingrediente ingrediente) {

        return ingredienteServicio.guardar(ingrediente);

    }

    @PutMapping("/{id}")
    public Ingrediente actualizar(
            @PathVariable UUID id,
            @RequestBody Ingrediente ingrediente) {

        return ingredienteServicio.actualizar(id, ingrediente);

    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable UUID id) {

        ingredienteServicio.eliminar(id);

    }

}