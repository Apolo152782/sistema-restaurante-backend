package com.fastmanager.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class DetalleCompra extends EntidadBase {

    @ManyToOne(optional = false)
    @JoinColumn(name = "orden_compra_id")
    private OrdenCompra ordenCompra;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ingrediente_id")
    private Ingrediente ingrediente;

    @Column(nullable = false)
    private Double cantidad;

    @Column(nullable = false)
    private Double precioTotal;

    @Column(nullable = false)
    private Double costoUnitario;

}