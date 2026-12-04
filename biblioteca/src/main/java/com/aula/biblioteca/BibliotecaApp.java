package com.aula.biblioteca;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
import com.aula.biblioteca.controlador.ControladorPrincipal;
import com.aula.biblioteca.modelo.Biblioteca;
import com.aula.biblioteca.vista.VistaPrincipal;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class BibliotecaApp extends Application {

   /**
     * Instancia el modelo, la vista y el controlador principal y muestra la ventana.
     * @param stage ventana principal proporcionada por JavaFX
     */
    @Override
    public void start(Stage stage) {
        Biblioteca modelo = Biblioteca.conDatosDeEjemplo();
        VistaPrincipal vista = new VistaPrincipal();
        new ControladorPrincipal(modelo, vista, stage);

        stage.setTitle("Biblioteca");
        stage.setScene(new Scene(vista.getRaiz(), 900, 550));
        stage.setMinWidth(750);
        stage.setMinHeight(450);
        stage.show();
    }

    /**
     * Método main de lanzamiento.
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        launch(args);
    }

}