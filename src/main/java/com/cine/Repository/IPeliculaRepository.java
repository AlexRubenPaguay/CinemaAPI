package com.cine.Repository;

import com.cine.DTO.TemplateBusquedaDTO;
import com.cine.Entities.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IPeliculaRepository extends JpaRepository<Pelicula, Long> {
    @Query(value = "SELECT * FROM cine.fn_buscar_pelicula(:p_nombre_pelicula,:p_id_sala)", nativeQuery = true)
    public List<TemplateBusquedaDTO> buscarPelicula(
            @Param("p_nombre_pelicula") String nombrePelicula,
            @Param("p_id_sala") Long idSala);

    @Query(value = "SELECT * FROM cine.fn_buscarpelicula_por_nombresala(:p_nombre_sala)", nativeQuery = true)
    public List<TemplateBusquedaDTO> buscarPeliculaBySala(
            @Param("p_nombre_sala") String nombrePelicula);


    @Query(value = "SELECT * FROM cine.fn_cantidad_peliculas(:p_fecha_publicacion)", nativeQuery = true)
    public List<Object[]> obtenerPeliculasByFechaPublicacion(
            @Param("p_fecha_publicacion") LocalDate fecha_publicacion);
}
