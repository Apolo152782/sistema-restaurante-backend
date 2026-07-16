package com.fastmanager.repositorio;

import com.fastmanager.entidad.DetalleReceta;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DetalleRecetaRepositorio
        extends JpaRepository<DetalleReceta, UUID> {

}