package PaooGame.DataBase;

public class LoadGame {
    /// Clasa GameSave: aceasta clasa retine detaliile importante din joc
    /// ce vor fi notate in baza de date la fiecare salvare
    private int dblevel; // levelul curent
    private float dbHeroX;//pozitia eroului pe axa x
    private float dbHeroY;//pozitia eroului pe axa y
    private int dbHeroHealth; // viata eroului
    private boolean[] dbkeysCollected;
    private int dbSkelletonsRemaining;

    public LoadGame(int dblevel, float dbHeroX, float dbHeroY, int dbHeroHealth, boolean key1, boolean key2, boolean key3, int dbSkelletonsRemaining) {
        this.dbHeroX = dbHeroX;
        this.dbHeroY = dbHeroY;
        this.dbHeroHealth = dbHeroHealth;
        this.dblevel = dblevel;
        this.dbkeysCollected = new boolean[]{key1, key2, key3};
        this.dbSkelletonsRemaining = dbSkelletonsRemaining;
    }

    public int getDblevel() {
        return dblevel;
    }

    public void setDblevel(int dblevel) {
        this.dblevel = dblevel;
    }

    public float getDbHeroX() {
        return dbHeroX;
    }

    public void setDbHeroX(float dbHeroX) {
        this.dbHeroX = dbHeroX;
    }

    public float getDbHeroY() {
        return dbHeroY;
    }

    public void setDbHeroY(float dbHeroY) {
        this.dbHeroY = dbHeroY;
    }

    public int getDbHeroHealth() {
        return dbHeroHealth;
    }

    public void setDbHeroHealth(int dbHeroHealth) {
        this.dbHeroHealth = dbHeroHealth;
    }

    public boolean isKeyCollected(int keyIndex) {
        return dbkeysCollected[keyIndex];
    }

    public int getDbSkelletonsRemaining() {
        return dbSkelletonsRemaining;
    }


    public void setDbSkeletonsRemaining(int dbSkelletonsRemaining) {
        this.dbSkelletonsRemaining = dbSkelletonsRemaining;
    }
}