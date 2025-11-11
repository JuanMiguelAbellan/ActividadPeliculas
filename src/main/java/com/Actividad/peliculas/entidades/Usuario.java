package com.Actividad.peliculas.entidades;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private int id;
    public String nombre;
    public ArrayList<ListaPeliculas> listaPeliculas = new ArrayList<>();

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void crearNuevaLista(String nombreLista){
        listaPeliculas.add(new ListaPeliculas(this.id, nombreLista));
    }

    public void añadirLista(ListaPeliculas nuevaListaPeliculas){
        listaPeliculas.add(nuevaListaPeliculas);
    }
}
