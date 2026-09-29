package com.fastmanager.dto.configuracion;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConfiguracionRespuesta {

    private String workdayStart;
    private String workdayEnd;
}