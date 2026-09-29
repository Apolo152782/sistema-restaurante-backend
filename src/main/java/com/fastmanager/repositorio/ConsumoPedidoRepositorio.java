package com.fastmanager.repositorio;

import com.fastmanager.entidad.ConsumoPedido;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ConsumoPedidoRepositorio
        extends JpaRepository<ConsumoPedido, UUID> {

    List<ConsumoPedido> findByPedidoId(UUID pedidoId);

}