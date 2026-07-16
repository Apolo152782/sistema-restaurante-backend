package com.fastmanager.servicio;

import com.fastmanager.entidad.Ingrediente;

import java.util.List;
import java.util.UUID;

public interface IngredienteServicio {

    List<Ingrediente> listar();

    Ingrediente obtenerPorId(UUID id);

    Ingrediente guardar(Ingrediente ingrediente);

    Ingrediente actualizar(UUID id, Ingrediente ingrediente);

    void eliminar(UUID id);

}