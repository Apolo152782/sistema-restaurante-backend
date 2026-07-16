package com.fastmanager.repositorio;

import com.fastmanager.entidad.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PedidoRepositorio
        extends JpaRepository<Pedido, UUID> {
}