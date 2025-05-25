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
    private Hero hero;  /*!< Referinta catre obiectul animat erou (controlat de utilizator).*/
    private Boss boss;
    private LevelManager level;/*!< Referinta catre nivelul curent.*/
    private HealthBar healthBar;
    /*! \fn public PlayState(RefLinks refLink)
        \brief Constructorul de initializare al clasei

        \param refLink O referinta catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.
     */
    public PlayState(RefLinks refLink)
    {
        ///Apel al constructorului clasei de baza
        super(refLink);
        ///Construieste harta jocului
        level = new LevelManager(refLink, 1, true);
        ///Construieste eroul
        hero = new Hero(refLink,3*Tile.TILE_WIDTH, 3*Tile.TILE_HEIGHT);
        refLink.SetHero(hero);

        boss = new Boss(refLink, 32 * Tile.TILE_WIDTH, 10 * Tile.TILE_HEIGHT);
        refLink.SetBoss(boss);

        // Inițializăm HealthBar cu referința la erou
        healthBar = new HealthBar(hero);
    }

    // constructor pentru joc salvat
    public PlayState(RefLinks refLink, LoadGame savedGame) {
        super(refLink);

        // Create hero with saved position and health
        hero = new Hero(refLink, savedGame.getDbHeroX(), savedGame.getDbHeroY());
        hero.setLife(savedGame.getDbHeroHealth());
        refLink.SetHero(hero);

        boss = new Boss(refLink, savedGame.getDbBossX(), savedGame.getDbBossY());
        boss.setHealth(savedGame.getDbBossHealth());
        refLink.SetBoss(boss);

        // Load the saved level
        level = new LevelManager(refLink, savedGame.getDblevel(), false);

        if (level.getCurrentLevel() instanceof Level1) {
            List<Boolean> loadedKeysState = new ArrayList<>();
            loadedKeysState.add(savedGame.isKeyCollected(0));
            loadedKeysState.add(savedGame.isKeyCollected(1));
            loadedKeysState.add(savedGame.isKeyCollected(2));
            ((Level1)level.getCurrentLevel()).setCollectedKeys(loadedKeysState);

            List<Integer> loadedKeyValues = new ArrayList<>();
            loadedKeyValues.add(savedGame.getDbkeysID(0));
            loadedKeyValues.add(savedGame.getDbkeysID(1));
            loadedKeyValues.add(savedGame.getDbkeysID(2));
            ((Level1)level.getCurrentLevel()).setKeyValues(loadedKeyValues);
        }
        else if(level.getCurrentLevel() instanceof Level3){
            ((Level3) level.getCurrentLevel()).setSkeletonsState(savedGame.getDbSkelletonsRemaining());
        }

        healthBar = new HealthBar(hero);
    }


    /*! \fn public void Update()
        \brief Actualizeaza starea curenta a jocului.
     */
    @Override
    public void Update()
    {
        level.update();
        hero.Update();

        if (refLink.GetKeyManager().f5) {
            saveGame();
        }

        if (hero.getLife() <= 0) {
            cleanUp();
            State.SetState(new DeathState(refLink));  // trecem la DeathState
            //level.getCurrentLevel().cleanUp();
        }
    }

    private void saveGame() {
        List<Boolean> collectedKeys = new ArrayList<>();
        List<Integer> keyValues = new ArrayList<>(Arrays.asList(-1, -1, -1));
        int skeletonsRemaining = 20;

        if (level.getCurrentLevel() instanceof Level1) {
            Level1 level1 = (Level1) level.getCurrentLevel();
            collectedKeys = level1.getCollectedKeys();
            keyValues = level1.getKeyValues();
        } else {
            // Dacă nu e Level1, asigură-te că lista de chei are 3 elemente false
            // pentru a evita IndexOutOfBoundsException la crearea LoadGame
            collectedKeys.add(false);
            collectedKeys.add(false);
            collectedKeys.add(false);
            LoadGame existingSave = database.loadLatestSave();
            if (existingSave != null) {
                keyValues.set(0, existingSave.getDbkeysID(0));
                keyValues.set(1, existingSave.getDbkeysID(1));
                keyValues.set(2, existingSave.getDbkeysID(2));
            }
        }

        if (level.getCurrentLevel() instanceof Level3) {
            Level3 level3 = (Level3) level.getCurrentLevel();
            skeletonsRemaining = level3.getSkeletonsRemaining();
        }
        LoadGame saveData = new LoadGame(
                level.getCurrentLevelNumber(),
                hero.GetX(),
                hero.GetY(),
                hero.getLife(),
                collectedKeys.get(0),
                collectedKeys.get(1),
                collectedKeys.get(2),
                skeletonsRemaining,
                boss.GetX(),
                boss.GetY(),
                boss.getHealth(),
                keyValues.get(0),
                keyValues.get(1),
                keyValues.get(2)
        );
        database.saveGame(saveData);
    }

    /*! \fn public void Draw(Graphics g)
        \brief Deseneaza (randeaza) pe ecran starea curenta a jocului.

        \param g Contextul grafic in care trebuie sa deseneze starea jocului pe ecran.
     */
    @Override
    public void Draw(Graphics g)
    {
        level.draw(g);
        hero.Draw(g);
        // Desenăm bara de viață
        healthBar.Draw(g);  // Desenăm bara de viață după desenarea eroului
    }

    public void cleanUp() {
        System.out.println("=== cleanUp() apelat în PlayState ===");
        if (hero != null) {
            hero.cleanUp(); // Va apela Hero.clearObservers() și va goli lista de observatori
        }
        if (level != null) {
            level.getCurrentLevel().cleanUp(); // Curăță resursele nivelului curent (inclusiv chei, NPC-uri, inamici)
        }
        if (boss != null) {
           boss.cleanUp();
        }
        if (refLink != null) {
            refLink.resetAllGameEntities();
        }
        hero=null;
        level=null;
        boss=null;
    }
}