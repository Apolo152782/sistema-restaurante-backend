package com.fastmanager.dto.producto;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class ProductoRespuesta {

    private UUID id;

    private String name;

    private Double price;

    private String category;

    private Boolean active;

    private List<DetalleRecetaRespuesta> recipe = new ArrayList<>();

    private List<ExtraProductoRespuesta> extras = new ArrayList<>();

}