package com.Actividad.peliculas.entidades;

public class Pelicula {
    private int id;
    public String nombre;
    public double duracion;

    public Pelicula(int id, String nombre, double duracion) {
        this.id = id;
        this.nombre = nombre;
        this.duracion = duracion;
    }

    public int getId() {
        return id;
    }

    public double getDuracion() {
        return duracion;
    }

    public String getNombre() {
        return nombre;
    }
}
