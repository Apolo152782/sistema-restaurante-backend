package com.fastmanager.dto.pedido;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ExtraPedidoPeticion {

    private UUID extraId;

    private UUID ingredienteId;

    private Double cantidad;

    private Double price;

}