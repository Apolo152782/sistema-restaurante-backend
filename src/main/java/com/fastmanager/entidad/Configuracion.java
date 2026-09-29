package com.fastmanager.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Configuracion extends EntidadBase {

    @Column(nullable = false, length = 5)
    private String workdayStart = "17:00";

    @Column(nullable = false, length = 5)
    private String workdayEnd = "01:00";
}