# Gestión de Biblioteca (JavaFX · MVC)

Aplicación de escritorio en Java 21 y JavaFX siguiendo el patrón Modelo-Vista-Controlador (MVC) para buscar, prestar, devolver y dar de alta o baja libros en el catálogo de una biblioteca.

## Capturas de pantalla
<img width="1080" height="717" alt="image" src="https://github.com/user-attachments/assets/dd0a899e-2f36-4f83-90d5-be1e324e2ba4" />
<img width="1065" height="710" alt="image" src="https://github.com/user-attachments/assets/c7a9cb73-19e3-4625-82ef-37c874933054" />
<img width="1090" height="721" alt="image" src="https://github.com/user-attachments/assets/54f70d50-cc10-486b-a75f-5e18340caffc" />





## Arquitectura MVC

* **Modelo (`com.aula.biblioteca.modelo`):** `Libro` guarda los datos de cada libro y sus reglas (`prestar()`, `devolver()`). `Biblioteca` mantiene la `ObservableList<Libro>` en memoria, evita duplicados y devuelve los géneros ordenados sin repetir. No depende de `javafx.scene`.
* **Vista (`com.aula.biblioteca.vista`):** `VistaPrincipal` monta el `BorderPane` con sus cinco zonas (menú, filtros, lista, ficha y barra de estado) y `VistaNuevoLibro` crea la ventana modal para dar de alta libros. Ninguna vista tiene eventos ni llama al modelo.
* **Controlador (`com.aula.biblioteca.controlador`):** `ControladorPrincipal` conecta la `FilteredList`, escucha los filtros y la selección de la lista y actualiza la interfaz. `ControladorNuevoLibro` valida los campos del diálogo modal y crea el `Libro`.
* **Arranque (`com.aula.biblioteca`):** `BibliotecaApp` crea el modelo, la vista y el controlador, los conecta y abre la ventana principal.

**¿Qué cambiaría si mañana los libros se guardaran en un fichero?**
Solo habría que tocar la capa **Modelo** (`Biblioteca` o una clase auxiliar llamada desde ella para leer y guardar en fichero). Ni las vistas ni los controladores cambiarían porque siguen usando los mismos métodos y la `ObservableList`.



## Eventos (E1–E7)

| ID | Control que lo produce | Evento o propiedad | Método del controlador | Qué se actualiza en la vista |
| :--- | :--- | :--- | :--- | :--- |
| **E1** | `TextField` (`txtBusqueda`) | `ChangeListener` (`textProperty`) | `actualizarLista()` | Filtra en tiempo real `lstLibros` y actualiza `lblContador`. |
| **E2** | `ComboBox` (`cmbGenero`) y `ToggleGroup` (`grupoDisponibilidad`) | `ActionEvent` (`setOnAction`) y `ChangeListener` (`selectedToggleProperty`) | `actualizarLista()` | Combina género y disponibilidad con la búsqueda en `lstLibros` y actualiza `lblContador`. |
| **E3** | `ListView` (`lstLibros`) | `ChangeListener` (`selectedItemProperty`) | `actualizarSeleccion(libro)` | Muestra la ficha del libro con color de estado y habilita/deshabilita *Prestar*, *Devolver* y *Eliminar*. |
| **E4** | `MenuItem` (`miPrestar` y `miDevolver`) | `ActionEvent` (`setOnAction`) | `prestarSeleccionado()` / `devolverSeleccionado()` | Refresca la lista, vuelve a aplicar filtros, actualiza ficha y opciones del menú y muestra aviso en la barra de estado. |
| **E5** | `MenuItem` (`miEliminar` en `ContextMenu`) | `ActionEvent` (`setOnAction`) | `eliminarSeleccionado()` | Muestra `Alert` (`CONFIRMATION`); si acepta, elimina el libro, actualiza géneros/lista y avisa en estado. |
| **E6** | `MenuItem` (`miNuevoLibro` / `Ctrl+N`) y `Button` (`btnGuardar`) | `ActionEvent` (`setOnAction`) | `abrirNuevoLibro()` / `guardarLibro()` | Abre el diálogo modal; valida campos y duplicados con `Alert` (`WARNING`); añade, selecciona el libro y actualiza géneros. |
| **E7** | `MenuItem` (`miSalir` / `Ctrl+Q`) y `Stage` | `ActionEvent` (`setOnAction`) y `WindowEvent` (`setOnCloseRequest`) | `confirmarSalida(evento)` | Muestra `Alert` (`CONFIRMATION`) avisando de que no se guardan los datos; cierra solo si acepta. |



## Usabilidad (U1–U4)

* **Distribución de acciones:** Menú `Archivo` primero (`Nuevo libro…` con atajo `Ctrl+N`, separador y `Salir` con `Ctrl+Q`) y `Ayuda` (`Acerca de`) al final. Las acciones de préstamo (`Prestar`, `Devolver`) están agrupadas en el menú `Libro` y deshabilitadas cuando no se pueden usar, mientras que la acción destructiva (`Eliminar`) va separada en el menú contextual de la lista.

| Situación | Texto del mensaje | Dónde aparece |
| :--- | :--- | :--- |
| Arranque inicial | `Listo.` | Barra de estado |
| Prestar libro | `Libro prestado: «<Título>».` | Barra de estado |
| Devolver libro | `Libro devuelto: «<Título>».` | Barra de estado |
| Eliminar libro | `Libro eliminado: «<Título>».` | Barra de estado |
| Alta de libro correcta | `Libro añadido: «<Título>».` | Barra de estado |
| Confirmar eliminación | `¿Eliminar «<Título>»? / Esta acción quitará el libro del catálogo.` | `Alert` (`CONFIRMATION`) |
| Error: falta título | `Falta el título. Escríbelo para poder guardar.` | `Alert` (`WARNING`) |
| Error: falta autor | `Falta el autor. Escríbelo para poder guardar.` | `Alert` (`WARNING`) |
| Error: falta género | `Falta el género. Elige uno o escríbelo para poder guardar.` | `Alert` (`WARNING`) |
| Error: libro duplicado | `Ya existe un libro con ese título y autor. Cambia los datos para guardar.` | `Alert` (`WARNING`) |
| Confirmar salida | `¿Seguro que quieres salir? / Los cambios realizados en memoria no se guardarán al cerrar.` | `Alert` (`CONFIRMATION`) |
| Acerca de | `Gestión de Biblioteca — 2.º DAM / Aplicación JavaFX con arquitectura MVC...` | `Alert` (`INFORMATION`) |



## Tabla de pruebas

| N.º | Acción | Resultado esperado | Resultado obtenido | Incidencia |
| --- | --- | --- | --- | --- |
| 1 | Escribir «un» en la búsqueda | La lista muestra solo libros con «un» en el título o el autor, y el contador se actualiza | Muestra *Niebla* (Unamuno) y *El arte de la guerra* (Sun Tzu) y actualiza el contador a 2 de 12 | Ninguna |
| 2 | Seleccionar un libro prestado y abrir el menú Libro | Prestar deshabilitado y Devolver habilitado | *Prestar* aparece deshabilitado y *Devolver* habilitado | Ninguna |
| 3 | Guardar un libro nuevo sin autor | Aviso indicando que falta el autor; el diálogo sigue abierto | Muestra `Alert` «Falta el autor. Escríbelo para poder guardar.» y mantiene el diálogo abierto | Ninguna |
| 4 | Cerrar la ventana y cancelar | La aplicación sigue abierta | El diálogo de confirmación se cierra y la ventana principal permanece abierta | Ninguna |
| 5 | Filtrar por género «teatro» y disponibilidad «Disponibles» | Muestra únicamente las obras de teatro disponibles | Muestra *Don Juan Tenorio* y *Luces de bohemia* (2 de 12 libros) | Ninguna |
| 6 | Seleccionar un libro disponible y pulsar `Libro → Prestar` | Cambia estado a «Prestado» en rojo, deshabilita Prestar, habilita Devolver y avisa en estado | Ficha pasa a «Prestado» en rojo, se actualizan las opciones y avisa en la barra de estado | Ninguna |
| 7 | Guardar un libro nuevo con título y autor ya existentes | Aviso indicando que el libro ya existe; no se duplica | Muestra `Alert` de libro duplicado y no lo añade al catálogo | Ninguna |
| 8 | Clic derecho sobre un libro → `Eliminar` y aceptar | Elimina el libro del catálogo, actualiza el contador y muestra confirmación en estado | Se elimina el libro de la lista, baja el total a 11 y lo confirma en la barra de estado | Ninguna |
