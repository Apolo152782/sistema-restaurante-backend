package com.fastmanager.servicio;

import com.fastmanager.dto.compra.CompraRespuestaDTO;
import com.fastmanager.dto.compra.RegistrarCompraPeticion;
import com.fastmanager.dto.compra.RegistrarCompraRespuesta;

import java.util.List;

public interface CompraServicio {

    RegistrarCompraRespuesta registrarCompra(RegistrarCompraPeticion peticion);

    List<CompraRespuestaDTO> listarCompras();

}