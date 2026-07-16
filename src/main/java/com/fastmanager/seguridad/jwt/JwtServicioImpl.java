package com.fastmanager.seguridad.jwt;

import com.fastmanager.configuracion.JwtConfiguracion;
import com.fastmanager.entidad.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JwtServicioImpl implements JwtServicio {

    private final JwtConfiguracion jwtConfiguracion;

    @Override
    public String generarToken(Usuario usuario) {
        return "";
    }

    @Override
    public String obtenerCorreo(String token) {
        return "";
    }

    @Override
    public boolean esTokenValido(String token, Usuario usuario) {
        return false;
    }

}