package PaooGame.Items;

import PaooGame.Effects.FloatingText;
import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

import java.awt.*;
import java.awt.image.BufferedImage;

public class HealthPotion extends Item{
    private boolean collected;
    private int healthAmount;
    private BufferedImage potion;

    public HealthPotion(RefLinks refLink, float x, float y){
        super(refLink, x, y, Assets.healthPotion.getWidth(), Assets.healthPotion.getHeight());
        this.collected = false;
        this.healthAmount = (Math.random() > 0.5) ? 10 : 20;  // Aleatoriu, elixiruri cu 10 sau 20 de viață
        potion = Assets.healthPotion;
        //Setam bounds-ul pentru coliziune
        this.normalBounds = new Rectangle(12, 12, width - 24, height - 24);
        this.bounds = new Rectangle(
                (int) x + normalBounds.x,
                (int) y + normalBounds.y,
                normalBounds.width,
                normalBounds.height
        );
    }

    @Override
    public void Update() {
        // Verifică dacă eroul colectează elixirul (intersecție cu eroarea)
        bounds.x = (int) (x - refLink.GetCamera().getxOffset()) + normalBounds.x;
        bounds.y = (int) (y - refLink.GetCamera().getyOffset()) + normalBounds.y;
        if (refLink.GetHero().getBounds().intersects(this.bounds) && !collected) {
            collected = true;
            refLink.GetHero().increaseHealth(healthAmount);// Crește viața eroului
        }
    }
    @Override
    public void Draw(Graphics g) {
        // Desenează elixirul doar dacă nu a fost colectat
        if (!collected) {
            g.drawImage(potion, (int) x - (int) refLink.GetCamera().getxOffset(),
                    (int) y - (int) refLink.GetCamera().getyOffset(), width, height, null);
        }
    }
    // Metoda care returnează starea de colectare
    public boolean isCollected() {
        return collected;
    }
    public int getHealthAmount(){
        return healthAmount;
    }
}
