package co.edu.upn.arena;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

public class PrincipalController {

    @FXML private StackPane contenido;     // el área central de la ventana
    @FXML private Button btnInicio;
    @FXML private Button btnJugadores;
    @FXML private Button btnEquipos;
    @FXML private Button btnPartidos;
    @FXML private Button btnClasificacion;
    @FXML private Button btnEstadisticas;
    @FXML private Button btnLineas;

    // Al abrir la ventana se muestra la pantalla de Inicio
    @FXML
    private void initialize() {
        abrir("inicio.fxml", btnInicio);
    }

    // Carga un archivo .fxml, lo pone en el centro y resalta el botón del menú
    private void abrir(String archivo, Button boton) {
        Sonido.reproducir("clic.wav");
        try {
            Parent vista = FXMLLoader.load(getClass().getResource(archivo));
            contenido.getChildren().setAll(vista);
        } catch (Exception e) {
            Mensajes.error("No se pudo abrir " + archivo);
            e.printStackTrace();   // el detalle aparece en la DEBUG CONSOLE de VS Code
        }

        // Se le quita el resaltado a todos los botones y se le pone solo al elegido
        Button[] botones = {btnInicio, btnJugadores, btnEquipos, btnPartidos,
            btnClasificacion, btnEstadisticas, btnLineas};
        for (Button b : botones) {
            b.getStyleClass().remove("activo");
        }
        boton.getStyleClass().add("activo");
    }

    @FXML
    private void verInicio() {
        abrir("inicio.fxml", btnInicio);
    }

    @FXML
    private void verJugadores() {
        abrir("jugadores.fxml", btnJugadores);
    }

    @FXML
    private void verEquipos() {
        abrir("equipos.fxml", btnEquipos);
    }

    @FXML
    private void verPartidos() {
        abrir("partidos.fxml", btnPartidos);
    }

    @FXML
    private void verClasificacion() {
        abrir("clasificacion.fxml", btnClasificacion);
    }

    @FXML
    private void verEstadisticas() {
        abrir("estadisticas.fxml", btnEstadisticas);
    }

    @FXML
    private void verLineas() {
        abrir("lineas.fxml", btnLineas);
    }
}
