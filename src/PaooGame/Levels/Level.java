package PaooGame.Levels;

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
    public void Update(){
        if (currentMap != null) { // Adaugă o verificare null aici pentru siguranță
            currentMap.Update();
        }
    }
    public void Draw(Graphics g) {
        if (currentMap != null) { // Adaugă o verificare null aici pentru siguranță
            currentMap.Draw(g);
        }
    }
    public abstract boolean isCompleted();
    public abstract void cleanUp();

    public int GetWidth(){
        return currentMap != null ? currentMap.GetWidth() : 0; // Verificare null
    }
    public int GetHeight(){
        return currentMap != null ? currentMap.GetHeight() : 0; // Verificare null
    }

    // Aceasta metodă este apelată de PlayState după ce eroul este creat și setat în RefLinks
    // pentru a inițializa elemente specifice nivelului (ex: NPC-uri, observatori).
    public void postLoadInitialization() {
        System.out.println("Default postLoadInitialization() called for " + this.getClass().getSimpleName());
        // Subclasele (Level1, Level2 etc.) vor suprascrie această metodă pentru a adăuga logica specifică.
    }
}