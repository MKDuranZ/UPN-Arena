package co.edu.upn.arena;

// VS Code ejecuta el programa con el classpath normal de Java. Si se arranca directo
// la clase App (que hereda de Application), Java responde
// "JavaFX runtime components are missing".
// Lanzador no hereda de Application, así que el arranque funciona y luego le pasa el turno a App.
public class Lanzador {

    public static void main(String[] args) {
        App.main(args);
    }
}
