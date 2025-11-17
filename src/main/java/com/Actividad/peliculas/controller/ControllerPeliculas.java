package com.Actividad.peliculas.controller;

import com.Actividad.peliculas.dao.DAOFactory;
import com.Actividad.peliculas.entidades.Pelicula;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ControllerPeliculas {

    @GetMapping("/")
    public String index(){
        return "index";
    }

    @GetMapping("/peliculas")
    public String verPeliculas(Model model){
        List<Pelicula> listaPeliculas = DAOFactory.getInstance().getDaoPeliculas().get();

        model.addAttribute("listaPeliculas", listaPeliculas);
        return "peliculas";
    }


}
