package com.fastmanager.controlador;

import com.fastmanager.dto.desperdicio.DesperdicioRespuesta;
import com.fastmanager.dto.desperdicio.RegistrarDesperdicioPeticion;
import com.fastmanager.servicio.DesperdicioServicio;
import org.springframework.http.ResponseEntity;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/desperdicios")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DesperdicioControlador {

    private final DesperdicioServicio desperdicioServicio;

    @PostMapping
    public ResponseEntity<?> registrar(
            @RequestBody RegistrarDesperdicioPeticion peticion) {

        try {

            DesperdicioRespuesta respuesta = desperdicioServicio.registrarDesperdicio(
                    peticion);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(respuesta);

        } catch (IllegalStateException e) {

            Map<String, String> respuesta = new HashMap<>();

            respuesta.put("mensaje", e.getMessage());

            return ResponseEntity
                    .badRequest()
                    .body(respuesta);
        }
    }

    @GetMapping
    public List<DesperdicioRespuesta> listar() {

        return desperdicioServicio.listarDesperdicios();

    }

}