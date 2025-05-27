package PaooGame.Levels;

import PaooGame.Effects.FloatingText;
import PaooGame.Items.*;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

/**
 * Reprezintă al doilea nivel al jocului.
 * În acest nivel, jucătorul trebuie să evite soldații și să colecteze lacătul pentru a trece mai departe.
 */
public class Level2 extends Level {
    private List<SoldierNPC> soldiers;
    private List<HealthPotion> potions;
    protected List<FloatingText> floatingTexts;
    private Random random;
    private Lock lock;
    private OldWomanNPC baba;
    private String message = "";
    private long messageTimer = 0;
    private static final int MESSAGE_DURATION = 1500; // în milisecunde

    /**
     * Constructorul clasei Level2.
     *
     * @param refLinks Referințe globale către componentele jocului.
     */
    public Level2(RefLinks refLinks) {
        super(refLinks);
        soldiers = new ArrayList<>();
        potions = new ArrayList<>();
        floatingTexts = new ArrayList<>();
        random = new Random();
        List<Key> keysCollected = refLinks.GetCollectedKeys();
        lock = new Lock(refLinks, 25 * Tile.TILE_WIDTH, 10 * Tile.TILE_HEIGHT, keysCollected);
        loadLevel();
    }

    /**
     * Încarcă harta și inițializează NPC-urile pentru nivelul 2.
     */
    @Override
    public void loadLevel() {
        try {
            currentMap = new Map(refLinks, "map2");
            refLinks.SetMap(currentMap);
            refLinks.SetMapWidth(currentMap.GetWidth());
            refLinks.SetMapHeight(currentMap.GetHeight());


            String[] npcDialogues = {
                    "Bine ai venit în al doilea nivel!",
                    "Pentru a putea ieși din curtea castelului trebuie să colectezi lacătul",
                    "Atunci când colectezi lacătul va trebui să ghicești combinația",
                    "Ai grijă că ai un anumit timp!",
                    "Succes, prințeso!",
                    "Ai grijă, soldații sunt pe urma ta"
            };
            this.baba = new OldWomanNPC(refLinks, (float) 3 * Tile.TILE_WIDTH, (float) 5 * Tile.TILE_HEIGHT, npcDialogues);

        } catch (Exception e) {
            System.err.println("Eroare la încărcarea nivelului 2 sau inițializarea hărții: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Inițializări suplimentare după încărcarea hărții:
     * Soldați, poțiuni, observatori și setarea NPC-ului.
     */
    @Override
    public void postLoadInitialization() {
        try {
            refLinks.SetLock(lock);
            refLinks.SetOldWomanNPC(baba); // Setăm NPC-ul în RefLinks după ce Level este setat și Hero există
            spawnSoldiers(); // Apelăm aici
            spawnHealthPotions(); // Apelăm aici
            registerEnemyObservers(); // Apelăm aici
        } catch (Exception e) {
            System.err.println("Eroare la postLoadInitialization pentru Level2: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Verifică dacă jucătorul a finalizat nivelul.
     *
     * @return true dacă lacătul a fost colectat și jucătorul a ajuns în zona de ieșire.
     */
    @Override
    public boolean isCompleted() {
        return refLinks.GetHero().GetX() >= 39 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 15 * Tile.TILE_HEIGHT && lock.isCollected();
    }

    /**
     * Actualizează toate entitățile nivelului: harta, NPC-uri, inamici, poțiuni, efecte.
     */
    @Override
    public void Update() {
        super.Update(); // Actualizează harta
        if (baba != null) {
            baba.Update();
        }
        for (SoldierNPC soldier : soldiers)
            soldier.Update();

        Iterator<HealthPotion> potionIterator = potions.iterator();
        while (potionIterator.hasNext()) {
            HealthPotion potion = potionIterator.next();
            potion.Update();
            if (potion.isCollected()) {
                String hpText = "+" + potion.getHealthAmount() + " HP";
                floatingTexts.add(new FloatingText(hpText, potion.GetX(), potion.GetY(), Color.GREEN));
                potionIterator.remove();
            }
        }
        floatingTexts.removeIf(FloatingText::isFinished);
        for (FloatingText ft : floatingTexts) {
            ft.update();
        }
        if (lock != null && !lock.isCollected()) {
            lock.Update();
        }
        if (refLinks.GetHero().GetX() <= 20 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() <= 10 * Tile.TILE_HEIGHT && lock.isCollected()) {
            message = "Urmărește drumul spre ieșirea din curtea castelului";
            messageTimer = System.currentTimeMillis();
        }
    }

    /**
     * Desenează toate elementele vizuale ale nivelului: harta, NPC-uri, inamici, obiecte, mesaje.
     *
     * @param g Obiectul grafic folosit pentru desenare.
     */
    @Override
    public void Draw(Graphics g) {
        super.Draw(g);
        if (baba != null) {
            baba.Draw(g);
        }
        for (SoldierNPC soldier : soldiers) {
            soldier.Draw(g);
        }
        for (HealthPotion potion : potions) {
            potion.Draw(g);
        }
        for (FloatingText ft : floatingTexts) {
            ft.draw(g, refLinks.GetCamera());
        }
        if (lock != null && !lock.isCollected()) {
            lock.Draw(g);
        }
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
     * Returnează poziția de start a eroului în nivelul 2.
     *
     * @return Poziția de start sub forma unui obiect Point.
     */
    @Override
    public Point getHeroStartPosition() {
        return new Point(6 * Tile.TILE_WIDTH, 5 * Tile.TILE_HEIGHT);
    }

    /**
     * Generează soldați în poziții aleatorii pe hartă, evitând coliziunile și zona de start a jucătorului.
     */
    private void spawnSoldiers() {
        soldiers.clear(); // Curățăm lista existentă de soldați
        refLinks.ClearSoldiers(); // Curățăm și din RefLinks
        int count = 0;
        int maxAttempts = 1000;
        int attempts = 0;
        Hero hero = refLinks.GetHero(); // Obținem referința la erou aici
        if (hero == null) {
            System.err.println("Hero is null when trying to spawn soldiers in Level2. Skipping soldier spawn.");
            return;
        }

        Point heroStart = getHeroStartPosition();
        int safeZoneRadiusTiles = 4;
        Rectangle heroSafeZone = new Rectangle(
                heroStart.x - safeZoneRadiusTiles * Tile.TILE_WIDTH,
                heroStart.y - safeZoneRadiusTiles * Tile.TILE_HEIGHT,
                (hero.bounds.width + 2 * safeZoneRadiusTiles * Tile.TILE_WIDTH),
                (hero.bounds.height + 2 * safeZoneRadiusTiles * Tile.TILE_HEIGHT)
        );
        while (count < 20 && attempts < maxAttempts) {
            float x = random.nextInt(refLinks.GetMap().GetWidth() * Tile.TILE_WIDTH);
            float y = random.nextInt(refLinks.GetMap().GetHeight() * Tile.TILE_HEIGHT);

            Rectangle bounds = new Rectangle(
                    (int) (x + 8),
                    (int) (y + 2),
                    38,
                    42
            );

            if (!refLinks.GetMap().checkCollision(bounds)
                    && !bounds.intersects(heroSafeZone)
                    && !checkCollisionWithExistingSoldiers(bounds)
                    && !bounds.intersects(refLinks.GetLock().getBounds())){
                SoldierNPC newSoldier = new SoldierNPC(refLinks, x, y);
                soldiers.add(newSoldier);
                count++;
            }
            attempts++;
        }
        refLinks.SetSoldiers(soldiers);
    }

    /**
     * Verifică dacă un soldat nou s-ar suprapune cu soldați existenți.
     *
     * @param proposedBounds Bounding box-ul noului soldat.
     * @return true dacă există coliziune cu un soldat existent.
     */
    private boolean checkCollisionWithExistingSoldiers(Rectangle proposedBounds) {
        for (SoldierNPC existingSoldier : soldiers) {
            if (existingSoldier.getBounds().intersects(proposedBounds)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Generează poțiuni de viață în poziții valide (fără coliziuni) pe hartă.
     */
    private void spawnHealthPotions() {
        potions.clear(); // Curățăm lista existentă de poțiuni
        int maxAttempts = 1000;
        int attempts = 0;
        int potiuni = 0;
        while (potiuni < 10 && attempts < maxAttempts) {
            int x = random.nextInt(refLinks.GetMap().GetWidth() * Tile.TILE_WIDTH);
            int y = random.nextInt(refLinks.GetMap().GetHeight() * Tile.TILE_HEIGHT);
            Rectangle bounds = new Rectangle((int) x, (int) y, 48, 48);
            if (!refLinks.GetMap().checkCollision(bounds)) {
                potions.add(new HealthPotion(refLinks, x, y));
                potiuni++;
            }
            attempts++;
        }
    }

    /**
     * Înregistrează toți soldații ca observatori ai eroului.
     */
    private void registerEnemyObservers() {
        Hero hero = refLinks.GetHero();
        if (hero != null) {
            for (SoldierNPC soldier : soldiers) {
                hero.registerObserver(soldier);
            }
        }
    }

    /**
     * Curăță toate resursele și obiectele specifice nivelului 2.
     */
    @Override
    public void cleanUp() {
        if (soldiers != null) {
            for (SoldierNPC soldier : soldiers) {
                soldier.cleanUp();
            }
            soldiers.clear();
        }
        potions.clear();
        floatingTexts.clear();
        if (lock != null) {
            lock = null;
        }
        if (baba != null) {
            baba.cleanUp();
            baba = null;
        }
        refLinks.GetHero().cleanUp();
    }
}