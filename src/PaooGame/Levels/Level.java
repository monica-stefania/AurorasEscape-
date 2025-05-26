package PaooGame.Levels;

import PaooGame.Maps.Map;
import PaooGame.RefLinks;

import java.awt.*;

/**
 * Clasa abstractă ce definește structura de bază pentru un nivel din joc.
 * Toate nivelurile concrete trebuie să extindă această clasă și să implementeze metodele abstracte.
 */
public abstract class Level {
    public Map currentMap; /* Harta curentă asociată nivelului */
    public RefLinks refLinks;  /* Referință către obiectul principal RefLinks ce conține referințe globale */

    /**
     * Constructorul clasei Level.
     *
     * @param refLinks Referință către obiectul RefLinks, transmis din joc.
     */
    public Level(RefLinks refLinks){
        this.refLinks = refLinks;
    }

    /**
     * Metodă abstractă ce trebuie implementată pentru a încărca nivelul (harta, obiecte, etc.).
     */
    public abstract void loadLevel();

    /**
     * Metodă abstractă ce trebuie implementată pentru a returna poziția de start a eroului în nivel.
     *
     * @return Un obiect Point ce conține coordonatele de start ale eroului.
     */
    public abstract Point getHeroStartPosition();

    /**
     * Returnează harta curentă a nivelului.
     *
     * @return Obiectul Map asociat nivelului curent.
     */
    public Map getCurrentMap(){
        return currentMap;
    }

    /**
     * Actualizează logica nivelului. Apelează metoda Update() a hărții curente dacă aceasta este inițializată.
     */
    public void Update(){
        if (currentMap != null) { // Adaugă o verificare null aici pentru siguranță
            currentMap.Update();
        }
    }

    /**
     * Desenează nivelul pe ecran. Apelează metoda Draw() a hărții curente dacă aceasta este inițializată.
     *
     * @param g Obiectul Graphics utilizat pentru desenare.
     */
    public void Draw(Graphics g) {
        if (currentMap != null) { // Adaugă o verificare null aici pentru siguranță
            currentMap.Draw(g);
        }
    }

    /**
     * Metodă abstractă care verifică dacă nivelul a fost completat.
     *
     * @return true dacă nivelul este complet, false altfel.
     */
    public abstract boolean isCompleted();

    /**
     * Metodă abstractă pentru curățarea resurselor sau stării nivelului înainte de trecerea la alt nivel.
     */
    public abstract void cleanUp();

    /**
     * Returnează lățimea nivelului (în tile-uri sau pixeli, în funcție de implementarea hărții).
     *
     * @return Lățimea hărții curente sau 0 dacă harta nu este încărcată.
     */
    public int GetWidth(){
        return currentMap != null ? currentMap.GetWidth() : 0; // Verificare null
    }

    /**
     * Returnează înălțimea nivelului (în tile-uri sau pixeli, în funcție de implementarea hărții).
     *
     * @return Înălțimea hărții curente sau 0 dacă harta nu este încărcată.
     */
    public int GetHeight(){
        return currentMap != null ? currentMap.GetHeight() : 0; // Verificare null
    }

    // Aceasta metodă este apelată de PlayState după ce eroul este creat și setat în RefLinks
    // pentru a inițializa elemente specifice nivelului (ex: NPC-uri, observatori).
    public void postLoadInitialization() {
        System.out.println("Default postLoadInitialization() called for " + this.getClass().getSimpleName());
        // Subclasele (Level1, Level2 etc.) vor suprascrie această metodă pentru a adăuga logica specifică.
    }
}