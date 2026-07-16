package com.fastmanager.seguridad.jwt;

import com.fastmanager.entidad.Usuario;

public interface JwtServicio {

    String generarToken(Usuario usuario);

    String obtenerCorreo(String token);

    boolean esTokenValido(String token, Usuario usuario);

}