package com.fastmanager.servicio.impl;

import com.fastmanager.dto.pedido.PedidoRespuesta;
import com.fastmanager.dto.pedido.RegistrarPagoPeticion;
import com.fastmanager.dto.pedido.RegistrarPedidoPeticion;
import com.fastmanager.entidad.Pedido;
import com.fastmanager.repositorio.DetallePedidoRepositorio;
import com.fastmanager.repositorio.PedidoRepositorio;
import com.fastmanager.repositorio.ProductoRepositorio;
import com.fastmanager.servicio.PedidoServicio;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fastmanager.dto.pedido.AgregarTiempoPeticion;
import com.fastmanager.dto.pedido.DetallePedidoRespuesta;
import com.fastmanager.entidad.DetallePedido;
import com.fastmanager.entidad.Producto;
import com.fastmanager.excepcion.RecursoNoEncontradoException;

import java.util.ArrayList;

import java.time.LocalDateTime;
import java.util.List;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PedidoServicioImpl implements PedidoServicio {

        private final PedidoRepositorio pedidoRepositorio;

        private final DetallePedidoRepositorio detallePedidoRepositorio;

        private final ProductoRepositorio productoRepositorio;

        @Override
        public PedidoRespuesta registrarPedido(
                        RegistrarPedidoPeticion peticion) {

                Pedido pedido = new Pedido();

                pedido.setOrderNumber(
                                "PED-" + System.currentTimeMillis());

                pedido.setType(
                                peticion.getType());

                pedido.setStatus("PENDIENTE");

                pedido.setCustomerName(
                                peticion.getCustomerName());

                pedido.setTableNumber(
                                peticion.getTableNumber());

                pedido.setAddress(
                                peticion.getAddress());

                pedido.setEstimatedMinutes(
                                peticion.getEstimatedMinutes());

                pedido.setAdditionalMinutes(0);

                pedido.setCreatedAt(
                                LocalDateTime.now());

                Double total = 0.0;

                List<DetallePedido> detalles = new ArrayList<>();

                for (var item : peticion.getItems()) {

                        Producto producto = productoRepositorio
                                        .findById(item.getProductId())
                                        .orElseThrow(() -> new RecursoNoEncontradoException(
                                                        "Producto no encontrado."));

                        Double subtotal = producto.getPrice() * item.getQuantity();

                        DetallePedido detalle = new DetallePedido();

                        detalle.setPedido(pedido);

                        detalle.setProducto(producto);

                        detalle.setQuantity(
                                        item.getQuantity());

                        detalle.setUnitPrice(
                                        producto.getPrice());

                        detalle.setSubtotal(subtotal);

                        detalles.add(detalle);

                        total += subtotal;

                }
                pedido.setTotal(total);

                pedido = pedidoRepositorio.save(pedido);

                for (DetallePedido detalle : detalles) {

                        detalle.setPedido(pedido);

                }

                detallePedidoRepositorio.saveAll(detalles);

                pedido.setItems(detalles);

                return convertirARespuesta(pedido);

        }

        @Override
        public List<PedidoRespuesta> listarPedidos() {

                List<Pedido> pedidos = pedidoRepositorio.findAll();

                List<PedidoRespuesta> respuesta = new ArrayList<>();

                for (Pedido pedido : pedidos) {

                        respuesta.add(convertirARespuesta(pedido));

                }

                return respuesta;
        }

        @Override
        public void eliminarPedido(String id) {

                UUID uuid = UUID.fromString(id);

                Pedido pedido = pedidoRepositorio.findById(uuid)
                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                "Pedido no encontrado."));

                pedidoRepositorio.delete(pedido);
        }

        @Override
        public PedidoRespuesta actualizarEstadoPedido(
                        String id,
                        String status) {

                UUID uuid = UUID.fromString(id);

                Pedido pedido = pedidoRepositorio.findById(uuid)
                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                "Pedido no encontrado."));

                pedido.setStatus(status);

                pedidoRepositorio.save(pedido);

                return convertirARespuesta(pedido);
        }

        private PedidoRespuesta convertirARespuesta(Pedido pedido) {

                PedidoRespuesta respuesta = new PedidoRespuesta();

                respuesta.setId(pedido.getId());

                respuesta.setOrderNumber(
                                pedido.getOrderNumber());

                respuesta.setType(
                                pedido.getType());

                respuesta.setStatus(
                                pedido.getStatus());

                respuesta.setCustomerName(
                                pedido.getCustomerName());

                respuesta.setTableNumber(
                                pedido.getTableNumber());

                respuesta.setAddress(
                                pedido.getAddress());

                respuesta.setEstimatedMinutes(
                                pedido.getEstimatedMinutes());

                respuesta.setAdditionalMinutes(
                                pedido.getAdditionalMinutes());

                respuesta.setTotal(
                                pedido.getTotal());

                respuesta.setCreatedAt(
                                pedido.getCreatedAt());

                respuesta.setPaymentMethod(
                                pedido.getPaymentMethod());

                respuesta.setCashAmount(
                                pedido.getCashAmount());

                respuesta.setTransferAmount(
                                pedido.getTransferAmount());

                respuesta.setPaidAt(
                                pedido.getPaidAt());

                List<DetallePedidoRespuesta> items = new ArrayList<>();

                for (DetallePedido detalle : pedido.getItems()) {

                        DetallePedidoRespuesta item = new DetallePedidoRespuesta();

                        item.setProductId(
                                        detalle.getProducto().getId());

                        item.setProductName(
                                        detalle.getProducto().getName());

                        item.setQuantity(
                                        detalle.getQuantity());

                        item.setUnitPrice(
                                        detalle.getUnitPrice());

                        item.setSubtotal(
                                        detalle.getSubtotal());

                        items.add(item);

                }

                respuesta.setItems(items);

                return respuesta;

        }

        @Override
        public PedidoRespuesta registrarPago(
                        UUID id,
                        RegistrarPagoPeticion peticion) {

                Pedido pedido = pedidoRepositorio.findById(id)
                                .orElseThrow(() -> new RuntimeException("Pedido no encontrado."));

                pedido.setStatus("PAGADO");

                pedido.setPaymentMethod(peticion.getPaymentMethod());

                pedido.setCashAmount(peticion.getCashAmount());

                pedido.setTransferAmount(peticion.getTransferAmount());

                pedido.setPaidAt(LocalDateTime.now());

                pedidoRepositorio.save(pedido);

                return convertirARespuesta(pedido);
        }

        @Override
        public PedidoRespuesta agregarTiempo(
                        UUID id,
                        AgregarTiempoPeticion peticion) {

                Pedido pedido = pedidoRepositorio.findById(id)
                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                "Pedido no encontrado."));

                pedido.setAdditionalMinutes(
                                pedido.getAdditionalMinutes() + peticion.getMinutes());

                pedidoRepositorio.save(pedido);

                return convertirARespuesta(pedido);

        }

}