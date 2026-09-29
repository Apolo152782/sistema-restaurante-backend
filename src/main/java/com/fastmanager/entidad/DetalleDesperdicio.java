package com.fastmanager.entidad;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class DetalleDesperdicio extends EntidadBase {

    @ManyToOne(optional = false)
    @JoinColumn(name = "desperdicio_id")
    private Desperdicio desperdicio;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ingrediente_id")
    private Ingrediente ingrediente;

    @Column(nullable = false)
    private Double cantidad;

    @Column(nullable = false)
    private Double costo;

}