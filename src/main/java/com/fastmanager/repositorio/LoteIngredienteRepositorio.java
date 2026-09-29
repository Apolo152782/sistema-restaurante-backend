package com.fastmanager.repositorio;

import com.fastmanager.entidad.Ingrediente;
import com.fastmanager.entidad.LoteIngrediente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LoteIngredienteRepositorio
                extends JpaRepository<LoteIngrediente, UUID> {

        List<LoteIngrediente> findByIngredienteOrderByPurchaseDateAsc(
                        Ingrediente ingrediente);

}