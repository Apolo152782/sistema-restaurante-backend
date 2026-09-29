package com.fastmanager.repositorio;

import com.fastmanager.entidad.ExtraProducto;
import com.fastmanager.entidad.Producto;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ExtraProductoRepositorio
        extends JpaRepository<ExtraProducto, UUID> {

    List<ExtraProducto> findByProducto(Producto producto);

    void deleteByProducto(Producto producto);

}