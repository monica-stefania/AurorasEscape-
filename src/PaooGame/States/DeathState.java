package PaooGame.States;

import PaooGame.Game;
import PaooGame.GameWindow.GameWindow;
import PaooGame.Graphics.ImageLoader;
import PaooGame.Items.Hero;
import PaooGame.RefLinks;
import PaooGame.DataBase.database;
import PaooGame.DataBase.LoadGame;

import java.awt.*;
import java.awt.image.BufferedImage;

public class DeathState extends State {
    private BufferedImage background = ImageLoader.LoadImage("/textures/CastleBackground.png");
    private Hero hero;

        public DeathState(RefLinks refLink) {
            super(refLink);
            hero = refLink.GetHero();
    }

    @Override
    public void Update() {
        // Dacă apasă Enter, reîncepe jocul
        if (refLink.GetKeyManager().enter) {
            State.SetState(new PlayState(refLink));
            LoadGame loadGame = new LoadGame(1, refLink.GetHero().GetX(), refLink.GetHero().GetY(), 100, false, false, false, 0, refLink.GetBoss().GetX(), refLink.GetBoss().GetY(), 200,-1,-1,-1);
            database.saveGame(loadGame);
        }
    }

    @Override
    public void Draw(Graphics g) {
        int screenWidth = refLink.GetWidth();
        int screenHeight = refLink.GetHeight();

        g.drawImage(background, 0, 0, screenWidth, screenHeight, null);

        g.setFont(new Font("Arial", Font.BOLD, 60));
        g.setColor(Color.RED);
        String deathText = "AI MURIT";

        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(deathText);
        int textHeight = fm.getHeight();

        int x = (screenWidth - textWidth) / 2;
        int y = (screenHeight - textHeight) / 2;

        g.drawString(deathText, x, y);

        // Textul mic sub mesajul principal
        g.setFont(new Font("Arial", Font.PLAIN, 30));
        g.setColor(Color.WHITE);
        String instructionText = "Apasă ENTER pentru a reîncepe";

        fm = g.getFontMetrics(); // actualizează font metrics pentru noul font
        int instructionWidth = fm.stringWidth(instructionText);
        int instrX = (screenWidth - instructionWidth) / 2;
        int instrY = y + 80;

        g.drawString(instructionText, instrX, instrY);
    }

}