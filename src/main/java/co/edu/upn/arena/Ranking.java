package co.edu.upn.arena;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Calcula la tabla de una línea con los mismos 4 pasos de la clasificación.
// La usan dos pantallas: Líneas y MVP, e Inicio (para saber quién es el MVP)
public class Ranking {

    // linea puede ser "Top", "Jungla", "Mid", "ADC", "Soporte" o "General" (todas)
    public static List<FilaLinea> calcular(String linea) throws SQLException {
        // 1. Una fila por jugador. El Map es como un diccionario: id del jugador -> fila
        Map<Integer, FilaLinea> filas = new HashMap<>();

        // 2. Cada estadística suma a la fila de su jugador
        for (Estadistica e : EstadisticaDAO.listar()) {
            if (linea.equals("General") || linea.equals(e.getLinea())) {
                if (!filas.containsKey(e.getJugadorId())) {
                    filas.put(e.getJugadorId(), new FilaLinea(e.getAlias(), e.getLinea(), e.getEquipo()));
                }
                filas.get(e.getJugadorId()).sumarPartido(e);
            }
        }

        // 3. Ordenar: mejor puntaje arriba; si empatan, mejor KDA
        List<FilaLinea> lista = new ArrayList<>(filas.values());
        lista.sort((x, y) -> {
            if (x.calcularPuntaje() != y.calcularPuntaje()) {
                return Double.compare(y.calcularPuntaje(), x.calcularPuntaje());
            }
            return Double.compare(y.calcularKda(), x.calcularKda());
        });

        // 4. Numerar las posiciones
        for (int i = 0; i < lista.size(); i++) {
            lista.get(i).setPosicion(i + 1);
        }
        return lista;
    }
}
