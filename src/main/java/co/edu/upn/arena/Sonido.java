package co.edu.upn.arena;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sonido {

    // Reproduce un archivo .wav de la carpeta resources
    public static void reproducir(String archivo) {
        try {
            URL url = Sonido.class.getResource(archivo);
            AudioInputStream audio = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } catch (Exception e) {
            // Si el computador no tiene sonido, la app sigue funcionando en silencio
        }
    }
}
