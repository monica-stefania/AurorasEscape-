package PaooGame.Enemy;

import PaooGame.Items.Hero;

/**
 * Interfața IEnemyObserver definește o legatura dintre NPC-uri și erou
 * care doresc să fie notificate atunci când un obiect Hero suferă modificări relevante
 * pentru inamici (de exemplu, poziție, atac, stare).
 */
public interface IEnemyObserver {
    /**
     * Metodă apelată pentru a notifica observatorul (inamicul) despre o modificare
     * a stării eroului.
     *
     * @param hero Referință către obiectul Hero care a generat notificarea.
     */
    void Update(Hero hero);
}
