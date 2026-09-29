package com.fastmanager.servicio.impl;

import com.fastmanager.dto.configuracion.ConfiguracionRespuesta;
import com.fastmanager.entidad.Configuracion;
import com.fastmanager.repositorio.ConfiguracionRepositorio;
import com.fastmanager.servicio.ConfiguracionServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConfiguracionServicioImpl implements ConfiguracionServicio {

    private final ConfiguracionRepositorio configuracionRepositorio;

    @Override
    public ConfiguracionRespuesta obtener() {
        Configuracion configuracion = configuracionRepositorio.findAll()
                .stream()
                .findFirst()
                .orElseGet(() -> {
                    Configuracion nueva = new Configuracion();
                    nueva.setWorkdayStart("17:00");
                    nueva.setWorkdayEnd("01:00");
                    return configuracionRepositorio.save(nueva);
                });

        return convertirARespuesta(configuracion);
    }

    @Override
    public ConfiguracionRespuesta actualizar(ConfiguracionRespuesta peticion) {
        Configuracion configuracion = configuracionRepositorio.findAll()
                .stream()
                .findFirst()
                .orElseGet(Configuracion::new);

        configuracion.setWorkdayStart(peticion.getWorkdayStart());
        configuracion.setWorkdayEnd(peticion.getWorkdayEnd());

        configuracion = configuracionRepositorio.save(configuracion);

        return convertirARespuesta(configuracion);
    }

    private ConfiguracionRespuesta convertirARespuesta(Configuracion configuracion) {
        return new ConfiguracionRespuesta(
                configuracion.getWorkdayStart(),
                configuracion.getWorkdayEnd());
    }
}