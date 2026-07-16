package com.fastmanager.repositorio;

import com.fastmanager.entidad.LoteIngrediente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LoteIngredienteRepositorio
        extends JpaRepository<LoteIngrediente, UUID> {

}