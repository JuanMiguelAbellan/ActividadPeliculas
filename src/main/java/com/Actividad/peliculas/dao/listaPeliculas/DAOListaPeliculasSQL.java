package com.Actividad.peliculas.dao.listaPeliculas;

import com.Actividad.peliculas.context.DBConnector;
import com.Actividad.peliculas.entidades.ListaPeliculas;
import com.Actividad.peliculas.entidades.Pelicula;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DAOListaPeliculasSQL implements DAOListaPeliculas{

    @Override
    public void elimina(String nombre) {
        String query = "delete * from lista_peliculas where nombre_lista = ?";

        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            statement.setString(1, nombre);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void insertarPelicula(int idPelicula, int idUsuario, String nombre) {
        String query = "insert into lista_peliculas values(?, ?, ?)";

        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            statement.setInt(1, idPelicula);
            statement.setInt(2, idUsuario);
            statement.setString(3, nombre);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
