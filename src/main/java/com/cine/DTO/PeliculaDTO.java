package com.cine.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PeliculaDTO {
    private Long id_pelicula;
    @NotBlank(message = "El nombre es requerido")
    @NotNull(message = "El nombre no puede ser nulo")
    @NotEmpty(message = "El nombre no puede ser vacio")
    @Size(min = 5, max = 50, message = "El nombre debe tener de 5 a 50 caracteres")
    @Column(length = 50, nullable = false)
    private String nombre;
    private Double duracion;
    private Boolean estado;
}
