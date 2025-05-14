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
    private int health;
    private static final int MAX_HEALTH = 5; // Moare după 5 lovituri

    public AttackNPC(RefLinks refLink, float x, float y) {
        super(refLink, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);

        health = MAX_HEALTH;
        speed = 1.0f;
        random = new Random();
        moveTimer = 0;
        changeDirectionTime = 4.0f; // schimba directia la fiecare 2 secunde


        normalBounds.x = 10;
        normalBounds.y =  16;
        normalBounds.width  = 28;
        normalBounds.height = 30;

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

        updateAnimation(false);
        Move();
    }

    private void setRandomDirection() {
        // Setează mișcarea pe X la 0 și generează doar valori aleatoare pentru Y
        xMove = 0;
        yMove = (random.nextFloat() * 2 - 1) * speed; // valori între -1 și 1

        if (yMove < 0) direction = 3;  // Up
        else if (yMove > 0) direction = 0;  // Down

    }

    @Override
    public void Draw(Graphics g) {
        g.drawImage(animations[direction][animationIndex], (int) (x - refLink.GetCamera().getxOffset()), (int) (y - refLink.GetCamera().getyOffset()), width, height, null);

        if (isAlive && health < MAX_HEALTH) {
            drawHealthBar(g);
        }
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
        health--; // Scade HP-ul cu 1 la fiecare lovitură
        if(health <= 0)
            isAlive = false;
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle((int)(x + bounds.x), (int)(y + bounds.y), bounds.width, bounds.height);
    }

    public int getHealth() {
        return health;
    }

    public void drawHealthBar(Graphics g) {
        int xPos = (int) (x - refLink.GetCamera().getxOffset());
        int yPos = (int) (y - refLink.GetCamera().getyOffset()) - 10;

        int barWidth = 40; // Lățimea barei de HP
        int barHeight = 5;  // Înălțimea barei
        int healthWidth = (int) ((float) health / MAX_HEALTH * barWidth); // Lungimea curentă a HP

        // Desenează fundalul barei (roșu - HP pierdut)
        g.setColor(Color.RED);
        g.fillRect(xPos, yPos, barWidth, barHeight);

        // Desenează HP curent (verde)
        g.setColor(Color.GREEN);
        g.fillRect(xPos, yPos, healthWidth, barHeight);

        // Contur negru pentru claritate
        g.setColor(Color.BLACK);
        g.drawRect(xPos, yPos, barWidth, barHeight);
    }
}
