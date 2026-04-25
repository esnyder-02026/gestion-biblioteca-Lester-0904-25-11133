package com_lester_0904_25_11133_gestionbiblioteca.modelo;

/**
 *
 * @author umg
 */

public class Libro {
    private String titulo;
    private String autor;
    private int yearPublicacion;

    // Constructor con validaciones
    public Libro(String titulo, String autor, int yearPublicacion) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede ser null ni vacío");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor no puede ser null ni vacío");
        }
        if (yearPublicacion <= 0) {
            throw new IllegalArgumentException("El año de publicación debe ser mayor que 0");
        }

        this.titulo = titulo;
        this.autor = autor;
        this.yearPublicacion = yearPublicacion;
    }

    // Getters
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getYearPublicacion() {
        return yearPublicacion;
    }

    // Método de lógica de negocio
    public boolean esAntiguo() {
        return this.yearPublicacion < 2000;
    }
}
