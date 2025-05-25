package PaooGame.Effects;

import PaooGame.GameWindow.Camera;

import java.awt.*;

public class FloatingText {
    private float x, y;
    private int timer;
    private String text;
    private Color color;

    public FloatingText(String text, float x, float y, Color color) {
        this.text = text;
        this.x = x;
        this.y = y;
        this.timer = 30;
        this.color = color;
    }

    public void update() {
        y -= 0.5f; // Se ridică uşor în sus
        timer--;
    }

    public void draw(Graphics g, Camera camera) {
        if (timer > 0) {
            g.setColor(color);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString(text, (int)(x - camera.getxOffset()), (int)(y - camera.getyOffset()));
        }
    }

    public boolean isFinished() {
        return timer <= 0;
    }
}

