package com.fastmanager.dto.producto;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class RegistrarProductoPeticion {

    private String name;

    private Double price;

    private String category;

    private Boolean active;

    private List<DetalleRecetaPeticion> recipe = new ArrayList<>();

    private List<ExtraProductoPeticion> extras = new ArrayList<>();

}