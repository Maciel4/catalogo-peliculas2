package com.utags.peliculas.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

/**
 * MODELO: representa los datos de una película y sus reglas de validación.
 * No sabe nada de la vista (HTML) ni del controlador (peticiones web).
 */
@Entity
@Table(name = "peliculas")
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede pasar de 100 caracteres")
    @Column(nullable = false, length = 100)
    private String titulo;

    @NotBlank(message = "El director es obligatorio")
    @Size(max = 100, message = "El director no puede pasar de 100 caracteres")
    @Column(nullable = false, length = 100)
    private String director;

    @NotNull(message = "El año es obligatorio")
    @Min(value = 1888, message = "El año no puede ser menor a 1888")
    @Max(value = 2100, message = "El año no puede ser mayor a 2100")
    @Column(nullable = false)
    private Integer anio;

    @NotBlank(message = "Selecciona un género")
    @Column(nullable = false, length = 40)
    private String genero;

    @NotNull(message = "La duración es obligatoria")
    @Min(value = 1, message = "La duración debe ser de al menos 1 minuto")
    @Max(value = 600, message = "La duración no puede pasar de 600 minutos")
    @Column(nullable = false)
    private Integer duracion;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 500, message = "La descripción no puede pasar de 500 caracteres")
    @Column(nullable = false, length = 500)
    private String descripcion;

    @URL(message = "Ingresa una URL válida para el póster")
    @Size(max = 500, message = "La URL no puede pasar de 500 caracteres")
    @Column(length = 500)
    private String poster;

    public Pelicula() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }
}