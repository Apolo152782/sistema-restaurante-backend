package com.fastmanager.entidad;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class LoteIngrediente extends EntidadBase {

    @Column(nullable = false)
    private LocalDate purchaseDate;

    @Column(nullable = false)
    private Double quantity;

    @Column(nullable = false)
    private Double remainingQuantity;

    @Column(nullable = false)
    private Double unitCost;

    private LocalDate expirationDate;

    @Column(length = 100)
    private String purchaseOrderId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingrediente_id")
    @JsonIgnore
    private Ingrediente ingrediente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orden_compra_id")
    @JsonIgnore
    private OrdenCompra ordenCompra;

}