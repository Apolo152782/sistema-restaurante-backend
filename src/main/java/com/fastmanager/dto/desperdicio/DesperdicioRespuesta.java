package com.fastmanager.dto.desperdicio;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class DesperdicioRespuesta {

    private UUID id;

    private LocalDateTime fecha;

    private String motivo;

    private String tipo;

    private String pedido;

    private List<DetalleDesperdicioRespuesta> detalles;

}