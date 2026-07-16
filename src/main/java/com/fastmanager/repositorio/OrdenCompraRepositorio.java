package com.fastmanager.repositorio;

import com.fastmanager.entidad.OrdenCompra;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OrdenCompraRepositorio extends JpaRepository<OrdenCompra, UUID> {

    List<OrdenCompra> findAllByOrderByFechaCreacionDesc();

}