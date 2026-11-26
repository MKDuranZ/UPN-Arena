package co.edu.upn.arena;

import java.sql.SQLException;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

// Reto de la guía "Inicio con tarjetas": cuántos equipos, jugadores y partidos hay
public class InicioController {

    @FXML private Label lblMvp;
    @FXML private Label lblEquipos;
    @FXML private Label lblJugadores;
    @FXML private Label lblPartidos;
    @FXML private ListView<String> listaProximos;

    @FXML
    private void initialize() {
        try {
            lblEquipos.setText(String.valueOf(EquipoDAO.listar().size()));
            lblJugadores.setText(String.valueOf(JugadorDAO.listar().size()));

            // Se cuentan los partidos jugados y se listan los que faltan por jugar
            int jugados = 0;
            for (Partido p : PartidoDAO.listar()) {
                if (p.isFinalizado()) {
                    jugados++;
                } else {
                    listaProximos.getItems().add(p.getNombreA() + "  vs  " + p.getNombreB() + "   ·   " + p.getFecha());
                }
            }
            lblPartidos.setText(String.valueOf(jugados));

            // El MVP es el primero de la tabla General
            List<FilaLinea> general = Ranking.calcular("General");
            if (general.isEmpty()) {
                lblMvp.setText("Aún no hay estadísticas");
            } else {
                lblMvp.setText(general.get(0).getAlias() + " · " + general.get(0).getEquipo());
            }
        } catch (SQLException e) {
            Mensajes.error("No se pudo cargar el resumen del mundial.");
        }
    }
}
