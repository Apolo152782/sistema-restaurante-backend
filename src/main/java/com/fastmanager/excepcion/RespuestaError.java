package com.fastmanager.excepcion;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class RespuestaError {

    private LocalDateTime fecha;

    private Integer codigo;

    private String error;

    private String mensaje;

}