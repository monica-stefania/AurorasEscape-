package PaooGame.DataBase;

/**
 * Clasa LoadGame reprezintă un obiect care conține toate datele necesare pentru a salva sau a încărca
 * starea jocului. Aceasta include informații despre erou, chei, inamici și boss.
 */
public class LoadGame {
    private int dblevel; // Nivelul curent al jocului
    private float dbHeroX; // Poziția eroului pe axa X
    private float dbHeroY; // Poziția eroului pe axa Y
    private int dbHeroHealth; // Viața eroului
    private boolean[] dbkeysCollected; // Starea cheilor colectate
    private int dbSkelletonsRemaining; // Numărul de schelete rămase
    private float dbBossX; // Poziția boss-ului pe axa X
    private float dbBossY; // Poziția boss-ului pe axa Y
    private int dbBossHealth; // Viața boss-ului
    private int[] dbkeysID; // Identificatorii cheilor

/**
 * Constructor pentru inițializarea obiectului LoadGame cu toate datele relevante.
 *
 *
 */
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