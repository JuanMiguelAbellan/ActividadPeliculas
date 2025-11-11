package com.Actividad.peliculas.dao.usuarios;

import com.Actividad.peliculas.context.DBConnector;
import com.Actividad.peliculas.entidades.Pelicula;
import com.Actividad.peliculas.entidades.Usuario;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOUsuarioSQL implements DAOUsuarios{
    @Override
    public List<Usuario> get() {
        List<Usuario> listaUsaurios = new ArrayList<>();

        String query = "select * from usuarios";
        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                listaUsaurios.add(new Usuario(rs.getInt("id_usuario"), rs.getString("nombre")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listaUsaurios;
    }

    @Override
    public void inserta(Usuario usuario) {
        String query = "insert into usuario values (?)";

        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            statement.setString(1, usuario.getNombre());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
