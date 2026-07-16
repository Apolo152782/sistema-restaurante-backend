package com.fastmanager.servicio;

import com.fastmanager.dto.autenticacion.IniciarSesionPeticion;
import com.fastmanager.dto.autenticacion.IniciarSesionRespuesta;

public interface AutenticacionServicio {

    IniciarSesionRespuesta iniciarSesion(IniciarSesionPeticion peticion);

}