package PaooGame.Items;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import PaooGame.Tiles.Tile;


import PaooGame.Enemy.IEnemyObserver;
import PaooGame.Enemy.IObservableEnemy;
import PaooGame.GameWindow.Camera;
import PaooGame.RefLinks;
import PaooGame.Graphics.Assets;


/*! \class public class Hero extends Character
    \brief Implementeaza notiunea de erou/player (caracterul controlat de jucator).

    Elementele suplimentare pe care le aduce fata de clasa de baza sunt:
        imaginea (acest atribut poate fi ridicat si in clasa de baza)
        deplasarea
        atacul
        dreptunghiul de coliziune
 */
public class Hero extends Character implements IObservableEnemy {
    protected int life = DEFAULT_LIFE; /* Viața maximă a eroului. */
    private long lastHitTime = 0; /* Timpul ultimei lovituri aplicate eroului. */
    private final int attackCooldown = 500; /* Asteptarea dintre două atacuri (în milisecunde). */
    private List<IEnemyObserver> observers = new ArrayList<>(); /* Lista observatorilor inamicilor care primesc notificări de la erou. */
    private boolean isAttacking = false; /* Indică dacă eroul se află în stare de atac. */
    private long attackStartTime = 0; /* Momentul începerii unui atac. */
    private final int attackDuration = 500; /* Durata unei animații de atac. */

    /*! \fn public Hero(RefLinks refLink, float x, float y)
        \brief Constructorul de initializare al clasei Hero.

        \param refLink Referinta catre obiectul shortcut (obiect ce retine o serie de referinte din program).
        \param x Pozitia initiala pe axa X a eroului.
        \param y Pozitia initiala pe axa Y a eroului.
     */
    public Hero(RefLinks refLink, float x, float y) {
        ///Apel al constructorului clasei de baza
        super(refLink, x, y, Character.DEFAULT_CREATURE_WIDTH, Character.DEFAULT_CREATURE_HEIGHT);
        try {
            ///Stabilieste pozitia relativa si dimensiunea dreptunghiului de coliziune, starea implicita(normala)
            normalBounds.x = 8; // Offset față de marginea stângă a sprite-ului
            normalBounds.y = 4; // Offset față de marginea de sus a sprite-ului
            normalBounds.width = 32;  // Lățime hitbox
            normalBounds.height = 42; // Înălțime hitbox
            bounds = normalBounds;

            ///Stabilieste pozitia relativa si dimensiunea dreptunghiului de coliziune, starea de atac
            attackBounds.x = 10;
            attackBounds.y = 10;
            attackBounds.width = 38;
            attackBounds.height = 38;

            BufferedImage[][] heroAssets = new BufferedImage[4][4];
            heroAssets[0] = new BufferedImage[]{Assets.princessFront1, Assets.princessFront2, Assets.princessFront3, Assets.princessFront4};
            heroAssets[1] = new BufferedImage[]{Assets.princessLeft1, Assets.princessLeft2, Assets.princessLeft3, Assets.princessLeft4};
            heroAssets[2] = new BufferedImage[]{Assets.princessRight1, Assets.princessRight2, Assets.princessRight3, Assets.princessRight4};
            heroAssets[3] = new BufferedImage[]{Assets.princessBack1, Assets.princessBack2, Assets.princessBack3, Assets.princessBack4};

            BufferedImage[][] heroAttackAssets = new BufferedImage[4][4];
            heroAttackAssets[0] = new BufferedImage[]{Assets.princessAttackFront1, Assets.princessAttackFront2, Assets.princessAttackFront3, Assets.princessAttackFront4};
            heroAttackAssets[1] = new BufferedImage[]{Assets.princessAttackLeft1, Assets.princessAttackLeft2, Assets.princessAttackLeft3, Assets.princessAttackLeft4};
            heroAttackAssets[2] = new BufferedImage[]{Assets.princessAttackRight1, Assets.princessAttackRight2, Assets.princessAttackRight3, Assets.princessAttackRight4};
            heroAttackAssets[3] = new BufferedImage[]{Assets.princessAttackBack1, Assets.princessAttackBack2, Assets.princessAttackBack3, Assets.princessAttackBack4};


            initAnimations(heroAssets);
            initAttackAnimations(heroAttackAssets);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*!
     * \brief Înregistrează un observator (inamic) pentru a primi notificări de la erou.
     * \param observer Observatorul ce urmează să fie adăugat.
     */
    @Override
    public void registerObserver(IEnemyObserver observer) {
        observers.add(observer);
    }

    /*!
     * \brief Elimină un observator.
     * \param observer Observatorul ce urmează să fie eliminat.
     */
    @Override
    public void removeObserver(IEnemyObserver observer) {
        observers.remove(observer);
    }

    /*!
     * \brief Notifică toți observatorii înregistrați.
     */
    @Override
    public void notifyObservers() {
        for (IEnemyObserver observer : observers) {
            observer.Update(this);
        }
    }

    /*!
     * \brief Elimină toți observatorii (inamicii).
     */
    public void clearObservers() {
        observers.clear();
    }

    /*!
     * \brief Curăță toate referințele la observatori (apelat la distrugere).
     */
    public void cleanUp() {
        clearObservers(); // Deconectează observatorii când eroul e curățat
    }


    private void heroStateChanged() {
        notifyObservers();
    }

    /*! \fn public void Update()
        \brief Actualizeaza pozitia si imaginea eroului.
     */
    @Override
    public void Update() {
        try {
            ///Verifica daca a fost apasata o tasta
            GetInput();
            ///Actualizeaza pozitia
            Move();
            refLink.GetCamera().centerOnEntity(this);
            ///Actualizeaza imaginea
            if (xMove < 0) direction = 1; //left
            else if (xMove > 0) direction = 2; //right
            else if (yMove < 0) direction = 3; //up
            else if (yMove > 0) direction = 0; //down

            isAttacking = refLink.GetKeyManager().space;
            if (isAttacking && attackStartTime == 0) {
                attackStartTime = System.currentTimeMillis();
            }
            // Resetăm starea de atac dacă a trecut durata atacului
            if (isAttacking && System.currentTimeMillis() - attackStartTime > attackDuration) {
                isAttacking = false;
                attackStartTime = 0;
            }
            if (xMove != 0 || yMove != 0 || isAttacking)
                updateAnimation(isAttacking);
            else
                animationIndex = 0;

            //checkProximityToSoldiers();
            //checkProximityToSkelletons();

            heroStateChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /*! \fn private void GetInput()
        \brief Verifica daca a fost apasata o tasta din cele stabilite pentru controlul eroului.
     */
    private void GetInput() {
        ///Implicit eroul nu trebuie sa se deplaseze daca nu este apasata o tasta
        xMove = 0;
        yMove = 0;
        ///Verificare apasare tasta "sus"
        if (refLink.GetKeyManager().up) {
            yMove = -speed;
        }
        ///Verificare apasare tasta "jos"
        if (refLink.GetKeyManager().down) {
            yMove = speed;
        }
        ///Verificare apasare tasta "left"
        if (refLink.GetKeyManager().left) {
            xMove = -speed;
        }
        ///Verificare apasare tasta "dreapta"
        if (refLink.GetKeyManager().right) {
            xMove = speed;
        }
    }

    /*! \fn public void Draw(Graphics g)
        \brief Randeaza/deseneaza eroul in noua pozitie.

        \brief g Contextul grafi in care trebuie efectuata desenarea eroului.
     */
    @Override
    public void Draw(Graphics g) {
        try {
            Camera camera = refLink.GetCamera();
            BufferedImage frame = null;
            if (!refLink.GetKeyManager().space)
                g.drawImage(animations[direction][animationIndex], (int) (x - camera.getxOffset()), (int) (y - camera.getyOffset()), width, height, null);
            else
                g.drawImage(attackAnimations[direction][animationIndex], (int) (x - camera.getxOffset()), (int) (y - camera.getyOffset()), width, height, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*!
     * \brief Mută eroul pe hartă, verificând coliziuni cu obiecte și NPC-uri.
     */
    @Override
    public void Move() {
        try {
            if (refLink.GetMap() == null) return;

            float newX = x + xMove;
            float newY = y + yMove;

            // Creează un nou dreptunghi pentru viitoarea poziție
            Rectangle futureBounds = new Rectangle(
                    (int) (newX + bounds.x),
                    (int) (newY + bounds.y),
                    bounds.width,
                    bounds.height
            );

            // Verifică coliziunile
            if (!refLink.GetMap().checkCollision(futureBounds) && !checkCollisionWithNPCs(futureBounds)) {
                x = newX;
                y = newY;
            } else {
                // Încearcă doar mișcarea pe X
                futureBounds.y = (int) (y + bounds.y);
                if (!refLink.GetMap().checkCollision(futureBounds) && !checkCollisionWithNPCs(futureBounds)) {
                    x = newX;
                }

                // Încearcă doar mișcarea pe Y
                futureBounds.x = (int) (x + bounds.x);
                futureBounds.y = (int) (newY + bounds.y);
                if (!refLink.GetMap().checkCollision(futureBounds) && !checkCollisionWithNPCs(futureBounds)) {
                    y = newY;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /*!
     * \brief Returnează dreptunghiul de coliziune curent al eroului.
     * \return Un obiect Rectangle reprezentând hitbox-ul eroului.
     */
    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) x + bounds.x, (int) y + bounds.y, bounds.width, bounds.height);
    }

    /*!
     * \brief Returnează viața curentă a eroului.
     * \return Valoarea curentă a vieții.
     */
    public int getLife() {
        return life;
    }

    /*!
     * \brief Setează viața eroului.
     * \param life Noua valoare a vieții.
     */
    public void setLife(int life) {
        this.life = life;
    }

    /*!
     * \brief Crește viața eroului cu o valoare, fără a depăși viața maximă.
     * \param amount Cantitatea de viață de adăugat.
     */
    public void increaseHealth(int amount) {
        this.life = Math.min(this.life + amount, maxLife);  // Crește viața fără a depăși MAX_HEALTH
    }

    /*!
     * \brief Verifică și execută un atac asupra inamicilor și boss-ului, dacă nu este în cooldown.
     *
     * \param enemies Lista de inamici care pot fi atacați.
     * \param boss Referință către boss-ul jocului.
     */
    public void attack(List<AttackNPC> enemies, Boss boss) {
        try {
            long currentTime = System.currentTimeMillis();

            // Verifică dacă a trecut suficient timp de la ultimul atac
            if (currentTime - lastHitTime < attackCooldown) {
                return; // Încă e în cooldown, nu poate ataca
            }

            // Dacă cooldown-ul a expirat, execută atacul
            lastHitTime = currentTime; // Resetează timerul
            Rectangle attackArea = getActualAttackBounds();

            for (AttackNPC enemy : enemies) {
                if (enemy.isAlive() && enemy.getBounds().intersects(attackArea)) {
                    enemy.takeDamage();
                }
            }

            if (boss != null && boss.isActive() && !boss.isDefeated() && boss.getBounds().intersects(attackArea)) {
                boss.takeDamage(10); // Deal damage to boss

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /*!
     * \brief Verifică dacă eroul se ciocnește cu NPC-uri (soldați, schelete, bătrână, Horia).
     * \param futureBounds Dreptunghiul viitoarei poziții.
     * \return true dacă există coliziune, altfel false.
     */
    private boolean checkCollisionWithNPCs(Rectangle futureBounds) {
        List<SoldierNPC> soldiers = refLink.GetSoldiers();
        if (soldiers == null) return false;

        for (SoldierNPC npc : soldiers) {
            if (npc.getBounds().intersects(futureBounds)) {
                return true;
            }
        }
        List<AttackNPC> skelletons = refLink.GetSkelletons();
        if (skelletons == null) return false;

        for (AttackNPC npc : skelletons) {
            if (npc.getBounds().intersects(futureBounds)) {
                return true;
            }
        }

        OldWomanNPC baba = refLink.getOldWomanNPC();
        if (baba == null) return false;
        if (baba.getBounds().intersects(futureBounds)) {
            return true;
        }

        HoriaNPC horia = refLink.getHoriaNPC();
        if (horia == null) return false;
        if (horia.getBounds().intersects(futureBounds)) {
            return true;
        }

        return false;
    }

    /*!
     * \brief Verifică dacă eroul este în stare de atac.
     * \return true dacă atacă, altfel false.
     */
    public boolean isAttacking() {
        return isAttacking;
    }

    /*!
     * \brief Calculează și returnează zona de atac în funcție de direcția curentă.
     * \return Dreptunghiul care definește zona de atac.
     */
    private Rectangle getActualAttackBounds() {
        // Default position (front/down)
        int offsetX = 0;
        int offsetY = height / 2;
        int width = 40;
        int height = 30;

        switch (direction) {
            case 0: // Down
                offsetX = (this.width - width) / 2;
                offsetY = this.height;
                break;
            case 1: // Left
                offsetX = -width;
                offsetY = (this.height - height) / 2;
                break;
            case 2: // Right
                offsetX = this.width;
                offsetY = (this.height - height) / 2;
                break;
            case 3: // Up
                offsetX = (this.width - width) / 2;
                offsetY = -height;
                break;
        }

        return new Rectangle(
                (int) x + offsetX,
                (int) y + offsetY,
                width,
                height
        );
    }

    /*!
     * \brief Împinge eroul în direcția opusă unui atac, în funcție de direcția atacatorului.
     *
     * \param attackerDirection Direcția din care vine atacul.
     */
    public void pushBackFromAttack(int attackerDirection) {
        try {
            final int pushDistance = 2 * Tile.TILE_HEIGHT; // Distanța de împingere (1 tile)

            // Salvăm poziția inițială pentru a putea reveni dacă e necesar
            float originalX = x;
            float originalY = y;

            // Calculăm noile coordonate în funcție de direcția atacatorului
            switch (attackerDirection) {
                case 0: // Bossul se uită în jos (împinge eroul în sus)
                    y += pushDistance;
                    break;
                case 1: // Bossul se uită la stânga (împinge eroul la dreapta)
                    x -= pushDistance;
                    break;
                case 2: // Bossul se uită la dreapta (împinge eroul la stânga)
                    x += pushDistance;
                    break;
                case 3: // Bossul se uită în sus (împinge eroul în jos)
                    y -= pushDistance;
                    break;
            }

            // Verificăm coliziunile după împingere
            Rectangle newBounds = new Rectangle(
                    (int) x + bounds.x,
                    (int) y + bounds.y,
                    bounds.width,
                    bounds.height
            );

            // Dacă noua poziție are coliziuni, revenim la poziția anterioară
            if (refLink.GetMap().checkCollision(newBounds)) {
                x = originalX;
                y = originalY;
            } else {
                // Dacă nu există coliziuni, verificăm dacă noul bounds se suprapune cu bossul
                // pentru a preveni suprapunerea
                Rectangle bossBounds = refLink.GetBoss().getBounds();
                if (newBounds.intersects(bossBounds)) {
                    // Ajustăm poziția pentru a evita suprapunerea
                    switch (attackerDirection) {
                        case 0:
                            y = bossBounds.y - bounds.height - bounds.y;
                            break;
                        case 1:
                            x = bossBounds.x + bossBounds.width - bounds.x;
                            break;
                        case 2:
                            x = bossBounds.x - bounds.width - bounds.x;
                            break;
                        case 3:
                            y = bossBounds.y + bossBounds.height - bounds.y;
                            break;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}