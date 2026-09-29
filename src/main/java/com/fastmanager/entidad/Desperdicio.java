package com.fastmanager.entidad;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Desperdicio extends EntidadBase {

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false, length = 100)
    private String motivo;

    @Column(nullable = false, length = 30)
    private String tipo;

    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @OneToMany(mappedBy = "desperdicio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleDesperdicio> detalles = new ArrayList<>();

}