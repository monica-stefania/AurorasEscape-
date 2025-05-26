package PaooGame.Effects;

import PaooGame.GameWindow.Camera;

import java.awt.*;

/**
 * Clasa FloatingText reprezintă un efect vizual temporar care afişează un text plutitor pe ecran,
 * pentru a indica daune sau creșterea vieții eroului.
 */
public class FloatingText {
    private float x, y;         // Coordonatele textului pe ecran
    private int timer;          // Timpul rămas pentru afișarea textului (în cadre)
    private String text;        // Textul ce va fi afișat
    private Color color;        // Culoarea textului

    /**
     * Constructor pentru clasa FloatingText.
     *
     * @param text  Textul ce trebuie afișat
     * @param x     Coordonata X unde va fi afișat textul
     * @param y     Coordonata Y unde va fi afișat textul
     * @param color Culoarea textului
     */
    public FloatingText(String text, float x, float y, Color color) {
        this.text = text;
        this.x = x;
        this.y = y;
        this.timer = 30;
        this.color = color;
    }

    /**
     * Actualizează starea textului:
     * - îl ridică ușor în sus
     * - scade timer-ul (durata rămasă până la dispariție)
     */
    public void update() {
        y -= 0.5f; // Textul se mișcă în sus la fiecare actualizare
        timer--;
    }

    /**
     * Desenează textul pe ecran, luând în considerare offset-ul camerei.
     *
     * @param g       Contextul grafic în care se desenează
     * @param camera  Camera jocului pentru a compensa poziția pe ecran
     */
    public void draw(Graphics g, Camera camera) {
        if (timer > 0) {
            g.setColor(color);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString(text, (int)(x - camera.getxOffset()), (int)(y - camera.getyOffset()));
        }
    }

    /**
     * Verifică dacă efectul textului a expirat și nu mai trebuie afișat.
     *
     * @return true dacă timpul de afișare s-a terminat, altfel false
     */
    public boolean isFinished() {
        return timer <= 0;
    }
}

