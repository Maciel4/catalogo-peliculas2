package com.utags.peliculas.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.utags.peliculas.modelo.Pelicula;
import com.utags.peliculas.modelo.PeliculaService;

import jakarta.validation.Valid;

/**
 * CONTROLADOR: recibe las peticiones del navegador, le pide al modelo
 * lo que necesita y decide qué vista mostrar.
 * No contiene HTML ni consultas a la base de datos.
 */
@Controller
@RequestMapping("/peliculas")
public class PeliculaController {

    private final PeliculaService servicio;

    public PeliculaController(PeliculaService servicio) {
        this.servicio = servicio;
    }

    /** Lista de películas, con búsqueda opcional por título. */
    @GetMapping
    public String listar(@RequestParam(required = false) String buscar, Model model) {
        model.addAttribute("peliculas", servicio.listar(buscar));
        model.addAttribute("buscar", buscar);
        return "peliculas/lista"; // -> templates/peliculas/lista.html
    }

    /** Formulario vacío para agregar una película. */
    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("pelicula", new Pelicula());
        model.addAttribute("generos", PeliculaService.GENEROS);
        return "peliculas/formulario";
    }

    /** Formulario con los datos de una película existente. */
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        return servicio.buscarPorId(id)
                .map(pelicula -> {
                    model.addAttribute("pelicula", pelicula);
                    model.addAttribute("generos", PeliculaService.GENEROS);
                    return "peliculas/formulario";
                })
                .orElseGet(() -> {
                    redirect.addFlashAttribute("error", "La película no existe.");
                    return "redirect:/peliculas";
                });
    }

    /** Guarda una película nueva o editada. Si hay errores, regresa al formulario. */
    @PostMapping
    public String guardar(@Valid @ModelAttribute("pelicula") Pelicula pelicula,
                          BindingResult errores, Model model, RedirectAttributes redirect) {
        if (errores.hasErrors()) {
            model.addAttribute("generos", PeliculaService.GENEROS);
            return "peliculas/formulario";
        }
        boolean esNueva = pelicula.getId() == null;
        servicio.guardar(pelicula);
        redirect.addFlashAttribute("mensaje",
                esNueva ? "Película agregada." : "Película actualizada.");
        return "redirect:/peliculas";
    }

    /** Elimina una película. */
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirect) {
        if (servicio.eliminar(id)) {
            redirect.addFlashAttribute("mensaje", "Película eliminada.");
        } else {
            redirect.addFlashAttribute("error", "La película no existe.");
        }
        return "redirect:/peliculas";
    }
}
