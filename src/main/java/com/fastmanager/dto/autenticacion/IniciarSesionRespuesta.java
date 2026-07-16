package com.fastmanager.dto.autenticacion;

import com.fastmanager.dto.usuario.UsuarioRespuesta;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class IniciarSesionRespuesta {

    private String token;

    private String tipo;

    private UsuarioRespuesta usuario;

}