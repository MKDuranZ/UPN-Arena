package co.edu.upn.arena;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class CargaController {

    // Frases que van cambiando mientras carga, como en la pantalla de carga del juego
    private static final String[] CONSEJOS = {
        "Consejo: un objetivo robado vale más que tres kills.",
        "Hasta Faker mira el minimapa cada pocos segundos.",
        "Cada 20 de farm suma un punto en la tabla General.",
        "En cada equipo hay un solo jugador por línea."
    };

    @FXML private ImageView mapa;
    @FXML private ProgressBar barra;
    @FXML private Label lblPorcentaje;
    @FXML private Label lblConsejo;

    private int porcentaje = 0;

    @FXML
    private void initialize() {
        Sonido.reproducir("inicio.wav");
        lblConsejo.setText(CONSEJOS[0]);

        // El mapa aparece poco a poco (de transparente a visible en 1 segundo)
        FadeTransition aparecer = new FadeTransition(Duration.seconds(1), mapa);
        aparecer.setFromValue(0);
        aparecer.setToValue(1);
        aparecer.play();

        // Cada 40 milisegundos la barra sube 1 %. Son 100 veces: 4 segundos en total
        Timeline animacion = new Timeline(new KeyFrame(Duration.millis(40), e -> avanzar()));
        animacion.setCycleCount(100);
        animacion.setOnFinished(e -> abrirPrincipal());
        animacion.play();
    }

    private void avanzar() {
        porcentaje++;
        barra.setProgress(porcentaje / 100.0);
        lblPorcentaje.setText(porcentaje + " %");
        // Cada 25 % cambia el consejo
        if (porcentaje % 25 == 0 && porcentaje < 100) {
            lblConsejo.setText(CONSEJOS[porcentaje / 25]);
        }
    }

    // Cambia el contenido de la ventana por la pantalla principal
    private void abrirPrincipal() {
        try {
            Parent principal = FXMLLoader.load(getClass().getResource("principal.fxml"));
            barra.getScene().setRoot(principal);
        } catch (Exception e) {
            Mensajes.error("No se pudo abrir la pantalla principal.");
            e.printStackTrace();
        }
    }
}
