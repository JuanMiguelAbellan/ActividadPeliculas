package com.Actividad.peliculas.dao;

import com.Actividad.peliculas.dao.peliculas.DAOPeliculas;
import com.Actividad.peliculas.dao.peliculas.DAOPeliculasSQL;
import com.Actividad.peliculas.dao.usuarios.DAOUsuarioSQL;
import com.Actividad.peliculas.dao.usuarios.DAOUsuarios;

public class DAOFactory {
    private static final DAOFactory daoFactory = new DAOFactory();
    private DAOUsuarios daoUsuarios;
    private DAOPeliculas daoPeliculas;

    private DAOFactory(){}

    public static DAOFactory getInstance() {
        return daoFactory;
    }

    public DAOPeliculas  getDaoPeliculas(){
        if (daoPeliculas == null){
            daoPeliculas= new DAOPeliculasSQL();
        }
        return daoPeliculas;
    }

    public DAOUsuarios getDaoUsuarios(){
        if(daoUsuarios == null){
            daoUsuarios = new DAOUsuarioSQL();
        }
        return daoUsuarios;
    }
}
