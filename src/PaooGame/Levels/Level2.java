package PaooGame.Levels;

import PaooGame.Effects.FloatingText;
import PaooGame.Items.*;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.States.CombinationState;
import PaooGame.States.State;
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
    private OldWomanNPC npc;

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

        this.npc = new OldWomanNPC(refLinks, (float) 3 * Tile.TILE_WIDTH, (float) 5 * Tile.TILE_HEIGHT, npcDialogues);
        refLinks.SetStaticNPC(npc);
    }

    @Override
    public boolean isCompleted() {
        // Verifică dacă jucătorul a atins o poziție specifică (ex: ușa de ieșire)
        return refLinks.GetHero().GetX() >= 27 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 11 * Tile.TILE_HEIGHT && !lock.isCollected(); // sau altă condiție
    }

    @Override
    public void update() {
        super.update();
        if (npc != null) {
            npc.Update();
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
                floatingTexts.add(new FloatingText(hpText, potion.GetX(), potion.GetY()));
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

    }

    @Override
    public void draw(Graphics g) {
        super.draw(g);
        if (npc != null) {
            npc.Draw(g);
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
    }

    @Override
    public Point getHeroStartPosition() {
        return new Point(6 * Tile.TILE_WIDTH, 5 * Tile.TILE_HEIGHT);
    }

    private void spawnSoldiers() {
        int count = 0;
        int maxAttempts = 1000;
        int attempts = 0;
        while (count < 20 && attempts < maxAttempts) {
            float x = random.nextInt(refLinks.GetMap().GetWidth() * Tile.TILE_WIDTH);
            float y = random.nextInt(refLinks.GetMap().GetHeight() * Tile.TILE_HEIGHT);

            Rectangle bounds = new Rectangle(
                    (int)(x+10),
                    (int)(y+16),
                    28,
                    30
            );

            if(!refLinks.GetMap().checkCollision(bounds) && !bounds.intersects(refLinks.GetHero().getBounds())) {
                soldiers.add(new SoldierNPC(refLinks, x, y));
                count++;
            }
            if(count == 50)
                break;
            attempts++;
        }
        refLinks.SetSoldiers(soldiers);
    }

    private void spawnHealthPotions() {
        int potiuni=0;
        for (int i = 0; i < 10; i++) {
            int x = random.nextInt(refLinks.GetMap().GetWidth()*Tile.TILE_WIDTH);
            int y = random.nextInt(refLinks.GetMap().GetHeight() * Tile.TILE_HEIGHT);
            Rectangle bounds = new Rectangle((int)x, (int)y, 48, 48);
            if(!refLinks.GetMap().checkCollision(bounds)) {
                potions.add(new HealthPotion(refLinks, x, y));
                potiuni++;
            }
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