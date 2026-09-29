package com.fastmanager.servicio;

import com.fastmanager.dto.configuracion.ConfiguracionRespuesta;

public interface ConfiguracionServicio {

    ConfiguracionRespuesta obtener();

    ConfiguracionRespuesta actualizar(ConfiguracionRespuesta peticion);
}