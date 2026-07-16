package com.fastmanager.dto.pedido;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RegistrarPedidoPeticion {

    private String type;

    private String customerName;

    private String tableNumber;

    private String address;

    private Integer estimatedMinutes;

    private List<RegistrarPedidoItemPeticion> items;

}