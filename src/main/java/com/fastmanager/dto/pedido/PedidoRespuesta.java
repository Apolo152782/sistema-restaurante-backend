package com.fastmanager.dto.pedido;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class PedidoRespuesta {

    private UUID id;

    private String orderNumber;

    private String type;

    private String status;

    private String customerName;

    private String tableNumber;

    private String address;

    private Integer estimatedMinutes;

    private Integer additionalMinutes;

    private Double total;

    private LocalDateTime createdAt;

    // Sesion de pago
    private String paymentMethod;

    private Double cashAmount;

    private Double transferAmount;

    private LocalDateTime paidAt;

    private Boolean mantenerParaVenta;

    private List<DetallePedidoRespuesta> items;

}