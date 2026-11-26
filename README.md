# UPN Arena · Mundial de LoL

Aplicación de escritorio para organizar un mundial de League of Legends en la universidad: jugadores, equipos, partidos, tabla de posiciones y estadísticas por línea. Proyecto integrador de Informática 2, Universidad Pedagógica Nacional.

## Equipo

- Mark Durán Zona
- Jeison Felipe Palomino Ulloa

## Cómo ejecutar

Se necesita JDK 25 y Visual Studio Code con el Extension Pack for Java (Microsoft).

1. En VS Code: Archivo › Abrir carpeta y elegir esta carpeta (la que tiene el `pom.xml`).
2. Esperar a que abajo a la derecha termine de cargar el proyecto Java. La primera vez Maven descarga JavaFX y SQLite, así que tarda un poco.
3. Abrir `src/main/java/co/edu/upn/arena/Lanzador.java` y hacer clic en «Run» encima de `main`. También sirve F5 y elegir `Lanzador` en la lista.

No usar el botón ▶ de Code Runner: compila con `javac` suelto y no encuentra JavaFX ni SQLite. Tampoco ejecutar `App.java` directamente: el programa arranca desde `Lanzador.java`, porque si se arranca `App` sale el error «JavaFX runtime components are missing».

La base de datos `arena.db` se crea sola en la carpeta del proyecto. Para empezar de cero se cierra la app y se borra ese archivo.

## Capturas

Pantallas con datos de prueba (4 equipos, 20 jugadores y 3 partidos).

![Inicio](capturas/inicio.png)
![Jugadores](capturas/jugadores.png)
![Líneas y MVP](capturas/lineas-mvp.png)

## Qué tiene

- Jugadores: nombre, alias, línea (Top, Jungla, Mid, ADC, Soporte) y campeón, con la foto de los 173 campeones.
- Equipos: máximo 5 integrantes y uno por línea. Se pueden eliminar.
- Partidos: se programan, se guarda el resultado y se pueden eliminar los que no se han jugado.
- Clasificación: victoria 3 puntos, empate 1 y derrota 0.
- Estadísticas por partido: kills, muertes, asistencias, farm, objetivos y robos.
- Líneas y MVP: una tabla por línea y la General; el primero de la General es el MVP.

## Cómo está hecho

Sigue el mapa de la guía: pantalla (.fxml) → controlador → clase → DAO → arena.db.

Las fotos de los campeones son de Riot Games (Data Dragon) y están en `resources/co/edu/upn/arena/campeones`, cada una con el nombre del campeón. La fuente Cinzel tiene licencia libre (OFL).
