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
    private float dbBossX;//pozitia bossului pe axa x
    private float dbBossY;//pozitia bossului pe axa y
    private int dbBossHealth; // viata bossului final
    private int[] dbkeysID;

    public LoadGame(int dblevel, float dbHeroX, float dbHeroY, int dbHeroHealth, boolean key1, boolean key2, boolean key3, int dbSkelletonsRemaining, float dbBossX, float dbBossY, int dbBossHealth, int key1ID, int key2ID, int key3ID) {
        this.dbHeroX = dbHeroX;
        this.dbHeroY = dbHeroY;
        this.dbHeroHealth = dbHeroHealth;
        this.dblevel = dblevel;
        this.dbkeysCollected = new boolean[]{key1, key2, key3};
        this.dbSkelletonsRemaining = dbSkelletonsRemaining;
        this.dbBossX = dbBossX;
        this.dbBossY = dbBossY;
        this.dbBossHealth = dbBossHealth;
        this.dbkeysID = new int[]{key1ID, key2ID, key3ID};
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

    public void setDbSkeletonsRemaining(int dbSkelletonsRemaining) {this.dbSkelletonsRemaining = dbSkelletonsRemaining;}

    public float getDbBossX() {
        return dbBossX;
    }

    public void setDbBossX(float dbBossX) {this.dbBossX = dbBossX;}

    public float getDbBossY() {
        return dbBossY;
    }

    public void setDbBossY(float dbBossY) {
        this.dbBossY = dbBossY;
    }

    public int getDbBossHealth() {
        return dbBossHealth;
    }

    public void setDbBossHealth(int dbBossHealth) {
        this.dbBossHealth = dbBossHealth;
    }

    public int getDbkeysID(int keyIndex) {
        return dbkeysID[keyIndex];
    }
}