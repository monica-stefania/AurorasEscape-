package PaooGame.Levels;

import PaooGame.Effects.FloatingText;
import PaooGame.Items.*;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.States.State;
import PaooGame.States.WinState;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import java.util.Iterator;

public class Level3 extends Level {
    private OldWomanNPC baba;
    private HoriaNPC horia;
    private List<AttackNPC> skelletons;
    private Random random;
    private Boss boss;
    private boolean bossSpawned = false;
    private int initialSkelletonsCount = 0;
    private boolean horiaSpawned = false;
    private List<HealthPotion> potions;
    protected List<FloatingText> floatingTexts;

    public Level3(RefLinks refLinks) {
        super(refLinks);
        skelletons = new ArrayList<>();
        random = new Random();
        potions = new ArrayList<>();
        floatingTexts = new ArrayList<>();
        loadLevel();
        boss = refLinks.GetBoss();
    }

    @Override
    public void loadLevel() {
        try {
            currentMap = new Map(refLinks, "map3");
            refLinks.SetMap(currentMap);
            refLinks.SetMapWidth(currentMap.GetWidth());
            refLinks.SetMapHeight(currentMap.GetHeight());
            String[] babaDialogues = {
                    "Bine ai venit în nivelul final!",
                    "Aici te vei confrunta cu cel mai mare pericol!",
                    "Folosește toate abilitățile tale!",
                    "Succes, prințeso!"
            };

            this.baba = new OldWomanNPC(refLinks, (float) 2 * Tile.TILE_WIDTH, (float) 21 * Tile.TILE_HEIGHT, babaDialogues);
            refLinks.SetOldWomanNPC(baba);
        }catch (Exception e) {
            System.err.println("Eroare la încărcarea nivelului 3 sau inițializarea hărții: " + e.getMessage());
            e.printStackTrace();
        }
    }
    @Override
    public void postLoadInitialization() {
        try {
            spawnSkelletons(initialSkelletonsCount); // Apelăm aici
            spawnHealthPotions(); // Apelăm aici
            refLinks.SetOldWomanNPC(baba); // Setăm NPC-ul în RefLinks
            registerEnemyObservers(); // Înregistrează scheleții ca observatori
        } catch (Exception e) {
            System.err.println("Eroare la postLoadInitialization pentru Level3: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public boolean isCompleted() {
        return boss != null && boss.isDefeated() && horiaSpawned &&
                refLinks.GetHero().GetX() > 40 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 19 * Tile.TILE_HEIGHT;
    }

    @Override
    public void Update() {
        super.Update();
        if (baba != null) {
            baba.Update();
        }
        if (horia != null) {
            horia.Update();
        }

        Iterator<HealthPotion> iterator = potions.iterator();
        while (iterator.hasNext()) {
            HealthPotion potion = iterator.next();
            potion.Update();
            if (potion.isCollected()) {
                // Adaugă textul plutitor exact unde era poțiunea
                String hpText = "+" + potion.getHealthAmount() + " HP";
                floatingTexts.add(new FloatingText(hpText, potion.GetX(), potion.GetY(),Color.GREEN));
                iterator.remove(); // Elimină poțiunea
            }
        }
        floatingTexts.removeIf(FloatingText::isFinished);
        for (FloatingText ft : floatingTexts) {
            ft.update();
        }

        List<AttackNPC> skelletonsToUpdate = new ArrayList<>(skelletons);
        for (AttackNPC skelleton : skelletonsToUpdate) {
            skelleton.Update();
        }
        if (skelletons.isEmpty() && !bossSpawned) {
            boss.activate();
            bossSpawned = true;
        }

        if (refLinks.GetKeyManager().space) {
            refLinks.GetHero().attack(skelletons, boss);
        }

        skelletons.removeIf(skelleton -> !skelleton.isAlive());

        if (boss.isActive() && !boss.isDefeated()) {
            boss.Update();

            if (refLinks.GetHero().isAttacking() && boss.getIsTakingDamage()) {
                if (!boss.isDamageTextShown()) { // Verifică dacă nu s-a afișat deja textul
                    String hpText = "-10 HP";
                    floatingTexts.add(new FloatingText(hpText, boss.GetX(), boss.GetY(), Color.RED));
                    boss.setDamageTextShown(true); // Marchează că textul a fost afișat
                }
            } else if (!refLinks.GetHero().isAttacking()) {
                boss.setDamageTextShown(false); // Resetează flag-ul când jucătorul nu mai atacă
            }
        }
        else if (boss.isDefeated()  && !horiaSpawned) {
            spawnHoriaNPC();
            horiaSpawned = true;
        }

    }


    @Override
    public void Draw(Graphics g) {
        super.Draw(g);
        if (baba != null) {
            baba.Draw(g);
        }
        if(horia != null) {
            horia.Draw(g);
        }
        for (HealthPotion potion : potions) {
            potion.Draw(g);
        }
        for (FloatingText ft : floatingTexts) {
            ft.draw(g,refLinks.GetCamera());
        }
        for (AttackNPC skelleton : skelletons)
            if (skelleton.isAlive())
                skelleton.Draw(g);

        if (boss != null && boss.isActive() && !boss.isDefeated()) {
            boss.Draw(g);
        }

        g.setColor(Color.RED);
        g.setFont(new Font("Times New Roman", Font.BOLD, 20));
        g.drawString("Scheleti ramasi: " + skelletons.size(), 30, 80); // Afiseaza inamicii ramasi

        if (boss.isActive() && !boss.isDefeated()) {
            g.setColor(Color.ORANGE);
            g.drawString("Boss Health: " + boss.getHealth(), 30, 110);
        }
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

    @Override
    public Point getHeroStartPosition() {
        return new Point(1 * Tile.TILE_WIDTH, 20 * Tile.TILE_HEIGHT);
    }

    private void spawnSkelletons(int ccountToSpawn) {
        int count = 0;
        int maxAttempts = 1000;
        int attempts = 0;
        Hero hero = refLinks.GetHero();
        while (count < ccountToSpawn && attempts < maxAttempts) {
            float x = random.nextInt(refLinks.GetMap().GetWidth() * Tile.TILE_WIDTH);
            float y = random.nextInt(refLinks.GetMap().GetHeight() * Tile.TILE_HEIGHT);

            Rectangle bounds = new Rectangle(
                    (int) (x + 8),
                    (int) (y + 2),
                    38,
                    42
            );
            if (!refLinks.GetMap().checkCollision(bounds) && !bounds.intersects(refLinks.GetHero().getBounds())) {
                AttackNPC skelleton = new AttackNPC(refLinks, x, y);
                skelletons.add(skelleton);
                hero.registerObserver(skelleton); // Înregistrează scheletul ca observator
                count++;
            }
            attempts++;
        }
        refLinks.SetSkelletons(skelletons);
    }
    private void spawnHoriaNPC() {
        String[] horiaDialogues = {
                "Ai reușit să-l învingi!",
                "Ești cea mai puternică!",
                "Hai sa fugim în lume!",
                "Apasă E pentru a fugi împreună"
        };
        this.horia = new HoriaNPC(refLinks, 48 * Tile.TILE_WIDTH, 19 * Tile.TILE_HEIGHT, horiaDialogues);
        refLinks.SetHoriaNPC(horia);
    }

    @Override
    public void cleanUp() {
        if (skelletons != null) {
            for (AttackNPC skelleton : skelletons) {
                skelleton.cleanUp();
            }
            skelletons.clear(); // Golește lista de schelete din Level3
            System.out.println("Level3: Cleared " + skelletons.size() + " skelletons from internal list."); // Log util
        }
        if (boss != null) {
            boss.cleanUp();
            boss = null;
        }
        potions.clear();
        floatingTexts.clear();
        refLinks.GetHero().cleanUp();
        System.out.println("Level 3 cleanUp() called");
    }
    private void registerEnemyObservers() {
        Hero hero = refLinks.GetHero();
        if (hero != null) {
            for (AttackNPC skelleton : skelletons) {
                hero.registerObserver(skelleton);
            }
            if (boss != null) {
                hero.registerObserver(boss);
            }
        }
    }

    public int getSkeletonsRemaining() {
        return skelletons.size();
    }


    public void setSkeletonsState(int remainingSkeletons) {
        spawnSkelletons(remainingSkeletons);
    }
}