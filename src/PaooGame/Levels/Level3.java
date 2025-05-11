package PaooGame.Levels;

import PaooGame.Items.StaticNPC;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;

public class Level3 extends Level{
    private StaticNPC npc;

    public Level3(RefLinks refLinks){
        super(refLinks);
        loadLevel();
    }
    @Override
    public void loadLevel(){
        currentMap = new Map(refLinks, "map3");
        refLinks.SetMap(currentMap);
        refLinks.SetMapWidth(currentMap.GetWidth());
        refLinks.SetMapHeight(currentMap.GetHeight());
        String[] npcDialogues = {
                "Bine ai venit în nivelul final!",
                "Aici te vei confrunta cu cel mai mare pericol!",
                "Folosește toate abilitățile tale!",
                "Succes, prințeso!"
        };

        this.npc = new StaticNPC(refLinks, (float)2* Tile.TILE_WIDTH, (float)22*Tile.TILE_HEIGHT, npcDialogues);
    }
    @Override
    public boolean isCompleted() {
        // Verifică dacă jucătorul a atins o poziție specifică (ex: ușa de ieșire)
        return refLinks.GetHero().GetX() > 1000; // sau altă condiție
    }
    @Override
    public void update() {
        super.update();
        if (npc != null) {
            npc.Update();
        }
    }

    @Override
    public void draw(Graphics g) {
        super.draw(g);
        if (npc != null) {
            npc.Draw(g);
        }
    }
    @Override
    public Point getHeroStartPosition(){
        return new Point(2*Tile.TILE_WIDTH, 21*Tile.TILE_HEIGHT);
    }
}