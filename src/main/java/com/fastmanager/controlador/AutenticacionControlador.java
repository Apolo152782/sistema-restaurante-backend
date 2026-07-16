package com.fastmanager.controlador;

import com.fastmanager.dto.autenticacion.IniciarSesionPeticion;
import com.fastmanager.dto.autenticacion.IniciarSesionRespuesta;
import com.fastmanager.servicio.AutenticacionServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/autenticacion")
@RequiredArgsConstructor
public class AutenticacionControlador {

    private final AutenticacionServicio autenticacionServicio;

    @PostMapping("/iniciar-sesion")
    public IniciarSesionRespuesta iniciarSesion(
            @Valid @RequestBody IniciarSesionPeticion peticion) {

        return autenticacionServicio.iniciarSesion(peticion);

    }

}