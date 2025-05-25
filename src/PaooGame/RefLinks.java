package PaooGame;

import PaooGame.Items.AttackNPC;
import PaooGame.Items.Hero;
import PaooGame.Items.Boss;
import PaooGame.Items.Key;
import PaooGame.Items.SoldierNPC;
import PaooGame.Items.HoriaNPC;
import PaooGame.Items.OldWomanNPC;
import PaooGame.Levels.Level;
import PaooGame.Levels.Level1;
import PaooGame.Levels.LevelManager;
import PaooGame.Maps.Map;
import PaooGame.GameWindow.Camera;
import PaooGame.Input.KeyManager;
import PaooGame.DataBase.LoadGame;
import PaooGame.Questions.QuestionBank;

import java.util.List;
import java.util.ArrayList;

/*! \class public class RefLinks
    \brief Clasa ce retine o serie de referinte ale unor elemente pentru a fi usor accesibile.

    Altfel ar trebui ca functiile respective sa aiba o serie intreaga de parametri si ar ingreuna programarea.
 */
public class RefLinks {
    private Game game;          /*!< Referinta catre obiectul Game.*/
    private LevelManager level; /*!< Referinta catre nivelul curent.*/
    private Camera camera;      /*! Referinta catre camera*/
    private Hero hero;          /*! Referinta catre erou, adica printesa*/
    private Boss boss;
    private SoldierNPC soldier;
    private Map map;
    private List<SoldierNPC> soldiers;
    private List<AttackNPC> skelletons;
    private List<Key> keys;
    private Key key;
    private HoriaNPC horia;
    private OldWomanNPC baba;
    private LoadGame loadGame;
    private QuestionBank questionBank; // Adaugă QuestionBank aici
    private List<Integer> collectedKeyValues; // Adaugă lista de valori ale cheilor colectate

    /*! \fn public RefLinks(Game game)
        \brief Constructorul de initializare al clasei.

        \param game Referinta catre obiectul game.
     */
    public RefLinks(Game game) {
        this.game = game;
        this.camera = new Camera(this, 0, 0);
        this.soldiers = new ArrayList<>();
        this.skelletons = new ArrayList<>();
        this.keys = new ArrayList<>();
        this.questionBank = new QuestionBank(); // Inițializează QuestionBank

        // Inițializarea listei de valori ale cheilor la începutul jocului
        collectedKeyValues = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            collectedKeyValues.add(-1); // -1 indică faptul că această cheie nu a fost încă colectată
        }
    }

    /*! \fn public KeyManager GetKeyManager()
        \brief Returneaza referinta catre managerul evenimentelor de tastatura.
     */
    public KeyManager GetKeyManager() {
        return game.GetKeyManager();
    }

    /*! \fn public int GetWidth()
        \brief Returneaza latimea ferestrei jocului.
     */
    public int GetWidth() {
        return game.GetWidth();
    }

    /*! \fn public int GetHeight()
        \brief Returneaza inaltimea ferestrei jocului.
     */
    public int GetHeight() {
        return game.GetHeight();
    }

    /*! \fn public Game GetGame()
        \brief Intoarce referinta catre obiectul Game.
     */
    public Game GetGame() {
        return game;
    }

    /*! \fn public void SetGame(Game game)
        \brief Seteaza referinta catre un obiect Game.

        \param game Referinta obiectului Game.
     */
    public void SetGame(Game game) {
        this.game = game;
    }

    /*! \fn public Map GetMap()
        \brief Intoarce referinta catre harta curenta.
     */
    public Map GetMap() {
        return map;
    }

    public void SetMap(Map map) {
        this.map = map;
    }

    public int GetMapWidth() {
        return map.GetWidth();
    }

    public int GetMapHeight() {
        return map.GetHeight();
    }

    public void SetMapWidth(int width) {
        map.SetWidth(width);

    }

    public void SetMapHeight(int height) {
        map.SetHeight(height);
    }
    /*! \fn public void SetMap(Map map)
        \brief Seteaza referinta catre harta curenta.

        \param map Referinta catre harta curenta.
     */


    public Camera GetCamera() {
        return camera;
    }

    public void SetCamera(Camera camera) {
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

    public void SetLevelManager(LevelManager levelManager) {
        this.level = levelManager;
    }

    public void SetSoldiers(List<SoldierNPC> soldiers) {
        this.soldiers = soldiers;
    }

    public List<SoldierNPC> GetSoldiers() {
        return soldiers;
    }
    public void ClearSoldiers() { // Metodă pentru a goli lista globală de soldați
        if (soldiers != null) {
            soldiers.clear();
            System.out.println("Cleared soldiers from RefLinks.");
        }
    }

    public void SetSkelletons(List<AttackNPC> skelletons) {
        this.skelletons = skelletons;
    }
    public void ClearSkelletons() {
        if (skelletons != null) {
            skelletons.clear();
            System.out.println("Cleared skelletons from RefLinks.");
        }
    }

    public List<AttackNPC> GetSkelletons() {
        return skelletons;
    }

    public void SetKeys(List<Key> keys) {
        this.keys = keys;
    }

    public List<Key> GetKeys() {
        return keys;
    }

    public LoadGame GetloadGame(){return loadGame;}

    public void SetloadGame(LoadGame loadGame){this.loadGame = loadGame;}

    public void AddKey(Key key) {
        this.keys.add(key);
    }

    public List<Key> GetCollectedKeys() {
        List<Key> collected = new ArrayList<>();
        for (Key key : keys) {
            if (key.isCollected()) {
                collected.add(key);
            }
        }
        return collected;
    }
    public void ClearKeys() {
        if (keys != null) {
            keys.clear();
            System.out.println("Cleared keys from RefLinks.");
        }
    }
    public void resetAllKeys() { // Redenumit pentru claritate
        for (Key key : keys) {
            key.setCollected(false);
            key.setKeyValue(-1); // Resetează valoarea cheii
        }
    }

    public Boss GetBoss() {
        return boss;
    }


    public void SetBoss(Boss boss) {
        this.boss = boss;
    }
    public void resetAllGameEntities() {
        System.out.println("Resetting all game entities in RefLinks.");
        this.hero = null;
        this.boss = null;
        ClearSoldiers();
        ClearKeys();
        ClearSkelletons();
    }
    public QuestionBank GetQuestionBank() {
        return questionBank;
    }
    /**
     * Setează valoarea unei chei colectate la un anumit index.
     * Aceasta este starea persistentă a cheii.
     * @param keyIndex Indexul cheii (0, 1, 2)
     * @param value Valoarea numerică a cheii
     */
    public void setCollectedKeyValue(int keyIndex, int value) {
        if (keyIndex >= 0 && keyIndex < 3) {
            collectedKeyValues.set(keyIndex, value);
            System.out.println("RefLinks: Key " + keyIndex + " collected with value: " + value + ". Current values: " + collectedKeyValues);
        } else {
            System.err.println("RefLinks: Invalid key index for setCollectedKeyValue: " + keyIndex);
        }
    }
    /**
     * Returnează toate valorile cheilor colectate.
     * Utilizat de CombinationState.
     * @return O copie a listei de valori ale cheilor colectate.
     */
    public List<Integer> getCollectedKeyValues() {
        return new ArrayList<>(collectedKeyValues); // Returnează o copie pentru siguranță
    }

    /**
     * Verifică dacă o cheie la un anumit index a fost deja colectată (are o valoare non-default).
     * @param keyIndex Indexul cheii.
     * @return true dacă cheia a fost colectată, false altfel.
     */
    public boolean isKeyCollected(int keyIndex) {
        if (keyIndex >= 0 && keyIndex < 3) {
            return collectedKeyValues.get(keyIndex) != -1;
        }
        return false;
    }
    /**
     * Resetează toate valorile cheilor colectate la starea inițială (-1),
     * util pentru un "Nou Joc" complet.
     */
    public void resetAllCollectedKeys() {
        for (int i = 0; i < 3; i++) {
            collectedKeyValues.set(i, -1);
        }
        System.out.println("RefLinks: All collected key values reset to -1.");
    }

    public HoriaNPC getHoriaNPC() {
        return horia;
    }

    public void SetHoriaNPC(HoriaNPC horia) {
        this.horia = horia;
    }

    public OldWomanNPC getOldWomanNPC() {
        return baba;
    }

    public void SetOldWomanNPC(OldWomanNPC baba) {
        this.baba = baba;
    }

}