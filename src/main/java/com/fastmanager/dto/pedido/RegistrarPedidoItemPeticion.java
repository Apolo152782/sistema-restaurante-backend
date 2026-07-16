package com.fastmanager.dto.pedido;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class RegistrarPedidoItemPeticion {

    private UUID productId;

    private Integer quantity;

}