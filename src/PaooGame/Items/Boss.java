package PaooGame.Items;

import PaooGame.Enemy.IEnemyObserver;
import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.GameWindow.Camera;


import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class Boss extends Character implements IEnemyObserver {
    private int health;
    private boolean isActive = false;
    private boolean isChasing = false;
    private float chaseTimer = 0.0f;
    private long lastHitTime = 0;
    private final int hitCooldown = 1500; // 1.5 seconds between hits
    private final int attackDamage = 5; // More damage than regular enemies
    private boolean isAttacking = false;
    private Random random;
    private float moveTimer;
    private float changeDirectionTime = 2.0f; // schimbă direcția la fiecare 2 secunde
    private int attackAnimationIndex = 0;
    private float attackAnimationSpeed = 0.6f;
    private float attackTimer = 0;
    private boolean isTakingDamage = false;
    private boolean damageTextShown = false;


    public Boss(RefLinks refLink, float x, float y) {
        ///Apel al constructorului clasei de baza
        super(refLink, x, y, Character.DEFAULT_CREATURE_WIDTH, Character.DEFAULT_CREATURE_HEIGHT);

        this.health = 0;
        this.speed = 1.5f;
        this.random = new Random();
        this.moveTimer = 0;


        ///Stabilieste pozitia relativa si dimensiunea dreptunghiului de coliziune, starea implicita(normala)
        normalBounds.x = 8; // Offset față de marginea stângă a sprite-ului
        normalBounds.y = 16; // Offset față de marginea de sus a sprite-ului
        normalBounds.width = 32;  // Lățime hitbox
        normalBounds.height = 32; // Înălțime hitbox
        bounds = normalBounds;

        ///Stabilieste pozitia relativa si dimensiunea dreptunghiului de coliziune, starea de atac
        attackBounds.x = 10;
        attackBounds.y = 10;
        attackBounds.width = 38;
        attackBounds.height = 38;

        BufferedImage[][] bossAssets = new BufferedImage[4][4];
        bossAssets[0] = new BufferedImage[]{Assets.princeFront1, Assets.princeFront2, Assets.princeFront3, Assets.princeFront4};
        bossAssets[1] = new BufferedImage[]{Assets.princeLeft1, Assets.princeLeft2, Assets.princeLeft3, Assets.princeLeft4};
        bossAssets[2] = new BufferedImage[]{Assets.princeRight1, Assets.princeRight2, Assets.princeRight3, Assets.princeRight4};
        bossAssets[3] = new BufferedImage[]{Assets.princeBack1, Assets.princeBack2, Assets.princeBack3, Assets.princeBack4};

        BufferedImage[][] bossAttackAssets = new BufferedImage[4][4];
        bossAttackAssets[0] = new BufferedImage[]{Assets.princeAttackFront1, Assets.princeAttackFront2, Assets.princeAttackFront3, Assets.princeAttackFront4};
        bossAttackAssets[1] = new BufferedImage[]{Assets.princeAttackLeft1, Assets.princeAttackLeft2, Assets.princeAttackLeft3, Assets.princeAttackLeft4};
        bossAttackAssets[2] = new BufferedImage[]{Assets.princeAttackRight1, Assets.princeAttackRight2, Assets.princeAttackRight3, Assets.princeAttackRight4};
        bossAttackAssets[3] = new BufferedImage[]{Assets.princeAttackBack1, Assets.princeAttackBack2, Assets.princeAttackBack3, Assets.princeAttackBack4};

        initAnimations(bossAssets);
        initAttackAnimations(bossAttackAssets);
    }

    public void activate() {
        this.isActive = true;
        refLink.GetHero().registerObserver(this);
    }

    public boolean isActive() {
        return isActive;
    }

    public boolean isDefeated() {
        return health <= 0;
    }

    public void takeDamage(int damage) {
        isTakingDamage = true;
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    public boolean getIsTakingDamage(){
        return isTakingDamage;
    }

    @Override
    public void Update() {
        if (!isActive || isDefeated()) return;

        Hero hero = refLink.GetHero();
        float distance = calculateDistanceToHero(hero);

        if (distance < 150) { // Detection range
            isChasing = true;
            chaseTimer = 0;
            chaseHero();
        } else {
            isChasing = false;
            moveTimer += 0.05f;
            if (moveTimer >= changeDirectionTime) {
                setRandomDirection();
                moveTimer = 0;
            }
        }

        updateAnimation(isAttacking);
        Move();

        // Actualizăm atacul asupra eroului
        Update(hero);
    }

    private float calculateDistanceToHero(Hero hero) {
        float dx = hero.GetX() - x;
        float dy = hero.GetY() - y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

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

        // Actualizează direcția pentru animații
        if (Math.abs(dx) > Math.abs(dy)) {
            direction = (xMove < 0) ? 1 : 2; // stânga/dreapta
        } else {
            direction = (yMove < 0) ? 3 : 0; // sus/jos
        }
    }

    @Override
    public void Move() {
        if (!isActive || isDefeated()) return;

        float newX = x + xMove;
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
            // Dacă există coliziune, schimbă direcția
            if (!isChasing) {
                setRandomDirection();
                moveTimer = 0;
            }
        }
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
        if (!isActive) return;

        Camera camera = refLink.GetCamera();
        if (isDefeated()) {
            // Draw death animation or just skip drawing
            return;
        }

        if(isAttacking)
            g.drawImage(attackAnimations[direction][attackAnimationIndex],
                    (int) (x - camera.getxOffset()),
                    (int) (y - camera.getyOffset()),
                    width, height, null);
        else
            g.drawImage(animations[direction][animationIndex],
                    (int) (x - camera.getxOffset()),
                    (int) (y - camera.getyOffset()),
                    width, height, null);


        // Draw health bar
        drawHealthBar(g);

        // Debug bounds
        g.setColor(Color.RED);
        g.drawRect((int) (x + bounds.x - camera.getxOffset()),
                (int) (y + bounds.y - camera.getyOffset()),
                bounds.width, bounds.height);
    }

    @Override
    public void Update(Hero hero) {
        if (!isActive || isDefeated())
            return;
        float distance = calculateDistanceToHero(hero);

        if (distance < 48) {
            isAttacking = true;
            attackTimer += 0.05f;
            if (attackTimer >= attackAnimationSpeed) {
                attackAnimationIndex++;
                if (attackAnimationIndex >= attackAnimations[direction].length) {
                    attackAnimationIndex = 0;
                    // Aplică damage doar la finalul animației de atac
                    long now = System.currentTimeMillis();
                    if (now - lastHitTime >= hitCooldown) {
                        hero.setLife(hero.getLife() - attackDamage);
                        lastHitTime = now;
                        hero.pushBackFromAttack(direction);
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
        }
    }

    public void drawHealthBar(Graphics g) {
        int xPos = (int) (x - refLink.GetCamera().getxOffset());
        int yPos = (int) (y - refLink.GetCamera().getyOffset()) - 10;

        int barWidth = 40; // Lățimea barei de HP
        int barHeight = 5;  // Înălțimea barei
        int healthWidth = (int) ((float) health / 200.0 * barWidth); // Lungimea curentă a HP

        // Desenează fundalul barei (roșu - HP pierdut)
        g.setColor(Color.RED);
        g.fillRect(xPos, yPos, barWidth, barHeight);

        // Desenează HP curent (verde)
        g.setColor(Color.GREEN);
        g.fillRect(xPos, yPos, healthWidth, barHeight);

        // Contur negru pentru claritate
        g.setColor(Color.WHITE);
        g.drawRect(xPos, yPos, barWidth, barHeight);
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) x + bounds.x, (int) y + bounds.y, bounds.width, bounds.height);
    }

    public int getHealth(){ return health; }

    public void setHealth(int health) {
        this.health = health;
    }

    public void cleanUp() {
        System.out.println("Boss: cleanUp() called.");
        if (refLink.GetHero() != null) {
            refLink.GetHero().removeObserver(this);
            System.out.println("Boss: Removed self as observer from Hero.");
        }
        this.isActive = false; // Dezactivează boss-ul
        this.isChasing = false;
        this.isAttacking = false;
    }

    public void setDamageTextShown(boolean shown) {
        this.damageTextShown = shown;
    }

    public boolean isDamageTextShown() {
        return damageTextShown;
    }
}
