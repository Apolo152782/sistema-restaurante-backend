package com.fastmanager.repositorio;

import com.fastmanager.entidad.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IngredienteRepositorio
        extends JpaRepository<Ingrediente, UUID> {

}