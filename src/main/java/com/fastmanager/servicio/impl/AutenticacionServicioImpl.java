package com.fastmanager.servicio.impl;

import com.fastmanager.dto.autenticacion.IniciarSesionPeticion;
import com.fastmanager.dto.autenticacion.IniciarSesionRespuesta;
import com.fastmanager.dto.usuario.UsuarioRespuesta;
import com.fastmanager.entidad.Usuario;
import com.fastmanager.excepcion.CredencialesInvalidasException;
import com.fastmanager.repositorio.UsuarioRepositorio;
import com.fastmanager.servicio.AutenticacionServicio;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class AutenticacionServicioImpl implements AutenticacionServicio {

    private final UsuarioRepositorio usuarioRepositorio;

    private final PasswordEncoder passwordEncoder;

    @Override

    public IniciarSesionRespuesta iniciarSesion(IniciarSesionPeticion peticion) {

        Usuario usuario = obtenerUsuario(peticion.getCorreo());

        validarContrasena(
                peticion.getContrasena(),
                usuario.getContrasena());

        return construirRespuesta(usuario);

    }

    private Usuario obtenerUsuario(String correo) {

        return usuarioRepositorio.findByCorreo(correo)
                .orElseThrow(() -> new CredencialesInvalidasException(
                        "Correo o contraseña incorrectos."));

    }

    private void validarContrasena(
            String contrasenaIngresada,
            String contrasenaGuardada) {

        if (!passwordEncoder.matches(contrasenaIngresada, contrasenaGuardada)) {

            throw new CredencialesInvalidasException(
                    "Correo o contraseña incorrectos.");

        }

    }

    private IniciarSesionRespuesta construirRespuesta(Usuario usuario) {

        return IniciarSesionRespuesta.builder()
                .token("")
                .tipo("Bearer")
                .usuario(
                        UsuarioRespuesta.builder()
                                .id(usuario.getId())
                                .nombre(usuario.getNombre())
                                .correo(usuario.getCorreo())
                                .rol(usuario.getRol())
                                .build())
                .build();

    }
}