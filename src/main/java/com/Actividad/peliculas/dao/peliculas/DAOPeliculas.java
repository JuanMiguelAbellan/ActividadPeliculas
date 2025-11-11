package com.Actividad.peliculas.dao.peliculas;

import com.Actividad.peliculas.entidades.Pelicula;

import java.util.List;

public interface DAOPeliculas {
    List<Pelicula> get();
    void inserta(Pelicula pelicula);

}
