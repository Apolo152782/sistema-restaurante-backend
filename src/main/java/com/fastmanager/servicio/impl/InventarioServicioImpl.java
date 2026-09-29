package com.fastmanager.servicio.impl;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.fastmanager.entidad.Ingrediente;
import com.fastmanager.entidad.LoteIngrediente;
import com.fastmanager.repositorio.LoteIngredienteRepositorio;
import com.fastmanager.servicio.InventarioServicio;
import com.fastmanager.dto.inventario.ConsumoInventarioRespuesta;

import lombok.RequiredArgsConstructor;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventarioServicioImpl
        implements InventarioServicio {

    private final LoteIngredienteRepositorio loteIngredienteRepositorio;

    @Override
    public void agregarLote(
            Ingrediente ingrediente,
            Double cantidad,
            Double costoUnitario,
            LocalDate fechaCompra,
            LocalDate fechaVencimiento,
            String numeroOrden) {

        LoteIngrediente lote = new LoteIngrediente();

        lote.setIngrediente(ingrediente);

        lote.setOrdenCompra(null);

        lote.setPurchaseDate(fechaCompra);

        lote.setQuantity(cantidad);

        lote.setRemainingQuantity(cantidad);

        lote.setUnitCost(costoUnitario);

        lote.setExpirationDate(fechaVencimiento);

        lote.setPurchaseOrderId(numeroOrden);

        loteIngredienteRepositorio.save(lote);

    }

    private String formatearCantidad(Double cantidad) {

        if (cantidad == null) {
            return "0";
        }

        if (cantidad % 1 == 0) {
            return String.valueOf(cantidad.intValue());
        }

        return String.valueOf(cantidad);
    }

    @Override
    public ConsumoInventarioRespuesta consumirInventario(
            Ingrediente ingrediente,
            Double cantidad) {

        List<LoteIngrediente> lotes = loteIngredienteRepositorio
                .findByIngredienteOrderByPurchaseDateAsc(
                        ingrediente);

        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad a consumir debe ser mayor que cero.");
        }

        Double disponibleTotal = lotes.stream()
                .mapToDouble(LoteIngrediente::getRemainingQuantity)
                .sum();
        if (disponibleTotal < cantidad) {
            throw new IllegalStateException(
                    "Inventario insuficiente para el ingrediente: "
                            + ingrediente.getName()
                            + ". Disponible: "
                            + formatearCantidad(disponibleTotal)
                            + ", solicitado: "
                            + formatearCantidad(cantidad));
        }

        Double restante = cantidad;
        Double costoTotal = 0.0;

        for (LoteIngrediente lote : lotes) {

            if (restante <= 0) {
                break;
            }

            double disponible = lote.getRemainingQuantity();

            if (disponible <= 0) {
                continue;
            }

            double consumir = Math.min(
                    disponible,
                    restante);

            lote.setRemainingQuantity(
                    disponible - consumir);

            loteIngredienteRepositorio.save(lote);

            costoTotal += consumir * lote.getUnitCost();

            restante -= consumir;
        }

        ConsumoInventarioRespuesta respuesta = new ConsumoInventarioRespuesta();

        respuesta.setCantidadConsumida(cantidad);
        respuesta.setCosto(costoTotal);

        return respuesta;
    }
}