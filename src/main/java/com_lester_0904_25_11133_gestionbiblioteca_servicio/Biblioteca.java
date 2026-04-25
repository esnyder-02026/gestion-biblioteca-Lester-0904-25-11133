
package com_lester_0904_25_11133_gestionbiblioteca_servicio;

/**
 *
 * @author umg
 */


import com_lester_0904_25_11133_gestionbiblioteca.modelo.Libro;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    
    private List<Libro> libros;

    
    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

    
    public void agregarLibro(Libro libro) {
        if (libro != null) {
            libros.add(libro);
        }
    }

    
    public List<Libro> obtenerLibros() {
        return new ArrayList<>(this.libros);
    }

    
    public Libro buscarPorTitulo(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }
        return null; 
    }
}
