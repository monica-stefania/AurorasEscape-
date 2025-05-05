package PaooGame.Levels;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.Tiles.TileManager;

import java.awt.*;

public class LevelManager {
    private Level currentLevel;
    private RefLinks refLinks;
    private int currentLevelNumber;

    private static final int maxLevels = 3;
    public LevelManager(RefLinks refLinks){
        this.refLinks = refLinks;
        this.currentLevelNumber = 1;
        loadLevel(currentLevelNumber);
    }
    public void loadLevel(int levelNumber){
        switch (levelNumber){
            case 1:
                currentLevel = new Level1(refLinks);
                break;
            case 2:
                currentLevel = new Level2(refLinks);
                break;
            case 3:
                currentLevel = new Level3(refLinks);
                break;
            default:
                throw new IllegalArgumentException("Nivel invalid: " + levelNumber);
        }
        Assets.Init(levelNumber);
        TileManager.Init();
        currentLevelNumber = levelNumber;
        // Actualizează dimensiunile hărții în RefLinks
        refLinks.SetMapWidth(currentLevel.GetWidth());
        refLinks.SetMapHeight(currentLevel.GetHeight());

        // Centrare camera doar dacă avem erou
        if (refLinks.GetHero() != null) {
            refLinks.GetCamera().centerOnEntity(refLinks.GetHero());
        }

    }
    public void update() {
        currentLevel.update();

        //verific daca nivelul este completat
        if(currentLevel.isCompleted()){
            goToNextLevel();
        }
    }
    public void goToNextLevel(){
        if(currentLevelNumber >= maxLevels)
        {
            System.out.println("Joc completat");
            return;
        }
        currentLevelNumber++;
        loadLevel(currentLevelNumber);
        // Opțional: Resetează poziția jucătorului pentru noul nivel
        refLinks.GetHero().SetX(0);
        refLinks.GetHero().SetY(0);
    }
    public void draw(Graphics g) {
        currentLevel.draw(g);
    }
    public Level getCurrentLevel() {
        return currentLevel;
    }
    public int getCurrentLevelNumber(){
        return currentLevelNumber;
    }
}