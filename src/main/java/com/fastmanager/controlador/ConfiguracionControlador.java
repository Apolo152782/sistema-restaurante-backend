package com.fastmanager.controlador;

import com.fastmanager.dto.configuracion.ConfiguracionRespuesta;
import com.fastmanager.servicio.ConfiguracionServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/configuracion")
@RequiredArgsConstructor
public class ConfiguracionControlador {

    private final ConfiguracionServicio configuracionServicio;

    @GetMapping
    public ConfiguracionRespuesta obtener() {
        return configuracionServicio.obtener();
    }

    @PutMapping
    public ConfiguracionRespuesta actualizar(
            @RequestBody ConfiguracionRespuesta peticion) {

        return configuracionServicio.actualizar(peticion);
    }
}