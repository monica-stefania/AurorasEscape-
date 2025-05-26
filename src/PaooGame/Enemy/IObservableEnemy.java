package PaooGame.Enemy;

/**
 * Interfața IObservableEnemy definește metodele necesare pentru ca un inamic
 * să poată fi observat de alte obiecte.
 *
 * Permite înregistrarea, eliminarea și notificarea observatorilor care implementează {IEnemyObserver.
 */
public interface IObservableEnemy {

    /**
     * Înregistrează un nou observator care va fi notificat la schimbări.
     *
     * @param observer Obiectul observator care trebuie adăugat.
     */
    void registerObserver(IEnemyObserver observer);

    /**
     * Elimină un observator înregistrat anterior.
     *
     * @param observer Obiectul observator care trebuie eliminat.
     */
    void removeObserver(IEnemyObserver observer);

    /**
     * Notifică toți observatorii înregistrați despre o schimbare.
     */
    void notifyObservers();
}
