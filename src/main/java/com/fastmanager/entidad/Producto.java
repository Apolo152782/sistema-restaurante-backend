package com.fastmanager.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Transient;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Producto extends EntidadBase {

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false, length = 80)
    private String category;

    @Column(nullable = false)
    private Boolean active;

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleReceta> detallesReceta = new ArrayList<>();

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExtraProducto> extrasProducto = new ArrayList<>();

    @Transient
    private List<Object> extras = new ArrayList<>();

    @Transient
    private String imageUrl;

    @JsonIgnore
    @OneToMany(mappedBy = "producto")
    private List<DetallePedido> detallesPedido = new ArrayList<>();

}
