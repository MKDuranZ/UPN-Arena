package co.edu.upn.arena;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage ventana) throws Exception {
        Conexion.crearTablas();

        // Fuente de los títulos (Cinzel). Hay que cargarla antes de usarla en el CSS
        Font.loadFont(App.class.getResourceAsStream("fuentes/Cinzel-Bold.ttf"), 14);

        // La app arranca con la pantalla de carga; ella misma abre la principal al terminar
        FXMLLoader cargador = new FXMLLoader(App.class.getResource("carga.fxml"));
        Scene escena = new Scene(cargador.load(), 1080, 680);
        escena.getStylesheets().add(App.class.getResource("estilos.css").toExternalForm());

        ventana.setTitle("UPN Arena · Mundial de LoL");
        ventana.getIcons().add(new Image(App.class.getResourceAsStream("img/icono.png")));
        ventana.setScene(escena);
        ventana.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
