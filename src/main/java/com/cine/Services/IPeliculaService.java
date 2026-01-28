package com.cine.Services;

import com.cine.DTO.PeliculaDTO;
import com.cine.DTO.TemplateBusquedaDTO;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

public interface IPeliculaService {
    ResponseEntity<List<PeliculaDTO>> listarPeliculas();

    ResponseEntity<?> guardar(PeliculaDTO peliculaDTO);

    ResponseEntity<?> eliminar(PeliculaDTO peliculaDTO);

    ResponseEntity<?> editar(Long id, PeliculaDTO peliculaDTO);

    ResponseEntity<List<TemplateBusquedaDTO>> buscarPelicula(String nombrePelicula, Long idSala);

    ResponseEntity<List<TemplateBusquedaDTO>> buscarPeliculaBySala(String nombreSala);

    ResponseEntity<List<TemplateBusquedaDTO>> obtenerCantidadPeliculas(LocalDate fechaPublicacion);
}
