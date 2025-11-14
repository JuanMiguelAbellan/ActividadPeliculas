package com.Actividad.peliculas.dao.peliculas;

import com.Actividad.peliculas.entidades.Pelicula;

import java.util.List;

public interface DAOPeliculas {
    List<Pelicula> get();
    List<Pelicula> inserta(Pelicula pelicula);
    List<Pelicula> actualiza(int id, String nombre, double duracion);
    List<Pelicula> elimina(int id, String nombre);
}
