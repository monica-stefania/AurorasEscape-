package PaooGame.GameWindow;

import PaooGame.Items.Hero;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;

public class Camera {
    private float xOffset;
    private float yOffset;
    private RefLinks refLink;

    public Camera(RefLinks refLink, float xOffset, float yOffset) {
        this.refLink = refLink;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }

    public void centerOnEntity(Hero hero) {
        float gameWidth = refLink.GetGame().GetWidth();
        float gameHeight = refLink.GetGame().GetHeight();
        float mapWidth = refLink.GetMapWidth() * Tile.TILE_WIDTH;  // Total width of the map in pixels
        float mapHeight = refLink.GetMapHeight() * Tile.TILE_HEIGHT; // Total height of the map in pixels

        // Centrare pe erou
        xOffset = hero.GetX() - gameWidth / 2 + hero.GetWidth() / 2;
        yOffset = hero.GetY() - gameHeight / 2 + hero.GetHeight() / 2;

        // Blochează camera la marginea hărții
        xOffset = Math.max(0, Math.min(xOffset, mapWidth - gameWidth));
        yOffset = Math.max(0, Math.min(yOffset, mapHeight - gameHeight));
    }

    public float getxOffset() {
        return xOffset;
    }

    public float getyOffset() {
        return yOffset;
    }
}