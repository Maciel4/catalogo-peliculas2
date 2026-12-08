package com.utags.peliculas.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** CONTROLADOR: manda la página principal a la lista de películas. */
@Controller
public class InicioController {

    @GetMapping("/")
    public String inicio() {
        return "redirect:/peliculas";
    }
}
