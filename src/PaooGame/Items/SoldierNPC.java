package PaooGame.Items;

import PaooGame.Enemy.IEnemyObserver;
import PaooGame.Graphics.Assets;
import PaooGame.Levels.Level1;
import PaooGame.Levels.Level3;
import PaooGame.Levels.LevelManager;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;


import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;
import java.util.List;

/**
 * Reprezintă un NPC de tip soldat care patrulează aleator și urmărește eroul când este detectat.
 * Implementare a pattern-ului Observer pentru a primi update-uri de la erou.
 */
public class SoldierNPC extends Character implements IEnemyObserver {
    private Random random; /* Generator de numere aleatoare pentru direcții. */
    private float moveTimer;     /* Timer pentru controlul schimbării direcției. */
    private float changeDirectionTime; /* Timpul după care se schimbă direcția aleator. */
    private boolean isChasing = false; /* Indică dacă soldatul urmărește eroul. */
    private float chaseTimer = 0.0f; /* Indică timpul de urmărire */
    private float maxChaseTime = 7.0f; /* urmărire timp de 5 secunde */
    private long lastHitTime = 0; /* Timpul ultimei lovituri aplicate eroului. */
    private final int hitCooldown = 1000; /* Asteptarea dintre două atacuri (în milisecunde). */
    private float directionChangeCooldown = 0;
    private final float minDirectionChangeInterval = 0.5f; // 0.5 secunde între schimbări

    /**
     * Constructorul clasei SoldierNPC.
     *
     * @param refLink Referință către obiectul global RefLinks
     * @param x       Coordonata X inițială
     * @param y       Coordonata Y inițială
     */
    public SoldierNPC(RefLinks refLink, float x, float y) {
        super(refLink, x, y, Character.DEFAULT_CREATURE_WIDTH, Character.DEFAULT_CREATURE_HEIGHT);

        speed = 1.0f;
        random = new Random();
        moveTimer = 0;
        changeDirectionTime = 2.0f;

        normalBounds.x = 8;
        normalBounds.y = 2;
        normalBounds.width = 38;
        normalBounds.height = 42;
        bounds = normalBounds;

        BufferedImage[][] soldierAssets = new BufferedImage[4][4];
        soldierAssets[0] = new BufferedImage[]{Assets.soldierFront1, Assets.soldierFront2, Assets.soldierFront3, Assets.soldierFront4};
        soldierAssets[1] = new BufferedImage[]{Assets.soldierLeft1, Assets.soldierLeft2, Assets.soldierLeft3, Assets.soldierLeft4};
        soldierAssets[2] = new BufferedImage[]{Assets.soldierRight1, Assets.soldierRight2, Assets.soldierRight3, Assets.soldierRight4};
        soldierAssets[3] = new BufferedImage[]{Assets.soldierBack1, Assets.soldierBack2, Assets.soldierBack3, Assets.soldierBack4};

        initAnimations(soldierAssets);
        //refLink.GetHero().registerObserver(this);
    }

    /**
     * Actualizează comportamentul soldatului în funcție de distanța față de erou.
     *
     * @param hero Referința către eroul principal
     */
    @Override
    public void Update(Hero hero) {
        float distance = calculateDistanceToHero(hero);
        long now = System.currentTimeMillis();

        // Atacuri în funcție de distanță
        if (distance < 48) {
            if (now - lastHitTime >= hitCooldown) {
                hero.setLife(hero.getLife() - 15);
                lastHitTime = now;
            }
            startChasing(); // continuă să urmărești dacă e aproape
        } else if (distance < 100) {
            if (now - lastHitTime >= hitCooldown) {
                hero.setLife(hero.getLife() - 5);
                lastHitTime = now;
            }
            startChasing();
        } else {
            isChasing = false;
        }

        // Comportament de mișcare
        if (!isChasing) {
            moveTimer += 0.05f;
            if (moveTimer >= changeDirectionTime) {
                if (refLink.GetLevelManager().getCurrentLevel() instanceof Level1) {
                    setOXDirection();
                } else {
                    setRandomDirection();
                }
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

    /**
     * Calculează distanța dintre soldat și erou.
     *
     * @param hero Referința către erou
     * @return Distanța în pixeli
     */
    private float calculateDistanceToHero(Hero hero) {
        float dx = hero.GetX() - x;
        float dy = hero.GetY() - y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Actualizează comportamentul NPC-ului în funcție de poziția și starea eroului.
     */
    @Override
    public void Update() {

    }

    /**
     * Alege o direcție aleatorie pentru patrulare.
     */
    private void setRandomDirection() {
        xMove = (random.nextFloat() * 2 - 1) * speed;
        yMove = (random.nextFloat() * 2 - 1) * speed;

        if (xMove < 0) direction = 1;
        else if (xMove > 0) direction = 2;
        else if (yMove < 0) direction = 3;
        else if (yMove > 0) direction = 0;
    }

    private void setOXDirection() {
        // Setează mișcarea pe X
        yMove = 0;
        xMove = (random.nextFloat() * 2 - 1) * speed *2; // valori între -1 și 1

        if (xMove < 0) direction = 1;  // left
        else if (xMove > 0) direction = 2;  // right
    }

    /**
     * Desenează soldatul pe ecran.
     *
     * @param g Obiectul Graphics pentru desen
     */
    @Override
    public void Draw(Graphics g) {
        g.drawImage(animations[direction][animationIndex],
                (int) (x - refLink.GetCamera().getxOffset()),
                (int) (y - refLink.GetCamera().getyOffset()),
                width, height, null);

    }

    /**
     * Returnează limita de coliziune a soldatului.
     *
     * @return Obiect Rectangle care reprezintă zona de coliziune
     */
    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) x + bounds.x, (int) y + bounds.y, bounds.width, bounds.height);
    }

    /**
     * Mută soldatul, verificând coliziunile.
     */
    @Override
    public void Move() {
        float newX = x + xMove;
        float newY = y + yMove;

        Rectangle futureBounds = new Rectangle(
                (int) (newX + bounds.x),
                (int) (newY + bounds.y),
                bounds.width,
                bounds.height
        );

        Rectangle heroBounds = refLink.GetHero().getBounds();
        boolean collidesWithHero = futureBounds.intersects(heroBounds);

        if (!refLink.GetMap().checkCollision(futureBounds) &&
                !checkCollisionWithOtherNPCs(futureBounds) && !collidesWithHero) {
            x = newX;
            y = newY;
            directionChangeCooldown = 0; // Reset cooldown dacă se poate mișca
        } else {
            // Actualizăm cooldown-ul
            directionChangeCooldown += 0.05f;

            // Schimbăm direcția doar dacă a trecut suficient timp
            if (directionChangeCooldown >= minDirectionChangeInterval) {
                if (refLink.GetLevelManager().getCurrentLevel() instanceof Level1) {
                    setOXDirection();
                } else {
                    setRandomDirection();
                }
                directionChangeCooldown = 0;
                moveTimer = 0;
            }
        }
    }

    /**
     * Verifică dacă există coliziuni cu alți soldați NPC.
     *
     * @param futureBounds Limita propusă de coliziune
     * @return true dacă există coliziune, false altfel
     */
    private boolean checkCollisionWithOtherNPCs(Rectangle futureBounds) {
        List<SoldierNPC> soldiers = refLink.GetSoldiers();
        if (soldiers == null) return false;

        for (SoldierNPC npc : soldiers) {
            if (npc != this && npc.getBounds().intersects(futureBounds)) {
                return true;
            }
        }
        Lock lock = refLink.GetLock();
        if (lock != null && lock.getBounds().intersects(futureBounds)) {
            return true;
        }
        return false;
    }

    /**
     * Inițiază urmărirea eroului.
     */
    public void startChasing() {
        isChasing = true;
        chaseTimer = 0;
    }

    /**
     * Mișcă soldatul în direcția eroului.
     */
    private void chaseHero() {
        float heroX = refLink.GetHero().GetX();
        float heroY = refLink.GetHero().GetY();

        float dx = heroX - x;
        float dy = heroY - y;

        float length = (float) Math.sqrt(dx * dx + dy * dy);

        if (length != 0) {
            xMove = (dx / length) * speed;
            yMove = (dy / length) * speed;
        }

        if (Math.abs(dx) > Math.abs(dy)) {
            direction = (xMove < 0) ? 1 : 2;
        } else {
            direction = (yMove < 0) ? 3 : 0;
        }
    }

    /**
     * Oprește soldatul și elimină legătura cu eroul.
     */
    public void cleanUp() {
        if (refLink.GetHero() != null) {
            refLink.GetHero().removeObserver(this);
        }
        this.isChasing = false;
        this.xMove = 0;
        this.yMove = 0;
    }
}