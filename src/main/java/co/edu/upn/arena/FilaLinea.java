package co.edu.upn.arena;

// Una fila de las tablas por línea: lo que lleva un jugador en todo el mundial.
// Funciona como FilaTabla, pero suma estadísticas en vez de resultados
public class FilaLinea {

    private int posicion;
    private String alias;
    private String linea;
    private String equipo;
    private int jugados;
    private int kills;
    private int muertes;
    private int asistencias;
    private int cs;
    private int objetivos;
    private int robos;

    public FilaLinea(String alias, String linea, String equipo) {
        this.alias = alias;
        this.linea = linea;
        this.equipo = equipo;
    }

    // Suma lo que hizo el jugador en un partido
    public void sumarPartido(Estadistica e) {
        jugados++;
        kills = kills + e.getKills();
        muertes = muertes + e.getMuertes();
        asistencias = asistencias + e.getAsistencias();
        cs = cs + e.getCs();
        objetivos = objetivos + e.getObjetivos();
        robos = robos + e.getRobos();
    }

    public double calcularKda() {
        int divisor = muertes;
        if (divisor == 0) {
            divisor = 1;
        }
        return (double) (kills + asistencias) / divisor;
    }

    // Puntaje promedio por partido, para comparar jugadores de líneas distintas:
    // kill 3, asistencia 2, muerte -2, objetivo 2, robo 5 y 1 punto por cada 20 de farm
    public double calcularPuntaje() {
        double total = kills * 3 + asistencias * 2 - muertes * 2 + objetivos * 2 + robos * 5 + cs / 20.0;
        return total / jugados;
    }

    public void setPosicion(int posicion) { this.posicion = posicion; }

    public int getPosicion() { return posicion; }
    public String getAlias() { return alias; }
    public String getLinea() { return linea; }
    public String getEquipo() { return equipo; }
    public int getJugados() { return jugados; }
    public int getKills() { return kills; }
    public int getMuertes() { return muertes; }
    public int getAsistencias() { return asistencias; }
    public int getCs() { return cs; }
    public int getObjetivos() { return objetivos; }
    public int getRobos() { return robos; }
    public String getKda() { return String.format("%.2f", calcularKda()); }
    public String getPuntaje() { return String.format("%.1f", calcularPuntaje()); }
}
