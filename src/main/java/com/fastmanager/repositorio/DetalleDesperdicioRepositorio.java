package com.fastmanager.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastmanager.entidad.DetalleDesperdicio;

import java.util.UUID;

public interface DetalleDesperdicioRepositorio
        extends JpaRepository<DetalleDesperdicio, UUID> {

}