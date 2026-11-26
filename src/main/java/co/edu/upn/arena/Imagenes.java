package co.edu.upn.arena;

import java.net.URL;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

// Las imágenes que salen en las listas y tablas
public class Imagenes {

    // Foto redonda de un campeón, con un aro dorado como en la selección de campeón del juego.
    // Las fotos están en resources/campeones y cada una se llama igual que el campeón (Ahri.png)
    public static Node campeon(String nombre, int tamano) {
        URL archivo = Imagenes.class.getResource("campeones/" + nombre + ".png");
        if (archivo == null) {
            return null;    // si falta la foto, solo se ve el nombre
        }
        ImageView foto = new ImageView(new Image(archivo.toExternalForm()));
        foto.setFitWidth(tamano);
        foto.setFitHeight(tamano);

        // El clip recorta la foto con la forma del círculo
        double radio = tamano / 2.0;
        foto.setClip(new Circle(radio, radio, radio));

        Circle aro = new Circle(radio);
        aro.setFill(Color.TRANSPARENT);
        aro.setStroke(Color.web("#C8AA6E"));

        return new StackPane(foto, aro);    // el aro queda encima de la foto
    }

    // Ícono de una línea: "Top" busca img/top.png
    public static ImageView linea(String linea, int tamano) {
        String archivo = "img/" + linea.toLowerCase() + ".png";
        ImageView icono = new ImageView(new Image(Imagenes.class.getResourceAsStream(archivo)));
        icono.setFitWidth(tamano);
        icono.setFitHeight(tamano);
        return icono;
    }
}
