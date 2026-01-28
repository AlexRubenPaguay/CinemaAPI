package com.cine.Errores;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Respuesta {
    @JsonProperty("success")
    private Boolean success;
    @JsonProperty("mensaje")
    private String mensaje;
    @JsonProperty("fecha")
    private LocalDateTime fecha;
    @JsonProperty("errores")
    private List<String> errores;
}
