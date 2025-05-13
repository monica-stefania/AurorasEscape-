package PaooGame.GameWindow;

import PaooGame.Items.Hero;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
/**
 * Clasa {@code} Camera gestionează offsetul (deplasarea) camerei față de harta jocului,
 * permițând urmărirea jucătorului (eroului) pe ecran și limitarea vederii la dimensiunile hărții.
 */
public class Camera {
    private float xOffset;
    private float yOffset;
    private RefLinks refLink;
    /**
     * Constructorul clasei {@code}Camera
     *
     * @param refLink Referință la obiectul global RefLinks.
     * @param xOffset Poziția inițială pe axa X.
     * @param yOffset Poziția inițială pe axa Y.
     */
    public Camera(RefLinks refLink, float xOffset, float yOffset) {
        this.refLink = refLink;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }
    /**
     * Centrează camera pe entitatea jucătorului (Hero), păstrând eroul în centrul ecranului
     * și asigurându-se că nu se iese din limitele hărții.
     *
     * @param hero Instanța jucătorului asupra căruia se centrează camera.
     */
    public void centerOnEntity(Hero hero) {
        float gameWidth = refLink.GetGame().GetWidth();
        float gameHeight = refLink.GetGame().GetHeight();
        float mapWidth = refLink.GetMapWidth() * Tile.TILE_WIDTH;  // Lățimea totală a hărții în pixelI
        float mapHeight = refLink.GetMapHeight() * Tile.TILE_HEIGHT;// Înălțimea totală a hărții în pixeli

        // Poziționează camera astfel încât jucătorul să fie centrat
        xOffset = hero.GetX() - gameWidth / 2 + hero.GetWidth() / 2;
        yOffset = hero.GetY() - gameHeight / 2 + hero.GetHeight() / 2;

        // Blochează camera la marginea hărții
        xOffset = Math.max(0, Math.min(xOffset, mapWidth - gameWidth));
        yOffset = Math.max(0, Math.min(yOffset, mapHeight - gameHeight));
    }
    /**
     * Returnează deplasarea curentă pe axa X a camerei.
     *@return Offset-ul pe axa X.
     */
    public float getxOffset() {
        return xOffset;
    }
    /**
     * Returnează deplasarea curentă pe axa Y a camerei.
     *
     * @return Offset-ul pe axa Y.
     */
    public float getyOffset() {
        return yOffset;
    }
}