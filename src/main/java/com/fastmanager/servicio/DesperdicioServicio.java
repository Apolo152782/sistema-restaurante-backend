package com.fastmanager.servicio;

import java.util.List;
import java.util.UUID;

import com.fastmanager.dto.desperdicio.DesperdicioRespuesta;
import com.fastmanager.dto.desperdicio.RegistrarDesperdicioPeticion;

public interface DesperdicioServicio {

    DesperdicioRespuesta registrarDesperdicio(
            RegistrarDesperdicioPeticion peticion);

    DesperdicioRespuesta registrarDesperdicioPorCancelacion(
            UUID pedidoId);

    List<DesperdicioRespuesta> listarDesperdicios();

}