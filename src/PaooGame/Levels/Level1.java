package PaooGame.Levels;

import PaooGame.Items.Hero;
import PaooGame.Items.OldWomanNPC;
import PaooGame.Items.SoldierNPC;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;
import PaooGame.Items.Key;


import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clasa ce definește logica și comportamentul primului nivel din joc.
 * Extinde clasa abstractă Level și implementează metodele specifice acestui nivel.
 */
public class Level1 extends Level{
    private List<Key> keys = new ArrayList<>();
    private String message = "";
    private long messageTimer = 0;
    private static final int MESSAGE_DURATION = 1500; // în milisecunde
    private OldWomanNPC baba;
    private SoldierNPC soldier;

    /**
     * Constructorul clasei Level1.
     *
     * @param refLinks Referință către obiectul global RefLinks.
     */
    public Level1(RefLinks refLinks){
        super(refLinks);
        loadLevel();
    }

    /**
     * Coordonatele unde sunt plasate cheile în nivel.
     */
    private static final int[][] KEY_POSITIONS = {
            {18, 2},  // Cheia 1
            {19, 18}, // Cheia 2
            {1, 18} // Cheia 3
    };

    /**
     * Încarcă harta nivelului și instanțiază obiectele statice (NPC-uri).
     */
    @Override
    public void loadLevel(){
        // Aici se încarcă harta și se creează obiecte care nu depind de Hero/Boss
        try {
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
            this.baba = new OldWomanNPC(refLinks, (float) 10 * Tile.TILE_WIDTH, (float) 4 * Tile.TILE_HEIGHT, npcDialogues);
            this.soldier = new SoldierNPC(refLinks, 15*Tile.TILE_WIDTH, 10* Tile.TILE_HEIGHT);

        } catch (Exception e) {
            System.err.println("Eroare la încărcarea nivelului 1 sau inițializarea hărții/NPC-ului: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Inițializează elementele dependente de erou (chei, observatori, etc.) după ce eroul a fost creat.
     */
    @Override
    public void postLoadInitialization() {
        try {
            spawnKeys();
            if (this.baba != null) {
                refLinks.SetOldWomanNPC(baba); // Setăm NPC-ul în RefLinks aici
            }
            if(this.soldier != null) {
                refLinks.SetSoldier(soldier);
            }
            registerEnemyObservers();
        } catch (Exception e) {
            System.err.println("Eroare la postLoadInitialization pentru Level1: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Verifică dacă nivelul este completat: toate cele 3 chei sunt colectate și jucătorul se află la ieșire.
     *
     * @return true dacă nivelul este complet, altfel false.
     */
    @Override
    public boolean isCompleted() {
        int count = 0;
        for (int i = 0; i < 3; i++) { // Presupunând 3 chei
            if (refLinks.isKeyCollected(i)) {
                count++;
            }
        }
        // Asigură-te că GetHero() nu este null înainte de a accesa GetX() și GetY()
        if (refLinks.GetHero() != null) {
            return count == 3 && (refLinks.GetHero().GetX() == 27 * Tile.TILE_WIDTH &&
                    refLinks.GetHero().GetY() >= 9 * Tile.TILE_HEIGHT);
        }
        return false;
    }

    /**
     * Returnează poziția de start a eroului în nivel.
     *
     * @return Coordonatele de start ale eroului.
     */
    @Override
    public Point getHeroStartPosition(){
        return new Point(3* Tile.TILE_WIDTH, 3*Tile.TILE_HEIGHT);
    }

    /**
     * Populează harta cu chei la pozițiile specificate, dacă nu au fost deja colectate.
     */
    private void spawnKeys() {
        keys.clear(); // Ștergem toate cheile existente
        // Curățăm și lista de chei din RefLinks înainte de a adăuga noi chei
        refLinks.ClearKeys();

        // Adăugăm doar cheile care nu au fost colectate
        for (int i = 0; i < KEY_POSITIONS.length; i++) {
            if (!refLinks.isKeyCollected(i)) { // Verificăm starea cheii din RefLinks
                int x = KEY_POSITIONS[i][0] * Tile.TILE_WIDTH;
                int y = KEY_POSITIONS[i][1] * Tile.TILE_HEIGHT;
                Key key = new Key(refLinks, "key" + (i+1), x, y, i); // Pasăm indexul cheii
                refLinks.AddKey(key); // Adăugăm cheia la lista globală din RefLinks
                keys.add(key);        // Adăugăm la lista locală a nivelului pentru update/draw
            }
        }
    }

    /**
     * Actualizează logica nivelului: NPC-uri, chei, mesaje informative.
     */
    @Override
    public void Update() {
        super.Update(); // Actualizează harta
        if (baba != null) {
            baba.Update();
        }
        Hero hero = refLinks.GetHero();
        if(soldier != null) {
            soldier.Update(hero);
        }
        // Facem o copie a listei pentru a evita ConcurrentModificationException
        List<Key> keysToUpdate = new ArrayList<>(keys);
        for (Key key : keysToUpdate) {
            key.Update();
        }

        // Elimină cheile colectate din lista locală a nivelului
        keys.removeIf(key-> key.isCollected());

        // Verificare dacă jucătorul încearcă să iasă fără suficiente chei
        int collectedCount = 0;
        for (int i = 0; i < 3; i++) { // Verificăm starea din RefLinks
            if (refLinks.isKeyCollected(i)) {
                collectedCount++;
            }
        }

        if (refLinks.GetHero() != null) { // Asigură-te că Hero nu e null
            if (refLinks.GetHero().GetX() == 27 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 9 * Tile.TILE_HEIGHT && collectedCount < 3) {
                message = "Ai nevoie de 3 chei pentru a trece la nivelul urmator!";
                messageTimer = System.currentTimeMillis();
            }
            if (refLinks.GetHero().GetX() == 5 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 9 * Tile.TILE_HEIGHT && collectedCount < 3) {
                message = "Spre ieșire -->";
                messageTimer = System.currentTimeMillis();
            }
        }
    }

    /**
     * Desenează harta, NPC-urile, cheile și mesajele informative.
     *
     * @param g Obiectul grafic folosit pentru desenare.
     */
    @Override
    public void Draw(Graphics g) {
        super.Draw(g); // Desenează harta
        for(Key key : keys) {
            key.Draw(g);
        }
        if (baba != null) {
            baba.Draw(g);
        }
        if(soldier != null) {
            soldier.Draw(g);
        }
        int collectedCount = 0;
        for (int i = 0; i <3; i++) {
            if (refLinks.isKeyCollected(i)) {
                collectedCount++;
            }
        }

        g.setColor(Color.YELLOW);
        g.setFont(new Font("Times New Roman", Font.BOLD, 20));
        g.drawString("Chei colectate: " + collectedCount + "/3", 30, 50);

        // Desenare popup cu mesaj, dacă este activ
        if (!message.isEmpty() && System.currentTimeMillis() - messageTimer < MESSAGE_DURATION) {
            Graphics2D g2d = (Graphics2D) g;
            int boxWidth = 500;
            int boxHeight = 50;
            int boxX = (refLinks.GetGame().GetWidth() - boxWidth) / 2;
            int boxY = 100;

            g2d.setColor(new Color(0, 0, 0, 180));
            g2d.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 20, 20);
            g2d.setColor(Color.YELLOW);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawRoundRect(boxX, boxY, boxWidth, boxHeight, 20, 20);

            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 18));
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(message);
            int textX = boxX + (boxWidth - textWidth) / 2;
            int textY = boxY + (boxHeight / 2) + (fm.getAscent() / 2) - 5;
            g2d.drawString(message, textX, textY);
        }
    }

    /**
     * Curăță toate resursele și obiectele asociate nivelului pentru a pregăti tranziția la un alt nivel.
     */
    @Override
    public void cleanUp() {
        keys.clear(); // Curățăm lista de chei a nivelului
        if (baba != null) {
            baba.cleanUp(); // Asigură-te că și NPC-ul se curăță
            this.baba = null; // Setează-l la null pentru a indica că nu mai este activ
        }
        if(soldier != null) {
            soldier.cleanUp();
            this.soldier = null;
        }
        refLinks.GetHero().cleanUp();
    }

    /**
     * Înregistrează observatorii pentru erou. De exemplu, soldatul observă eroul.
     */
    private void registerEnemyObservers() {
        Hero hero = refLinks.GetHero();
        if (hero != null) {
            hero.registerObserver(soldier);
        }
    }
}