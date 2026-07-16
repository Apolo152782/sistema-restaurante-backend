package com.fastmanager.repositorio;

import com.fastmanager.entidad.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepositorio extends JpaRepository<Usuario, UUID> {

    Optional<Usuario> findByCorreo(String correo);

    Boolean existsByCorreo(String correo);

}