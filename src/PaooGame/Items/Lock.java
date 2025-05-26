package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.States.CombinationState;
import PaooGame.States.State;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/**
 * Reprezintă un obiect de tip lacăt din joc.
 * Lacătul poate fi deblocat dacă jucătorul se află în apropiere și pune combinația corectă'.
 * Atunci când este activat, se deschide un nou state de combinație.
 */
public class Lock extends Item{
    private boolean collected = false;  // Stare care indică dacă lacătul a fost deja deblocat.
    private BufferedImage imgLock; // Imaginea asociată lacătului.
    private boolean isNearHero = false;  // Indică dacă eroul este în apropierea lacătului.
    private List<Key> collectedKeys; // Lista cheilor colectate de jucător.

    /**
     * Constructor pentru obiectul Lock.
     *
     * @param refLink        Referință către obiectul principal al jocului.
     * @param x              Coordonata X în lumea jocului.
     * @param y              Coordonata Y în lumea jocului.
     * @param collectedKeys  Lista de chei colectate (utilizate pentru deblocare).
     */
    public Lock(RefLinks refLink, float x, float y, List<Key> collectedKeys) {
        super(refLink, x, y, Assets.TILE_WIDTH, Assets.TILE_HEIGHT);
        this.collectedKeys = collectedKeys;
        this.imgLock = Assets.lock;
        normalBounds = new Rectangle(8, 8, width - 8, height - 8);
        bounds = normalBounds;
    }

    /**
     * Actualizează starea lacătului în fiecare cadru al jocului.
     * Verifică dacă eroul este în apropiere și dacă s-a apăsat tasta 'E' pentru a iniția deblocarea.
     */
    @Override
    public void Update() {
        if (!collected) {
            isNearHero = refLink.GetHero().getBounds().intersects(getBounds());
            if (isNearHero && refLink.GetKeyManager().e) {
                State.SetPreviousState(State.GetState());
                State.SetState(new CombinationState(refLink, this));
            }
        }
    }

    /**
     * Returnează dreptunghiul de coliziune al lacătului.
     *
     * @return Obiect Rectangle care definește zona de coliziune.
     */
    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) x + bounds.x, (int) y + bounds.y, bounds.width, bounds.height);
    }

    /**
     * Desenează lacătul pe ecran, împreună cu un mesaj dacă jucătorul este în apropiere.
     *
     * @param g Obiectul Graphics utilizat pentru desenare.
     */
    @Override
    public void Draw(Graphics g) {
        g.drawImage(imgLock, (int) (x - refLink.GetCamera().getxOffset()),
                (int) (y - refLink.GetCamera().getyOffset()), width, height, null);

        g.setColor(Color.RED); // contur pentru debug
        g.drawRect((int) (x + bounds.x - refLink.GetCamera().getxOffset()),
                (int) (y + bounds.y - refLink.GetCamera().getyOffset()),
                bounds.width, bounds.height);

        if (isNearHero) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Apasă E pentru a introduce combinația!",
                    (int) (x - refLink.GetCamera().getxOffset()),
                    (int) (y - refLink.GetCamera().getyOffset() - 20));
        }
    }

    /**
     * Verifică dacă lacătul a fost deja deblocat.
     *
     * @return true dacă a fost deblocat, altfel false.
     */
    public boolean isCollected() {
        return collected;
    }

    /**
     * Setează starea lacătului ca fiind colectat (deblocat).
     *
     * @param collected true dacă lacătul a fost deblocat, altfel false.
     */
    public void setCollected(boolean collected) {
        this.collected = collected;
    }
}
