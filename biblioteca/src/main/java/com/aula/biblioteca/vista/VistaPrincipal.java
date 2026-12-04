/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aula.biblioteca.vista;

/**
 *
 * @author crxss
 */
import com.aula.biblioteca.modelo.Libro;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
public class VistaPrincipal {

    private final BorderPane raiz;

    // el menú superior
    private MenuItem miNuevoLibro;
    private MenuItem miSalir;
    private MenuItem miPrestar;
    private MenuItem miDevolver;
    private MenuItem miAcercaDe;

    // filtros a la izquierda
    private TextField txtBusqueda;
    private ComboBox<String> cmbGenero;
    private ToggleGroup grupoDisponibilidad;
    private RadioButton rbTodos;
    private RadioButton rbDisponibles;
    private RadioButton rbPrestados;

    // Lista en el centro
    private ListView<Libro> lstLibros;
    private MenuItem miEliminar;
    private Label lblContador;

    // Ficha a la derecha
    private Label lblMensajeSinSeleccion;
    private GridPane gridFicha;
    private Label lblTituloValor;
    private Label lblAutorValor;
    private Label lblAnioValor;
    private Label lblPaginasValor;
    private Label lblGeneroValor;
    private Label lblEstadoValor;

    // la barra de estado abajo
    private Label lblEstadoBarra;

    
    public VistaPrincipal() {
        raiz = new BorderPane();
        raiz.setTop(crearMenu());
        raiz.setLeft(crearFiltros());
        raiz.setCenter(crearLista());
        raiz.setRight(crearFicha());
        raiz.setBottom(crearBarraEstado());
    }

    private MenuBar crearMenu() {
        Menu menuArchivo = new Menu("Archivo");
        miNuevoLibro = new MenuItem("Nuevo libro…");
        miSalir = new MenuItem("Salir");
        menuArchivo.getItems().addAll(miNuevoLibro, new SeparatorMenuItem(), miSalir);

        Menu menuLibro = new Menu("Libro");
        miPrestar = new MenuItem("Prestar");
        miDevolver = new MenuItem("Devolver");
        miPrestar.setDisable(true);
        miDevolver.setDisable(true);
        menuLibro.getItems().addAll(miPrestar, miDevolver);

        Menu menuAyuda = new Menu("Ayuda");
        miAcercaDe = new MenuItem("Acerca de");
        menuAyuda.getItems().add(miAcercaDe);

        MenuBar menuBar = new MenuBar(menuArchivo, menuLibro, menuAyuda);
        return menuBar;
    }

    private VBox crearFiltros() {
        VBox panelFiltros = new VBox(10);
        panelFiltros.setPadding(new Insets(12));
        panelFiltros.setPrefWidth(210);

        Label lblFiltros = new Label("Filtros");
        lblFiltros.setFont(Font.font("System", FontWeight.BOLD, 14));

        Label lblBuscar = new Label("Buscar:");
        txtBusqueda = new TextField();
        txtBusqueda.setPromptText("Título o autor");

        Label lblGenero = new Label("Género:");
        cmbGenero = new ComboBox<>();
        cmbGenero.setMaxWidth(Double.MAX_VALUE);

        Label lblDisp = new Label("Disponibilidad:");
        grupoDisponibilidad = new ToggleGroup();
        rbTodos = new RadioButton("Todos");
        rbDisponibles = new RadioButton("Disponibles");
        rbPrestados = new RadioButton("Prestados");

        rbTodos.setToggleGroup(grupoDisponibilidad);
        rbDisponibles.setToggleGroup(grupoDisponibilidad);
        rbPrestados.setToggleGroup(grupoDisponibilidad);
        rbTodos.setSelected(true);

        panelFiltros.getChildren().addAll(
                lblFiltros, lblBuscar, txtBusqueda,
                lblGenero, cmbGenero,
                lblDisp, rbTodos, rbDisponibles, rbPrestados
        );
        return panelFiltros;
    }

    private VBox crearLista() {
        VBox panelLista = new VBox(8);
        panelLista.setPadding(new Insets(12));

        Label lblCat = new Label("Catálogo de libros");
        lblCat.setFont(Font.font("System", FontWeight.BOLD, 14));

        lstLibros = new ListView<>();
        VBox.setVgrow(lstLibros, Priority.ALWAYS);

        ContextMenu menuContextual = new ContextMenu();
        miEliminar = new MenuItem("Eliminar");
        miEliminar.setDisable(true);
        menuContextual.getItems().add(miEliminar);
        lstLibros.setContextMenu(menuContextual);

        lblContador = new Label("Mostrando 0 de 0 libros");

        panelLista.getChildren().addAll(lblCat, lstLibros, lblContador);
        return panelLista;
    }

    private VBox crearFicha() {
        VBox panelFicha = new VBox(12);
        panelFicha.setPadding(new Insets(12));
        panelFicha.setPrefWidth(270);

        Label lblCabecera = new Label("Ficha del libro");
        lblCabecera.setFont(Font.font("System", FontWeight.BOLD, 14));

        lblMensajeSinSeleccion = new Label("Selecciona un libro");

        gridFicha = new GridPane();
        gridFicha.setHgap(10);
        gridFicha.setVgap(8);
        gridFicha.setVisible(false);

        lblTituloValor = new Label();
        lblTituloValor.setWrapText(true);
        lblAutorValor = new Label();
        lblAutorValor.setWrapText(true);
        lblAnioValor = new Label();
        lblPaginasValor = new Label();
        lblGeneroValor = new Label();
        lblEstadoValor = new Label();
        lblEstadoValor.setFont(Font.font("System", FontWeight.BOLD, 12));

        gridFicha.add(new Label("Título:"), 0, 0);
        gridFicha.add(lblTituloValor, 1, 0);
        gridFicha.add(new Label("Autor:"), 0, 1);
        gridFicha.add(lblAutorValor, 1, 1);
        gridFicha.add(new Label("Año:"), 0, 2);
        gridFicha.add(lblAnioValor, 1, 2);
        gridFicha.add(new Label("Páginas:"), 0, 3);
        gridFicha.add(lblPaginasValor, 1, 3);
        gridFicha.add(new Label("Género:"), 0, 4);
        gridFicha.add(lblGeneroValor, 1, 4);
        gridFicha.add(new Label("Estado:"), 0, 5);
        gridFicha.add(lblEstadoValor, 1, 5);

        Label lblAyuda = new Label(
                "Acciones disponibles:\n" +
                "• Prestar / Devolver: menú Libro\n" +
                "• Eliminar: clic derecho sobre el libro\n" +
                "• Nuevo libro: menú Archivo (Ctrl+N)");
        lblAyuda.setWrapText(true);
        lblAyuda.setTextFill(Color.DIMGRAY);
        lblAyuda.setFont(Font.font("System", 11));

        panelFicha.getChildren().addAll(lblCabecera, lblMensajeSinSeleccion, gridFicha, lblAyuda);
        return panelFicha;
    }

    private Label crearBarraEstado() {
        lblEstadoBarra = new Label("Listo.");
        lblEstadoBarra.setPadding(new Insets(6, 12, 6, 12));
        lblEstadoBarra.setMaxWidth(Double.MAX_VALUE);
        return lblEstadoBarra;
    }

    /**
     * Muestra los datos del libro seleccionado en la ficha o el aviso si no hay selección.
     * @param libro libro seleccionado o null si se deselecciona
     */
    public void mostrarFicha(Libro libro) {
        if (libro == null) {
            lblMensajeSinSeleccion.setVisible(true);
            lblMensajeSinSeleccion.setManaged(true);
            gridFicha.setVisible(false);
            return;
        }
        lblMensajeSinSeleccion.setVisible(false);
        lblMensajeSinSeleccion.setManaged(false);
        gridFicha.setVisible(true);

        lblTituloValor.setText(libro.getTitulo());
        lblAutorValor.setText(libro.getAutor());
        lblAnioValor.setText(String.valueOf(libro.getAnio()));
        lblPaginasValor.setText(String.valueOf(libro.getPaginas()));
        lblGeneroValor.setText(libro.getGenero());

        if (libro.isDisponible()) {
            lblEstadoValor.setText("Disponible");
            lblEstadoValor.setTextFill(Color.GREEN);
        } else {
            lblEstadoValor.setText("Prestado");
            lblEstadoValor.setTextFill(Color.CRIMSON);
        }
    }

    /**
     * Actualiza el texto del contador de libros visibles frente al total.
     * @param visibles número de libros tras filtrar
     * @param total número total de libros en la biblioteca
     */
    public void mostrarContador(int visibles, int total) {
        lblContador.setText("Mostrando " + visibles + " de " + total + " libros");
    }

    /**
     * Actualiza el mensaje mostrado en la barra de estado inferior.
     * @param texto mensaje informativo de la última operación
     */
    public void mostrarMensaje(String texto) {
        lblEstadoBarra.setText(texto);
    }

    /** @return contenedor raíz de la ventana principal */
    public Parent getRaiz() { return raiz; }

    /** @return opción de menú Nuevo libro */
    public MenuItem getMiNuevoLibro() { return miNuevoLibro; }

    /** @return opción de menú Salir */
    public MenuItem getMiSalir() { return miSalir; }

    /** @return opción de menú Prestar */
    public MenuItem getMiPrestar() { return miPrestar; }

    /** @return opción de menú Devolver */
    public MenuItem getMiDevolver() { return miDevolver; }

    /** @return opción de menú Acerca de */
    public MenuItem getMiAcercaDe() { return miAcercaDe; }

    /** @return campo de texto de búsqueda */
    public TextField getTxtBusqueda() { return txtBusqueda; }

    /** @return desplegable de filtro por género */
    public ComboBox<String> getCmbGenero() { return cmbGenero; }

    /** @return grupo de botones de disponibilidad */
    public ToggleGroup getGrupoDisponibilidad() { return grupoDisponibilidad; }

    /** @return botón radio Todos */
    public RadioButton getRbTodos() { return rbTodos; }

    /** @return botón radio Disponibles */
    public RadioButton getRbDisponibles() { return rbDisponibles; }

    /** @return botón radio Prestados */
    public RadioButton getRbPrestados() { return rbPrestados; }

    /** @return lista visual de libros */
    public ListView<Libro> getLista() { return lstLibros; }

    /** @return opción Eliminar del menú contextual */
    public MenuItem getMiEliminar() { return miEliminar; }
}