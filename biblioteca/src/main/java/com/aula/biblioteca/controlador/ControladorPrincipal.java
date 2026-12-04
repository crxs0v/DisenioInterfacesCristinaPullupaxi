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
import com.aula.biblioteca.vista.VistaPrincipal;
import java.util.Optional;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;
public class ControladorPrincipal {

    private final Biblioteca modelo;
    private final VistaPrincipal vista;
    private final Stage stage;
    private final FilteredList<Libro> filtrados;

    /**
     * Inicializa el controlador, enlaza la lista filtrada y registra todos los eventos.
     * @param modelo catálogo de la biblioteca
     * @param vista vista principal de la aplicación
     * @param stage ventana principal
     */
    public ControladorPrincipal(Biblioteca modelo, VistaPrincipal vista, Stage stage) {
        this.modelo = modelo;
        this.vista = vista;
        this.stage = stage;

        this.filtrados = new FilteredList<>(modelo.getLibros());
        this.vista.getLista().setItems(filtrados);

        cargarGeneros();
        configurarAtajos();
        registrarEventosFiltros();
        registrarEventosSeleccion();
        registrarEventosAcciones();
        registrarEventoCierre();

        actualizarLista();
    }

    private void cargarGeneros() {
        String seleccionado = vista.getCmbGenero().getValue();
        vista.getCmbGenero().getItems().clear();
        vista.getCmbGenero().getItems().add("Todos");
        vista.getCmbGenero().getItems().addAll(modelo.generos());

        if (seleccionado != null && vista.getCmbGenero().getItems().contains(seleccionado)) {
            vista.getCmbGenero().setValue(seleccionado);
        } else {
            vista.getCmbGenero().setValue("Todos");
        }
    }

    private void configurarAtajos() {
        vista.getMiNuevoLibro().setAccelerator(
                new KeyCodeCombination(KeyCode.N, KeyCombination.SHORTCUT_DOWN));
        vista.getMiSalir().setAccelerator(
                new KeyCodeCombination(KeyCode.Q, KeyCombination.SHORTCUT_DOWN));
    }

    private void registrarEventosFiltros() {
        
        vista.getTxtBusqueda().textProperty().addListener((obs, viejo, nuevo) -> actualizarLista());

        
        vista.getCmbGenero().setOnAction(e -> actualizarLista());
        vista.getGrupoDisponibilidad().selectedToggleProperty()
                .addListener((obs, viejo, nuevo) -> actualizarLista());
    }

    private void registrarEventosSeleccion() {
        
        vista.getLista().getSelectionModel().selectedItemProperty()
                .addListener((obs, viejo, nuevo) -> actualizarSeleccion(nuevo));
    }

    private void registrarEventosAcciones() {
        
        vista.getMiPrestar().setOnAction(e -> prestarSeleccionado());
        vista.getMiDevolver().setOnAction(e -> devolverSeleccionado());

        
        vista.getMiEliminar().setOnAction(e -> eliminarSeleccionado());

        
        vista.getMiNuevoLibro().setOnAction(e -> abrirNuevoLibro());

        
        vista.getMiAcercaDe().setOnAction(e -> mostrarAcercaDe());
    }

    private void registrarEventoCierre() {
        
        vista.getMiSalir().setOnAction(e -> confirmarSalida(null));
        stage.setOnCloseRequest(e -> confirmarSalida(e));
    }

    private void actualizarLista() {
        filtrados.setPredicate(this::cumpleFiltros);
        vista.mostrarContador(filtrados.size(), modelo.getLibros().size());
    }

    private boolean cumpleFiltros(Libro libro) {
        String texto = vista.getTxtBusqueda().getText();
        if (texto != null && !texto.trim().isEmpty()) {
            String filtro = texto.trim().toLowerCase();
            boolean coincideTitulo = libro.getTitulo().toLowerCase().contains(filtro);
            boolean coincideAutor = libro.getAutor().toLowerCase().contains(filtro);
            if (!coincideTitulo && !coincideAutor) {
                return false;
            }
        }

        String generoSeleccionado = vista.getCmbGenero().getValue();
        if (generoSeleccionado != null && !"Todos".equals(generoSeleccionado)) {
            if (!libro.getGenero().equalsIgnoreCase(generoSeleccionado)) {
                return false;
            }
        }

        if (vista.getRbDisponibles().isSelected() && !libro.isDisponible()) {
            return false;
        }
        if (vista.getRbPrestados().isSelected() && libro.isDisponible()) {
            return false;
        }

        return true;
    }

    private void actualizarSeleccion(Libro libro) {
        vista.mostrarFicha(libro);
        if (libro == null) {
            vista.getMiPrestar().setDisable(true);
            vista.getMiDevolver().setDisable(true);
            vista.getMiEliminar().setDisable(true);
        } else {
            vista.getMiPrestar().setDisable(!libro.isDisponible());
            vista.getMiDevolver().setDisable(libro.isDisponible());
            vista.getMiEliminar().setDisable(false);
        }
    }

    private void prestarSeleccionado() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro != null && libro.prestar()) {
            vista.getLista().refresh();
            actualizarLista();
            actualizarSeleccion(vista.getLista().getSelectionModel().getSelectedItem());
            vista.mostrarMensaje("Libro prestado: «" + libro.getTitulo() + "».");
        }
    }

    private void devolverSeleccionado() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro != null && libro.devolver()) {
            vista.getLista().refresh();
            actualizarLista();
            actualizarSeleccion(vista.getLista().getSelectionModel().getSelectedItem());
            vista.mostrarMensaje("Libro devuelto: «" + libro.getTitulo() + "».");
        }
    }

    private void eliminarSeleccionado() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro == null) {
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.initOwner(stage);
        alerta.setTitle("Eliminar libro");
        alerta.setHeaderText("¿Eliminar «" + libro.getTitulo() + "»?");
        alerta.setContentText("Esta acción quitará el libro del catálogo.");

        Optional<ButtonType> resultado = alerta.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            modelo.eliminar(libro);
            cargarGeneros();
            actualizarLista();
            vista.mostrarMensaje("Libro eliminado: «" + libro.getTitulo() + "».");
        }
    }

    private void abrirNuevoLibro() {
        VistaNuevoLibro vistaDialogo = new VistaNuevoLibro(stage, modelo.generos());
        ControladorNuevoLibro ctrlDialogo = new ControladorNuevoLibro(modelo, vistaDialogo);

        vistaDialogo.getStage().showAndWait();

        Libro creado = ctrlDialogo.getLibroCreado();
        if (creado != null) {
            modelo.agregar(creado);
            cargarGeneros();
            actualizarLista();
            vista.getLista().getSelectionModel().select(creado);
            vista.mostrarMensaje("Libro añadido: «" + creado.getTitulo() + "».");
        }
    }

    private void mostrarAcercaDe() {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.initOwner(stage);
        info.setTitle("Acerca de");
        info.setHeaderText("Gestión de Biblioteca — 2.º DAM");
        info.setContentText("Aplicación JavaFX con arquitectura MVC para gestionar préstamos y catálogo de libros.");
        info.showAndWait();
    }

    private void confirmarSalida(javafx.stage.WindowEvent evento) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.initOwner(stage);
        alerta.setTitle("Salir de la aplicación");
        alerta.setHeaderText("¿Seguro que quieres salir?");
        alerta.setContentText("Los cambios realizados en memoria no se guardarán al cerrar.");

        Optional<ButtonType> resultado = alerta.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            stage.close();
        } else if (evento != null) {
            evento.consume();
        }
    }
}