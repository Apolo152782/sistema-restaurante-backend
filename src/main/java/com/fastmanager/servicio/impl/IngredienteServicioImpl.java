package com.fastmanager.servicio.impl;

import com.fastmanager.entidad.Ingrediente;
import com.fastmanager.excepcion.RecursoNoEncontradoException;
import com.fastmanager.repositorio.IngredienteRepositorio;
import com.fastmanager.servicio.IngredienteServicio;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IngredienteServicioImpl implements IngredienteServicio {

    private final IngredienteRepositorio ingredienteRepositorio;

    @Override
    public List<Ingrediente> listar() {

        return ingredienteRepositorio.findAll();

    }

    @Override
    public Ingrediente obtenerPorId(UUID id) {

        return ingredienteRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Ingrediente no encontrado."));

    }

    @Override
    public Ingrediente guardar(Ingrediente ingrediente) {

        return ingredienteRepositorio.save(ingrediente);

    }

    @Override
    public Ingrediente actualizar(UUID id, Ingrediente ingrediente) {

        Ingrediente ingredienteActual = obtenerPorId(id);

        ingredienteActual.setName(ingrediente.getName());
        ingredienteActual.setUnit(ingrediente.getUnit());
        ingredienteActual.setMinStock(ingrediente.getMinStock());
        ingredienteActual.setExpirationAlertDays(
                ingrediente.getExpirationAlertDays());

        return ingredienteRepositorio.save(ingredienteActual);

    }

    @Override
    public void eliminar(UUID id) {

        ingredienteRepositorio.delete(obtenerPorId(id));

    }

}