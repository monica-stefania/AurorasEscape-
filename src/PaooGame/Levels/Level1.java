package PaooGame.Levels;

import PaooGame.Items.SoldierNPC;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;
import PaooGame.Items.Key;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Level1 extends Level{
    private List<Key> keys;
    private int collectedKeys;
    private String message = "";
    private long messageTimer = 0;
    private static final int MESSAGE_DURATION = 1500; // în milisecunde

    public Level1(RefLinks refLinks){
        super(refLinks);
        keys = new ArrayList<>();
        collectedKeys = 0;
        loadLevel();
        spawnKeys();
        System.out.println("Keys spawned: " + keys.size()); // Debug
    }
    @Override
    public void loadLevel(){
        currentMap = new Map(refLinks, "map1");
        refLinks.SetMap(currentMap);
        refLinks.SetMapWidth(currentMap.GetWidth());
        refLinks.SetMapHeight(currentMap.GetHeight());
    }

    @Override
    public boolean isCompleted() {
        if(collectedKeys == 3 && (refLinks.GetHero().GetX() == 27 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 9 * Tile.TILE_HEIGHT))
            return true;
        return false;
    }

    @Override
    public Point getHeroStartPosition(){
        return new Point(3* Tile.TILE_WIDTH, 3*Tile.TILE_HEIGHT);
    }

    private void spawnKeys()
    {
        keys.add(new Key(refLinks, 5 * Tile.TILE_WIDTH, 3 * Tile.TILE_HEIGHT));
        keys.add(new Key(refLinks, 15 * Tile.TILE_WIDTH, 8 * Tile.TILE_HEIGHT));
        keys.add(new Key(refLinks, 10 * Tile.TILE_WIDTH, 15 * Tile.TILE_HEIGHT));
    }
    @Override
    public void update() {
        super.update();
        List<Key> keysToRemove = new ArrayList<>();
        for (Key key : keys) {
            key.Update();
            if (key.isCollected()) {
                collectedKeys++;
                keysToRemove.add(key);
            }
        }
        keys.removeAll(keysToRemove);
        // Verificare dacă jucătorul încearcă să iasă fără suficiente chei
        if (refLinks.GetHero().GetX() == 27 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 9 * Tile.TILE_HEIGHT && collectedKeys < 3) {
            message = "Ai nevoie de 3 chei pentru a trece la nivelul urmator!";
            messageTimer = System.currentTimeMillis();
        }
    }

    @Override
    public void draw(Graphics g) {
        super.draw(g);
        for(Key key : keys)
            key.Draw(g);
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Times New Roman", Font.BOLD, 20));
        g.drawString("Chei colectate: " + collectedKeys + "/3", 30, 50);
        // Desenare popup cu mesaj, dacă este activ
        if (!message.isEmpty() && System.currentTimeMillis() - messageTimer < MESSAGE_DURATION) {
            Graphics2D g2d = (Graphics2D) g;

            // Setări cutie mesaj
            int boxWidth = 500;
            int boxHeight = 50;
            int boxX = (refLinks.GetGame().GetWidth() - boxWidth) / 2;
            int boxY = 100;

            // fundal semitransparent
            g2d.setColor(new Color(0, 0, 0, 180)); // RGBA - negru cu transparență
            g2d.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 20, 20);

            // contur
            g2d.setColor(Color.YELLOW);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawRoundRect(boxX, boxY, boxWidth, boxHeight, 20, 20);

            // text
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 18));

            // Centrare text în interiorul cutiei
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(message);
            int textX = boxX + (boxWidth - textWidth) / 2;
            int textY = boxY + (boxHeight / 2) + (fm.getAscent() / 2) - 5;

            g2d.drawString(message, textX, textY);
        }
    }

    @Override
    public void cleanUp() {
        keys.clear();
    }

}