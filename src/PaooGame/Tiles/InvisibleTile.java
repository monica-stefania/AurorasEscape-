package PaooGame.Tiles;

import java.awt.*;

public class InvisibleTile extends Tile{
    public InvisibleTile(int id){
        super(null, id);
    }
    @Override
    public void Draw(Graphics g, int x, int y) {
        // Nu desenăm nimic
    }

    @Override
    public boolean IsSolid() {
        return false;
    }
}
