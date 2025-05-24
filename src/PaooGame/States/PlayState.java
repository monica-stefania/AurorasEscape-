package PaooGame.States;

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
        ///Construieste eroul
        hero = new Hero(refLink,100, 100);
        refLink.SetHero(hero);

        boss = new Boss(refLink, 32 * Tile.TILE_WIDTH, 10 * Tile.TILE_HEIGHT);
        refLink.SetBoss(boss);

        ///Construieste harta jocului
        level = new LevelManager(refLink, 1, true);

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
            State.SetState(new DeathState(refLink));  // trecem la DeathState
            //level.getCurrentLevel().cleanUp();
        }
    }

    private void saveGame() {
        List<Boolean> collectedKeys = new ArrayList<>();
        int skeletonsRemaining = 20;

        if (level.getCurrentLevel() instanceof Level1) {
            Level1 level1 = (Level1) level.getCurrentLevel();
            collectedKeys = level1.getCollectedKeys();
        } else {
            // Dacă nu e Level1, asigură-te că lista de chei are 3 elemente false
            // pentru a evita IndexOutOfBoundsException la crearea LoadGame
            collectedKeys.add(false);
            collectedKeys.add(false);
            collectedKeys.add(false);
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
                boss.getHealth()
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
        if (level != null) {
            level.getCurrentLevel().cleanUp();
        }
        if (hero != null) {
            hero.cleanUp();
        }
        //refLink.resetAllKeys();
    }
}