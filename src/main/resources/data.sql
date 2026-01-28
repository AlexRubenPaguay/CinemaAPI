
-- 2. INSERTAR DATOS DE EJEMPLO
truncate table cine.cartelera ;
truncate table cine.sala_cine cascade;
truncate table cine.pelicula cascade;

-- Insertar películas
INSERT INTO cine.pelicula (id_pelicula,nombre, duracion,estado)
VALUES (1,'El Padrino', 175,true),
(2,'El Señor de los Anillos: La Comunidad del Anillo', 178,true),
(3,'Pulp Fiction', 154,false),
(4,'Matrix', 136,true),
(5,'Titanic', 195,true),
(6,'Star Wars: Episodio IV', 121,true),
(7,'Jurassic Park', 127,true),
(8,'Forrest Gump', 142,false),
(9,'El Rey León', 88,true),
(10,'Avengers: Endgame', 181,false)
///

-- Insertar salas de cine
INSERT INTO cine.sala_cine (id_sala ,nombre, estado) VALUES
(1,'Sala Premium 1', true),
(2,'Sala Premium 2', true),
(3,'Sala 3D', true),
(4,'Sala VIP', false),
(5,'Sala 5', true),
(6,'Sala IMAX', true),
(7,'Sala 7', false),
(8,'Sala Familiar', true),
(9,'Sala 9', true),
(10,'Sala 4DX', true),
(11,'Sala BOSS', true),
(12,'Sala CARTOON', true)
///

-- Insertar relación película-sala
INSERT INTO cine.cartelera (id_cartelera,id_sala, fecha_publicacion, fecha_fin, id_pelicula) VALUES
(1,1, '2020-01-01', '2024-02-01', 1),
(2,2, '2024-01-15', '2024-02-15', 2),
(3,3, '2024-01-20', '2024-02-20', 3),
(4,4, '2024-01-10', '2024-02-10', 4),
(5,5, '2024-01-05', '2024-02-05', 5),
(6,6, '2021-01-25', NULL, 6),  -- Sin fecha fin (en cartelera)
(7,7, '2024-01-18', '2024-02-18', 7),
(8,8, '2022-01-22', '2024-02-22', 8),
(9,9, '2024-01-12', NULL, 9),  -- Sin fecha fin (en cartelera)
(10,10, '2024-01-30', '2024-02-28', 10),
(11,1, '2023-02-02', '2024-03-02', 4),  -- Misma sala, otra película
(12,2, '2024-02-16', NULL, 1),  -- Otra sala, sin fecha fin
(13,3, '2024-02-21', '2024-03-21', 5),
(14,4, '2024-02-11', '2024-03-11', 6)
///