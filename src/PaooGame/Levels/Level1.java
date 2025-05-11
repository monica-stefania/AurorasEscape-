package PaooGame.Levels;

import PaooGame.Items.SoldierNPC;
import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;
import PaooGame.Items.Key;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Level1 extends Level{
    private List<Key> keys;
    private int collectedKeys;

    public Level1(RefLinks refLinks){
        super(refLinks);
        keys = new ArrayList<>();
        collectedKeys = 0;
        loadLevel();
        spawnKeys();
        System.out.println("Keys spawned: " + keys.size()); // Debug
    }
    @Override
    public void loadLevel(){
        currentMap = new Map(refLinks, "map1");
        refLinks.SetMap(currentMap);
        refLinks.SetMapWidth(currentMap.GetWidth());
        refLinks.SetMapHeight(currentMap.GetHeight());
    }

    @Override
    public boolean isCompleted() {
        // Verifică dacă jucătorul a atins o poziție specifică (ex: ușa de ieșire)
        return refLinks.GetHero().GetX() >= 27 * Tile.TILE_WIDTH && refLinks.GetHero().GetY() >= 11 * Tile.TILE_HEIGHT; // sau altă condiție
    }

    @Override
    public Point getHeroStartPosition(){
        return new Point(3* Tile.TILE_WIDTH, 3*Tile.TILE_HEIGHT);
    }

    private void spawnKeys()
    {
        keys.add(new Key(refLinks, 5 * Tile.TILE_WIDTH, 3 * Tile.TILE_HEIGHT));
        keys.add(new Key(refLinks, 15 * Tile.TILE_WIDTH, 8 * Tile.TILE_HEIGHT));
        keys.add(new Key(refLinks, 10 * Tile.TILE_WIDTH, 15 * Tile.TILE_HEIGHT));
    }
    @Override
    public void update() {
        super.update();
        List<Key> keysToRemove = new ArrayList<>();
        for (Key key : keys) {
            key.Update();
            if (key.isCollected()) {
                collectedKeys++;
                keysToRemove.add(key);
            }
        }
        keys.removeAll(keysToRemove);
        // Verifică dacă toate cheile au fost colectate
        if (collectedKeys >= 3) {
        }
    }

    @Override
    public void draw(Graphics g) {
        super.draw(g);
        for(Key key : keys)
            key.Draw(g);

        g.setColor(Color.YELLOW);
        g.setFont(new Font("Times New Roman", Font.BOLD, 20));
        g.drawString("Chei colectate: " + collectedKeys + "/3", 20, 30);
    }

    @Override
    public void cleanUp() {
        keys.clear();
    }

}