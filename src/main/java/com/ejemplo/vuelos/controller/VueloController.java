package com.ejemplo.vuelos.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.ejemplo.vuelos.model.Vuelo;
import com.ejemplo.vuelos.repository.VueloRepository;

@Controller
public class VueloController {

    @Autowired
    private VueloRepository vueloRepository;

    @GetMapping("/")
    public String mostrarLandingPage(Model model) {
        // Ejecuta el SELECT * FROM vuelos
        List<Vuelo> listaVuelos = vueloRepository.findAll();
        model.addAttribute("vuelos", listaVuelos);
        return "index";
    }
}
