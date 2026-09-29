package com.fastmanager.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ExtraPedido extends EntidadBase {

    @ManyToOne(optional = false)
    @JoinColumn(name = "detalle_pedido_id")
    private DetallePedido detallePedido;

    @ManyToOne(optional = false)
    @JoinColumn(name = "extra_producto_id")
    private ExtraProducto extraProducto;

    @Column(nullable = false)
    private Double cantidad;

    @Column(nullable = false)
    private Double precio;

}