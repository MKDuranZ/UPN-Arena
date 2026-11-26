package co.edu.upn.arena;

import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class EstadisticaController {

    @FXML private ComboBox<Partido> cbPartido;
    @FXML private ComboBox<Jugador> cbJugador;
    @FXML private TextField txtKills;
    @FXML private TextField txtMuertes;
    @FXML private TextField txtAsistencias;
    @FXML private TextField txtCs;
    @FXML private TextField txtObjetivos;
    @FXML private TextField txtRobos;
    @FXML private TableView<Estadistica> tabla;
    @FXML private TableColumn<Estadistica, String> colAlias;
    @FXML private TableColumn<Estadistica, String> colEquipo;
    @FXML private TableColumn<Estadistica, String> colLinea;
    @FXML private TableColumn<Estadistica, Integer> colKills;
    @FXML private TableColumn<Estadistica, Integer> colMuertes;
    @FXML private TableColumn<Estadistica, Integer> colAsistencias;
    @FXML private TableColumn<Estadistica, String> colKda;
    @FXML private TableColumn<Estadistica, Integer> colCs;
    @FXML private TableColumn<Estadistica, Integer> colObjetivos;
    @FXML private TableColumn<Estadistica, Integer> colRobos;

    @FXML
    private void initialize() {
        colAlias.setCellValueFactory(new PropertyValueFactory<>("alias"));
        colEquipo.setCellValueFactory(new PropertyValueFactory<>("equipo"));
        colLinea.setCellValueFactory(new PropertyValueFactory<>("linea"));
        colKills.setCellValueFactory(new PropertyValueFactory<>("kills"));
        colMuertes.setCellValueFactory(new PropertyValueFactory<>("muertes"));
        colAsistencias.setCellValueFactory(new PropertyValueFactory<>("asistencias"));
        colKda.setCellValueFactory(new PropertyValueFactory<>("kda"));
        colCs.setCellValueFactory(new PropertyValueFactory<>("cs"));
        colObjetivos.setCellValueFactory(new PropertyValueFactory<>("objetivos"));
        colRobos.setCellValueFactory(new PropertyValueFactory<>("robos"));
        colLinea.setCellFactory(columna -> new CeldaTablaLinea<>());

        // Solo se registran estadísticas de partidos que ya se jugaron
        try {
            for (Partido p : PartidoDAO.listar()) {
                if (p.isFinalizado()) {
                    cbPartido.getItems().add(p);
                }
            }
        } catch (SQLException e) {
            Mensajes.error("No se pudieron cargar los partidos.");
        }
    }

    // Al elegir un partido se cargan los jugadores de sus dos equipos y lo que ya está registrado
    @FXML
    private void elegirPartido() {
        Partido p = cbPartido.getValue();
        if (p == null) {
            return;
        }
        try {
            cbJugador.getItems().setAll(JugadorDAO.listarPorEquipo(p.getEquipoAId()));
            cbJugador.getItems().addAll(JugadorDAO.listarPorEquipo(p.getEquipoBId()));
            tabla.getItems().setAll(EstadisticaDAO.listarPorPartido(p.getId()));
        } catch (SQLException e) {
            Mensajes.error("No se pudieron cargar los datos del partido.");
        }
    }

    @FXML
    private void guardar() {
        Partido p = cbPartido.getValue();
        Jugador j = cbJugador.getValue();
        if (p == null || j == null) {
            Mensajes.error("Elige el partido y el jugador.");
            return;
        }
        try {
            int kills = Integer.parseInt(txtKills.getText().trim());
            int muertes = Integer.parseInt(txtMuertes.getText().trim());
            int asistencias = Integer.parseInt(txtAsistencias.getText().trim());
            int cs = Integer.parseInt(txtCs.getText().trim());
            int objetivos = Integer.parseInt(txtObjetivos.getText().trim());
            int robos = Integer.parseInt(txtRobos.getText().trim());

            // Aquí la estadística revisa sus reglas (nada negativo, robos no más que objetivos)
            Estadistica e = new Estadistica(0, p.getId(), j.getId(), j.getAlias(), j.getLinea(), "",
                    kills, muertes, asistencias, cs, objetivos, robos);
            EstadisticaDAO.guardar(e);
            limpiar();
            elegirPartido();     // vuelve a cargar la tabla
            Mensajes.info("Estadísticas guardadas.");
        } catch (NumberFormatException e) {
            Mensajes.error("Llena las seis casillas con números enteros.");
        } catch (IllegalArgumentException e) {
            Mensajes.error(e.getMessage());     // el mensaje que escribimos en Estadistica
        } catch (SQLException e) {
            Mensajes.error("No se pudo guardar. ¿Ese jugador ya tiene estadísticas en este partido?");
        }
    }

    @FXML
    private void eliminar() {
        Estadistica e = tabla.getSelectionModel().getSelectedItem();
        if (e == null) {
            Mensajes.error("Primero selecciona una fila de la tabla.");
            return;
        }
        if (Mensajes.confirmar("¿Seguro que quieres borrar las estadísticas de " + e.getAlias() + "?")) {
            try {
                EstadisticaDAO.eliminar(e.getId());
                elegirPartido();
            } catch (SQLException ex) {
                Mensajes.error("No se pudo eliminar.");
            }
        }
    }

    private void limpiar() {
        txtKills.clear();
        txtMuertes.clear();
        txtAsistencias.clear();
        txtCs.clear();
        txtObjetivos.clear();
        txtRobos.clear();
        cbJugador.setValue(null);
    }
}
