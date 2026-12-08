package com.utags.peliculas.modelo;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * MODELO: lógica de negocio. El controlador le pide datos a esta clase
 * y nunca habla directamente con la base de datos.
 */
@Service
public class PeliculaService {

    public static final List<String> GENEROS = List.of(
            "Acción", "Animación", "Ciencia ficción", "Comedia",
            "Documental", "Drama", "Fantasía", "Romance", "Terror");

    private final PeliculaRepository repositorio;

    public PeliculaService(PeliculaRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Transactional(readOnly = true)
    public List<Pelicula> listar(String busqueda) {
        if (busqueda == null || busqueda.isBlank()) {
            return repositorio.findAllByOrderByTituloAsc();
        }
        return repositorio.findByTituloContainingIgnoreCaseOrderByTituloAsc(busqueda.trim());
    }

    @Transactional(readOnly = true)
    public Optional<Pelicula> buscarPorId(Long id) {
        return repositorio.findById(id);
    }

    @Transactional
    public Pelicula guardar(Pelicula pelicula) {
        pelicula.setTitulo(pelicula.getTitulo().trim());
        pelicula.setDirector(pelicula.getDirector().trim());
        pelicula.setDescripcion(pelicula.getDescripcion().trim());

        if (pelicula.getPoster() != null) {
            String posterLimpio = pelicula.getPoster().trim();
            pelicula.setPoster(posterLimpio.isEmpty() ? null : posterLimpio);
        }

        return repositorio.save(pelicula);
    }

    @Transactional
    public boolean eliminar(Long id) {
        if (!repositorio.existsById(id)) {
            return false;
        }
        repositorio.deleteById(id);
        return true;
    }
}