package com.Actividad.peliculas.dao.peliculas;

import com.Actividad.peliculas.context.DBConnector;
import com.Actividad.peliculas.entidades.Pelicula;
import com.Actividad.peliculas.entidades.Usuario;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOPeliculasSQL implements DAOPeliculas{
    @Override
    public List<Pelicula> get() {
        List<Pelicula> listaPeliculas = new ArrayList<>();

        String query = "select * from peliculas";
        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                listaPeliculas.add(new Pelicula(rs.getInt("id_pelicula"), rs.getString("nombre_pelicula"), rs.getDouble("duracion")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listaPeliculas;
    }

    @Override
    public List<Pelicula> inserta(Pelicula pelicula) {
        String query = "insert into peliculas values(?, ?)";
        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            statement.setString(1, pelicula.getNombre());
            statement.setDouble(2, pelicula.getDuracion());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return get();
    }

    @Override
    public List<Pelicula> actualiza(int id, String nombre, double duracion) {
        String query = "update pelicula set nombre_pelicula = ?, duracion= ? where id_pelicula = ?";
        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            statement.setString(1, nombre);
            statement.setDouble(2, duracion);
            statement.setInt(3, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return get();
    }

    @Override
    public List<Pelicula> elimina(int id, String nombre) {
        String query = "delete from pelicula where id = ?";
        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return get();
    }
}
