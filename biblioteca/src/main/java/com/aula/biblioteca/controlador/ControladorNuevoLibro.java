/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aula.biblioteca.controlador;

/**
 *
 * @author crxss
 */
import com.aula.biblioteca.modelo.Biblioteca;
import com.aula.biblioteca.modelo.Libro;
import com.aula.biblioteca.vista.VistaNuevoLibro;
import javafx.scene.control.Alert;
public class ControladorNuevoLibro {

    private final Biblioteca modelo;
    private final VistaNuevoLibro vista;
    private Libro libroCreado;

    /**
     * Crea el controlador del diálogo y registra los eventos de Guardar y Cancelar.
     * @param modelo catálogo para comprobar duplicados
     * @param vista vista del diálogo modal
     */
    public ControladorNuevoLibro(Biblioteca modelo, VistaNuevoLibro vista) {
        this.modelo = modelo;
        this.vista = vista;
        registrarEventos();
    }

    private void registrarEventos() {
        vista.getBtnGuardar().setOnAction(e -> guardarLibro());
        vista.getBtnCancelar().setOnAction(e -> cancelar());
    }

    private void guardarLibro() {
        String titulo = vista.getTxtTitulo().getText() == null ? "" : vista.getTxtTitulo().getText().trim();
        String autor = vista.getTxtAutor().getText() == null ? "" : vista.getTxtAutor().getText().trim();
        String generoRaw = vista.getCmbGenero().getEditor().getText();
        String genero = generoRaw == null ? "" : generoRaw.trim().toLowerCase();

        if (titulo.isEmpty()) {
            mostrarAviso("Falta el título. Escríbelo para poder guardar.");
            return;
        }
        if (autor.isEmpty()) {
            mostrarAviso("Falta el autor. Escríbelo para poder guardar.");
            return;
        }
        if (genero.isEmpty()) {
            mostrarAviso("Falta el género. Elige uno o escríbelo para poder guardar.");
            return;
        }
        if (modelo.existe(titulo, autor)) {
            mostrarAviso("Ya existe un libro con ese título y autor. Cambia los datos para guardar.");
            return;
        }

        int anio = vista.getSpnAnio().getValue();
        int paginas = vista.getSpnPaginas().getValue();

        libroCreado = new Libro(titulo, autor, anio, paginas, genero, true);
        vista.getStage().close();
    }

    private void cancelar() {
        libroCreado = null;
        vista.getStage().close();
    }

    private void mostrarAviso(String mensaje) {
        Alert aviso = new Alert(Alert.AlertType.WARNING);
        aviso.initOwner(vista.getStage());
        aviso.setTitle("Datos del nuevo libro");
        aviso.setHeaderText("No se puede guardar el libro");
        aviso.setContentText(mensaje);
        aviso.showAndWait();
    }

    /** @return el libro creado si se guardó correctamente, o null si se canceló */
    public Libro getLibroCreado() {
        return libroCreado;
    }
}