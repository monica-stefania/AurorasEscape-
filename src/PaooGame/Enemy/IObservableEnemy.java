package PaooGame.Enemy;

public interface IObservableEnemy {
    void registerObserver(IEnemyObserver observer);
    void removeObserver(IEnemyObserver observer);
    void notifyObservers();
}
