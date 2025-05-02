package PaooGame.Levels;

import PaooGame.Maps.Map;
import PaooGame.RefLinks;

public class Level3 extends Level{
    public Level3(RefLinks refLinks){
        super(refLinks);
        loadLevel();
    }
    @Override
    public void loadLevel(){
        currentMap = new Map(refLinks, "map3");
    }
    @Override
    public boolean isCompleted() {
        // Verifică dacă jucătorul a atins o poziție specifică (ex: ușa de ieșire)
        return refLinks.GetHero().GetX() > 1000; // sau altă condiție
    }
}
