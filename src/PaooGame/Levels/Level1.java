package PaooGame.Levels;

import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

public class Level1 extends Level{
    public Level1(RefLinks refLinks){
        super(refLinks);
        loadLevel();
    }
    @Override
    public void loadLevel(){
        currentMap = new Map(refLinks, "map1");
    }

    @Override
    public boolean isCompleted() {
        // Verifică dacă jucătorul a atins o poziție specifică (ex: ușa de ieșire)
        return refLinks.GetHero().GetX() >= 29 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 11 * Tile.TILE_HEIGHT; // sau altă condiție
    }
}
