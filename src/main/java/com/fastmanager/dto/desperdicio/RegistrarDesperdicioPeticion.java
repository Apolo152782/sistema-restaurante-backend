package com.fastmanager.dto.desperdicio;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class RegistrarDesperdicioPeticion {

    private UUID pedidoId;

    private String motivo;

    private String tipo;

    private List<DetalleDesperdicioPeticion> detalles;

}