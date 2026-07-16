package com.fastmanager.dto.compra;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ItemCompraPeticion {

    private UUID ingredienteId;

    private Double cantidad;

    private Double precioTotal;

}