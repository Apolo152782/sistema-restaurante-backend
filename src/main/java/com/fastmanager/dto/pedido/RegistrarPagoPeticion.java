package com.fastmanager.dto.pedido;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistrarPagoPeticion {

    private String paymentMethod;

    private Double cashAmount;

    private Double transferAmount;

}