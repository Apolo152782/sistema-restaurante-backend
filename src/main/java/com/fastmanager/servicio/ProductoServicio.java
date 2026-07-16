package com.fastmanager.servicio;

import com.fastmanager.entidad.Producto;

import java.util.List;
import java.util.UUID;

public interface ProductoServicio {

    List<Producto> listar();

    Producto obtenerPorId(UUID id);

    Producto guardar(Producto producto);

    Producto actualizar(UUID id, Producto producto);

    void eliminar(UUID id);

}