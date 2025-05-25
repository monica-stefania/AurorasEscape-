package PaooGame.States;

import PaooGame.Game;
import PaooGame.GameWindow.GameWindow;
import PaooGame.Graphics.ImageLoader;
import PaooGame.RefLinks;

import java.awt.*;
import java.awt.image.BufferedImage;

public class WinState extends State {
    private BufferedImage background = ImageLoader.LoadImage("/textures/CastleBackground.png");
    private float alpha = 0; // Transparența inițială (0 = invizibil)
    private final float fadeSpeed = 2.0f; // Viteza de fade-in
    private boolean fadeComplete = false;

    public WinState(RefLinks refLink) {
        super(refLink);
    }

    @Override
    public void Update() {
        // Crește transparența până la maxim (255)
        if (alpha < 255) {
            alpha += fadeSpeed;
            if (alpha > 255) {  // Asigură-te că nu depășește 255
                alpha = 255;
            }
        } else {
            fadeComplete = true;
        }
        if (fadeComplete && refLink.GetKeyManager().esc) {
            State.SetState(new MenuState(refLink)); // Presupun că ai o clasă MenuState
        }
    }

    @Override
    public void Draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g; // Folosește Graphics2D pentru alpha blending

        // Setează transparența pentru tot ce este desenat mai jos
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha / 255.0f));

        // Desenează fundalul (cu transparență progresivă)
        g2d.drawImage(background, 0, 0, refLink.GetWidth(), refLink.GetHeight(), null);

        // Mesajul principal (cu transparență)
        g2d.setFont(new Font("Arial", Font.BOLD, 60));
        g2d.setColor(new Color(0, 255, 0, (int) alpha)); // Verde cu alpha
        String winText = "FELICITARI! AI CASTIGAT";

        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(winText);
        int x = (refLink.GetWidth() - textWidth) / 2;
        int y = (refLink.GetHeight() - fm.getHeight()) / 2;
        g2d.drawString(winText, x, y);

        // Instrucțiunea pentru ESC (apare odată cu textul principal)
        if (fadeComplete) {
            g2d.setFont(new Font("Arial", Font.PLAIN, 30));
            g2d.setColor(new Color(255, 255, 255, (int) alpha));
            String instructionText = "Apasă ESC pentru a reveni la meniu";

            fm = g.getFontMetrics();
            int instructionWidth = fm.stringWidth(instructionText);
            int instrX = (refLink.GetWidth() - instructionWidth) / 2;
            int instrY = y + 80;

            g.drawString(instructionText, instrX, instrY);
        }

        // Resetează transparența la default pentru alte stări
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
    }
}