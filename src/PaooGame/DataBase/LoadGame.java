package PaooGame.DataBase;

public class LoadGame {
    /// Clasa GameSave: aceasta clasa retine detaliile importante din joc
    /// ce vor fi notate in baza de date la fiecare salvare
    private int dblevel; // levelul curent
    private float dbHeroX;//pozitia eroului pe axa x
    private float dbHeroY;//pozitia eroului pe axa y
    private int dbHeroHealth; // viata eroului

    public LoadGame(int dblevel, float dbHeroX, float dbHeroY, int dbHeroHealth) {
        this.dbHeroX = dbHeroX;
        this.dbHeroY = dbHeroY;
        this.dbHeroHealth = dbHeroHealth;
        this.dblevel = dblevel;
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

}
