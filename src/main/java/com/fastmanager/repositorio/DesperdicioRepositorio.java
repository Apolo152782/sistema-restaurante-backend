package com.fastmanager.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastmanager.entidad.Desperdicio;

import java.util.UUID;

public interface DesperdicioRepositorio
        extends JpaRepository<Desperdicio, UUID> {

}