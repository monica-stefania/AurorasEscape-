package PaooGame.Items;

import PaooGame.Enemy.IEnemyObserver;
import PaooGame.Enemy.IObservableEnemy;
import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.Random;

public class AttackNPC extends Character implements IEnemyObserver {
    BufferedImage[][] skelletonAssets;
    private Random random;
    private float moveTimer;
    private float changeDirectionTime;
    private boolean isAlive = true;
    private int health;
    private static final int MAX_HEALTH = 5; // Moare după 5 lovituri
    private long lastHitTime = 0;
    private final int hitCooldown = 1000; //1 secunda
    private boolean isAttacking = false;
    private BufferedImage[][] skelletonAttack;
    private int attackAnimationIndex = 0;
    private float attackTimer = 0;
    private float attackAnimationSpeed = 0.6f;


    public AttackNPC(RefLinks refLink, float x, float y) {
        super(refLink, x, y, Character.DEFAULT_CREATURE_WIDTH, Character.DEFAULT_CREATURE_HEIGHT);

        health = MAX_HEALTH;
        speed = 1.0f;
        random = new Random();
        moveTimer = 0;
        changeDirectionTime = 4.0f; // schimba directia la fiecare 2 secunde

        normalBounds.x = 8;
        normalBounds.y = 2;
        normalBounds.width = 38;
        normalBounds.height = 42;
        bounds = normalBounds;

        skelletonAssets = new BufferedImage[4][4];
        skelletonAssets[0] = new BufferedImage[]{Assets.skelletonFront1, Assets.skelletonFront2, Assets.skelletonFront3, Assets.skelletonFront4};
        skelletonAssets[1] = new BufferedImage[]{Assets.skelletonLeft1, Assets.skelletonLeft2, Assets.skelletonLeft3, Assets.skelletonLeft4};
        skelletonAssets[2] = new BufferedImage[]{Assets.skelletonRight1, Assets.skelletonRight2, Assets.skelletonRight3, Assets.skelletonRight4};
        skelletonAssets[3] = new BufferedImage[]{Assets.skelletonBack1, Assets.skelletonBack2, Assets.skelletonBack3, Assets.skelletonBack4};

        skelletonAttack = new BufferedImage[4][4];
        skelletonAttack[0] = new BufferedImage[]{Assets.skelletonAttackFront1, Assets.skelletonAttackFront2, Assets.skelletonAttackFront3, Assets.skelletonAttackFront4};
        skelletonAttack[1] = new BufferedImage[]{Assets.skelletonAttackLeft1, Assets.skelletonAttackLeft2, Assets.skelletonAttackLeft3, Assets.skelletonAttackLeft4};
        skelletonAttack[2] = new BufferedImage[]{Assets.skelletonAttackRight1, Assets.skelletonAttackRight2, Assets.skelletonAttackRight3, Assets.skelletonAttackRight4};
        skelletonAttack[3] = new BufferedImage[]{Assets.skelletonAttackBack1, Assets.skelletonAttackBack2, Assets.skelletonAttackBack3, Assets.skelletonAttackBack4};

        initAnimations(skelletonAssets);
        initAttackAnimations(skelletonAttack);
        refLink.GetHero().registerObserver(this);
    }

    @Override
    public void Update(Hero hero) {
        if (!isAlive) return;
        // Dacă eroul atacă, NPC-ul nu poate contraataca
        if (hero.isAttacking()) {
            isAttacking = false;
            return;
        }
        float distance = calculateDistanceToHero(hero);

        if (distance < 40) { // Raza de atac
            isAttacking = true;
            attackTimer += 0.05f;
            if (attackTimer >= attackAnimationSpeed) {
                attackAnimationIndex++;
                if (attackAnimationIndex >= attackAnimations[direction].length) {
                    attackAnimationIndex = 0;
                    // Aplică damage doar la finalul animației de atac
                    long now = System.currentTimeMillis();
                    if (now - lastHitTime >= hitCooldown) {
                        hero.setLife(hero.getLife() - 5);
                        lastHitTime = now;
                    }
                }
                attackTimer = 0;
            }

            // Oprește mișcarea în timpul atacului
            xMove = 0;
            yMove = 0;
        } else {
            isAttacking = false;
            attackAnimationIndex = 0;
            moveTimer += 0.05f;

            if (moveTimer >= changeDirectionTime) {
                setRandomDirection();
                moveTimer = 0;
            }
        }

        updateAnimation(isAttacking);
        Move();
    }

    private float calculateDistanceToHero(Hero hero) {
        float dx = hero.GetX() - x;
        float dy = hero.GetY() - y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public void Update() {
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
        if (isAttacking) {
            g.drawImage(attackAnimations[direction][attackAnimationIndex],
                    (int) (x - refLink.GetCamera().getxOffset()),
                    (int) (y - refLink.GetCamera().getyOffset()), width, height, null);
        } else {
            g.drawImage(animations[direction][attackAnimationIndex],
                    (int) (x - refLink.GetCamera().getxOffset()),
                    (int) (y - refLink.GetCamera().getyOffset()), width, height, null);
        }
        if (isAlive && health < MAX_HEALTH) {
            drawHealthBar(g);
        }
    }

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

        if (!refLink.GetMap().checkCollision(futureBounds) && !checkCollisionWithOtherNPCs(futureBounds)) {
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
        if (health <= 0) {
            isAlive = false;
            refLink.GetHero().removeObserver(this);
        }
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) (x + bounds.x), (int) (y + bounds.y), bounds.width, bounds.height);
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
    private boolean checkCollisionWithOtherNPCs(Rectangle futureBounds) {
        List<AttackNPC> skelletons = refLink.GetSkelletons();
        if (skelletons== null) return false;

        for (AttackNPC npc : skelletons) {
            if (npc != this && npc.getBounds().intersects(futureBounds)) {
                return true;
            }
        }
        OldWomanNPC baba = refLink.getOldWomanNPC();
        if(baba != null && baba.getBounds().intersects(futureBounds)) {
            return true;
        }
        return false;
    }
    public void cleanUp() {
        System.out.println("AttackNPC: cleanUp() called for skelleton at (" + x + ", " + y + ")");
        if (refLink.GetHero() != null) {
            refLink.GetHero().removeObserver(this);
            System.out.println("AttackNPC: Removed self as observer from Hero.");
        }

        this.isAlive = false; // Marchează-l ca ne-viu
        this.isAttacking = false;
        this.xMove = 0; // Oprește mișcarea
        this.yMove = 0;
    }
}
