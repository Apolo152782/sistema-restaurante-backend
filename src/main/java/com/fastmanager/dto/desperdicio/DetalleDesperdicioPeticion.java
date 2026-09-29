package com.fastmanager.dto.desperdicio;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class DetalleDesperdicioPeticion {

    private UUID ingredienteId;

    private Double cantidad;

}