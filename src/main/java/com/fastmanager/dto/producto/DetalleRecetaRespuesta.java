package com.fastmanager.dto.producto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class DetalleRecetaRespuesta {

    private UUID ingredienteId;

    private String ingredienteNombre;

    private Double cantidad;

}