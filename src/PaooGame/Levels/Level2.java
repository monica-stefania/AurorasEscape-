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

public class Level2 extends Level {
    private List<SoldierNPC> soldiers;
    private List<HealthPotion> potions;
    protected List<FloatingText> floatingTexts;
    private Random random;
    private boolean lockCollected = false;
    private Lock lock;
    private OldWomanNPC baba;
    private OldWomanNPC npc;
    private String message = "";
    private long messageTimer = 0;
    private static final int MESSAGE_DURATION = 1500; // în milisecunde

    public Level2(RefLinks refLinks) {
        super(refLinks);
        soldiers = new ArrayList<>();
        potions = new ArrayList<>();
        floatingTexts = new ArrayList<>();
        random = new Random();
        List<Key> keysCollected= refLinks.GetCollectedKeys();
        for(int i=0; i<keysCollected.size(); i++){
            System.out.println("Collected key: " + keysCollected.get(i).getKeyValue());
        }
        lock = new Lock(refLinks, 25 * Tile.TILE_WIDTH, 10 * Tile.TILE_HEIGHT, keysCollected);
        loadLevel();
        spawnSoldiers();
        spawnHealthPotions();
        registerEnemyObservers();
    }

    @Override
    public void loadLevel() {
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
        refLinks.SetOldWomanNPC(baba);
    }

    @Override
    public boolean isCompleted() {
        // Verifică dacă jucătorul a atins o poziție specifică (ex: ușa de ieșire)
        return refLinks.GetHero().GetX() >= 39 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 25 * Tile.TILE_HEIGHT && lock.isCollected(); // sau altă condiție
    }

    @Override
    public void update() {
        super.update();
        if (baba != null) {
            baba.Update();
        }
        for (SoldierNPC soldier : soldiers)
            soldier.Update();
        Iterator<HealthPotion> iterator = potions.iterator();
        while (iterator.hasNext()) {
            HealthPotion potion = iterator.next();
            potion.Update();
            if (potion.isCollected()) {
                // Adaugă textul plutitor exact unde era poțiunea
                String hpText = "+" + potion.getHealthAmount() + " HP";
                floatingTexts.add(new FloatingText(hpText, potion.GetX(), potion.GetY(), Color.GREEN));
                iterator.remove(); // Elimină poțiunea
            }
        }
        floatingTexts.removeIf(FloatingText::isFinished);
        for (FloatingText ft : floatingTexts) {
            ft.update();
        }
        if (lock != null && !lock.isCollected()) {
            lock.Update();
        }
        if (refLinks.GetHero().GetX() == 25 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() == 10 * Tile.TILE_HEIGHT && lock.isCollected()) {
            message = "Urmărește drumul spre ieșirea din curtea castelului";
            messageTimer = System.currentTimeMillis();
        }

    }

    @Override
    public void draw(Graphics g) {
        super.draw(g);
        if (baba != null) {
            baba.Draw(g);
        }
        for (SoldierNPC soldier : soldiers)
            soldier.Draw(g);
        for (HealthPotion potion : potions) {
            potion.Draw(g);
        }
        for (FloatingText ft : floatingTexts) {
            ft.draw(g,refLinks.GetCamera());
        }
        if (lock != null && !lock.isCollected()) { // Desenează doar dacă nu e deblocat
            lock.Draw(g);
        }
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
    public Point getHeroStartPosition() {
        return new Point(6 * Tile.TILE_WIDTH, 5 * Tile.TILE_HEIGHT);
    }

    private void spawnSoldiers() {
        int count = 0;
        int maxAttempts = 1000;
        int attempts = 0;
        Point heroStart = getHeroStartPosition();
        int safeZoneRadiusTiles = 4; // De exemplu, 4 tile-uri în jurul eroului
        Rectangle heroSafeZone = new Rectangle(
                heroStart.x - safeZoneRadiusTiles * Tile.TILE_WIDTH,
                heroStart.y - safeZoneRadiusTiles * Tile.TILE_HEIGHT,
                (refLinks.GetHero().bounds.width + 2 * safeZoneRadiusTiles * Tile.TILE_WIDTH),
                (refLinks.GetHero().bounds.height + 2 * safeZoneRadiusTiles * Tile.TILE_HEIGHT)
        );
        while (count < 20 && attempts < maxAttempts) {
            float x = random.nextInt(refLinks.GetMap().GetWidth() * Tile.TILE_WIDTH);
            float y = random.nextInt(refLinks.GetMap().GetHeight() * Tile.TILE_HEIGHT);

            Rectangle bounds = new Rectangle(
                    (int)(x + 8),
                    (int)(y + 2),
                    38,
                    42
            );

            if(!refLinks.GetMap().checkCollision(bounds)
                    && !bounds.intersects(heroSafeZone)
                    &&  !checkCollisionWithExistingSoldiers(bounds)) {
                soldiers.add(new SoldierNPC(refLinks, x, y));
                count++;
            }
            attempts++;
        }
        refLinks.SetSoldiers(soldiers);
    }
    private boolean checkCollisionWithExistingSoldiers(Rectangle proposedBounds) {
        for (SoldierNPC existingSoldier : soldiers) {
            if (existingSoldier.getBounds().intersects(proposedBounds)) {
                return true;
            }
        }
        return false;
    }

    private void spawnHealthPotions() {
        int maxAttempts = 1000;
        int attempts = 0;
        int potiuni=0;
        while (potiuni < 10 && attempts < maxAttempts) {
            int x = random.nextInt(refLinks.GetMap().GetWidth()*Tile.TILE_WIDTH);
            int y = random.nextInt(refLinks.GetMap().GetHeight() * Tile.TILE_HEIGHT);
            Rectangle bounds = new Rectangle((int)x, (int)y, 48, 48);
            if(!refLinks.GetMap().checkCollision(bounds)) {
                potions.add(new HealthPotion(refLinks, x, y));
                potiuni++;
            }
            attempts++;
        }
        System.out.println("Cate potiuni" + potiuni);
    }

    private void registerEnemyObservers() {
        Hero hero = refLinks.GetHero();
        if (hero != null) { // Asigură-te că eroul există
            for (SoldierNPC soldier : soldiers) {
                hero.registerObserver(soldier);
            }
        }
    }
    @Override
    public void cleanUp() {
        if (soldiers != null) {
            for (SoldierNPC soldier : soldiers) {
                soldier.cleanUp();
            }
            soldiers.clear();
            System.out.println("Level2: Cleared " + soldiers.size() + " soldiers from internal list."); // Log util
        }
        soldiers.clear();
        potions.clear();
        floatingTexts.clear();
        System.out.println("Level 2 cleanUp() called");
    }
}