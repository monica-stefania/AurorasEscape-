package PaooGame.HUD;

import PaooGame.Items.Hero;

import java.awt.*;

public class HealthBar {
    private Hero hero; //referinta la erou pentru a obtine viata

    private int width = 200; //latimea barei de viata
    private int height = 20; //inaltimea barei de viata
    private int xPosition = 10; //pozitia x a barei pe ecran
    private int yPosition = 10; //pozitia y a barei pe ecran

    public HealthBar(Hero hero) {
        this.hero = hero; //salveata referinta eroului
    }

    // Metodă de desenare a barei de viață
    public void Draw(Graphics g) {
        // Calculăm procentul de viață rămas
        int lifePercentage = (int) ((float) hero.getLife() / (float) Hero.DEFAULT_LIFE * 100);

        // Desenăm conturul barei de viață (umplutură)
        g.setColor(new Color(0, 0, 0, 180)); // Umbra neagră
        g.fillRoundRect(xPosition - 3, yPosition - 3, width + 6, height + 6, 10, 10); // Adăugăm contur

        // Desenăm background-ul barei de viață
        g.setColor(new Color(50, 50, 50)); // Gri închis pentru fundal
        g.fillRoundRect(xPosition, yPosition, width, height, 10, 10);

        // Calculăm culoarea barei în funcție de viață (trecere de la verde la galben și apoi roșu)
        Color lifeColor = getLifeColor(lifePercentage);

        // Desenăm bara de viață efectivă
        g.setColor(lifeColor);
        g.fillRoundRect(xPosition, yPosition, (int) (width * (lifePercentage / 100.0)), height, 10, 10);

        // Opțional: Adăugăm un text cu procentajul vieții
        g.setColor(Color.WHITE);
        g.drawString("HP: " + lifePercentage + "%", xPosition + width / 2 - 20, yPosition + height / 2 + 5);
    }

    // Metodă pentru a obține culoarea barei de viață
    private Color getLifeColor(int lifePercentage) {
        if (lifePercentage > 60) {
            return new Color(46, 204, 113); // Verde (sănătos)
        } else if (lifePercentage > 30) {
            return new Color(241, 196, 15); // Galben (risc)
        } else {
            return new Color(231, 76, 60); // Roșu (critica)
        }
    }
}