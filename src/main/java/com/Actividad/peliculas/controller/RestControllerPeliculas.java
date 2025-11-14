package com.Actividad.peliculas.controller;

import com.Actividad.peliculas.dao.DAOFactory;
import com.Actividad.peliculas.dao.peliculas.DAOPeliculas;
import com.Actividad.peliculas.dao.usuarios.DAOUsuarios;
import com.Actividad.peliculas.entidades.ListaPeliculas;
import com.Actividad.peliculas.entidades.Pelicula;
import com.Actividad.peliculas.entidades.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestControllerPeliculas {

    @GetMapping("/usuario/{id}/peliculas")
    public List<Pelicula> getPeliculas(@PathVariable int id){
        return DAOFactory.getInstance().getDaoPeliculas().get();
    }

    @PostMapping("/usuario/{id}/peliculas")
    public List<Pelicula> insertPelicula(@PathVariable int id, @RequestBody String nombre, @RequestBody double duracion){
        return DAOFactory.getInstance().getDaoPeliculas().inserta(new Pelicula(id, nombre, duracion));
    }

    @PutMapping("/usuario/{id}/peliculas/{nombre}")
    public List<Pelicula> updatePelicula(@PathVariable int id, @PathVariable String nombre, @RequestBody double duracion){
        return DAOFactory.getInstance().getDaoPeliculas().actualiza(id, nombre, duracion);
    }

    @DeleteMapping("/usuario/{id}/peliculas/{nombre}")
    public List<Pelicula> deletePelicula(@PathVariable int id, @PathVariable String nombre){
        return DAOFactory.getInstance().getDaoPeliculas().elimina(id, nombre);
    }
}
