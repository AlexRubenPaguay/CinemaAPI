package com.cine.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateBusquedaDTO {
    private Long idPelicula;
    private String nombrePelicula;
    private Double duracion;
    private Boolean estadoPelicula;
    private Long idCartelera;
    private Date fechaPublicacion;
    private Date fechaFin;
    private Boolean estadoCartelera;
    private Long idSala;
    private String nombreSala;
    private Boolean estadoSala;
    private Long cantidadPeliculas;

    public TemplateBusquedaDTO(Long idPelicula, String nombrePelicula, Double duracion, Boolean estadoPelicula, Long idCartelera, Date fechaPublicacion, Date fechaFin, Boolean estadoCartelera, Long idSala, String nombreSala, Boolean estadoSala) {
        this.idPelicula = idPelicula;
        this.nombrePelicula = nombrePelicula;
        this.duracion = duracion;
        this.estadoPelicula = estadoPelicula;
        this.idCartelera = idCartelera;
        this.fechaPublicacion = fechaPublicacion;
        this.fechaFin = fechaFin;
        this.estadoCartelera = estadoCartelera;
        this.idSala = idSala;
        this.nombreSala = nombreSala;
        this.estadoSala = estadoSala;
    }

    public TemplateBusquedaDTO(String nombrePelicula, String nombreSala) {
        this.nombrePelicula = nombrePelicula;
        this.nombreSala = nombreSala;
    }
}
