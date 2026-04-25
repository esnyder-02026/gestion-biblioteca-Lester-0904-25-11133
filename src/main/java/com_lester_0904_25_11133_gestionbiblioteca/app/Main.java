
package com_lester_0904_25_11133_gestionbiblioteca.app;

/**
 *
 * @author umg
 */

import com_lester_0904_25_11133_gestionbiblioteca.modelo.Libro;
import com_lester_0904_25_11133_gestionbiblioteca_servicio.Biblioteca;
import java.util.List;

public class Main {
    public static void main(String[] args) {
       
        Biblioteca miBiblioteca = new Biblioteca();

        
        miBiblioteca.agregarLibro(new Libro("Cien meses de soledad", "Gabriel Garcia Marquez", 1967));
        miBiblioteca.agregarLibro(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605));
        miBiblioteca.agregarLibro(new Libro("El Principito", "Antoine de Saint-Exupery", 1943));

        
        try {
            System.out.println("Intentando agregar un libro con año inválido...");
            Libro libroError = new Libro("Libro Fantasma", "Autor Desconocido", -5);
            miBiblioteca.agregarLibro(libroError);
        } catch (IllegalArgumentException e) {
            System.out.println("Error detectado exitosamente: " + e.getMessage());
        }

       
        System.out.println("\n--- Listado de Libros en la Biblioteca ---");
        List<Libro> lista = miBiblioteca.obtenerLibros();
        for (Libro l : lista) {
            String antiguo = l.esAntiguo() ? "(Es antiguo)" : "(Es moderno)";
            System.out.println("Titulo: " + l.getTitulo() + " | Autor: " + l.getAutor() + " | Año: " + l.getYearPublicacion() + " " + antiguo);
        }

        
        String tituloBuscar = "El Principito";
        System.out.println("\nBuscando el libro: '" + tituloBuscar + "'...");
        Libro encontrado = miBiblioteca.buscarPorTitulo(tituloBuscar);

        
        if (encontrado != null) {
            System.out.println("¡Libro encontrado! Escrito por: " + encontrado.getAutor());
        } else {
            System.out.println("El libro no se encuentra en el sistema.");
        }
    }
}