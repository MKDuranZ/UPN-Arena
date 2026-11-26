package co.edu.upn.arena;

import javafx.scene.control.TableCell;

// Igual que CeldaCampeon, pero para la columna Campeón de la tabla de jugadores
public class CeldaTablaCampeon extends TableCell<Jugador, String> {

    @Override
    protected void updateItem(String campeon, boolean vacia) {
        super.updateItem(campeon, vacia);
        if (vacia || campeon == null) {
            setText(null);
            setGraphic(null);
        } else {
            setText(campeon);
            setGraphic(Imagenes.campeon(campeon, 24));
        }
    }
}
