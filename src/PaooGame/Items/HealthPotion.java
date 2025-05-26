package PaooGame.Items;

import PaooGame.Effects.FloatingText;
import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Clasa ce reprezintă un obiect de tip elixir de viață (HealthPotion).
 * Când eroul colectează elixirul, acesta îi crește viața cu o valoare aleatoare (10 sau 20).
 */
public class HealthPotion extends Item{
    private boolean collected; /* Starea de colectare a elixirului. */
    private int healthAmount; /* Cantitatea de viață oferită de elixir. */
    private BufferedImage potion; /* Imaginea reprezentativă pentru elixir. */

    /**
     * Constructor pentru obiectul HealthPotion.
     *
     * @param refLink Referință către obiectul principal RefLinks.
     * @param x       Coordonata X unde este plasat elixirul.
     * @param y       Coordonata Y unde este plasat elixirul.
     */
    public HealthPotion(RefLinks refLink, float x, float y) {
        super(refLink, x, y, Assets.healthPotion.getWidth(), Assets.healthPotion.getHeight());
        this.collected = false;

        // Elixirul oferă aleatoriu 10 sau 20 de viață
        this.healthAmount = (Math.random() > 0.5) ? 10 : 20;
        this.potion = Assets.healthPotion;

        // Setăm hitbox-ul pentru coliziune
        this.normalBounds = new Rectangle(12, 12, width - 24, height - 24);
        this.bounds = new Rectangle(
                (int) x + normalBounds.x,
                (int) y + normalBounds.y,
                normalBounds.width,
                normalBounds.height
        );
    }

    /**
     * Actualizează starea elixirului.
     * Verifică dacă eroul l-a colectat și, dacă da, îi mărește viața.
     */
    @Override
    public void Update() {
        // Verifică dacă eroul colectează elixirul (intersecție cu eroarea)
        //bounds.x = (int) (x - refLink.GetCamera().getxOffset()) + normalBounds.x;
        //bounds.y = (int) (y - refLink.GetCamera().getyOffset()) + normalBounds.y;
        if (refLink.GetHero().getBounds().intersects(bounds) && !collected) {
            collected = true;
            refLink.GetHero().increaseHealth(healthAmount); // Crește viața eroului
        }
    }

    /**
     * Desenează elixirul pe ecran dacă nu a fost colectat.
     *
     * @param g Contextul grafic în care se realizează desenarea.
     */
    @Override
    public void Draw(Graphics g) {
        // Desenează elixirul doar dacă nu a fost colectat
        if (!collected) {
            g.drawImage(potion,
                    (int) x - (int) refLink.GetCamera().getxOffset(),
                    (int) y - (int) refLink.GetCamera().getyOffset(),
                    width, height, null);
        }
    }

    /**
     * Verifică dacă elixirul a fost colectat de către erou.
     *
     * @return true dacă a fost colectat, false altfel.
     */
    public boolean isCollected() {
        return collected;
    }

    /**
     * Returnează cantitatea de viață oferită de elixir.
     *
     * @return Valoarea vieții (10 sau 20).
     */
    public int getHealthAmount() {
        return healthAmount;
    }
}
