package PaooGame.Levels;

import PaooGame.Maps.Map;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;
import PaooGame.Items.SoldierNPC;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Level2 extends Level {
    private List<SoldierNPC> soldiers;
    private Random random;

    public Level2(RefLinks refLinks) {
        super(refLinks);
        soldiers = new ArrayList<>();
        random = new Random();
        loadLevel();
        spawnSoldiers();
    }

    @Override
    public void loadLevel() {
        currentMap = new Map(refLinks, "map2");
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
    public void update() {
        super.update();
        for (SoldierNPC soldier : soldiers)
            soldier.Update();
    }

    @Override
    public void draw(Graphics g) {
        super.draw(g);
        for (SoldierNPC soldier : soldiers)
            soldier.Draw(g);
    }

    @Override
    public Point getHeroStartPosition() {
        return new Point(6 * Tile.TILE_WIDTH, 5 * Tile.TILE_HEIGHT);
    }

    private void spawnSoldiers() {
        for (int i = 0; i < 100; i++) {
            float x = random.nextInt(refLinks.GetMap().GetWidth() * Tile.TILE_WIDTH);
            float y = random.nextInt(refLinks.GetMap().GetHeight() * Tile.TILE_HEIGHT);

            Rectangle bounds = new Rectangle(
                    (int)(x+10),
                    (int)(y+16),
                    28,
                    30
            );

            if(!refLinks.GetMap().checkCollision(bounds))
                soldiers.add(new SoldierNPC(refLinks, x, y));
        }
    }

    @Override
    public void cleanUp() {
        soldiers.clear();
    }
}