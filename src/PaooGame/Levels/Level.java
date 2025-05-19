package PaooGame.Levels;

import PaooGame.Effects.FloatingText;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;

import java.awt.*;


public abstract class Level {
    public Map currentMap;
    public RefLinks refLinks;

    public Level(RefLinks refLinks){
        this.refLinks = refLinks;
    }
    public abstract void loadLevel();
    public abstract Point getHeroStartPosition();
    public Map getCurrentMap(){
        return currentMap;
    }
    public void update(){
        currentMap.Update();
    }
    public void draw(Graphics g) {
        currentMap.Draw(g);
    }
    public abstract boolean isCompleted();
    public abstract void cleanUp();

    public int GetWidth(){
        return currentMap.GetWidth();
    }
    public int GetHeight(){
        return currentMap.GetHeight();
    }

}