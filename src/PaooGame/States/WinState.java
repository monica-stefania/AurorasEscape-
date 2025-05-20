package PaooGame.States;

import PaooGame.Game;
import PaooGame.GameWindow.GameWindow;
import PaooGame.Graphics.ImageLoader;
import PaooGame.RefLinks;

import java.awt.*;
import java.awt.image.BufferedImage;

public class WinState extends State {
    private BufferedImage background = ImageLoader.LoadImage("/textures/CastleBackground.png");

    public WinState(RefLinks refLink) {
        super(refLink);
    }

    @Override
    public void Update() {
        // Dacă apasă ESC, revine la meniu
        if (refLink.GetKeyManager().esc) {
            State.SetState(new MenuState(refLink)); // Presupun că ai o clasă MenuState
        }
    }

    @Override
    public void Draw(Graphics g) {
        int screenWidth = refLink.GetWidth();
        int screenHeight = refLink.GetHeight();

        // Desenează fundalul
        g.drawImage(background, 0, 0, screenWidth, screenHeight, null);

        // Mesajul principal
        g.setFont(new Font("Arial", Font.BOLD, 60));
        g.setColor(Color.GREEN); // Verde pentru victorie
        String winText = "FELICITARI! AI CASTIGAT";

        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(winText);
        int textHeight = fm.getHeight();

        int x = (screenWidth - textWidth) / 2;
        int y = (screenHeight - textHeight) / 2;

        g.drawString(winText, x, y);

        // Instrucțiunea pentru ESC
        g.setFont(new Font("Arial", Font.PLAIN, 30));
        g.setColor(Color.WHITE);
        String instructionText = "Apasă ESC pentru a reveni la meniu";

        fm = g.getFontMetrics();
        int instructionWidth = fm.stringWidth(instructionText);
        int instrX = (screenWidth - instructionWidth) / 2;
        int instrY = y + 80;

        g.drawString(instructionText, instrX, instrY);
    }
}