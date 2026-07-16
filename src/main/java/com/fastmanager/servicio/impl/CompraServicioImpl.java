package com.fastmanager.servicio.impl;

import com.fastmanager.dto.compra.CompraRespuestaDTO;
import com.fastmanager.dto.compra.DetalleCompraRespuestaDTO;
import com.fastmanager.dto.compra.RegistrarCompraPeticion;
import com.fastmanager.dto.compra.RegistrarCompraRespuesta;
import com.fastmanager.entidad.DetalleCompra;
import com.fastmanager.entidad.Ingrediente;
import com.fastmanager.entidad.LoteIngrediente;
import com.fastmanager.entidad.OrdenCompra;
import com.fastmanager.repositorio.OrdenCompraRepositorio;
import com.fastmanager.repositorio.DetalleCompraRepositorio;
import com.fastmanager.repositorio.LoteIngredienteRepositorio;
import com.fastmanager.servicio.CompraServicio;
import com.fastmanager.servicio.IngredienteServicio;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CompraServicioImpl implements CompraServicio {

        private final OrdenCompraRepositorio ordenCompraRepositorio;

        private final LoteIngredienteRepositorio loteIngredienteRepositorio;

        private final IngredienteServicio ingredienteServicio;

        private final DetalleCompraRepositorio detalleCompraRepositorio;

        @Override
        public RegistrarCompraRespuesta registrarCompra(
                        RegistrarCompraPeticion peticion) {

                OrdenCompra ordenCompra = new OrdenCompra();

                ordenCompra.setProveedor(
                                peticion.getProveedor());

                ordenCompra.setFecha(
                                peticion.getFecha());

                ordenCompra.setFechaVencimiento(
                                peticion.getFechaVencimiento());

                ordenCompra.setEstado("RECIBIDA");

                ordenCompra.setNumeroOrden(
                                "OC-" + System.currentTimeMillis());

                Double costoTotal = peticion.getItems()
                                .stream()
                                .mapToDouble(item -> item.getPrecioTotal())
                                .sum();

                ordenCompra.setCostoTotal(costoTotal);

                ordenCompra = ordenCompraRepositorio.save(ordenCompra);

                for (var item : peticion.getItems()) {

                        Ingrediente ingrediente = ingredienteServicio.obtenerPorId(
                                        item.getIngredienteId());

                        DetalleCompra detalleCompra = new DetalleCompra();

                        detalleCompra.setOrdenCompra(
                                        ordenCompra);

                        detalleCompra.setIngrediente(
                                        ingrediente);

                        detalleCompra.setCantidad(
                                        item.getCantidad());

                        detalleCompra.setPrecioTotal(
                                        item.getPrecioTotal());

                        detalleCompra.setCostoUnitario(
                                        item.getPrecioTotal() / item.getCantidad());

                        ordenCompra.getDetalles().add(detalleCompra);

                        detalleCompraRepositorio.save(
                                        detalleCompra);

                        LoteIngrediente lote = new LoteIngrediente();

                        lote.setIngrediente(
                                        ingrediente);

                        lote.setOrdenCompra(
                                        ordenCompra);

                        lote.setPurchaseDate(
                                        peticion.getFecha());

                        lote.setQuantity(
                                        item.getCantidad());

                        lote.setRemainingQuantity(
                                        item.getCantidad());

                        lote.setUnitCost(
                                        detalleCompra.getCostoUnitario());

                        lote.setExpirationDate(
                                        peticion.getFechaVencimiento());

                        lote.setPurchaseOrderId(
                                        ordenCompra.getNumeroOrden());

                        loteIngredienteRepositorio.save(
                                        lote);

                }

                RegistrarCompraRespuesta respuesta = new RegistrarCompraRespuesta();

                respuesta.setMensaje("Compra registrada correctamente.");

                respuesta.setNumeroOrden(
                                ordenCompra.getNumeroOrden());

                return respuesta;

        }

        @Override
        public List<CompraRespuestaDTO> listarCompras() {

                return ordenCompraRepositorio.findAllByOrderByFechaCreacionDesc()
                                .stream()
                                .map(orden -> {

                                        CompraRespuestaDTO dto = new CompraRespuestaDTO();

                                        dto.setId(
                                                        orden.getId());

                                        dto.setOrderNumber(
                                                        orden.getNumeroOrden());

                                        dto.setSupplier(
                                                        orden.getProveedor());

                                        dto.setDate(
                                                        orden.getFecha());

                                        dto.setTotalCost(
                                                        orden.getCostoTotal());

                                        dto.setStatus(
                                                        orden.getEstado());

                                        List<DetalleCompraRespuestaDTO> items =

                                                        orden.getDetalles()
                                                                        .stream()
                                                                        .map(detalle -> {

                                                                                DetalleCompraRespuestaDTO item = new DetalleCompraRespuestaDTO();

                                                                                item.setIngredientId(
                                                                                                detalle.getIngrediente()
                                                                                                                .getId());

                                                                                item.setQuantity(
                                                                                                detalle.getCantidad());

                                                                                item.setTotalPrice(
                                                                                                detalle.getPrecioTotal());

                                                                                item.setUnitCost(
                                                                                                detalle.getCostoUnitario());
                                                                                return item;

                                                                        })
                                                                        .toList();

                                        dto.setItems(items);

                                        return dto;

                                })
                                .toList();

        }

}