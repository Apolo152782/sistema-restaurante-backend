package com.fastmanager.dto.usuario;

import com.fastmanager.enumerador.RolUsuario;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class UsuarioRespuesta {

    private UUID id;

    private String nombre;

    private String correo;

    private RolUsuario rol;

}