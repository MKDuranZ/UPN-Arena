package co.edu.upn.arena;

import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class JugadorController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtAlias;
    @FXML private ComboBox<String> cbLinea;
    @FXML private ComboBox<String> cbCampeon;
    @FXML private TableView<Jugador> tabla;
    @FXML private TableColumn<Jugador, String> colNombre;
    @FXML private TableColumn<Jugador, String> colAlias;
    @FXML private TableColumn<Jugador, String> colLinea;
    @FXML private TableColumn<Jugador, String> colCampeon;

    private ObservableList<Jugador> jugadores = FXCollections.observableArrayList();

    // Se ejecuta solo, apenas se abre la pantalla
    @FXML
    private void initialize() {
        cbLinea.getItems().setAll(Jugador.LINEAS);
        cbCampeon.getItems().setAll(Campeones.LISTA);    // los 173 campeones

        // Cada campeón con su foto redonda, en la lista y en la casilla ya elegida
        cbCampeon.setCellFactory(lista -> new CeldaCampeon());
        cbCampeon.setButtonCell(new CeldaCampeon());

        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colAlias.setCellValueFactory(new PropertyValueFactory<>("alias"));
        colLinea.setCellValueFactory(new PropertyValueFactory<>("linea"));
        colCampeon.setCellValueFactory(new PropertyValueFactory<>("campeon"));
        colLinea.setCellFactory(columna -> new CeldaTablaLinea<>());
        colCampeon.setCellFactory(columna -> new CeldaTablaCampeon());
        tabla.setItems(jugadores);
        cargar();
    }

    // Trae los jugadores desde la base de datos
    private void cargar() {
        try {
            jugadores.setAll(JugadorDAO.listar());
        } catch (SQLException e) {
            Mensajes.error("No se pudieron cargar los jugadores.");
        }
    }

    @FXML
    private void guardar() {
        if (!datosValidos()) {
            return;
        }
        try {
            JugadorDAO.guardar(new Jugador(0, txtNombre.getText().trim(), txtAlias.getText().trim(),
                    cbLinea.getValue(), cbCampeon.getValue(), 0));
            cargar();
            limpiar();
            Mensajes.info("Jugador registrado.");
        } catch (SQLException e) {
            Mensajes.error("No se pudo guardar. ¿Ya hay un jugador con ese alias?");
        }
    }

    @FXML
    private void actualizar() {
        Jugador j = tabla.getSelectionModel().getSelectedItem();
        if (j == null) {
            Mensajes.error("Primero selecciona un jugador de la tabla.");
            return;
        }
        if (!datosValidos()) {
            return;
        }
        // Si ya está en un equipo no puede cambiar de línea: quedarían dos en la misma
        if (j.getEquipoId() != 0 && !j.getLinea().equals(cbLinea.getValue())) {
            Mensajes.error("Este jugador ya está en un equipo. Quítalo del equipo antes de cambiarle la línea.");
            return;
        }
        j.setNombre(txtNombre.getText().trim());
        j.setAlias(txtAlias.getText().trim());
        j.setLinea(cbLinea.getValue());
        j.setCampeon(cbCampeon.getValue());
        try {
            JugadorDAO.actualizar(j);
            cargar();
            limpiar();
            Mensajes.info("Datos actualizados.");
        } catch (SQLException e) {
            Mensajes.error("No se pudo actualizar. ¿Ya hay un jugador con ese alias?");
            cargar();
        }
    }

    @FXML
    private void eliminar() {
        Jugador j = tabla.getSelectionModel().getSelectedItem();
        if (j == null) {
            Mensajes.error("Primero selecciona un jugador de la tabla.");
            return;
        }
        if (Mensajes.confirmar("¿Seguro que quieres eliminar a " + j.getAlias()
                + "? También se borran sus estadísticas.")) {
            try {
                JugadorDAO.eliminar(j.getId());
                cargar();
                limpiar();
            } catch (SQLException e) {
                Mensajes.error("No se pudo eliminar.");
            }
        }
    }

    // Al hacer clic en una fila, sus datos pasan al formulario
    @FXML
    private void seleccionar() {
        Jugador j = tabla.getSelectionModel().getSelectedItem();
        if (j != null) {
            txtNombre.setText(j.getNombre());
            txtAlias.setText(j.getAlias());
            cbLinea.setValue(j.getLinea());
            cbCampeon.setValue(j.getCampeon());
        }
    }

    @FXML
    private void limpiar() {
        txtNombre.clear();
        txtAlias.clear();
        cbLinea.setValue(null);
        cbCampeon.setValue(null);
        tabla.getSelectionModel().clearSelection();
    }

    private boolean datosValidos() {
        if (txtNombre.getText().isBlank() || txtAlias.getText().isBlank()) {
            Mensajes.error("Completa el nombre y el alias.");
            return false;
        }
        if (cbLinea.getValue() == null) {
            Mensajes.error("Elige la línea del jugador.");
            return false;
        }
        if (cbCampeon.getValue() == null) {
            Mensajes.error("Elige el campeón con el que juega.");
            return false;
        }
        return true;
    }
}
