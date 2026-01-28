package com.cine.Data_Test;

import org.springframework.stereotype.Component;

@Component
public class Load_Data_Test {

    public String crearFuncion1() {
        String funcion1 = """
                DROP FUNCTION IF EXISTS cine.fn_cantidad_peliculas(date);
                
                CREATE OR REPLACE FUNCTION cine.fn_cantidad_peliculas(p_fecha_publicacion date DEFAULT CURRENT_DATE)
                 RETURNS TABLE(id_pelicula bigint, pelicula character varying, duracion double precision, estado_pelicula boolean, cantidad_peliculas bigint)
                 LANGUAGE plpgsql
                AS $$
                	BEGIN
                return query	
                	select 
                	p.id_pelicula::BIGINT,p.nombre as pelicula,p.duracion,p.estado as estado_pelicula,
                	count(*) over() as cantidad_peliculas
                	--c.id_cartelera ,c.fecha_publicacion ,c.fecha_fin,c.estado as estado_cartelera,
                	-- sc.id_sala,sc.nombre as nombre_sala,sc.estado as estado_sala
                from
                	cine.pelicula p
                inner join cine.cartelera c on
                	p.id_pelicula = c.id_pelicula
                inner join cine.sala_cine sc on
                	sc.id_sala = c.id_sala
                	where c.fecha_publicacion::date<=p_fecha_publicacion
                	group  by p.id_pelicula,p.nombre,p.duracion,p.estado
                	order  by p.id_pelicula
                	;	
                	END;
                $$;
                """;
        return funcion1;
    }

    public String crearFuncion2() {
        String funcion2 = """
                DROP FUNCTION IF EXISTS cine.fn_buscarpelicula_por_nombresala(varchar);
                
                CREATE OR REPLACE FUNCTION cine.fn_buscarpelicula_por_nombresala(p_nombre_sala character varying DEFAULT NULL::character varying)
                 RETURNS TABLE(pelicula character varying, nombre_sala character varying)
                 LANGUAGE plpgsql
                AS $$
                begin
                	return query
                    select
                	coalesce (p.nombre,'No tiene películas asignadas') as pelicula,
                	sc.nombre as nombre_sala
                from
                	cine.pelicula p
                 join cine.cartelera c on
                	p.id_pelicula = c.id_pelicula
                right join cine.sala_cine sc on
                	sc.id_sala = c.id_sala
                	where sc.nombre=p_nombre_sala or p_nombre_sala is null ;
                
                END;
                $$
                """;
        return funcion2;
    }

}
