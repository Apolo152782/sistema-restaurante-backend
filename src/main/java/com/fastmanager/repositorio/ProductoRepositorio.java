package com.fastmanager.repositorio;

import com.fastmanager.entidad.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductoRepositorio extends JpaRepository<Producto, UUID> {
    List<Producto> findAllByOrderByFechaCreacionDesc();

}