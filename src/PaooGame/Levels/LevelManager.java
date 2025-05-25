package PaooGame.Levels;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.States.MenuState;
import PaooGame.States.State;
import PaooGame.States.WinState;
import PaooGame.Tiles.TileManager;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LevelManager {
    private Level currentLevel;
    private RefLinks refLinks;
    private int currentLevelNumber;

    private static final int maxLevels = 3;

    public LevelManager(RefLinks refLinks, int startingLevel , boolean resetPosition){
        this.refLinks = refLinks;
        this.currentLevelNumber = startingLevel;
        loadLevel(startingLevel, resetPosition);
    }


    public void loadLevel(int levelNumber, boolean resetPosition){
        System.out.println("=== loadLevel() apelat în LevelManager ===");
        if (currentLevel != null)
            currentLevel.cleanUp(); // Curăță resursele nivelului anterior
        if(refLinks.GetHero() != null)
            refLinks.GetHero().clearObservers();
        Assets.InitLevelTiles(levelNumber);
        TileManager.Init(levelNumber);

        switch (levelNumber){
            case 1:
                currentLevel = new Level1(refLinks);
                //((Level1) currentLevel).resetKeys();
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


        currentLevelNumber = levelNumber;

        // Centrare camera doar daca avem erou
        if (refLinks.GetHero() != null && resetPosition) {
            Point startPos = currentLevel.getHeroStartPosition();
            refLinks.GetHero().SetX(startPos.x);
            refLinks.GetHero().SetY(startPos.y);
            refLinks.GetCamera().centerOnEntity(refLinks.GetHero());
        }
//        System.out.println("Încărcat nivel " + levelNumber +
//                " cu dimensiuni: " +
//                currentLevel.getCurrentMap().GetWidth() + "x" +
//                currentLevel.getCurrentMap().GetHeight());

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
            State.SetState(new WinState(refLinks));
            return;
        }
        currentLevelNumber++;
        loadLevel(currentLevelNumber, true);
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