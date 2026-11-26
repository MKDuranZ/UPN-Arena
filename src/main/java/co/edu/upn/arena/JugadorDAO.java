package co.edu.upn.arena;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JugadorDAO {

    public static void guardar(Jugador j) throws SQLException {
        String sql = "INSERT INTO jugador (nombre, alias, linea, campeon) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, j.getNombre());
            ps.setString(2, j.getAlias());
            ps.setString(3, j.getLinea());
            ps.setString(4, j.getCampeon());
            ps.executeUpdate();
        }
    }

    public static void actualizar(Jugador j) throws SQLException {
        String sql = "UPDATE jugador SET nombre = ?, alias = ?, linea = ?, campeon = ? WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, j.getNombre());
            ps.setString(2, j.getAlias());
            ps.setString(3, j.getLinea());
            ps.setString(4, j.getCampeon());
            ps.setInt(5, j.getId());
            ps.executeUpdate();
        }
    }

    // Primero se borran sus estadísticas y luego el jugador
    public static void eliminar(int id) throws SQLException {
        try (Connection con = Conexion.conectar();
             PreparedStatement ps1 = con.prepareStatement("DELETE FROM estadistica WHERE jugador_id = ?");
             PreparedStatement ps2 = con.prepareStatement("DELETE FROM jugador WHERE id = ?")) {
            ps1.setInt(1, id);
            ps1.executeUpdate();
            ps2.setInt(1, id);
            ps2.executeUpdate();
        }
    }

    public static List<Jugador> listar() throws SQLException {
        return consultar("SELECT * FROM jugador ORDER BY nombre", -1);
    }

    // equipoId = 0 devuelve los jugadores que todavía no tienen equipo
    public static List<Jugador> listarPorEquipo(int equipoId) throws SQLException {
        return consultar("SELECT * FROM jugador WHERE equipo_id = ? ORDER BY alias", equipoId);
    }

    public static void asignarEquipo(int jugadorId, int equipoId) throws SQLException {
        String sql = "UPDATE jugador SET equipo_id = ? WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, equipoId);
            ps.setInt(2, jugadorId);
            ps.executeUpdate();
        }
    }

    // Método de apoyo: ejecuta un SELECT y convierte cada fila en un Jugador
    private static List<Jugador> consultar(String sql, int equipoId) throws SQLException {
        List<Jugador> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (equipoId >= 0) {
                ps.setInt(1, equipoId);
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Jugador(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("alias"),
                        rs.getString("linea"),
                        rs.getString("campeon"),
                        rs.getInt("equipo_id")));
            }
        }
        return lista;
    }
}
