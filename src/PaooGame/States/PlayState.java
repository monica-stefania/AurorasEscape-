package PaooGame.States;

import PaooGame.HUD.HealthBar;
import PaooGame.Items.Hero;
import PaooGame.Levels.LevelManager;
import PaooGame.RefLinks;
import PaooGame.DataBase.LoadGame;
import PaooGame.DataBase.database;

import java.awt.*;


/*! \class public class PlayState extends State
    \brief Implementeaza/controleaza jocul.
 */
public class PlayState extends State
{
    private Hero hero;  /*!< Referinta catre obiectul animat erou (controlat de utilizator).*/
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

        // Load the saved level
        level = new LevelManager(refLink, savedGame.getDblevel(), false);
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
        int currentLevel = level.getCurrentLevelNumber();
        LoadGame saveData = new LoadGame(
                level.getCurrentLevelNumber(),
                hero.GetX(),
                hero.GetY(),
                hero.getLife()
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
}