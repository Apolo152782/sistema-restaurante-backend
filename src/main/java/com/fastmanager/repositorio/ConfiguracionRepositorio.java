package com.fastmanager.repositorio;

import com.fastmanager.entidad.Configuracion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ConfiguracionRepositorio extends JpaRepository<Configuracion, UUID> {
}