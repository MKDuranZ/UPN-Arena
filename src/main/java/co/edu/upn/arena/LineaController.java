package co.edu.upn.arena;

import java.sql.SQLException;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

// Las cinco tablas por línea y la General, con la tarjeta del mejor arriba
public class LineaController {

    @FXML private Button btnTop;
    @FXML private Button btnJungla;
    @FXML private Button btnMid;
    @FXML private Button btnAdc;
    @FXML private Button btnSoporte;
    @FXML private Button btnGeneral;
    @FXML private Label lblLinea;
    @FXML private Label lblTituloMvp;
    @FXML private Label lblNombreMvp;
    @FXML private Label lblDetalleMvp;
    @FXML private TableView<FilaLinea> tabla;
    @FXML private TableColumn<FilaLinea, Integer> colPos;
    @FXML private TableColumn<FilaLinea, String> colAlias;
    @FXML private TableColumn<FilaLinea, String> colEquipo;
    @FXML private TableColumn<FilaLinea, String> colLinea;
    @FXML private TableColumn<FilaLinea, Integer> colPJ;
    @FXML private TableColumn<FilaLinea, Integer> colKills;
    @FXML private TableColumn<FilaLinea, Integer> colMuertes;
    @FXML private TableColumn<FilaLinea, Integer> colAsistencias;
    @FXML private TableColumn<FilaLinea, String> colKda;
    @FXML private TableColumn<FilaLinea, Integer> colCs;
    @FXML private TableColumn<FilaLinea, Integer> colObjetivos;
    @FXML private TableColumn<FilaLinea, Integer> colRobos;
    @FXML private TableColumn<FilaLinea, String> colPuntaje;

    @FXML
    private void initialize() {
        colPos.setCellValueFactory(new PropertyValueFactory<>("posicion"));
        colAlias.setCellValueFactory(new PropertyValueFactory<>("alias"));
        colEquipo.setCellValueFactory(new PropertyValueFactory<>("equipo"));
        colLinea.setCellValueFactory(new PropertyValueFactory<>("linea"));
        colPJ.setCellValueFactory(new PropertyValueFactory<>("jugados"));
        colKills.setCellValueFactory(new PropertyValueFactory<>("kills"));
        colMuertes.setCellValueFactory(new PropertyValueFactory<>("muertes"));
        colAsistencias.setCellValueFactory(new PropertyValueFactory<>("asistencias"));
        colKda.setCellValueFactory(new PropertyValueFactory<>("kda"));
        colCs.setCellValueFactory(new PropertyValueFactory<>("cs"));
        colObjetivos.setCellValueFactory(new PropertyValueFactory<>("objetivos"));
        colRobos.setCellValueFactory(new PropertyValueFactory<>("robos"));
        colPuntaje.setCellValueFactory(new PropertyValueFactory<>("puntaje"));
        colLinea.setCellFactory(columna -> new CeldaTablaLinea<>());
        mostrar("Top", btnTop);
    }

    @FXML
    private void verTop() {
        mostrar("Top", btnTop);
    }

    @FXML
    private void verJungla() {
        mostrar("Jungla", btnJungla);
    }

    @FXML
    private void verMid() {
        mostrar("Mid", btnMid);
    }

    @FXML
    private void verAdc() {
        mostrar("ADC", btnAdc);
    }

    @FXML
    private void verSoporte() {
        mostrar("Soporte", btnSoporte);
    }

    @FXML
    private void verGeneral() {
        mostrar("General", btnGeneral);
    }

    private void mostrar(String linea, Button boton) {
        try {
            List<FilaLinea> lista = Ranking.calcular(linea);
            tabla.getItems().setAll(lista);
            lblLinea.setText(linea);
            // La columna Línea solo hace falta en la General
            colLinea.setVisible(linea.equals("General"));
            llenarTarjeta(linea, lista);
        } catch (SQLException e) {
            Mensajes.error("No se pudieron calcular las estadísticas.");
        }

        // Igual que en el menú: solo el botón de la línea que se ve queda resaltado
        Button[] botones = {btnTop, btnJungla, btnMid, btnAdc, btnSoporte, btnGeneral};
        for (Button b : botones) {
            b.getStyleClass().remove("linea-activa");
        }
        boton.getStyleClass().add("linea-activa");
    }

    // La tarjeta de arriba muestra al primero de la línea
    private void llenarTarjeta(String linea, List<FilaLinea> lista) {
        if (linea.equals("General")) {
            lblTituloMvp.setText("MVP DEL MUNDIAL");
        } else {
            lblTituloMvp.setText("MEJOR " + linea.toUpperCase());
        }

        if (lista.isEmpty()) {
            lblNombreMvp.setText("Sin datos");
            lblDetalleMvp.setText("Registra estadísticas en la pantalla Estadísticas.");
            return;
        }

        FilaLinea primero = lista.get(0);
        lblNombreMvp.setText(primero.getAlias());
        String detalle = primero.getEquipo() + "  ·  " + primero.getPuntaje() + " pts por partido  ·  KDA " + primero.getKda();
        // El toque de Faker
        if (linea.equals("General")) {
            detalle = detalle + "  ·  El Faker de UPN Arena";
        } else if (linea.equals("Mid")) {
            detalle = detalle + "  ·  Va por el camino de Faker";
        }
        lblDetalleMvp.setText(detalle);
    }
}
