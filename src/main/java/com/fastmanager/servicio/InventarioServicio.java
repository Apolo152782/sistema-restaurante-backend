package com.fastmanager.servicio;

import com.fastmanager.dto.inventario.ConsumoInventarioRespuesta;
import java.time.LocalDate;

import com.fastmanager.entidad.Ingrediente;

public interface InventarioServicio {

    void agregarLote(
            Ingrediente ingrediente,
            Double cantidad,
            Double costoUnitario,
            LocalDate fechaCompra,
            LocalDate fechaVencimiento,
            String numeroOrden);

    ConsumoInventarioRespuesta consumirInventario(
            Ingrediente ingrediente,
            Double cantidad);

}