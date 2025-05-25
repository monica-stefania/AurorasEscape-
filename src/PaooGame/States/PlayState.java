// PaooGame/States/PlayState.java
package PaooGame.States;

import PaooGame.Graphics.Assets;
import PaooGame.HUD.HealthBar;
import PaooGame.Items.Hero;
import PaooGame.Items.Boss;
import PaooGame.Levels.Level3;
import PaooGame.Levels.LevelManager;
import PaooGame.RefLinks;
import PaooGame.DataBase.LoadGame;
import PaooGame.DataBase.database;
import PaooGame.Levels.Level1;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/*! \class public class PlayState extends State
    \brief Implementeaza/controleaza jocul.
 */
public class PlayState extends State
{
    private Hero hero;
    private Boss boss;
    private LevelManager levelManager; // Redenumit level în levelManager pentru claritate
    private HealthBar healthBar;

    public PlayState(RefLinks refLink)
    {
        super(refLink);
        // Inițializarea jocului nou
        initGame(refLink, null);
    }

    // constructor pentru joc salvat
    public PlayState(RefLinks refLink, LoadGame savedGame) {
        super(refLink);
        // Inițializarea jocului din salvare
        initGame(refLink, savedGame);
    }

    private void initGame(RefLinks refLink, LoadGame savedGame) {
        refLink.ClearSoldiers();    // Curăță lista de soldați (dacă există)
        refLink.ClearKeys();        // Curăță lista de chei (dacă există)
        refLink.ClearSkelletons();   // Curăță scheleții
        if (savedGame != null) {
            // Încărcăm datele din salvare
            hero = new Hero(refLink, savedGame.getDbHeroX(), savedGame.getDbHeroY());
            hero.setLife(savedGame.getDbHeroHealth());
            refLink.SetHero(hero);

            boss = new Boss(refLink, savedGame.getDbBossX(), savedGame.getDbBossY());
            boss.setHealth(savedGame.getDbBossHealth());
            refLink.SetBoss(boss);

            // Setăm valorile cheilor colectate în RefLinks pe baza datelor salvate
            refLink.setCollectedKeyValue(0, savedGame.getDbkeysID(0));
            refLink.setCollectedKeyValue(1, savedGame.getDbkeysID(1));
            refLink.setCollectedKeyValue(2, savedGame.getDbkeysID(2));

            // Încărcăm nivelul specificat în salvare
            levelManager = new LevelManager(refLink, savedGame.getDblevel(), false); // false = not new game
        } else {
            // Inițializăm un joc nou
            refLink.resetAllGameEntities();
            refLink.resetAllCollectedKeys();
            levelManager = new LevelManager(refLink, 1, true); // true = new game
            hero = new Hero(refLink,3*Tile.TILE_WIDTH, 3*Tile.TILE_HEIGHT);
            refLink.SetHero(hero);

            boss = new Boss(refLink, 32 * Tile.TILE_WIDTH, 10 * Tile.TILE_HEIGHT);
            refLink.SetBoss(boss);
        }

        healthBar = new HealthBar(hero);
    }


    /*! \fn public void Update()
        \brief Actualizeaza starea curenta a jocului.
     */
    @Override
    public void Update()
    {
        levelManager.update();
        hero.Update();

        if (refLink.GetKeyManager().f5) {
            saveGame();
        }

        if (hero.getLife() <= 0) {
            System.out.println("Hero died. Transitioning to DeathState.");
            State.SetState(new DeathState(refLink));  // trecem la DeathState
        }
    }

    private void saveGame() {
        // Valori inițiale pentru cazul în care nu e Level1 sau Level3
        int skeletonsRemaining = 20;

        // Valorile cheilor sunt acum direct în RefLinks
        List<Integer> currentKeyValues = refLink.getCollectedKeyValues();


        if (levelManager.getCurrentLevel() instanceof Level3) {
            Level3 level3 = (Level3) levelManager.getCurrentLevel();
            skeletonsRemaining = level3.getSkeletonsRemaining();
        }
        LoadGame saveData = new LoadGame(
                levelManager.getCurrentLevelNumber(),
                hero.GetX(),
                hero.GetY(),
                hero.getLife(),
                refLink.isKeyCollected(0), // Citim direct din RefLinks
                refLink.isKeyCollected(1),
                refLink.isKeyCollected(2),
                skeletonsRemaining,
                boss.GetX(),
                boss.GetY(),
                boss.getHealth(),
                currentKeyValues.get(0),
                currentKeyValues.get(1),
                currentKeyValues.get(2)
        );
        database.saveGame(saveData);
        System.out.println("Game saved successfully!");
    }

    /*! \fn public void Draw(Graphics g)
        \brief Deseneaza (randeaza) pe ecran starea curenta a jocului.

        \param g Contextul grafic in care trebuie sa deseneze starea jocului pe ecran.
     */
    @Override
    public void Draw(Graphics g)
    {
        levelManager.draw(g);
        hero.Draw(g);
        healthBar.Draw(g);
    }

    public void cleanUp() {
        System.out.println("=== cleanUp() apelat în PlayState ===");
        // Acum, cleanUp() se concentrează pe curățarea resurselor dinamice ale PlayState-ului
        // Lăsăm RefLinks să gestioneze resetarea generală a entităților la un "nou joc"
        if (hero != null) {
            hero.cleanUp();
        }
        if (levelManager != null) {
            levelManager.getCurrentLevel().cleanUp();
        }
        if (boss != null) {
            boss.cleanUp();
        }
        hero=null;
        levelManager=null;
        boss=null;
    }
}