/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aula.biblioteca.vista;

/**
 *
 * @author crxss
 */
import java.time.Year;
import java.util.Set;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
public class VistaNuevoLibro {

    private final Stage stage;
    private TextField txtTitulo;
    private TextField txtAutor;
    private Spinner<Integer> spnAnio;
    private Spinner<Integer> spnPaginas;
    private ComboBox<String> cmbGenero;
    private Button btnGuardar;
    private Button btnCancelar;

    /**
     * Crea la ventana modal de alta de libro asociada a la ventana principal.
     * @param owner ventana propietaria del diálogo modal
     * @param generosExistentes conjunto de géneros actuales para sugerir en el desplegable
     */
    public VistaNuevoLibro(Stage owner, Set<String> generosExistentes) {
        stage = new Stage();
        stage.setTitle("Nuevo libro");
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(owner);
        stage.setResizable(false);

        VBox raiz = new VBox(14);
        raiz.setPadding(new Insets(16));
        raiz.getChildren().addAll(crearFormulario(generosExistentes), crearBotones());

        stage.setScene(new Scene(raiz, 380, 270));
    }

    private GridPane crearFormulario(Set<String> generosExistentes) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        txtTitulo = new TextField();
        txtTitulo.setPromptText("Ej. El principito");

        txtAutor = new TextField();
        txtAutor.setPromptText("Ej. Antoine de Saint-Exupéry");

        int anioActual = Year.now().getValue();
        spnAnio = new Spinner<>(1000, anioActual, anioActual);
        spnAnio.setEditable(true);
        spnAnio.setMaxWidth(Double.MAX_VALUE);

        spnPaginas = new Spinner<>(1, 5000, 150);
        spnPaginas.setEditable(true);
        spnPaginas.setMaxWidth(Double.MAX_VALUE);

        cmbGenero = new ComboBox<>();
        cmbGenero.setEditable(true);
        cmbGenero.setPromptText("Elige o escribe un género");
        cmbGenero.getItems().addAll(generosExistentes);
        cmbGenero.setMaxWidth(Double.MAX_VALUE);

        grid.add(new Label("Título:"), 0, 0);
        grid.add(txtTitulo, 1, 0);
        grid.add(new Label("Autor:"), 0, 1);
        grid.add(txtAutor, 1, 1);
        grid.add(new Label("Año:"), 0, 2);
        grid.add(spnAnio, 1, 2);
        grid.add(new Label("Páginas:"), 0, 3);
        grid.add(spnPaginas, 1, 3);
        grid.add(new Label("Género:"), 0, 4);
        grid.add(cmbGenero, 1, 4);

        return grid;
    }

    private HBox crearBotones() {
        HBox boxBotones = new HBox(10);
        boxBotones.setAlignment(Pos.CENTER_RIGHT);

        btnCancelar = new Button("Cancelar");
        btnCancelar.setCancelButton(true);

        btnGuardar = new Button("Guardar");
        btnGuardar.setDefaultButton(true);

        boxBotones.getChildren().addAll(btnCancelar, btnGuardar);
        return boxBotones;
    }

    /** @return escenario modal del diálogo */
    public Stage getStage() { return stage; }

    /** @return campo de texto del título */
    public TextField getTxtTitulo() { return txtTitulo; }

    /** @return campo de texto del autor */
    public TextField getTxtAutor() { return txtAutor; }

    /** @return selector numérico del año */
    public Spinner<Integer> getSpnAnio() { return spnAnio; }

    /** @return selector numérico de páginas */
    public Spinner<Integer> getSpnPaginas() { return spnPaginas; }

    /** @return desplegable editable del género */
    public ComboBox<String> getCmbGenero() { return cmbGenero; }

    /** @return botón Guardar */
    public Button getBtnGuardar() { return btnGuardar; }

    /** @return botón Cancelar */
    public Button getBtnCancelar() { return btnCancelar; }
}
