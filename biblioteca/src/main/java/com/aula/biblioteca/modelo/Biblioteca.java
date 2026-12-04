/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aula.biblioteca.modelo;

/**
 *
 * @author crxss
 */
import java.util.Set;
import java.util.TreeSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
public class Biblioteca {
    private final ObservableList<Libro> libros = FXCollections.observableArrayList();

    /** @return la lista observable de libros: avisa cuando se añade o se quita uno */
    public ObservableList<Libro> getLibros() {
        return libros;
    }

    /** @return false si es null o ya existe un libro con el mismo título y autor */
    public boolean agregar(Libro libro) {
        if (libro == null || existe(libro.getTitulo(), libro.getAutor())) {
            return false;
        }
        return libros.add(libro);
    }

    /** @return true si hay un libro con ese título y autor (sin distinguir mayúsculas) */
    public boolean existe(String titulo, String autor) {
        return libros.stream().anyMatch(l ->
                l.getTitulo().equalsIgnoreCase(titulo.trim())
                && l.getAutor().equalsIgnoreCase(autor.trim()));
    }

    public boolean eliminar(Libro libro) {
        return libros.remove(libro);
    }

    /** @return géneros sin repetir, en orden alfabético */
    public Set<String> generos() {
        Set<String> generos = new TreeSet<>();
        for (Libro libro : libros) {
            generos.add(libro.getGenero());
        }
        return generos;
    }

    /** @return un catálogo de ejemplo para arrancar la aplicación */
    public static Biblioteca conDatosDeEjemplo() {
        Biblioteca b = new Biblioteca();
        b.agregar(new Libro("El Quijote", "Miguel de Cervantes", 1605, 1250, "novela", true));
        b.agregar(new Libro("La casa de Bernarda Alba", "Federico García Lorca", 1945, 120, "teatro", false));
        b.agregar(new Libro("Niebla", "Miguel de Unamuno", 1914, 280, "novela", true));
        b.agregar(new Libro("Romancero gitano", "Federico García Lorca", 1928, 150, "poesía", true));
        b.agregar(new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, 471, "novela", false));
        b.agregar(new Libro("Don Juan Tenorio", "José Zorrilla", 1844, 210, "teatro", true));
        b.agregar(new Libro("Breve historia del tiempo", "Stephen Hawking", 1988, 256, "ensayo", true));
        b.agregar(new Libro("Campos de Castilla", "Antonio Machado", 1912, 190, "poesía", false));
        b.agregar(new Libro("La sombra del viento", "Carlos Ruiz Zafón", 2001, 576, "novela", true));
        b.agregar(new Libro("Luces de bohemia", "Ramón María del Valle-Inclán", 1924, 185, "teatro", true));
        b.agregar(new Libro("El arte de la guerra", "Sun Tzu", 1910, 140, "ensayo", false));
        b.agregar(new Libro("Veinte poemas de amor", "Pablo Neruda", 1924, 112, "poesía", true));
        return b;
    }
}