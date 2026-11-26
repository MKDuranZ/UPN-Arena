package co.edu.upn.arena;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstadisticaDAO {

    public static void guardar(Estadistica e) throws SQLException {
        String sql = "INSERT INTO estadistica (partido_id, jugador_id, kills, muertes, asistencias, cs, objetivos, robos) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getPartidoId());
            ps.setInt(2, e.getJugadorId());
            ps.setInt(3, e.getKills());
            ps.setInt(4, e.getMuertes());
            ps.setInt(5, e.getAsistencias());
            ps.setInt(6, e.getCs());
            ps.setInt(7, e.getObjetivos());
            ps.setInt(8, e.getRobos());
            ps.executeUpdate();
        }
    }

    public static void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM estadistica WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // JOIN con jugador: trae el alias y la línea.
    // LEFT JOIN con equipo: trae el nombre del equipo, y si el jugador ya no tiene equipo igual lo trae
    private static final String CONSULTA = """
            SELECT s.*, j.alias, j.linea, e.nombre AS equipo
            FROM estadistica s
            JOIN jugador j ON s.jugador_id = j.id
            LEFT JOIN equipo e ON j.equipo_id = e.id
            """;

    // Todas las estadísticas del mundial (las usa la pantalla de Líneas)
    public static List<Estadistica> listar() throws SQLException {
        return consultar(CONSULTA, -1);
    }

    // Solo las de un partido
    public static List<Estadistica> listarPorPartido(int partidoId) throws SQLException {
        return consultar(CONSULTA + " WHERE s.partido_id = ? ORDER BY equipo, j.alias", partidoId);
    }

    // Método de apoyo, igual al de JugadorDAO: ejecuta el SELECT y convierte cada fila
    private static List<Estadistica> consultar(String sql, int partidoId) throws SQLException {
        List<Estadistica> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (partidoId >= 0) {
                ps.setInt(1, partidoId);
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String equipo = rs.getString("equipo");
                if (equipo == null) {
                    equipo = "Sin equipo";
                }
                lista.add(new Estadistica(
                        rs.getInt("id"),
                        rs.getInt("partido_id"),
                        rs.getInt("jugador_id"),
                        rs.getString("alias"),
                        rs.getString("linea"),
                        equipo,
                        rs.getInt("kills"),
                        rs.getInt("muertes"),
                        rs.getInt("asistencias"),
                        rs.getInt("cs"),
                        rs.getInt("objetivos"),
                        rs.getInt("robos")));
            }
        }
        return lista;
    }
}
