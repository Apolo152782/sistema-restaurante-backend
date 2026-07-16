package com.fastmanager.repositorio;

import com.fastmanager.entidad.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DetallePedidoRepositorio
        extends JpaRepository<DetallePedido, UUID> {
}