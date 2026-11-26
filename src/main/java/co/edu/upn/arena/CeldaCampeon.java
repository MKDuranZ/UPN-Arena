package co.edu.upn.arena;

import javafx.scene.control.ListCell;

// Cómo se dibuja cada campeón en la lista desplegable: la foto redonda y el nombre.
// JavaFX llama a updateItem cada vez que una casilla de la lista cambia de campeón
public class CeldaCampeon extends ListCell<String> {

    @Override
    protected void updateItem(String campeon, boolean vacia) {
        super.updateItem(campeon, vacia);
        if (vacia || campeon == null) {
            setText("Campeón");     // texto de ayuda cuando no hay nada elegido
            setGraphic(null);
        } else {
            setText(campeon);
            setGraphic(Imagenes.campeon(campeon, 26));
        }
    }
}
