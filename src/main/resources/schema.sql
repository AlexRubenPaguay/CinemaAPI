DROP FUNCTION IF EXISTS cine.fn_buscar_pelicula(varchar, int8);

CREATE FUNCTION cine.fn_buscar_pelicula(p_nombre_pelicula character varying DEFAULT NULL::character varying, p_id_sala bigint DEFAULT NULL::bigint)
 RETURNS TABLE(id_pelicula bigint, pelicula character varying, duracion double precision, estado_pelicula boolean, id_cartelera bigint, fecha_publicacion timestamp without time zone, fecha_fin timestamp without time zone, estado_cartelera boolean, id_sala bigint, nombre_sala character varying, estado_sala boolean)
 LANGUAGE plpgsql
AS $$
begin
	return query	
	select
	p.id_pelicula::BIGINT,p.nombre as pelicula,p.duracion,p.estado as estado_pelicula,
	c.id_cartelera ,c.fecha_publicacion ,c.fecha_fin,c.estado as estado_cartelera, 
	 sc.id_sala,sc.nombre as nombre_sala,sc.estado as estado_sala
from
	cine.pelicula p
inner join cine.cartelera c on
	p.id_pelicula = c.id_cartelera
inner join cine.sala_cine sc on
	sc.id_sala = c.id_sala
	where
	p.estado=true  
	and sc.estado=true
	and (p_nombre_pelicula is null or p.nombre=p_nombre_pelicula)
	and (p_id_sala is null or sc.id_sala=p_id_sala)		 
	order by p.id_pelicula
	;	
	
end;
$$
///

/*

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
	pelicula p
 join cartelera c on
	p.id_pelicula = c.id_pelicula
right join sala_cine sc on
	sc.id_sala = c.id_sala
	where sc.nombre=p_nombre_sala or p_nombre_sala is null ;
	
END;
$$
///


DROP FUNCTION IF EXISTS cine.fn_cantidad_peliculas(date);

CREATE OR REPLACE FUNCTION cine.fn_cantidad_peliculas(p_fecha_busqueda date DEFAULT CURRENT_DATE)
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
	pelicula p
inner join cartelera c on
	p.id_pelicula = c.id_pelicula
inner join sala_cine sc on
	sc.id_sala = c.id_sala
	where c.fecha_publicacion::date<=p_fecha_busqueda
	group  by p.id_pelicula,p.nombre,p.duracion,p.estado
	order  by p.id_pelicula
	;	
	END;
$$
///
*/

