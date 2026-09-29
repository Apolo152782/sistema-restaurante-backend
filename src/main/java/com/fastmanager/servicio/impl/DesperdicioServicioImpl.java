package com.fastmanager.servicio.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fastmanager.dto.desperdicio.DesperdicioRespuesta;
import com.fastmanager.dto.desperdicio.DetalleDesperdicioRespuesta;
import com.fastmanager.dto.desperdicio.RegistrarDesperdicioPeticion;
import com.fastmanager.dto.inventario.ConsumoInventarioRespuesta;
import com.fastmanager.entidad.Desperdicio;
import com.fastmanager.entidad.DetalleDesperdicio;
import com.fastmanager.entidad.Ingrediente;
import com.fastmanager.entidad.Pedido;
import com.fastmanager.repositorio.ConsumoPedidoRepositorio;
import com.fastmanager.repositorio.DesperdicioRepositorio;
import com.fastmanager.repositorio.DetalleDesperdicioRepositorio;
import com.fastmanager.repositorio.IngredienteRepositorio;
import com.fastmanager.repositorio.PedidoRepositorio;
import com.fastmanager.servicio.DesperdicioServicio;
import com.fastmanager.servicio.InventarioServicio;

import com.fastmanager.entidad.ConsumoPedido;
import lombok.RequiredArgsConstructor;
import java.util.UUID;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DesperdicioServicioImpl
                implements DesperdicioServicio {

        private final DetalleDesperdicioRepositorio detalleDesperdicioRepositorio;

        private final DesperdicioRepositorio desperdicioRepositorio;

        private final IngredienteRepositorio ingredienteRepositorio;

        private final PedidoRepositorio pedidoRepositorio;

        private final InventarioServicio inventarioServicio;

        private final ConsumoPedidoRepositorio consumoPedidoRepositorio;

        @Override
        public DesperdicioRespuesta registrarDesperdicio(
                        RegistrarDesperdicioPeticion peticion) {

                Desperdicio desperdicio = new Desperdicio();

                desperdicio.setFecha(LocalDateTime.now());

                desperdicio.setMotivo(
                                peticion.getMotivo());

                desperdicio.setTipo(
                                peticion.getTipo());

                if (peticion.getPedidoId() != null) {

                        Pedido pedido = pedidoRepositorio.findById(
                                        peticion.getPedidoId())
                                        .orElseThrow(() -> new RuntimeException(
                                                        "Pedido no encontrado."));

                        desperdicio.setPedido(pedido);

                }

                desperdicio = desperdicioRepositorio.save(
                                desperdicio);

                for (var item : peticion.getDetalles()) {

                        Ingrediente ingrediente = ingredienteRepositorio.findById(
                                        item.getIngredienteId())
                                        .orElseThrow(() -> new RuntimeException(
                                                        "Ingrediente no encontrado."));

                        ConsumoInventarioRespuesta consumo = inventarioServicio.consumirInventario(
                                        ingrediente,
                                        item.getCantidad());

                        DetalleDesperdicio detalle = new DetalleDesperdicio();

                        detalle.setDesperdicio(desperdicio);

                        detalle.setIngrediente(ingrediente);

                        detalle.setCantidad(item.getCantidad());

                        detalle.setCosto(consumo.getCosto());

                        detalleDesperdicioRepositorio.save(detalle);

                        desperdicio.getDetalles().add(detalle);

                }

                return new DesperdicioRespuesta();

        }

        @Override
        public DesperdicioRespuesta registrarDesperdicioPorCancelacion(
                        UUID pedidoId) {

                Pedido pedido = pedidoRepositorio.findById(pedidoId)
                                .orElseThrow(() -> new RuntimeException(
                                                "Pedido no encontrado."));

                List<ConsumoPedido> consumos = consumoPedidoRepositorio.findByPedidoId(pedidoId);

                if (consumos.isEmpty()) {
                        return new DesperdicioRespuesta();
                }

                Desperdicio desperdicio = new Desperdicio();

                desperdicio.setFecha(LocalDateTime.now());

                desperdicio.setMotivo("Pedido cancelado");

                desperdicio.setTipo("PEDIDO_CANCELADO");

                desperdicio.setPedido(pedido);

                desperdicio = desperdicioRepositorio.save(
                                desperdicio);

                for (ConsumoPedido consumoPedido : consumos) {

                        DetalleDesperdicio detalle = new DetalleDesperdicio();

                        detalle.setDesperdicio(desperdicio);

                        detalle.setIngrediente(
                                        consumoPedido.getIngrediente());

                        detalle.setCantidad(
                                        consumoPedido.getCantidad());

                        detalle.setCosto(
                                        consumoPedido.getCosto());

                        detalleDesperdicioRepositorio.save(
                                        detalle);

                        desperdicio.getDetalles().add(
                                        detalle);
                }

                return new DesperdicioRespuesta();
        }

        @Override
        public List<DesperdicioRespuesta> listarDesperdicios() {

                return desperdicioRepositorio.findAll()
                                .stream()
                                .map(desperdicio -> {

                                        DesperdicioRespuesta respuesta = new DesperdicioRespuesta();

                                        respuesta.setId(
                                                        desperdicio.getId());

                                        respuesta.setFecha(
                                                        desperdicio.getFecha());

                                        respuesta.setMotivo(
                                                        desperdicio.getMotivo());

                                        respuesta.setTipo(
                                                        desperdicio.getTipo());

                                        if (desperdicio.getPedido() != null) {
                                                respuesta.setPedido(
                                                                desperdicio.getPedido().getOrderNumber());
                                        }

                                        List<DetalleDesperdicioRespuesta> detalles = desperdicio.getDetalles()
                                                        .stream()
                                                        .map(detalle -> {

                                                                DetalleDesperdicioRespuesta detalleRespuesta = new DetalleDesperdicioRespuesta();

                                                                detalleRespuesta.setIngrediente(
                                                                                detalle.getIngrediente().getName());

                                                                detalleRespuesta.setCantidad(
                                                                                detalle.getCantidad());

                                                                detalleRespuesta.setUnidad(
                                                                                detalle.getIngrediente().getUnit());

                                                                detalleRespuesta.setCosto(
                                                                                detalle.getCosto());

                                                                return detalleRespuesta;

                                                        })
                                                        .toList();

                                        respuesta.setDetalles(detalles);

                                        return respuesta;

                                })
                                .toList();
        }

}