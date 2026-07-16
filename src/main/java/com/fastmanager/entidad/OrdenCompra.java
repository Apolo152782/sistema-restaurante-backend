package com.fastmanager.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class OrdenCompra extends EntidadBase {

    @Column(nullable = false, length = 120)
    private String proveedor;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column
    private LocalDate fechaVencimiento;

    @Column(nullable = false, length = 20)
    private String numeroOrden;

    @Column(nullable = false)
    private Double costoTotal;

    @Column(nullable = false, length = 30)
    private String estado;

    @OneToMany(mappedBy = "ordenCompra", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleCompra> detalles = new ArrayList<>();

}