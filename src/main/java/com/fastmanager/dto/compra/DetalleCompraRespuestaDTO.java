package com.fastmanager.dto.compra;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter

public class DetalleCompraRespuestaDTO {

    private UUID ingredientId;

    private Double quantity;

    private Double totalPrice;

    private Double unitCost;

}