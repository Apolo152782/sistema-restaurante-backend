package com.fastmanager.dto.pedido;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class DetallePedidoRespuesta {

    private UUID productId;

    private String productName;

    private Integer quantity;

    private Double unitPrice;

    private Double subtotal;

    private List<ExtraPedidoRespuesta> extras = new ArrayList<>();
}