package co.edu.upn.arena;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {

    // El archivo arena.db se crea solo, en la carpeta del proyecto
    private static final String URL = "jdbc:sqlite:arena.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void crearTablas() {
        // El alias no se puede repetir: así se distingue a cada jugador
        String jugador = """
                CREATE TABLE IF NOT EXISTS jugador (
                    id        INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre    TEXT NOT NULL,
                    alias     TEXT NOT NULL UNIQUE,
                    linea     TEXT NOT NULL,
                    campeon   TEXT NOT NULL,
                    equipo_id INTEGER DEFAULT 0
                )""";

        String equipo = """
                CREATE TABLE IF NOT EXISTS equipo (
                    id     INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL UNIQUE,
                    juego  TEXT NOT NULL
                )""";

        String partido = """
                CREATE TABLE IF NOT EXISTS partido (
                    id         INTEGER PRIMARY KEY AUTOINCREMENT,
                    equipo_a   INTEGER NOT NULL,
                    equipo_b   INTEGER NOT NULL,
                    fecha      TEXT NOT NULL,
                    marcador_a INTEGER DEFAULT 0,
                    marcador_b INTEGER DEFAULT 0,
                    finalizado INTEGER DEFAULT 0
                )""";

        // Lo que hizo cada jugador en cada partido.
        // UNIQUE: un jugador solo tiene una fila por partido
        String estadistica = """
                CREATE TABLE IF NOT EXISTS estadistica (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    partido_id  INTEGER NOT NULL,
                    jugador_id  INTEGER NOT NULL,
                    kills       INTEGER DEFAULT 0,
                    muertes     INTEGER DEFAULT 0,
                    asistencias INTEGER DEFAULT 0,
                    cs          INTEGER DEFAULT 0,
                    objetivos   INTEGER DEFAULT 0,
                    robos       INTEGER DEFAULT 0,
                    UNIQUE (partido_id, jugador_id)
                )""";

        try (Connection con = conectar();
             Statement st = con.createStatement()) {
            st.execute(jugador);
            st.execute(equipo);
            st.execute(partido);
            st.execute(estadistica);
        } catch (SQLException e) {
            Mensajes.error("No se pudo crear la base de datos: " + e.getMessage());
        }
    }
}
