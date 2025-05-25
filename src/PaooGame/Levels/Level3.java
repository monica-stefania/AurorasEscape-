package PaooGame.Levels;

import PaooGame.Items.*;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Level3 extends Level {
    private OldWomanNPC npc;
    private HoriaNPC horia;
    private List<AttackNPC> skelletons;
    private Random random;
    private Boss boss;
    private boolean bossSpawned = false;
    private int initialSkelletonsCount = 0;

    public Level3(RefLinks refLinks) {
        super(refLinks);
        skelletons = new ArrayList<>();
        random = new Random();
        loadLevel();
        spawnSkelletons(initialSkelletonsCount);
        boss = refLinks.GetBoss();
    }

    @Override
    public void loadLevel() {
        currentMap = new Map(refLinks, "map3");
        refLinks.SetMap(currentMap);
        refLinks.SetMapWidth(currentMap.GetWidth());
        refLinks.SetMapHeight(currentMap.GetHeight());
        String[] npcDialogues = {
                "Bine ai venit în nivelul final!",
                "Aici te vei confrunta cu cel mai mare pericol!",
                "Folosește toate abilitățile tale!",
                "Succes, prințeso!"
        };

        this.npc = new OldWomanNPC(refLinks, (float) 2 * Tile.TILE_WIDTH, (float) 21 * Tile.TILE_HEIGHT, npcDialogues);
    }

    @Override
    public boolean isCompleted() {
        // Verifică dacă jucătorul a atins o poziție specifică (ex: ușa de ieșire)
        return refLinks.GetHero().GetX() > 4000; // sau altă condiție
    }

    @Override
    public void update() {
        super.update();
        if (npc != null) {
            npc.Update();
        }
        if (horia != null) {
            horia.Update();
        }

        List<AttackNPC> skelletonsToUpdate = new ArrayList<>(skelletons);
        for (AttackNPC skelleton : skelletonsToUpdate)
            skelleton.Update();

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
        }
        else if (boss.isDefeated())
            spawnHoriaNPC();
    }


    @Override
    public void draw(Graphics g) {
        super.draw(g);
        if (npc != null) {
            npc.Draw(g);
        }
        if(horia != null) {
            horia.Draw(g);
        }
        for (AttackNPC skelleton : skelletons)
            if (skelleton.isAlive())
                skelleton.Draw(g);

        if (boss.isActive() && !boss.isDefeated()) {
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

    @Override
    public Point getHeroStartPosition() {
        return new Point(1 * Tile.TILE_WIDTH, 20 * Tile.TILE_HEIGHT);
    }

    private void spawnSkelletons(int ccountToSpawn) {
        cleanUp();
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
                "Ești o adevărată eroină!",
                "Îți mulțumim pentru curajul tău!"
        };
        this.horia = new HoriaNPC(refLinks, 48 * Tile.TILE_WIDTH, 19 * Tile.TILE_HEIGHT, horiaDialogues);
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
        System.out.println("Level 3 cleanUp() called");
    }


    public int getSkeletonsRemaining() {
        return skelletons.size();
    }


    public void setSkeletonsState(int remainingSkeletons) {
        spawnSkelletons(remainingSkeletons);
    }
}