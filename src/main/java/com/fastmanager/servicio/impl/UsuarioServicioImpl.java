package com.fastmanager.servicio.impl;

import com.fastmanager.entidad.Usuario;
import com.fastmanager.excepcion.RecursoDuplicadoException;
import com.fastmanager.repositorio.UsuarioRepositorio;
import com.fastmanager.servicio.UsuarioServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioServicioImpl implements UsuarioServicio {

    private final UsuarioRepositorio usuarioRepositorio;

    @Override
    public Usuario guardar(Usuario usuario) {

        if (usuarioRepositorio.existsByCorreo(usuario.getCorreo())) {
            throw new RecursoDuplicadoException(
                    "Ya existe un usuario registrado con ese correo.");
        }

        return usuarioRepositorio.save(usuario);
    }

    @Override
    public Optional<Usuario> buscarPorId(UUID id) {
        return usuarioRepositorio.findById(id);
    }

    @Override
    public Optional<Usuario> buscarPorCorreo(String correo) {
        return usuarioRepositorio.findByCorreo(correo);
    }

    @Override
    public List<Usuario> listar() {
        return usuarioRepositorio.findAll();
    }

    @Override
    public Usuario actualizar(Usuario usuario) {
        return usuarioRepositorio.save(usuario);
    }

    @Override
    public void eliminar(UUID id) {
        usuarioRepositorio.deleteById(id);
    }

    @Override
    public boolean existeCorreo(String correo) {
        return usuarioRepositorio.existsByCorreo(correo);
    }

}