package com.fastmanager.entidad;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Pedido extends EntidadBase {

    @Column(nullable = false, length = 20)
    private String orderNumber;

    @Column(nullable = false, length = 30)
    private String type;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(nullable = false)
    private Boolean mantenerParaVenta = false;

    @Column(length = 120)
    private String customerName;

    @Column(length = 20)
    private String tableNumber;

    @Column(length = 250)
    private String address;

    @Column(nullable = false)
    private Integer estimatedMinutes;

    @Column(nullable = false)
    private Integer additionalMinutes;

    @Column(nullable = false)
    private Double total;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    // Entidades de la parte de pago
    @Column(length = 30)
    private String paymentMethod;

    private Double cashAmount;

    private Double transferAmount;

    private LocalDateTime paidAt;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetallePedido> items = new ArrayList<>();

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConsumoPedido> consumos = new ArrayList<>();

}