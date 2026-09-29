package com.fastmanager.servicio;

import com.fastmanager.dto.producto.ProductoRespuesta;
import com.fastmanager.dto.producto.RegistrarProductoPeticion;

import java.util.List;
import java.util.UUID;

public interface ProductoServicio {

    List<ProductoRespuesta> listar();

    ProductoRespuesta obtenerPorId(UUID id);

    ProductoRespuesta guardar(RegistrarProductoPeticion peticion);

    ProductoRespuesta actualizar(
            UUID id,
            RegistrarProductoPeticion peticion);

    void eliminar(UUID id);

}