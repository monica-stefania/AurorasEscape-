package PaooGame.Effects;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Clasa SoundPlayer gestionează redarea fișierelor audio în joc,
 * permițând pornirea, oprirea individuală și oprirea tuturor sunetelor.
 */
public class SoundPlayer {

    /**
     * Harta ce stochează toate sunetele (Clip-uri) active,
     * folosind calea fișierului audio ca și cheie.
     */
    private static Map<String, Clip> activeClips = new HashMap<>();

    /**
     * Redă un fișier audio de la calea specificată.
     * Dacă sunetul este deja activ, îl oprește și îl pornește din nou.
     * Poate reda și în buclă anumite sunete (ex. ticking).
     *
     * @param path Calea absolută sau relativă către fișierul audio (.wav)
     */
    public static void playSound(String path) {
        try {
            File soundFile = new File(path);
            if (!soundFile.exists()) {
                System.err.println("Fișier audio inexistent: " + path);
                return;
            }

            // Oprim orice instanță anterioară a acestui sunet înainte de a începe una nouă
            if (activeClips.containsKey(path)) {
                stopSound(path); // Apelează noua metodă stopSound pentru a opri clip-ul vechi
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            // Adăugăm clip-ul în harta noastră de clip-uri active
            activeClips.put(path, clip);

            // Verificăm dacă sunetul ar trebui să se repete continuu
            if (path.equals("res/sounds/ticking.wav")) {
                clip.loop(Clip.LOOP_CONTINUOUSLY); // Sunetul de ticking se va repeta la infinit
            } else {
                clip.start(); // Pentru alte sunete, redăm o singură dată
            }

            // Adăugăm un Listener pentru a curăța clip-ul din mapă când se termină de redat
            // (Acest lucru este important mai ales pentru sunetele care nu se repetă,
            // dar ajută la eliberarea resurselor și pentru cele looping dacă sunt oprite manual)
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    // Verificăm dacă clip-ul este încă în mapă și este aceeași instanță
                    // (pentru a evita probleme dacă sunetul a fost deja oprit manual și eliminat)
                    if (activeClips.get(path) == clip) {
                        clip.close();
                        // Nu eliminăm sunetul de ticking din mapă la STOP automat,
                        // deoarece este redat în buclă și va fi oprit explicit.
                        if (!path.equals("res/sounds/ticking.wav")) {
                            activeClips.remove(path);
                        }
                    }
                }
            });

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
            System.err.println("Eroare la redarea sunetului: " + path);
        }
    }

    /**
     * Oprește redarea unui anumit fișier audio, dacă este activ.
     * De asemenea, elimină clip-ul din memoria aplicației.
     *
     * @param path Calea către fișierul audio care trebuie oprit
     */
    public static void stopSound(String path) {
        if (activeClips.containsKey(path)) {
            Clip clip = activeClips.get(path);
            if (clip != null && (clip.isRunning() || clip.isActive())) { // Verificăm dacă rulează sau este activ
                clip.stop();  // Oprește redarea
                clip.close(); // Eliberează resursele asociate clip-ului
                System.out.println("Sound stopped: " + path);
            }
            activeClips.remove(path); // Îl eliminăm din harta de clip-uri active
        }
    }

    /**
     * Oprește și închide toate sunetele active.
     */
    public static void stopAllSounds() {
        System.out.println("Stopping all sounds.");
        for (Clip clip : activeClips.values()) {
            if (clip != null && (clip.isRunning() || clip.isActive())) {
                clip.stop();
                clip.close();
            }
        }
        activeClips.clear(); // Golește harta
    }
}