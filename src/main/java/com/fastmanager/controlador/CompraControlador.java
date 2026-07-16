package com.fastmanager.controlador;

import com.fastmanager.dto.compra.RegistrarCompraPeticion;
import com.fastmanager.dto.compra.RegistrarCompraRespuesta;
import com.fastmanager.servicio.CompraServicio;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import com.fastmanager.dto.compra.CompraRespuestaDTO;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/compras")
@RequiredArgsConstructor
public class CompraControlador {

    private final CompraServicio compraServicio;

    @PostMapping
    public RegistrarCompraRespuesta registrarCompra(
            @RequestBody RegistrarCompraPeticion peticion) {

        return compraServicio.registrarCompra(
                peticion);

    }

    @GetMapping
    public List<CompraRespuestaDTO> listarCompras() {

        return compraServicio.listarCompras();

    }

}