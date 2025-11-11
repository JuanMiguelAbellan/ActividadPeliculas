package com.Actividad.peliculas.controller;

import com.Actividad.peliculas.dao.DAOFactory;
import com.Actividad.peliculas.dao.usuarios.DAOUsuarios;
import com.Actividad.peliculas.entidades.ListaPeliculas;
import com.Actividad.peliculas.entidades.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestControllerPeliculas {

    @GetMapping("/usuarios")
    public List<Usuario> listaUsuarios(){
        List<Usuario> list = DAOFactory.getInstance().getDaoUsuarios().get();

        return  list;
    }

    @PostMapping("/usuarios")
    public List<Usuario> insertaUsuario(@RequestBody int id, @RequestBody String nombre, @RequestBody ListaPeliculas listaPeliculas){
        Usuario usuarioNuevo = new Usuario(id, nombre);
        usuarioNuevo.añadirLista(listaPeliculas);
        DAOFactory.getInstance().getDaoUsuarios().inserta(usuarioNuevo);
        List<Usuario> list = DAOFactory.getInstance().getDaoUsuarios().get();

        return  list;
    }

    @PutMapping("/usuarios/${id}")
    public Usuario actualizarUsuario(@PathVariable int id, @RequestBody String nombre, @RequestBody ListaPeliculas listaPeliculas){
        Usuario usuarioActualizado = new Usuario(id, nombre);
        usuarioActualizado.añadirLista(listaPeliculas);

        //falta añadair metodo que que actualice
        //Usuario usuarioActualizado = DAOFactory.getInstance().getDaoUsuarios().actualizaUsuario(id, nombre)
        usuarioActualizado.añadirLista(listaPeliculas);
        return usuarioActualizado;
    }
}
