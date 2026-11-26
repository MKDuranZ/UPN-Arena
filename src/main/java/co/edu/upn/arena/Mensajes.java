package co.edu.upn.arena;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.Region;

public class Mensajes {

    public static void info(String texto) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, texto);
        preparar(alerta);
        alerta.showAndWait();
    }

    public static void error(String texto) {
        Alert alerta = new Alert(Alert.AlertType.ERROR, texto);
        preparar(alerta);
        alerta.showAndWait();
    }

    // Devuelve true si la persona pulsa "Aceptar"
    public static boolean confirmar(String texto) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, texto);
        preparar(alerta);
        return alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    // Lo que tienen en común las tres ventanitas
    private static void preparar(Alert alerta) {
        alerta.setHeaderText(null);
        alerta.setTitle("UPN Arena");
        // Las alertas no toman solas el CSS de la app, hay que ponérselo
        alerta.getDialogPane().getStylesheets().add(Mensajes.class.getResource("estilos.css").toExternalForm());
        // Sin esto los mensajes largos salen cortados con "..."
        alerta.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
    }
}
