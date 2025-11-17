package com.Actividad.peliculas.entidades;

public class Pelicula {
    private int id;
    public String nombre;
    public double duracion;
    public Usuario usuario;

    public Pelicula(int id, String nombre, double duracion) {
        this.id = id;
        this.nombre = nombre;
        this.duracion = duracion;
    }
    public Pelicula(Pelicula pelicula, Usuario usuario) {
        this.id = pelicula.getId();
        this.nombre = pelicula.getNombre();
        this.duracion = pelicula.getDuracion();
        this.usuario= usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public Usuario getUsuario() {
        return usuario;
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
