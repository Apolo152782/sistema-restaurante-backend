package com.fastmanager.dto.compra;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;
import java.util.List;

@Getter
@Setter

public class CompraRespuestaDTO {

    private UUID id;

    private String orderNumber;

    private String supplier;

    private LocalDate date;

    private Double totalCost;

    private String status;

    private List<DetalleCompraRespuestaDTO> items;

}