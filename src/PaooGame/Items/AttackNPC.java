package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class AttackNPC extends Character {
    private Random random;
    private float moveTimer;
    private float changeDirectionTime;
    private boolean isAlive = true;

    public AttackNPC(RefLinks refLink, float x, float y) {
        super(refLink, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);

        speed = 1.0f;
        random = new Random();
        moveTimer = 0;
        changeDirectionTime = 4.0f; // schimba directia la fiecare 2 secunde


        normalBounds.x = 8;
        normalBounds.y =  16;
        normalBounds.width  = 32;
        normalBounds.height = 32;

        BufferedImage[][] skelletonAssets = new BufferedImage[4][4];
        skelletonAssets[0] = new BufferedImage[]{Assets.skelletonFront1, Assets.skelletonFront2, Assets.skelletonFront3, Assets.skelletonFront4};
        skelletonAssets[1] = new BufferedImage[]{Assets.skelletonLeft1, Assets.skelletonLeft2, Assets.skelletonLeft3, Assets.skelletonLeft4};
        skelletonAssets[2] = new BufferedImage[]{Assets.skelletonRight1, Assets.skelletonRight2, Assets.skelletonRight3, Assets.skelletonRight4};
        skelletonAssets[3] = new BufferedImage[]{Assets.skelletonBack1, Assets.skelletonBack2, Assets.skelletonBack3, Assets.skelletonBack4};

        initAnimations(skelletonAssets);
    }

    @Override
    public void Update() {
        moveTimer += 0.05f;

        if (moveTimer >= changeDirectionTime) {
            setRandomDirection();
            moveTimer = 0;
        }

        updateAnimation();
        Move();
    }

    private void setRandomDirection() {
        // Setează mișcarea pe X la 0 și generează doar valori aleatoare pentru Y
        xMove = 0;
        yMove = (random.nextFloat() * 2 - 1) * speed; // valori între -1 și 1

        if (yMove < 0) direction = 3;  // Up
        else if (yMove > 0) direction = 0;  // Down

        if (yMove != 0)
            updateAnimation();
        else
            animationIndex = 0;
    }

    @Override
    public void Draw(Graphics g) {
        g.drawImage(animations[direction][animationIndex], (int) (x - refLink.GetCamera().getxOffset()), (int) (y - refLink.GetCamera().getyOffset()), width, height, null);
    }

//    private boolean checkTileCollision(float xOffset, float yOffset)
//    {
//        //verificam coliziunile cu tileurile solide
//        int nextX = (int) (x + xOffset + bounds.x) / Tile.TILE_WIDTH;
//        int nextY = (int) (y + yOffset + bounds.y) / Tile.TILE_HEIGHT;
//
//        // verifica daca tileul urmator este solid
//        Tile nextTile = refLink.GetMap().GetBaseTile(nextX, nextY);
//        return nextTile != null && nextTile.IsSolid();
//    }

    @Override
    public void Move() {

        float newX = x; // X rămâne neschimbat
        float newY = y + yMove;

        Rectangle futureBounds = new Rectangle(
                (int) (newX + bounds.x),
                (int) (newY + bounds.y),
                bounds.width,
                bounds.height
        );

        // Blochează mișcarea dacă iese din hartă
        if (newY < 0) newY = 0;
        if (newY + height > refLink.GetMap().GetHeight() * Tile.TILE_HEIGHT)
            newY = refLink.GetMap().GetHeight() * Tile.TILE_HEIGHT - height;

        if (!refLink.GetMap().checkCollision(futureBounds)) {
            x = newX;
            y = newY;
        } else {
            // Coliziune -> schimbă direcția
            setRandomDirection();
            moveTimer = 0; // resetăm timerul ca să nu se blocheze
        }
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void takeDamage() {
        isAlive = false;
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle((int)(x + bounds.x), (int)(y + bounds.y), bounds.width, bounds.height);
    }

}
