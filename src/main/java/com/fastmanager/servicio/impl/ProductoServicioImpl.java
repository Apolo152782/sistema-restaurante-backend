package com.fastmanager.servicio.impl;

import com.fastmanager.entidad.Producto;
import com.fastmanager.excepcion.RecursoNoEncontradoException;
import com.fastmanager.repositorio.ProductoRepositorio;
import com.fastmanager.servicio.ProductoServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductoServicioImpl implements ProductoServicio {

    private final ProductoRepositorio productoRepositorio;

    @Override
    public List<Producto> listar() {

        return productoRepositorio.findAll();

    }

    @Override
    public Producto obtenerPorId(UUID id) {

        return productoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado."));

    }

    @Override
    public Producto guardar(Producto producto) {

        return productoRepositorio.save(producto);

    }

    @Override
    public Producto actualizar(UUID id, Producto producto) {

        Producto productoActual = obtenerPorId(id);

        productoActual.setName(producto.getName());
        productoActual.setPrice(producto.getPrice());
        productoActual.setCategory(producto.getCategory());
        productoActual.setActive(producto.getActive());

        return productoRepositorio.save(productoActual);

    }

    @Override
    public void eliminar(UUID id) {

        productoRepositorio.delete(obtenerPorId(id));

    }

}