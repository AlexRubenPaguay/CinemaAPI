package com.cine.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cartelera")
public class Pelicula_SalaCine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id_cartelera;
    private Date  fecha_publicacion;
    private Date  fecha_fin;
    private Boolean estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pelicula")
    private Pelicula  pelicula;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sala")
    private Sala_Cine salaCine;
 }
