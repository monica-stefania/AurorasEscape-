package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class SoldierNPC extends Character{
    private Random random;
    private float moveTimer;
    private float changeDirectionTime;

    public SoldierNPC(RefLinks refLink, float x, float y)
    {
        super(refLink,x,y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);

        speed = 1.0f;
        random = new Random();
        moveTimer = 0;
        changeDirectionTime = 4.0f; // schimba directia la fiecare 2 secunde


        normalBounds.x = 10;
        normalBounds.y = 16;
        normalBounds.width = 28;
        normalBounds.height = 30;
        setRandomDirection();

        BufferedImage[][] soldierAssets = new BufferedImage[4][4];
        soldierAssets[0] = new BufferedImage[]{Assets.soldierFront1, Assets.soldierFront2, Assets.soldierFront3, Assets.soldierFront4};
        soldierAssets[1] = new BufferedImage[]{Assets.soldierLeft1, Assets.soldierLeft2, Assets.soldierLeft3, Assets.soldierLeft4};
        soldierAssets[2] = new BufferedImage[]{Assets.soldierRight1, Assets.soldierRight2, Assets.soldierRight3, Assets.soldierRight4};
        soldierAssets[3] = new BufferedImage[]{Assets.soldierBack1, Assets.soldierBack2, Assets.soldierBack3, Assets.soldierBack4};

        initAnimations(soldierAssets);
    }

    @Override
    public void Update(){
        moveTimer +=0.05f;

        if(moveTimer >=changeDirectionTime)
        {
            setRandomDirection();
            moveTimer = 0;
        }

        updateAnimation();
        Move();
    }

    private void setRandomDirection(){
        // genereaza directii aleatoare intre -1 si 1
        xMove = (random.nextFloat() * 2 - 1) * speed;
        yMove = (random.nextFloat() * 2 - 1) * speed;

        // Actualizează direcția pentru animații
        if (xMove < 0) direction = 1;      // Left
        else if (xMove > 0) direction = 2;  // Right
        else if (yMove < 0) direction = 3;  // Up
        else if (yMove > 0) direction = 0;  // Down

        if(xMove != 0 || yMove != 0)
            updateAnimation();
        else
            animationIndex = 0;
    }

    @Override
    public void Draw(Graphics g){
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
    public void Move()
    {
        // Propune noile poziții
        float newX = x + xMove;
        float newY = y + yMove;

        // Creează un "bounding box" pentru a verifica coliziunea la poziția propusă
        Rectangle futureBounds = new Rectangle(
                (int) (newX + bounds.x),
                (int) (newY + bounds.y),
                bounds.width,
                bounds.height
        );

        // Dacă nu există coliziune, aplică mișcarea
        if (!refLink.GetMap().checkCollision(futureBounds)) {
            x = newX;
            y = newY;
        } else {
            // Coliziune -> schimbă direcția
            setRandomDirection();
            moveTimer = 0; // resetăm timerul ca să nu se blocheze
        }
    }

}
