package PaooGame.Levels;

import PaooGame.Items.OldWomanNPC;
import PaooGame.Items.SoldierNPC;
import PaooGame.Items.StaticNPC;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;
import PaooGame.Items.Key;


import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Level1 extends Level{
    private List<Key> keys = new ArrayList<>();
    private List<Boolean> collectedKeys = new ArrayList<>();
    private List<Integer> keyValues = new ArrayList<>();
    private String message = "";
    private long messageTimer = 0;
    private static final int MESSAGE_DURATION = 1500; // în milisecunde
    private OldWomanNPC npc;

    public Level1(RefLinks refLinks){
        super(refLinks);
        System.out.println("=== Constructor Level1 ===");
        for (int i = 0; i < 3; i++) {
            collectedKeys.add(false);
            keyValues.add(-1);
        }
        loadLevel();
        spawnKeys();
    }

    private static final int[][] KEY_POSITIONS = {
            {5, 3},  // Cheia 1
            {15, 8}, // Cheia 2
            {10, 15} // Cheia 3
    };
    @Override
    public void loadLevel(){
        System.out.println("=== loadLevel() apelat în Level1 ===");
        currentMap = new Map(refLinks, "map1");
        refLinks.SetMap(currentMap);
        refLinks.SetMapWidth(currentMap.GetWidth());
        refLinks.SetMapHeight(currentMap.GetHeight());

        String[] npcDialogues = {
                "Bine ai venit în primul nivel!",
                "Pentru a putea ieși din castel trebuie să colectezi 3 chei",
                "Atunci când colectezi cheile trebuie să răspunzi la întrebări sau ghicitori",
                "Ai grijă că ai un anumit timp!",
                "Succes, prințeso!"
        };

        this.npc = new OldWomanNPC(refLinks, (float) 10 * Tile.TILE_WIDTH, (float) 4 * Tile.TILE_HEIGHT, npcDialogues);
        refLinks.SetStaticNPC(npc);
    }

    @Override
    public boolean isCompleted() {
        int count = 0;
        for (boolean collected : collectedKeys) {
            if (collected) count++;
        }
        return count == 0 && (refLinks.GetHero().GetX() == 27 * Tile.TILE_WIDTH &&
                refLinks.GetHero().GetY() >= 9 * Tile.TILE_HEIGHT);
    }

    @Override
    public Point getHeroStartPosition(){
        return new Point(3* Tile.TILE_WIDTH, 3*Tile.TILE_HEIGHT);
    }

    private void spawnKeys()
    {
        keys.clear(); // Ștergem toate cheile existente
        // Adăugăm doar cheile care nu au fost colectate
        for (int i = 0; i < KEY_POSITIONS.length; i++) {
            if (!collectedKeys.get(i)) {
                int x = KEY_POSITIONS[i][0] * Tile.TILE_WIDTH;
                int y = KEY_POSITIONS[i][1] * Tile.TILE_HEIGHT;
                Key key = new Key(refLinks, "key" + (i+1), x, y, i);// Pasăm indexul cheii
                key.setCollected(false); // <- ADĂUGĂ ASTA
                key.setKeyValue(-1);     // <- dacă ai nevoie
                refLinks.AddKey(key);
                keys.add(key);
            }
        }
        refLinks.SetKeys(keys);
    }

    public void setKeyCollected(int index) {
        if (index >= 0 && index < collectedKeys.size()) {
            collectedKeys.set(index, true);
            // Eliminăm cheia din listă
        }
    }

    @Override
    public void update() {
        super.update();
        if (npc != null) {
            npc.Update();
        }
        // Facem o copie a listei pentru a evita ConcurrentModificationException
        List<Key> keysToUpdate = new ArrayList<>(keys);
        for (Key key : keysToUpdate) {
            key.Update();
            if (key.isCollected()) {
                setKeyCollected(key.getKeyIndex());
                keyValues.set(key.getKeyIndex(), key.getKeyValue());
            }
        }

        keys.removeIf(key-> key.isCollected());

        // Verificare dacă jucătorul încearcă să iasă fără suficiente chei
        int collectedCount = 0;
        for (boolean collected : collectedKeys) {
            if (collected) collectedCount++;
        }

        // Verificare dacă jucătorul încearcă să iasă fără suficiente chei
        if (refLinks.GetHero().GetX() == 27 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 9 * Tile.TILE_HEIGHT && collectedCount < 3) {
            message = "Ai nevoie de 3 chei pentru a trece la nivelul urmator!";
            messageTimer = System.currentTimeMillis();
        }
    }

    @Override
    public void draw(Graphics g) {
        super.draw(g);
        for(Key key : keys)
            key.Draw(g);
        if (npc != null) {
            npc.Draw(g);
        }
        int collectedCount = 0;
        for (boolean collected : collectedKeys) {
            if (collected) collectedCount++;
        }

        g.setColor(Color.YELLOW);
        g.setFont(new Font("Times New Roman", Font.BOLD, 20));
        g.drawString("Chei colectate: " + collectedCount + "/3", 30, 50);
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

    // Metode pentru salvare/încărcare
    public List<Boolean> getCollectedKeys() {
        return new ArrayList<>(collectedKeys); // Returnăm o copie
    }

    public void setCollectedKeys(List<Boolean> collectedKeys) {
        this.collectedKeys = new ArrayList<>(collectedKeys);
        spawnKeys(); // Respawn cheilor pe baza noilor date
    }

    public List<Integer> getKeyValues() {
        return new ArrayList<>(keyValues);
    }

    public void setKeyValues(List<Integer> keyValues) {
        this.keyValues = new ArrayList<>(keyValues);
    }
}