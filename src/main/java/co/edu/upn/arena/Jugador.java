package co.edu.upn.arena;

public class Jugador {

    // Las cinco líneas de League of Legends
    public static final String[] LINEAS = {"Top", "Jungla", "Mid", "ADC", "Soporte"};

    private int id;
    private String nombre;
    private String alias;       // nombre de invocador
    private String linea;       // Top, Jungla, Mid, ADC o Soporte
    private String campeon;     // el campeón con el que juega
    private int equipoId;       // 0 significa "sin equipo"

    public Jugador(int id, String nombre, String alias, String linea, String campeon, int equipoId) {
        this.id = id;
        this.nombre = nombre;
        this.alias = alias;
        this.linea = linea;
        this.campeon = campeon;
        this.equipoId = equipoId;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getAlias() { return alias; }
    public String getLinea() { return linea; }
    public String getCampeon() { return campeon; }
    public int getEquipoId() { return equipoId; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setAlias(String alias) { this.alias = alias; }
    public void setLinea(String linea) { this.linea = linea; }
    public void setCampeon(String campeon) { this.campeon = campeon; }

    // Así se ve el jugador dentro de una lista
    @Override
    public String toString() {
        return alias + " (" + nombre + ") · " + linea;
    }
}
