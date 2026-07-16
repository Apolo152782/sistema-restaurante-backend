package com.fastmanager.dto.producto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class DetalleRecetaPeticion {

    private UUID ingredienteId;

    private Double cantidad;

}