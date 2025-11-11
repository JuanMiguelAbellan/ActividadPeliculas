package com.Actividad.peliculas.entidades;

import java.util.ArrayList;
import java.util.List;

public class ListaPeliculas {
    private int idUsuario;
    public List<Pelicula> list;
    public String nombre;

    public ListaPeliculas(int idUsuario ,String nombre) {
        this.idUsuario=idUsuario;
        this.list = new ArrayList<>();
        this.nombre = nombre;
    }

    public List<Pelicula> getList() {
        return list;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void addPelicula(Pelicula pelicula){
        list.add(pelicula);
    }

    public void removePelicula(Pelicula pelicula){
        list.remove(pelicula);
    }
}
