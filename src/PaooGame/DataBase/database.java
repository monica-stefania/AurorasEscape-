package PaooGame.DataBase;


import java.sql.*;

public class database {
    private static final String SAVE_URL = "jdbc:sqlite:gameProgress.db";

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
                    "skelletons_remaining INTEGER NOT NULL DEFAULT 20)";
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

    public static void saveGame(LoadGame loadGame) {
        Connection conn = null;
        Statement stmt = null;
        PreparedStatement pstmt = null;
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(SAVE_URL);
            stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM GAMESAVES ");
            String sql = "INSERT INTO GAMESAVES(level, hero_x, hero_y, hero_life, key1_collected, key2_collected, key3_collected, skelletons_remaining) VALUES(?,?,?,?,?,?,?,?)";
            pstmt=conn.prepareStatement(sql);
            pstmt.setInt(1, loadGame.getDblevel());
            pstmt.setFloat(2, loadGame.getDbHeroX());
            pstmt.setFloat(3, loadGame.getDbHeroY());
            pstmt.setInt(4, loadGame.getDbHeroHealth());
            pstmt.setBoolean(5, loadGame.isKeyCollected(0));
            pstmt.setBoolean(6, loadGame.isKeyCollected(1));
            pstmt.setBoolean(7, loadGame.isKeyCollected(2));
            pstmt.setInt(8, loadGame.getDbSkelletonsRemaining());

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
                        rs.getInt("skelletons_remaining")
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

//    public static void saveLevel1State(int keysCollected) {
//        Connection conn = null;
//        PreparedStatement pstmt = null;
//        try {
//            String sql = "UPDATE game_saves SET level1_keys = ? " +
//                    "WHERE id = (SELECT id FROM game_saves ORDER BY save_time DESC LIMIT 1)";
//            conn = DriverManager.getConnection(SAVE_URL);
//            pstmt = conn.prepareStatement(sql);
//            pstmt.setInt(1, keysCollected);
//            pstmt.executeUpdate();
//        } catch (SQLException e) {
//            System.out.println("Error saving level 1 state: " + e.getMessage());
//        } finally {
//            try {
//                if (pstmt != null) pstmt.close();
//                if (conn != null) conn.close();
//            } catch (SQLException e) {
//                System.out.println("Error closing database resources: " + e.getMessage());
//            }
//        }
//    }
//
//    public static void saveLevel3State(int skeletonsRemaining) {
//        Connection conn = null;
//        PreparedStatement pstmt = null;
//        try {
//            String sql = "UPDATE game_saves SET level3_skeletons = ? " +
//                    "WHERE id = (SELECT id FROM game_saves ORDER BY save_time DESC LIMIT 1)";
//            conn = DriverManager.getConnection(SAVE_URL);
//            pstmt = conn.prepareStatement(sql);
//            pstmt.setInt(1, skeletonsRemaining);
//            pstmt.executeUpdate();
//        } catch (SQLException e) {
//            System.out.println("Error saving level 3 state: " + e.getMessage());
//        }
//    }
}