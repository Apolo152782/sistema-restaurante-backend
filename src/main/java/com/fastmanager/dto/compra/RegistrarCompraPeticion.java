package com.fastmanager.dto.compra;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class RegistrarCompraPeticion {

    private String proveedor;

    private LocalDate fecha;

    private LocalDate fechaVencimiento;

    private List<ItemCompraPeticion> items;

}