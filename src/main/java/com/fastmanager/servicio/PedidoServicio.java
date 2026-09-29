package com.fastmanager.servicio;

import com.fastmanager.dto.pedido.AgregarTiempoPeticion;
import com.fastmanager.dto.pedido.PedidoRespuesta;
import com.fastmanager.dto.pedido.RegistrarPagoPeticion;
import com.fastmanager.dto.pedido.RegistrarPedidoPeticion;

import java.util.List;
import java.util.UUID;

import com.fastmanager.dto.pedido.IngredientePedidoRespuesta;

public interface PedidoServicio {

        PedidoRespuesta registrarPedido(
                        RegistrarPedidoPeticion peticion);

        PedidoRespuesta actualizarPedido(
                        UUID id,
                        RegistrarPedidoPeticion peticion);

        List<PedidoRespuesta> listarPedidos();

        void eliminarPedido(String id);

        PedidoRespuesta actualizarEstadoPedido(
                        String id,
                        String status);

        PedidoRespuesta registrarPago(
                        UUID id,
                        RegistrarPagoPeticion peticion);

        PedidoRespuesta agregarTiempo(
                        UUID id,
                        AgregarTiempoPeticion peticion);

        PedidoRespuesta cancelarManteniendoParaVenta(
                        UUID id);

        List<IngredientePedidoRespuesta> obtenerIngredientesPedido(UUID id);
}
