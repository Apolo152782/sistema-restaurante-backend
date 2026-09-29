package com.fastmanager.dto.desperdicio;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DetalleDesperdicioRespuesta {

    private String ingrediente;

    private Double cantidad;

    private Double costo;

    private String unidad;

}