package com.fastmanager.dto.producto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ExtraProductoRespuesta {

    private UUID id;

    private UUID ingredienteId;

    private String name;

    private Double cantidad;

    private Double price;

}