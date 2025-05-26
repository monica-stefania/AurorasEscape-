package PaooGame.Levels;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.States.MenuState; // Import pentru fallback la meniu
import PaooGame.States.State;
import PaooGame.States.WinState;
import PaooGame.Tiles.TileManager;

import java.awt.*;

/*! \class public class LevelManager
    \brief Gestioneaza incarcarea, actualizarea si desenarea nivelurilor jocului.
 */
public class LevelManager {
    private Level currentLevel;
    private RefLinks refLinks;
    private int currentLevelNumber;

    private static final int maxLevels = 3;

    /*! \fn public LevelManager(RefLinks refLinks, int startingLevel)
        \brief Constructorul de initializare al LevelManager.

        \param refLinks O referinta catre obiectul shortcut.
        \param startingLevel Numarul nivelului cu care managerul ar trebui sa inceapa.
     */
    public LevelManager(RefLinks refLinks, int startingLevel) {
        this.refLinks = refLinks;
        this.currentLevelNumber = startingLevel;
        try {
            loadLevel(startingLevel);
        } catch (Exception e) {
            System.err.println("Eroare la încărcarea nivelului inițial: " + e.getMessage());
            e.printStackTrace();
            State.SetState(new MenuState(refLinks));
        }
    }

    /*! \fn public void loadLevel(int levelNumber)
        \brief Incarca un nivel specificat de numar.
     */
    public void loadLevel(int levelNumber) {
        if (currentLevel != null) {
            currentLevel.cleanUp(); // Curăță resursele nivelului anterior
        }

        // Inițializări legate de Tile-uri și Assets pentru noul nivel
        try {
            Assets.InitLevelTiles(levelNumber);
            TileManager.Init(levelNumber);
        } catch (Exception e) {
            System.err.println("Eroare la inițializarea asset-urilor/tile-urilor pentru nivelul " + levelNumber + ": " + e.getMessage());
            e.printStackTrace();
            // Poți alege să faci un fallback sau să oprești jocul aici
            State.SetState(new MenuState(refLinks)); // Exemplu: revino la meniu
            return;
        }

        // AICI ESTE SCHIMBAREA CHEIE: Utilizăm LevelFactory pentru a crea nivelul
        this.currentLevel = LevelFactory.createLevel(levelNumber, refLinks);

        if (currentLevel == null) {
            System.err.println("Eroare critică: LevelFactory nu a putut crea nivelul " + levelNumber + ". Jocul nu poate continua.");
            State.SetState(new MenuState(refLinks)); // Ex: revino la meniu
            return;
        }
        currentLevelNumber = levelNumber;
    }

    /*! \fn public void update()
        \brief Actualizeaza starea nivelului curent.
     */
    public void Update() {
        try {
        if (currentLevel != null) {
            currentLevel.Update();
            // Verifică dacă nivelul este completat
            if (currentLevel.isCompleted()) {
                goToNextLevel();
            }
        }
        } catch (Exception e) {
            System.err.println("Eroare în timpul actualizării nivelului: " + e.getMessage());
            e.printStackTrace();
            State.SetState(new MenuState(refLinks));
        }
    }

    /*! \fn public void goToNextLevel()
        \brief Tranzitioneaza la urmatorul nivel sau la starea de victorie daca toate nivelurile sunt completate.
     */
    public void goToNextLevel() {
        try {
        if (currentLevelNumber >= maxLevels) {
            State.SetState(new WinState(refLinks));
            return;
        }
        currentLevelNumber++;
        loadLevel(currentLevelNumber); // Apelăm loadLevel fără resetPosition

        // După ce noul nivel este încărcat, acum putem repoziționa eroul și centra camera.
        // Asigură-te că GetHero() nu este null.
        if (refLinks.GetHero() != null) {
            Point startPos = currentLevel.getHeroStartPosition();
            refLinks.GetHero().SetX((float) startPos.x);
            refLinks.GetHero().SetY((float) startPos.y);
            refLinks.GetCamera().centerOnEntity(refLinks.GetHero());
            // Inițializări post-încărcare specifice nivelului (NPC-uri, observatori)
            currentLevel.postLoadInitialization();
        }
        } catch (Exception e) {
            System.err.println("Eroare la trecerea la nivelul următor: " + e.getMessage());
            e.printStackTrace();
            State.SetState(new MenuState(refLinks));
        }
    }

    /*! \fn public void draw(Graphics g)
        \brief Deseneaza nivelul curent.

        \param g Contextul grafic.
     */
    public void Draw(Graphics g) {
        if (currentLevel != null) {
            currentLevel.Draw(g);
        }
    }

    /*! \fn public Level getCurrentLevel()
        \brief Returneaza nivelul curent.
     */
    public Level getCurrentLevel() {
        return currentLevel;
    }

    /*! \fn public int getCurrentLevelNumber()
        \brief Returneaza numarul nivelului curent.
     */
    public int getCurrentLevelNumber() {
        return currentLevelNumber;
    }
}