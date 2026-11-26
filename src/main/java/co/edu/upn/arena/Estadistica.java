package co.edu.upn.arena;

// Lo que hizo UN jugador en UN partido
public class Estadistica {

    private int id;
    private int partidoId;
    private int jugadorId;
    private String alias;
    private String linea;
    private String equipo;
    private int kills;
    private int muertes;
    private int asistencias;
    private int cs;             // súbditos farmeados
    private int objetivos;      // dragones, barones y torres tomados con el equipo
    private int robos;          // objetivos robados al rival

    public Estadistica(int id, int partidoId, int jugadorId, String alias, String linea, String equipo,
                       int kills, int muertes, int asistencias, int cs, int objetivos, int robos) {
        // Igual que Partido, la estadística protege sus propias reglas
        if (kills < 0 || muertes < 0 || asistencias < 0 || cs < 0 || objetivos < 0 || robos < 0) {
            throw new IllegalArgumentException("Ninguna estadística puede ser negativa.");
        }
        if (robos > objetivos) {
            throw new IllegalArgumentException("Los objetivos robados no pueden ser más que los objetivos.");
        }
        this.id = id;
        this.partidoId = partidoId;
        this.jugadorId = jugadorId;
        this.alias = alias;
        this.linea = linea;
        this.equipo = equipo;
        this.kills = kills;
        this.muertes = muertes;
        this.asistencias = asistencias;
        this.cs = cs;
        this.objetivos = objetivos;
        this.robos = robos;
    }

    // KDA = (kills + asistencias) / muertes. Si no murió se divide entre 1
    public String getKda() {
        int divisor = muertes;
        if (divisor == 0) {
            divisor = 1;
        }
        double kda = (double) (kills + asistencias) / divisor;
        return String.format("%.2f", kda);
    }

    public int getId() { return id; }
    public int getPartidoId() { return partidoId; }
    public int getJugadorId() { return jugadorId; }
    public String getAlias() { return alias; }
    public String getLinea() { return linea; }
    public String getEquipo() { return equipo; }
    public int getKills() { return kills; }
    public int getMuertes() { return muertes; }
    public int getAsistencias() { return asistencias; }
    public int getCs() { return cs; }
    public int getObjetivos() { return objetivos; }
    public int getRobos() { return robos; }
}
