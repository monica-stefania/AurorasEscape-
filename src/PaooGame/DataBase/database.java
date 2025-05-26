package PaooGame.DataBase;


import java.sql.*;

/**
 * Clasa care gestionează operațiile de salvare și încărcare a jocului în baza de date SQLite.
 */
public class database {
    private static final String SAVE_URL = "jdbc:sqlite:gameProgress.db";

    /**
     * Creează tabelul GAMESAVES în baza de date, dacă acesta nu există deja.
     * Tabelul conține informații despre progresul jocului, inclusiv poziția eroului, viața, cheile colectate,
     * informațiile despre inamici și alte date esențiale pentru restaurarea stării jocului.
     */
    public static void initializeTable() {
        Connection conn = null;
        Statement stmt = null;
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(SAVE_URL);
            stmt = conn.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS GAMESAVES (" +
                    "level INTEGER NOT NULL," +
                    "hero_x REAL NOT NULL," +
                    "hero_y REAL NOT NULL," +
                    "hero_life INTEGER NOT NULL," +
                    "key1_collected BOOLEAN NOT NULL," +
                    "key2_collected BOOLEAN NOT NULL," +
                    "key3_collected BOOLEAN NOT NULL," +
                    "skelletons_remaining INTEGER NOT NULL DEFAULT 20," +
                    "boss_x REAL NOT NULL," +
                    "boss_y REAL NOT NULL," +
                    "boss_life INTEGER NOT NULL,"+
                    "key1_value INTEGER NOT NULL," +
                    "key2_value INTEGER NOT NULL," +
                    "key3_value INTEGER NOT NULL)";
            stmt.execute(sql);
            System.out.println("Baza de date creata cu succes");
        } catch (Exception e) {
            System.out.println("Error initializing database: " + e.getMessage());
        } finally {
            // Închidem resursele
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    /**
     * Salvează progresul actual al jocului în baza de date.
     * Înainte de salvare, toate înregistrările anterioare din tabelul GAMESAVES sunt șterse pentru a păstra o singură salvare.
     *
     * @param loadGame Obiect care conține toate datele necesare pentru salvarea jocului.
     */
    public static void saveGame(LoadGame loadGame) {
        Connection conn = null;
        Statement stmt = null;
        PreparedStatement pstmt = null;
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(SAVE_URL);
            stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM GAMESAVES ");
            String sql = "INSERT INTO GAMESAVES(level, hero_x, hero_y, hero_life, key1_collected, key2_collected, key3_collected, skelletons_remaining, boss_x, boss_y, boss_life, key1_value, key2_value, key3_value) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            pstmt=conn.prepareStatement(sql);
            pstmt.setInt(1, loadGame.getDblevel());
            pstmt.setFloat(2, loadGame.getDbHeroX());
            pstmt.setFloat(3, loadGame.getDbHeroY());
            pstmt.setInt(4, loadGame.getDbHeroHealth());
            pstmt.setBoolean(5, loadGame.isKeyCollected(0));
            pstmt.setBoolean(6, loadGame.isKeyCollected(1));
            pstmt.setBoolean(7, loadGame.isKeyCollected(2));
            pstmt.setInt(8, loadGame.getDbSkelletonsRemaining());
            pstmt.setFloat(9, loadGame.getDbBossX());
            pstmt.setFloat(10, loadGame.getDbBossY());
            pstmt.setInt(11, loadGame.getDbBossHealth());
            pstmt.setInt(12, loadGame.getDbkeysID(0));
            pstmt.setInt(13, loadGame.getDbkeysID(1));
            pstmt.setInt(14, loadGame.getDbkeysID(2));

            pstmt.executeUpdate();
            System.out.println("Date salvate cu succes!");
        } catch (Exception e) {
            System.out.println("Error saving game: " + e.getMessage());
        } finally {
            // Închidem resursele
            try {
                if (pstmt != null) pstmt.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    /**
     * Încarcă ultima salvare a jocului din baza de date.
     * Returnează un obiect LoadGame cu valorile corespunzătoare ultimei salvări.
     *
     * @return Obiectul LoadGame cu datele salvate, sau null dacă nu există salvări.
     */
    public static LoadGame loadLatestSave() {
        Statement stmt = null;
        Connection conn = null;
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(SAVE_URL);
            stmt = conn.createStatement();
            String sql = "SELECT * FROM GAMESAVES LIMIT 1";
            ResultSet rs = stmt.executeQuery(sql);

            if (rs.next()) {
                return new LoadGame(
                        rs.getInt("level"),
                        rs.getFloat("hero_x"),
                        rs.getFloat("hero_y"),
                        rs.getInt("hero_life"),
                        rs.getBoolean("key1_collected"),
                        rs.getBoolean("key2_collected"),
                        rs.getBoolean("key3_collected"),
                        rs.getInt("skelletons_remaining"),
                        rs.getFloat("boss_x"),
                        rs.getFloat("boss_y"),
                        rs.getInt("boss_life"),
                        rs.getInt("key1_value"),
                        rs.getInt("key2_value"),
                        rs.getInt("key3_value")
                );
            }
        } catch (Exception e) {
            System.out.println("Error loading game: " + e.getMessage());
        } finally {
            // Închidem resursele
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
        return null;
    }
    
}