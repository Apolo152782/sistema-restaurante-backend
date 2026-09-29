package com.fastmanager.dto.pedido;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ExtraPedidoRespuesta {

    private UUID extraId;

    private UUID ingredienteId;

    private String name;

    private Double cantidad;

    private Double price;

}