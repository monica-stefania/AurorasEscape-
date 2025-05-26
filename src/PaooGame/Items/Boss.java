package PaooGame.Items;

import PaooGame.Enemy.IEnemyObserver;
import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.GameWindow.Camera;


import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

/**
 * Reprezintă clasa pentru inamicul final (Boss) din joc.
 * Extinde clasa Character și implementează interfața IEnemyObserver pentru a reacționa la erou.
 */
public class Boss extends Character implements IEnemyObserver {
    private int health;  /* Viața curentă a boss-ului. */
    private boolean isActive = false; /* Indică dacă boss-ul este activ în joc. */
    private boolean isChasing = false;  /* Indică dacă boss-ul urmărește eroul. */
    private long lastHitTime = 0; /* Timpul ultimei lovituri aplicate eroului. */
    private final int hitCooldown = 1500;  /* Asteptarea dintre două atacuri (în milisecunde). */
    private final int attackDamage = 5; /* Damage-ul aplicat de boss la fiecare atac. */
    private boolean isAttacking = false;  /* Indică dacă boss-ul este în stare de atac. */
    private Random random;  /* Generator de numere aleatorii pentru mișcare. */
    private float moveTimer; /* Timpul scurs de la ultima schimbare de direcție. */
    private float changeDirectionTime = 2.0f; /* Intervalul de timp între schimbările de direcție (secunde). */
    private int attackAnimationIndex = 0; /* Indexul curent al animației de atac. */
    private float attackAnimationSpeed = 0.6f; /* Viteza animației de atac. */
    private float attackTimer = 0;  /* Timer pentru animația de atac. */
    private boolean isTakingDamage = false; /* Indică dacă boss-ul primește damage. */
    private boolean damageTextShown = false; /* Control pentru afișarea textului de damage. */

    /**
     * Constructor pentru clasa Boss.
     *
     * @param refLink Referință către obiectul principal RefLinks.
     * @param x       Coordonata X inițială.
     * @param y       Coordonata Y inițială.
     */
    public Boss(RefLinks refLink, float x, float y) {
        super(refLink, x, y, Character.DEFAULT_CREATURE_WIDTH, Character.DEFAULT_CREATURE_HEIGHT);

        this.health = 0;
        this.speed = 1.5f;
        this.random = new Random();
        this.moveTimer = 0;

        normalBounds.x = 8;
        normalBounds.y = 16;
        normalBounds.width = 32;
        normalBounds.height = 32;
        bounds = normalBounds;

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

    /**
     * Activează boss-ul și îl înregistrează ca observator al eroului.
     */
    public void activate() {
        this.isActive = true;
        refLink.GetHero().registerObserver(this);
    }

    /**
     * Verifică dacă boss-ul este activ.
     * @return true dacă este activ, altfel false.
     */
    public boolean isActive() {
        return isActive;
    }

    /**
     * Verifică dacă boss-ul a fost învins.
     * @return true dacă viața este 0 sau mai mică.
     */
    public boolean isDefeated() {
        return health <= 0;
    }

    /**
     * Aplică damage boss-ului.
     * @param damage Cantitatea de damage primită.
     */
    public void takeDamage(int damage) {
        isTakingDamage = true;
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Verifică dacă boss-ul primește damage.
     * @return true dacă primește damage.
     */
    public boolean getIsTakingDamage(){
        return isTakingDamage;
    }

    /**
     * Actualizează logica boss-ului: urmărire, mișcare, animații și atac.
     */
    @Override
    public void Update() {
        if (!isActive || isDefeated()) return;

        Hero hero = refLink.GetHero();
        float distance = calculateDistanceToHero(hero);

        if (distance < 150) {
            isChasing = true;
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
        Update(hero);
    }

    /**
     * Calculează distanța față de erou.
     * @param hero Instanța eroului.
     * @return Distanța ca float.
     */
    private float calculateDistanceToHero(Hero hero) {
        float dx = hero.GetX() - x;
        float dy = hero.GetY() - y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Urmărește poziția eroului și setează direcția.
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
     * Mută boss-ul în funcție de coliziuni și direcție.
     */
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
            if (!isChasing) {
                setRandomDirection();
                moveTimer = 0;
            }
        }
    }

    /**
     * Setează o direcție aleatorie pentru mișcare.
     */
    private void setRandomDirection() {
        xMove = (random.nextFloat() * 2 - 1) * speed;
        yMove = (random.nextFloat() * 2 - 1) * speed;

        if (xMove < 0) direction = 1;
        else if (xMove > 0) direction = 2;
        else if (yMove < 0) direction = 3;
        else if (yMove > 0) direction = 0;
    }

    /**
     * Desenează boss-ul pe ecran.
     * @param g Contextul grafic în care se desenează.
     */
    @Override
    public void Draw(Graphics g) {
        if (!isActive) return;

        Camera camera = refLink.GetCamera();
        if (isDefeated()) return;

        if (isAttacking)
            g.drawImage(attackAnimations[direction][attackAnimationIndex],
                    (int) (x - camera.getxOffset()),
                    (int) (y - camera.getyOffset()), width, height, null);
        else
            g.drawImage(animations[direction][animationIndex],
                    (int) (x - camera.getxOffset()),
                    (int) (y - camera.getyOffset()), width, height, null);

        drawHealthBar(g);

        g.setColor(Color.RED);
        g.drawRect((int) (x + bounds.x - camera.getxOffset()),
                (int) (y + bounds.y - camera.getyOffset()),
                bounds.width, bounds.height);
    }

    /**
     * Update specific în caz că boss-ul observă eroul.
     * @param hero Instanța eroului.
     */
    @Override
    public void Update(Hero hero) {
        if (!isActive || isDefeated()) return;

        float distance = calculateDistanceToHero(hero);

        if (distance < 48) {
            isAttacking = true;
            attackTimer += 0.05f;
            if (attackTimer >= attackAnimationSpeed) {
                attackAnimationIndex++;
                if (attackAnimationIndex >= attackAnimations[direction].length) {
                    attackAnimationIndex = 0;
                    long now = System.currentTimeMillis();
                    if (now - lastHitTime >= hitCooldown) {
                        hero.setLife(hero.getLife() - attackDamage);
                        lastHitTime = now;
                        hero.pushBackFromAttack(direction);
                    }
                }
                attackTimer = 0;
            }
            xMove = 0;
            yMove = 0;
        } else {
            isAttacking = false;
            attackAnimationIndex = 0;
        }
    }

    /**
     * Desenează bara de viață deasupra boss-ului.
     * @param g Contextul grafic.
     */
    public void drawHealthBar(Graphics g) {
        int xPos = (int) (x - refLink.GetCamera().getxOffset());
        int yPos = (int) (y - refLink.GetCamera().getyOffset()) - 10;

        int barWidth = 40;
        int barHeight = 5;
        int healthWidth = (int) ((float) health / 200.0 * barWidth);

        g.setColor(Color.RED);
        g.fillRect(xPos, yPos, barWidth, barHeight);

        g.setColor(Color.GREEN);
        g.fillRect(xPos, yPos, healthWidth, barHeight);

        g.setColor(Color.WHITE);
        g.drawRect(xPos, yPos, barWidth, barHeight);
    }

    /**
     * Returnează dreptunghiul de coliziune al boss-ului.
     * @return Obiect Rectangle cu hitbox-ul curent.
     */
    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) x + bounds.x, (int) y + bounds.y, bounds.width, bounds.height);
    }

    /**
     * Returnează viața curentă.
     * @return Valoarea actuală a vieții.
     */
    public int getHealth(){ return health; }

    /**
     * Setează viața boss-ului.
     * @param health Noua valoare a vieții.
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Curăță obiectul și îl dezactivează la finalul luptei.
     */
    public void cleanUp() {
        System.out.println("Boss: cleanUp() called.");
        if (refLink.GetHero() != null) {
            refLink.GetHero().removeObserver(this);
            System.out.println("Boss: Removed self as observer from Hero.");
        }
        this.isActive = false;
        this.isChasing = false;
        this.isAttacking = false;
    }

    /**
     * Setează dacă textul de damage a fost afișat.
     * @param shown True dacă a fost afișat.
     */
    public void setDamageTextShown(boolean shown) {
        this.damageTextShown = shown;
    }

    /**
     * Verifică dacă textul de damage a fost afișat.
     * @return True dacă a fost afișat deja.
     */
    public boolean isDamageTextShown() {
        return damageTextShown;
    }
}
