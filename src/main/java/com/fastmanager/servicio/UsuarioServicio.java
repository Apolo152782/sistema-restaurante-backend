package com.fastmanager.servicio;

import com.fastmanager.entidad.Usuario;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsuarioServicio {

    Usuario guardar(Usuario usuario);

    Optional<Usuario> buscarPorId(UUID id);

    Optional<Usuario> buscarPorCorreo(String correo);

    List<Usuario> listar();

    Usuario actualizar(Usuario usuario);

    void eliminar(UUID id);

    boolean existeCorreo(String correo);

}