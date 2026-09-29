package com.fastmanager.servicio.impl;

import com.fastmanager.repositorio.ConsumoPedidoRepositorio;
import com.fastmanager.repositorio.DetallePedidoRepositorio;
import com.fastmanager.repositorio.IngredienteRepositorio;
import com.fastmanager.repositorio.PedidoRepositorio;
import com.fastmanager.repositorio.ProductoRepositorio;
import com.fastmanager.servicio.DesperdicioServicio;
import com.fastmanager.servicio.InventarioServicio;
import com.fastmanager.servicio.PedidoServicio;

import com.fastmanager.dto.pedido.PedidoRespuesta;
import com.fastmanager.dto.pedido.RegistrarPagoPeticion;
import com.fastmanager.dto.pedido.RegistrarPedidoPeticion;
import com.fastmanager.dto.inventario.ConsumoInventarioRespuesta;
import com.fastmanager.dto.pedido.IngredientePedidoRespuesta;
import com.fastmanager.dto.pedido.ExtraPedidoRespuesta;
import com.fastmanager.dto.pedido.AgregarTiempoPeticion;
import com.fastmanager.dto.pedido.DetallePedidoRespuesta;

import com.fastmanager.excepcion.RecursoNoEncontradoException;

import com.fastmanager.entidad.DetallePedido;
import com.fastmanager.entidad.Producto;
import com.fastmanager.entidad.Pedido;
import com.fastmanager.entidad.ConsumoPedido;
import com.fastmanager.entidad.Ingrediente;
import com.fastmanager.entidad.DetalleReceta;
import com.fastmanager.entidad.ExtraPedido;
import com.fastmanager.entidad.ExtraProducto;
import com.fastmanager.repositorio.ExtraProductoRepositorio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.util.HashMap;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PedidoServicioImpl implements PedidoServicio {

        private final PedidoRepositorio pedidoRepositorio;

        private final DetallePedidoRepositorio detallePedidoRepositorio;

        private final ProductoRepositorio productoRepositorio;

        private final IngredienteRepositorio ingredienteRepositorio;

        private final InventarioServicio inventarioServicio;

        private final ConsumoPedidoRepositorio consumoPedidoRepositorio;

        private final DesperdicioServicio desperdicioServicio;

        private final ExtraProductoRepositorio extraProductoRepositorio;

        @Override
        public List<IngredientePedidoRespuesta> obtenerIngredientesPedido(UUID id) {

                Pedido pedido = pedidoRepositorio.findById(id)
                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                "Pedido no encontrado."));

                Map<UUID, IngredientePedidoRespuesta> ingredientes = new HashMap<>();

                for (DetallePedido detallePedido : pedido.getItems()) {

                        Producto producto = detallePedido.getProducto();

                        // 1. Ingredientes de la receta

                        for (DetalleReceta detalleReceta : producto.getDetallesReceta()) {

                                UUID ingredienteId = detalleReceta.getIngrediente().getId();

                                Double cantidadTotal = detalleReceta.getCantidad()
                                                * detallePedido.getQuantity();

                                if (ingredientes.containsKey(ingredienteId)) {

                                        IngredientePedidoRespuesta existente = ingredientes.get(ingredienteId);

                                        existente.setCantidad(
                                                        existente.getCantidad()
                                                                        + cantidadTotal);

                                } else {

                                        IngredientePedidoRespuesta ingrediente = new IngredientePedidoRespuesta();

                                        ingrediente.setIngredienteId(
                                                        ingredienteId);

                                        ingrediente.setNombre(
                                                        detalleReceta.getIngrediente().getName());

                                        ingrediente.setCantidad(
                                                        cantidadTotal);

                                        ingrediente.setUnidad(
                                                        detalleReceta.getIngrediente().getUnit());

                                        ingredientes.put(
                                                        ingredienteId,
                                                        ingrediente);
                                }
                        }

                        // 2. Ingredientes de los extras

                        for (ExtraPedido extraPedido : detallePedido.getExtras()) {

                                UUID ingredienteId = extraPedido.getExtraProducto()
                                                .getIngrediente()
                                                .getId();

                                Double cantidadTotal = extraPedido.getCantidad()
                                                * detallePedido.getQuantity();

                                if (ingredientes.containsKey(ingredienteId)) {

                                        IngredientePedidoRespuesta existente = ingredientes.get(ingredienteId);

                                        existente.setCantidad(
                                                        existente.getCantidad()
                                                                        + cantidadTotal);

                                } else {

                                        IngredientePedidoRespuesta ingrediente = new IngredientePedidoRespuesta();

                                        ingrediente.setIngredienteId(
                                                        ingredienteId);

                                        ingrediente.setNombre(
                                                        extraPedido.getExtraProducto()
                                                                        .getIngrediente()
                                                                        .getName());

                                        ingrediente.setCantidad(
                                                        cantidadTotal);

                                        ingrediente.setUnidad(
                                                        extraPedido.getExtraProducto()
                                                                        .getIngrediente()
                                                                        .getUnit());

                                        ingredientes.put(
                                                        ingredienteId,
                                                        ingrediente);
                                }
                        }
                }

                return new ArrayList<>(ingredientes.values());
        }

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

                        Double precioExtras = 0.0;

                        DetallePedido detalle = new DetallePedido();

                        detalle.setPedido(pedido);

                        detalle.setProducto(producto);

                        detalle.setQuantity(
                                        item.getQuantity());

                        detalle.setUnitPrice(
                                        producto.getPrice());

                        for (var extraPeticion : item.getExtras()) {

                                ExtraProducto extraProducto = extraProductoRepositorio.findById(
                                                extraPeticion.getExtraId())
                                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                                "Extra no encontrado."));

                                if (!extraProducto.getProducto()
                                                .getId()
                                                .equals(producto.getId())) {

                                        throw new IllegalStateException(
                                                        "El extra no pertenece al producto seleccionado.");
                                }

                                ExtraPedido extraPedido = new ExtraPedido();

                                extraPedido.setDetallePedido(
                                                detalle);

                                extraPedido.setExtraProducto(
                                                extraProducto);

                                extraPedido.setCantidad(
                                                extraPeticion.getCantidad());

                                extraPedido.setPrecio(
                                                extraPeticion.getPrice());

                                detalle.getExtras().add(
                                                extraPedido);

                                precioExtras += extraPeticion.getPrice();
                        }

                        Double precioUnitarioConExtras = producto.getPrice() + precioExtras;

                        Double subtotal = precioUnitarioConExtras
                                        * item.getQuantity();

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
        public PedidoRespuesta actualizarPedido(
                        UUID id,
                        RegistrarPedidoPeticion peticion) {

                Pedido pedido = pedidoRepositorio.findById(id)
                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                "Pedido no encontrado."));

                pedido.setType(
                                peticion.getType());

                pedido.setCustomerName(
                                peticion.getCustomerName());

                pedido.setTableNumber(
                                peticion.getTableNumber());

                pedido.setAddress(
                                peticion.getAddress());

                pedido.setEstimatedMinutes(
                                peticion.getEstimatedMinutes());

                Double total = 0.0;

                // Eliminar los detalles actuales
                pedido.getItems().clear();

                for (var item : peticion.getItems()) {

                        Producto producto = productoRepositorio
                                        .findById(item.getProductId())
                                        .orElseThrow(() -> new RecursoNoEncontradoException(
                                                        "Producto no encontrado."));

                        Double subtotal = producto.getPrice() * item.getQuantity();

                        DetallePedido detalle = new DetallePedido();

                        detalle.setPedido(pedido);

                        detalle.setProducto(producto);

                        detalle.setQuantity(item.getQuantity());

                        detalle.setUnitPrice(producto.getPrice());

                        detalle.setSubtotal(subtotal);

                        pedido.getItems().add(detalle);

                        total += subtotal;
                }

                pedido.setTotal(total);

                pedidoRepositorio.save(pedido);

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

                String estadoActual = pedido.getStatus();

                /*
                 * El inventario se consume solamente cuando
                 * el pedido pasa de PENDIENTE a LISTO.
                 */
                boolean puedeConsumirInventario = "LISTO".equalsIgnoreCase(status)
                                && ("PENDIENTE".equalsIgnoreCase(estadoActual)
                                                || ("CANCELADO".equalsIgnoreCase(estadoActual)
                                                                && Boolean.TRUE.equals(
                                                                                pedido.getMantenerParaVenta())));

                if (puedeConsumirInventario) {

                        List<IngredientePedidoRespuesta> ingredientes = obtenerIngredientesPedido(pedido.getId());

                        for (IngredientePedidoRespuesta item : ingredientes) {

                                Ingrediente ingrediente = ingredienteRepositorio.findById(
                                                item.getIngredienteId())
                                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                                "Ingrediente no encontrado: "
                                                                                + item.getNombre()));

                                ConsumoInventarioRespuesta consumo = inventarioServicio.consumirInventario(
                                                ingrediente,
                                                item.getCantidad());

                                ConsumoPedido consumoPedido = new ConsumoPedido();

                                consumoPedido.setPedido(pedido);

                                consumoPedido.setIngrediente(
                                                ingrediente);

                                consumoPedido.setCantidad(
                                                item.getCantidad());

                                consumoPedido.setCosto(
                                                consumo.getCosto());

                                consumoPedidoRepositorio.save(
                                                consumoPedido);

                                pedido.getConsumos().add(
                                                consumoPedido);
                        }
                }

                // LISTO → CANCELADO
                if ("LISTO".equalsIgnoreCase(estadoActual)
                                && "CANCELADO".equalsIgnoreCase(status)) {

                        desperdicioServicio.registrarDesperdicioPorCancelacion(
                                        pedido.getId());
                }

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

                respuesta.setMantenerParaVenta(
                                pedido.getMantenerParaVenta());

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

                        List<ExtraPedidoRespuesta> extras = detalle.getExtras()
                                        .stream()
                                        .map(extraPedido -> {

                                                ExtraPedidoRespuesta extraRespuesta = new ExtraPedidoRespuesta();

                                                extraRespuesta.setExtraId(
                                                                extraPedido.getExtraProducto().getId());

                                                extraRespuesta.setIngredienteId(
                                                                extraPedido.getExtraProducto()
                                                                                .getIngrediente()
                                                                                .getId());

                                                extraRespuesta.setName(
                                                                extraPedido.getExtraProducto()
                                                                                .getIngrediente()
                                                                                .getName());

                                                extraRespuesta.setCantidad(
                                                                extraPedido.getCantidad());

                                                extraRespuesta.setPrice(
                                                                extraPedido.getPrecio());

                                                return extraRespuesta;
                                        })
                                        .toList();

                        item.setExtras(extras);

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

        @Override
        public PedidoRespuesta cancelarManteniendoParaVenta(UUID id) {

                Pedido pedido = pedidoRepositorio.findById(id)
                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                "Pedido no encontrado."));

                pedido.setStatus("CANCELADO");

                pedido.setMantenerParaVenta(true);

                pedidoRepositorio.save(pedido);

                return convertirARespuesta(pedido);
        }

}