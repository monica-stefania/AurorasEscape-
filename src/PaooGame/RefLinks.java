package PaooGame;

import PaooGame.Items.Hero;
import PaooGame.Items.SoldierNPC;
import PaooGame.Levels.Level;
import PaooGame.Levels.LevelManager;
import PaooGame.Maps.Map;
import PaooGame.GameWindow.Camera;
import PaooGame.Input.KeyManager;

/*! \class public class RefLinks
    \brief Clasa ce retine o serie de referinte ale unor elemente pentru a fi usor accesibile.

    Altfel ar trebui ca functiile respective sa aiba o serie intreaga de parametri si ar ingreuna programarea.
 */
public class RefLinks
{
    private Game game;          /*!< Referinta catre obiectul Game.*/
    private LevelManager level; /*!< Referinta catre nivelul curent.*/
    private Camera camera;      /*! Referinta catre camera*/
    private Hero hero;          /*! Referinta catre erou, adica printesa*/
    private SoldierNPC soldier;

    /*! \fn public RefLinks(Game game)
        \brief Constructorul de initializare al clasei.

        \param game Referinta catre obiectul game.
     */
    public RefLinks(Game game)
    {
        this.game = game;
        this.camera = new Camera(this,0,0);
        //this.level = new LevelManager(this);  // initializare LevelManager
    }

    /*! \fn public KeyManager GetKeyManager()
        \brief Returneaza referinta catre managerul evenimentelor de tastatura.
     */
    public KeyManager GetKeyManager()
    {
        return game.GetKeyManager();
    }

    /*! \fn public int GetWidth()
        \brief Returneaza latimea ferestrei jocului.
     */
    public int GetWidth()
    {
        return game.GetWidth();
    }

    /*! \fn public int GetHeight()
        \brief Returneaza inaltimea ferestrei jocului.
     */
    public int GetHeight()
    {
        return game.GetHeight();
    }

    /*! \fn public Game GetGame()
        \brief Intoarce referinta catre obiectul Game.
     */
    public Game GetGame()
    {
        return game;
    }

    /*! \fn public void SetGame(Game game)
        \brief Seteaza referinta catre un obiect Game.

        \param game Referinta obiectului Game.
     */
    public void SetGame(Game game)
    {
        this.game = game;
    }

    /*! \fn public Map GetMap()
        \brief Intoarce referinta catre harta curenta.
     */
    public Map GetMap()
    {
        return level.getCurrentLevel().currentMap;
    }
    public int GetMapWidth(){ return level.getCurrentLevel().currentMap.GetWidth(); }
    public int GetMapHeight(){ return level.getCurrentLevel().currentMap.GetHeight(); }
    public void SetMapWidth(int width) {
        if(level!=null)
            level.getCurrentLevel().currentMap.SetWidth(width);

    }
    public void SetMapHeight(int height) {
        if(level!=null)
            level.getCurrentLevel().currentMap.SetHeight(height);

    }
    /*! \fn public void SetMap(Map map)
        \brief Seteaza referinta catre harta curenta.

        \param map Referinta catre harta curenta.
     */
    /*public void SetMap(Map map)
    {
        this.map = map;
    }


     */
    public Camera GetCamera() {
        return camera;
    }

    public void SetCamera(Camera camera)
    {
        this.camera = camera;
    }

    /*! Obtine referinta catre erou. */
    public Hero GetHero() {
        return hero;
    }

    /*! Seteaza eroul. */
    public void SetHero(Hero hero) {
        this.hero = hero;
    }

    public SoldierNPC GetSoldier() {
        return soldier;
    }

    /*! Seteaza eroul. */
    public void SetSoldier(SoldierNPC soldier) {
        this.soldier = soldier;
    }
    /*! \brief Obține nivelul curent. */
    public Level GetCurrentLevel() {
        return level.getCurrentLevel();
    }

    /*! \brief Obține managerul de niveluri. */
    public LevelManager GetLevelManager() {
        return level;
    }
    public void SetLevelManager(LevelManager levelManager){
        this.level = levelManager;
    }
}