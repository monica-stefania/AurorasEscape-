package PaooGame.Items;

import PaooGame.Enemy.IEnemyObserver;
import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;
import java.util.List;

public class SoldierNPC extends Character implements IEnemyObserver {
    private Random random;
    private float moveTimer;
    private float changeDirectionTime;

    private boolean isChasing = false;
    private float chaseTimer = 0.0f;
    private float maxChaseTime = 5.0f; // urmărire timp de 5 secunde

    private long lastHitTime = 0;
    private final int hitCooldown = 1000;

    public SoldierNPC(RefLinks refLink, float x, float y) {
        super(refLink, x, y, Character.DEFAULT_CREATURE_WIDTH, Character.DEFAULT_CREATURE_HEIGHT);

        speed = 1.0f;
        random = new Random();
        moveTimer = 0;
        changeDirectionTime = 2.0f; // schimba directia la fiecare 2 secunde

        normalBounds.x = 10;
        normalBounds.y = 10;
        normalBounds.width = 32;
        normalBounds.height = 34;
        bounds = normalBounds;
        //setRandomDirection();

        BufferedImage[][] soldierAssets = new BufferedImage[4][4];
        soldierAssets[0] = new BufferedImage[]{Assets.soldierFront1, Assets.soldierFront2, Assets.soldierFront3, Assets.soldierFront4};
        soldierAssets[1] = new BufferedImage[]{Assets.soldierLeft1, Assets.soldierLeft2, Assets.soldierLeft3, Assets.soldierLeft4};
        soldierAssets[2] = new BufferedImage[]{Assets.soldierRight1, Assets.soldierRight2, Assets.soldierRight3, Assets.soldierRight4};
        soldierAssets[3] = new BufferedImage[]{Assets.soldierBack1, Assets.soldierBack2, Assets.soldierBack3, Assets.soldierBack4};

        initAnimations(soldierAssets);
        refLink.GetHero().registerObserver(this);
    }

    @Override
    public void Update(Hero hero) {
        float distance = calculateDistanceToHero(hero);
        if (distance < 48) { // Raza de atac (ajustează dacă e necesar)
            long now = System.currentTimeMillis();
            if (now - lastHitTime >= hitCooldown) {
                hero.setLife(hero.getLife() - 20); // Aplică daune eroului
                System.out.println("Soldatul a atins eroul! Viață rămasă: " + hero.getLife());
                lastHitTime = now;
            }
            //startChasing(); // Continuă urmărirea chiar dacă atacă
            //chaseHero();
        }
        else if (distance < 100) {
            long now = System.currentTimeMillis();
            if (now - lastHitTime >= hitCooldown) {
                hero.setLife(hero.getLife() - 10); // Aplică daune eroului
                System.out.println("Soldatul a atins eroul! Viață rămasă: " + hero.getLife());
                lastHitTime = now;
            }
            startChasing();
            chaseHero();
        } else {
            isChasing = false;
        }
    }

    private float calculateDistanceToHero(Hero hero) {
        float dx = hero.GetX() - x;
        float dy = hero.GetY() - y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public void Update() {
        if (!isChasing) {
            moveTimer += 0.05f;
            if (moveTimer >= changeDirectionTime) {
                setRandomDirection();
                moveTimer = 0;
            }
        } else {
            chaseTimer += 0.05f;
            chaseHero();
            if (chaseTimer >= maxChaseTime) {
                isChasing = false;
                moveTimer = changeDirectionTime;
            }
        }
        updateAnimation(false);
        Move();
    }

    private void setRandomDirection() {
        // genereaza directii aleatoare intre -1 si 1
        xMove = (random.nextFloat() * 2 - 1) * speed;
        yMove = (random.nextFloat() * 2 - 1) * speed;

        // Actualizează direcția pentru animații
        if (xMove < 0) direction = 1;      // Left
        else if (xMove > 0) direction = 2;  // Right
        else if (yMove < 0) direction = 3;  // Up
        else if (yMove > 0) direction = 0;  // Down

    }

    @Override
    public void Draw(Graphics g) {
        g.drawImage(animations[direction][animationIndex], (int) (x - refLink.GetCamera().getxOffset()), (int) (y - refLink.GetCamera().getyOffset()), width, height, null);

        // Desenează bounds-ul pentru debug
        g.setColor(Color.RED);
        g.drawRect(
                (int)(x + bounds.x - refLink.GetCamera().getxOffset()),
                (int)(y + bounds.y - refLink.GetCamera().getyOffset()),
                bounds.width,
                bounds.height
        );

        // Afișează direcția curentă
        g.setColor(Color.WHITE);
        g.drawString("Dir: " + direction,
                (int)(x - refLink.GetCamera().getxOffset()),
                (int)(y - refLink.GetCamera().getyOffset() - 10));
    }


   @Override
    public Rectangle getBounds() {
        return new Rectangle((int) x + bounds.x, (int) y + bounds.y, bounds.width, bounds.height);
    }

    @Override
    public void Move() {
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

        Rectangle heroBounds = refLink.GetHero().getBounds();
        boolean collidesWithHero = futureBounds.intersects(heroBounds);

        // Dacă nu există coliziune, aplică mișcarea
        if (!refLink.GetMap().checkCollision(futureBounds) &&
                !checkCollisionWithOtherNPCs(futureBounds)) {
            x = newX;
            y = newY;
        } else if (collidesWithHero) {
            // Dacă se ciocnește DOAR cu eroul, continuă urmărirea
            x = newX;
            y = newY;
        } else {
            setRandomDirection();
            moveTimer = 0;
        }
/*
        System.out.println("Soldat x=" + x + ", y=" + y + ", se poate mișca: " + !refLink.GetMap().checkCollision(futureBounds));
        System.out.println("Future bounds: " + futureBounds);
        System.out.println("Tile collision: " + refLink.GetMap().checkCollision(futureBounds));
        System.out.println("NPC collision: " + checkCollisionWithOtherNPCs(futureBounds));


 */
    }

    private boolean checkCollisionWithOtherNPCs(Rectangle futureBounds) {
        List<SoldierNPC> soldiers = refLink.GetSoldiers();
        if (soldiers == null) return false;

        for (SoldierNPC npc : soldiers) {
            if (npc != this && npc.getBounds().intersects(futureBounds)) {
                return true;
            }
        }
        return false;
    }

    public void startChasing() {
        isChasing = true;
        chaseTimer = 0;
    }
    private void chaseHero() {
        float heroX = refLink.GetHero().GetX();
        float heroY = refLink.GetHero().GetY();

        float dx = heroX - x;
        float dy = heroY - y;

        float length = (float)Math.sqrt(dx * dx + dy * dy);

        if (length != 0) {
            xMove = (dx / length) * speed;
            yMove = (dy / length) * speed;
        }

        // Actualizează direcția pentru animații
        if (Math.abs(dx) > Math.abs(dy)) {
            direction = (xMove < 0) ? 1 : 2; // stânga/dreapta
        } else {
            direction = (yMove < 0) ? 3 : 0; // sus/jos
        }
    }
    public void cleanUp() {
        if (refLink.GetHero() != null) {
            refLink.GetHero().removeObserver(this);
        }
        this.isChasing = false;
        this.xMove = 0; // Oprește mișcarea
        this.yMove = 0;
    }

}
