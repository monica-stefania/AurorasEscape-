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

/**
 * Clasa ce reprezintă nivelul 3 din joc.
 * Este ultimul nivel, conținând un boss, NPC-uri, inamici și obiecte colectabile.
 */
public class Level3 extends Level {
    private OldWomanNPC baba;
    private HoriaNPC horia;
    private List<AttackNPC> skelletons;
    private Random random;
    private Boss boss;
    private boolean bossSpawned = false;
    private int initialSkelletonsCount = 1;
    private boolean horiaSpawned = false;
    private List<HealthPotion> potions;
    protected List<FloatingText> floatingTexts;

    /**
     * Constructor pentru nivelul 3.
     * @param refLinks Referință globală către toate componentele jocului.
     */
    public Level3(RefLinks refLinks) {
        super(refLinks);
        skelletons = new ArrayList<>();
        random = new Random();
        potions = new ArrayList<>();
        floatingTexts = new ArrayList<>();
        loadLevel();
        boss = refLinks.GetBoss();
    }

    /**
     * Încarcă harta și inițializează NPC-ul bătrâna.
     */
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

    /**
     * Inițializări care au loc după ce harta a fost încărcată:
     * scheleți, poțiuni, observatori etc.
     */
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

    /**
     * Verifică dacă nivelul este complet:
     * boss-ul este învins, Horia a apărut și jucătorul a ajuns în colțul final.
     * @return true dacă nivelul este complet.
     */
    @Override
    public boolean isCompleted() {
        return boss != null && boss.isDefeated() && horiaSpawned && refLinks.GetHero().GetX() >= 49 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 15 * Tile.TILE_HEIGHT;
    }

    /**
     * Actualizează logica jocului pentru acest nivel:
     * inamici, NPC-uri, boss, poțiuni, texte plutitoare.
     */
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
            skelleton.Update(refLinks.GetHero());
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
            boss.Update(refLinks.GetHero());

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

    /**
     * Desenează toate entitățile din nivel pe ecran.
     * @param g Contextul grafic.
     */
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

    /**
     * Generează poțiuni de viață în locații aleatorii unde nu sunt coliziuni.
     */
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
    }

    /**
     * Poziția de start a eroului în nivel.
     * @return Coordonatele de start ale jucătorului.
     */
    @Override
    public Point getHeroStartPosition() {
        return new Point(1 * Tile.TILE_WIDTH, 20 * Tile.TILE_HEIGHT);
    }

    /**
     * Generează scheleți în poziții valide.
     * @param countToSpawn Numărul de scheleți ce trebuie generate.
     */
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

    /**
     * Generează NPC-ul Horia după ce boss-ul este învins.
     */
    private void spawnHoriaNPC() {
        String[] horiaDialogues = {
                "Bravo!",
                "Ai reușit să-l învingi!",
                "Ești cea mai puternică!",
                "Hai sa fugim în lume!"
        };
        this.horia = new HoriaNPC(refLinks, 48 * Tile.TILE_WIDTH, 19 * Tile.TILE_HEIGHT, horiaDialogues);
        refLinks.SetHoriaNPC(horia);
    }

    /**
     * Curăță toate entitățile și resursele folosite în acest nivel.
     */
    @Override
    public void cleanUp() {
        if (skelletons != null) {
            for (AttackNPC skelleton : skelletons) {
                skelleton.cleanUp();
            }
            skelletons.clear(); // Golește lista de scheleți din Level3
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

    /**
     * Înregistrează toți inamicii (scheleți și boss) ca observatori ai eroului.
     */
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

    /**
     * Returnează numărul de scheleți rămase în joc.
     * @return număr de scheleți.
     */
    public int getSkeletonsRemaining() {
        return skelletons.size();
    }

    /**
     * Setează o nouă stare a nivelului cu un anumit număr de scheleți.
     * @param remainingSkeletons câte scheleți să apară.
     */
    public void setSkeletonsState(int remainingSkeletons) {
        spawnSkelletons(remainingSkeletons);
    }
}