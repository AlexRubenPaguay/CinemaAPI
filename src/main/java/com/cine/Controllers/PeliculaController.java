package com.cine.Controllers;

import com.cine.DTO.PeliculaDTO;
import com.cine.DTO.TemplateBusquedaDTO;
import com.cine.Services.IPeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pelicula/")
public class PeliculaController {

    @Autowired
    private IPeliculaService _service;

    @GetMapping("listar")
    private ResponseEntity<List<PeliculaDTO>> getlistar() {
        return _service.listarPeliculas();
    }

    @PostMapping(value = "crear", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    private ResponseEntity<?> guardar(@RequestBody PeliculaDTO peliculaDTO) {
        return _service.guardar(peliculaDTO);
    }

    @PutMapping(value = "editar/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    private ResponseEntity<?> editar(@PathVariable Long id, @RequestBody PeliculaDTO peliculaDTO) {
        return _service.editar(id, peliculaDTO);
    }

    @PutMapping("eliminar")
    private ResponseEntity<?> eliminar(@RequestBody PeliculaDTO peliculaDTO) {
        return _service.eliminar(peliculaDTO);
    }

    @PostMapping("buscarPelicula/{nombrePelicula}/{idSala}")
    private ResponseEntity<List<TemplateBusquedaDTO>> buscarPelicula(@PathVariable String nombrePelicula, @PathVariable Long idSala) {
        return _service.buscarPelicula(nombrePelicula, idSala);
    }

    @PostMapping("buscarPeliculaBySala/{nombreSala}")
    private ResponseEntity<List<TemplateBusquedaDTO>> buscarPeliculabySala(@PathVariable String nombreSala) {
        return _service.buscarPeliculaBySala(nombreSala);
    }

    @PostMapping("obtenerCantidadPeliculas/{fecha_publicacion}")
    private ResponseEntity<List<TemplateBusquedaDTO>> cantidadPeliculas(@PathVariable LocalDate fecha_publicacion) {
        return _service.obtenerCantidadPeliculas(fecha_publicacion);
    }
}
