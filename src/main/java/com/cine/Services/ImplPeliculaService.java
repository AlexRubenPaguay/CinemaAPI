package com.cine.Services;

import com.cine.DTO.PeliculaDTO;
import com.cine.DTO.TemplateBusquedaDTO;
import com.cine.Entities.Pelicula;
import com.cine.Errores.Respuesta;
import com.cine.Repository.IPeliculaRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class ImplPeliculaService implements IPeliculaService {
    @Autowired
    private IPeliculaRepository _repository;
    private final ModelMapper _mapper = new ModelMapper();


    @Override
    public ResponseEntity<List<PeliculaDTO>> listarPeliculas() {
        try {
            List<Pelicula> peliculas = _repository.findAll();
            if (peliculas.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            List<PeliculaDTO> peliculasDTO = peliculas.stream().map(this::toDTO).filter(pelicula -> pelicula.getEstado().equals(true)).toList();
            return ResponseEntity.ok(peliculasDTO);
        } catch (Exception e) {
            log.error("Error al obtner lista de películas: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    public ResponseEntity<?> guardar(PeliculaDTO peliculaDTO) {
        try {
            if (peliculaDTO == null) {
                Respuesta _response = Respuesta.builder().success(false).mensaje("Error de validación...").fecha(LocalDateTime.now()).build();
                return ResponseEntity.badRequest().contentType(MediaType.APPLICATION_JSON).body(_response);
            }
            _repository.save(this.toEntity(peliculaDTO));
            Respuesta _response = Respuesta.builder().success(true).mensaje("Película guardada exitosamente...").fecha(LocalDateTime.now()).build();
            return ResponseEntity.status(HttpStatus.CREATED).contentType(MediaType.APPLICATION_JSON).body(_response);
        } catch (Exception e) {
            log.error("Error al guardar la película");
            Respuesta _response = Respuesta.builder().success(false).mensaje("Error al guardar la película: " + e.getMessage()).fecha(LocalDateTime.now()).errores(List.of(e.getMessage())).build();
            return ResponseEntity.internalServerError().contentType(MediaType.APPLICATION_JSON).body(_response);
        }
    }

    @Override
    public ResponseEntity<?> eliminar(PeliculaDTO peliculaDTO) {
        try {
            peliculaDTO.setEstado(false);
            _repository.save(this.toEntity(peliculaDTO));
            Respuesta _response = Respuesta.builder().success(true).mensaje("La película se ha eliminado correctamente...").fecha(LocalDateTime.now()).build();
            return ResponseEntity.ok(_response);
        } catch (Exception e) {
            log.error("Error al eliminar la película: " + e.getMessage());
            Respuesta _response = Respuesta.builder().success(false).mensaje("Error : Al eliminar la película ->" + e.getMessage()).fecha(LocalDateTime.now()).build();
            return ResponseEntity.internalServerError().body(_response);
        }
    }

    @Override
    public ResponseEntity<?> editar(Long id, PeliculaDTO peliculaDTO) {

        try {
            Optional<Pelicula> peliculaExistente = _repository.findById(id);
            if (peliculaExistente.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            Pelicula peliculaActualizada = _repository.save(this.fromEntitytoEntity(peliculaExistente.get(), this.toEntity(peliculaDTO)));
            return ResponseEntity.ok(this.toDTO(peliculaActualizada));
        } catch (Exception e) {
            log.error("Error al actualizar la película: " + e.getMessage());
            Respuesta _response = Respuesta.builder().success(false).mensaje("Error al editar película").fecha(LocalDateTime.now()).errores(List.of(e.getMessage())).build();
            return ResponseEntity.internalServerError().contentType(MediaType.APPLICATION_JSON).body(_response);
        }
    }

    @Override
    public ResponseEntity<List<TemplateBusquedaDTO>> buscarPelicula(String nombrePelicula, Long idSala) {
        try {
            List<TemplateBusquedaDTO> peliculasByPeliculaSala = _repository.buscarPelicula(nombrePelicula, idSala);
            if (peliculasByPeliculaSala.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(peliculasByPeliculaSala);
        } catch (Exception e) {
            log.error("Error al obtner lista de películas por nombre de película e id de sala: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    public ResponseEntity<List<TemplateBusquedaDTO>> buscarPeliculaBySala(String nombreSala) {
        try {
            List<TemplateBusquedaDTO> peliculasBySala = _repository.buscarPeliculaBySala(nombreSala);
            if (peliculasBySala.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(peliculasBySala);
        } catch (Exception e) {
            log.error("Error al obtner lista de películas por nombre de sala " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    public ResponseEntity<List<TemplateBusquedaDTO>> obtenerCantidadPeliculas(LocalDate fechaPublicacion) {
        try {
            List<Object[]> cantidadPeliculasByFechaPublicacion = _repository.obtenerPeliculasByFechaPublicacion(fechaPublicacion);
            if (cantidadPeliculasByFechaPublicacion.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            //con mapper se transforma de Object[] a TemplateBusquedaDTO
            List<TemplateBusquedaDTO> listaCantidadPeliculas = cantidadPeliculasByFechaPublicacion
                    .stream()
                    .map(this::fromObjecttoDTO)
                    .toList();
            return ResponseEntity.ok(listaCantidadPeliculas);
        } catch (Exception e) {
            log.error("Error al obtner la cantidad de películas por fecha de publicación " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private TemplateBusquedaDTO fromObjecttoDTO(Object[] pelicula) {
        return TemplateBusquedaDTO
                .builder()
                .idPelicula((Long) pelicula[0])
                .nombrePelicula((String) pelicula[1])
                .duracion((Double) pelicula[2])
                .estadoPelicula((Boolean) pelicula[3])
                .cantidadPeliculas((Long) pelicula[4])
                .build();

    }

    private PeliculaDTO toDTO(Pelicula pelicula) {
        return PeliculaDTO
                .builder()
                .id_pelicula(pelicula.getId_pelicula())
                .nombre(pelicula.getNombre())
                .duracion(pelicula.getDuracion())
                .estado(pelicula.getEstado())
                .build();
    }

    private Pelicula toEntity(PeliculaDTO peliculaDTO) {
        return Pelicula
                .builder()
                .id_pelicula(peliculaDTO.getId_pelicula())
                .nombre(peliculaDTO.getNombre())
                .duracion(peliculaDTO.getDuracion())
                .estado(peliculaDTO.getEstado())
                .build();
    }

    private Pelicula fromEntitytoEntity(Pelicula peliculaBuscada, Pelicula peliculaEditada) {
        peliculaBuscada.setId_pelicula(peliculaEditada.getId_pelicula());
        peliculaBuscada.setNombre(peliculaEditada.getNombre());
        peliculaBuscada.setDuracion(peliculaEditada.getDuracion());
        peliculaBuscada.setEstado(peliculaEditada.getEstado());
        return peliculaBuscada;
    }

}
