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

    /*! \fn public PlayState(RefLinks refLink)
       \brief Constructorul pentru un joc nou.

       \param refLink O referinta catre un obiect "shortcut".
    */
    public PlayState(RefLinks refLink)
    {
        super(refLink);
        // Inițializarea jocului nou
        initializeNewGame(refLink);
    }

    /*! \fn public PlayState(RefLinks refLink, LoadGame savedGame)
       \brief Constructorul pentru un joc incarcat.

       \param refLink O referinta catre un obiect "shortcut".
       \param savedGame Obiectul LoadGame ce contine datele salvate.
    */
    public PlayState(RefLinks refLink, LoadGame savedGame) {
        super(refLink);
        if (savedGame != null) {
            initializeLoadedGame(refLink, savedGame);
        } else {
            initializeNewGame(refLink);
        }
    }

    /*! \fn private void initializeNewGame(RefLinks refLink)
        \brief Initializarea unui joc nou.
     */
    private void initializeNewGame(RefLinks refLink) {
        cleanUp();
        levelManager = new LevelManager(refLink, 1);
        refLink.SetLevelManager(levelManager);
        hero = new Hero(refLink,3*Tile.TILE_WIDTH, 3*Tile.TILE_HEIGHT);
        hero.setLife(Hero.DEFAULT_LIFE);
        refLink.SetHero(hero);

        boss = new Boss(refLink, 32 * Tile.TILE_WIDTH, 10 * Tile.TILE_HEIGHT);
        //boss.setHealth(Boss.DEFAULT_HEALTH);
        refLink.SetBoss(boss);
        refLink.GetCamera().centerOnEntity(hero);
        if (levelManager.getCurrentLevel() != null) {
            levelManager.getCurrentLevel().postLoadInitialization();
        }
        healthBar = new HealthBar(hero);
    }
    private void initializeLoadedGame(RefLinks refLink, LoadGame savedGame) {
        cleanUp();
        this.levelManager = new LevelManager(refLink, savedGame.getDblevel());
        refLink.SetLevelManager(this.levelManager);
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

        refLink.GetCamera().centerOnEntity(hero);
        if (levelManager.getCurrentLevel() != null) {
            levelManager.getCurrentLevel().postLoadInitialization();
        }
        healthBar = new HealthBar(hero);
    }


    /*! \fn public void Update()
        \brief Actualizeaza starea curenta a jocului.
     */
    @Override
    public void Update()
    {
        if (levelManager != null) {
            levelManager.Update();
        }
        if (hero != null) {
            hero.Update();
        }

        if (refLink.GetKeyManager().f5) {
            saveGame();
        }

        if (hero != null && hero.getLife() <= 0) {
            State.SetState(new DeathState(refLink));  // trecem la DeathState
        }
    }

    private void saveGame() {
        // Valori inițiale pentru cazul în care nu e Level1 sau Level3
        try {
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
        catch (Exception e) {
            System.err.println("Error saving game: " + e.getMessage());
            e.printStackTrace(); // Afișează stack trace pentru debugging detaliat
        }
    }

    /*! \fn public void Draw(Graphics g)
        \brief Deseneaza (randeaza) pe ecran starea curenta a jocului.

        \param g Contextul grafic in care trebuie sa deseneze starea jocului pe ecran.
     */
    @Override
    public void Draw(Graphics g)
    {
        if (levelManager != null) {
            levelManager.Draw(g);
        }
        if (hero != null) {
            hero.Draw(g);
            if (healthBar != null) {
                healthBar.Draw(g);
            }
        }
    }

    public void cleanUp() {
        System.out.println("=== cleanUp() apelat în PlayState ===");
        // Acum, cleanUp() se concentrează pe curățarea resurselor dinamice ale PlayState-ului
        // Lăsăm RefLinks să gestioneze resetarea generală a entităților la un "nou joc"
        if (hero != null) {
            hero.cleanUp();
            hero=null;
        }
        if (levelManager != null) {
            levelManager.getCurrentLevel().cleanUp();
            levelManager=null;
        }
        if (boss != null) {
            boss.cleanUp();
            boss=null;
        }
        refLink.ClearSoldiers();
        refLink.ClearKeys();
        refLink.ClearSkelletons();
        refLink.resetAllCollectedKeys();
        refLink.resetAllGameEntities();
    }
}