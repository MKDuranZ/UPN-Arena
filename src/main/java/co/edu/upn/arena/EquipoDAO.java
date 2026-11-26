package co.edu.upn.arena;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO {

    public static void guardar(Equipo e) throws SQLException {
        String sql = "INSERT INTO equipo (nombre, juego) VALUES (?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getJuego());
            ps.executeUpdate();
        }
    }

    public static List<Equipo> listar() throws SQLException {
        List<Equipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipo ORDER BY nombre";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Equipo(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("juego")));
            }
        }
        return lista;
    }

    // Elimina el equipo en cuatro pasos para no dejar datos sueltos:
    // 1. las estadísticas de sus partidos, 2. sus partidos,
    // 3. sus jugadores quedan sin equipo (no se borran), 4. el equipo
    public static void eliminar(int equipoId) throws SQLException {
        String paso1 = "DELETE FROM estadistica WHERE partido_id IN "
                + "(SELECT id FROM partido WHERE equipo_a = ? OR equipo_b = ?)";
        String paso2 = "DELETE FROM partido WHERE equipo_a = ? OR equipo_b = ?";
        String paso3 = "UPDATE jugador SET equipo_id = 0 WHERE equipo_id = ?";
        String paso4 = "DELETE FROM equipo WHERE id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps1 = con.prepareStatement(paso1);
             PreparedStatement ps2 = con.prepareStatement(paso2);
             PreparedStatement ps3 = con.prepareStatement(paso3);
             PreparedStatement ps4 = con.prepareStatement(paso4)) {
            ps1.setInt(1, equipoId);
            ps1.setInt(2, equipoId);
            ps1.executeUpdate();
            ps2.setInt(1, equipoId);
            ps2.setInt(2, equipoId);
            ps2.executeUpdate();
            ps3.setInt(1, equipoId);
            ps3.executeUpdate();
            ps4.setInt(1, equipoId);
            ps4.executeUpdate();
        }
    }
}
