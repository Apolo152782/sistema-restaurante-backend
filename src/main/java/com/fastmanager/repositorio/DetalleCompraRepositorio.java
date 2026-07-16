package com.fastmanager.repositorio;

import com.fastmanager.entidad.DetalleCompra;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DetalleCompraRepositorio extends JpaRepository<DetalleCompra, UUID> {

}