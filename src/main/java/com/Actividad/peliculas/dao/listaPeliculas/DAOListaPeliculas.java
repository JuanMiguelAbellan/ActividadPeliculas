package com.Actividad.peliculas.dao.listaPeliculas;

import com.Actividad.peliculas.entidades.ListaPeliculas;
import com.Actividad.peliculas.entidades.Pelicula;

public interface DAOListaPeliculas {
    void elimina(String nombre);
    void insertarPelicula(int idPelicula, int idUsuario, String nombre);
}
