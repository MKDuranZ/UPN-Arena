package co.edu.upn.arena;

import javafx.scene.control.TableCell;

// Columna "Línea" de las tablas: el ícono de la línea al lado del texto.
// <T> quiere decir que sirve para cualquier tabla: de jugadores, de estadísticas o de líneas
public class CeldaTablaLinea<T> extends TableCell<T, String> {

    @Override
    protected void updateItem(String linea, boolean vacia) {
        super.updateItem(linea, vacia);
        if (vacia || linea == null) {
            setText(null);
            setGraphic(null);
        } else {
            setText(linea);
            setGraphic(Imagenes.linea(linea, 16));
        }
    }
}
