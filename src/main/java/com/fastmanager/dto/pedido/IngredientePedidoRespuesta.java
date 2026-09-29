package com.fastmanager.dto.pedido;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class IngredientePedidoRespuesta {

    private UUID ingredienteId;

    private String nombre;

    private Double cantidad;

    private String unidad;

}