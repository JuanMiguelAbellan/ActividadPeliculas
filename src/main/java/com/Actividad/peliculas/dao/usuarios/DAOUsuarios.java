package com.Actividad.peliculas.dao.usuarios;

import com.Actividad.peliculas.entidades.Pelicula;
import com.Actividad.peliculas.entidades.Usuario;

import java.util.List;

public interface DAOUsuarios {
    List<Usuario> get();
    void inserta(Usuario usuario);
    Usuario actualiza(int id, Usuario usuario);
    List<Usuario> eliminar(int id);
}
