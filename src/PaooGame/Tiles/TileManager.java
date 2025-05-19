package PaooGame.Tiles;

import PaooGame.Graphics.Assets;

import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;
/**
 * Clasa {@code TileManager} gestionează inițializarea șiconfigurarea dalelelor (tiles) pentru fiecare nivel al jocului.
 * Include funcționalități pentru resetarea și încărcarea dalelor, precum și pentru aplicarea proprietăților (ex. solid).
 */
public class TileManager {
    /**
     * Inițializează dalele pentru un anumit nivel
     * Încarcă dalele din tileset și stabilește care dintre ele sunt solide, pe baza unui fișier JSON specific nivelului.
     *
     * @param level Nivelul jocului pentru care se face inițializarea.
     */
    public static void Init(int level) {
        try {
            // Resetăm toate tile-urile înainte de a încărca noi tile-uri
            Tile.resetTiles();
//            System.out.println("Tile-uri resetate pentru nivelul " + level);
            // Încarcă tile-urile normale
            Tile.loadTilesFromTileset(Assets.tileset);
            // Încarcă proprietățile solide din fișierul JSON al tileset-ului
            if (level == 1) {
                loadSolidTiles("res/tileset-properties/interior.json");
            } else if (level == 2) {
                loadSolidTiles("res/tileset-properties/castle.json");
            } else if (level == 3) {
                loadSolidTiles("res/tileset-properties/exterior.json");
            }
        } catch (Exception e) {
            System.err.println("Eroare la initializarea TileManagerului la level-ul" + level);
            e.printStackTrace();
        }
    }
    /**
     * Încarcă informațiile despre dalele solide dintr-un fișier JSON.
     * <p>
     * JSON-ul trebuie să conțină un array de tile-uri, fiecare având o proprietate `"solid"` setată pe `true`
     * dacă tile-ul este solid.
     *
     * @param path Calea către fișierul JSON cu proprietăți de dale.
     */
    private static void loadSolidTiles(String path) {
        try {
            // Citește conținutul fișierului JSON
            String content = new String(Files.readAllBytes(Paths.get(path)));
            // Parsează JSON-ul
            JSONObject tileset = new JSONObject(content);
            JSONArray tiles = tileset.getJSONArray("tiles");

            // Parcurge toate tile-urile definite în JSON
            for (int i = 0; i < tiles.length(); i++) {
                JSONObject tile = tiles.getJSONObject(i);
                int id = tile.getInt("id");
                // Verifică dacă tile-ul are proprietăți definite
                if (tile.has("properties")) {
                    JSONArray properties = tile.getJSONArray("properties");
                    // Caută proprietatea "solid" și setează tile-ul ca fiind solid
                    for (int j = 0; j < properties.length(); j++) {
                        JSONObject prop = properties.getJSONObject(j);
                        if (prop.getString("name").equals("solid") && prop.getBoolean("value")) {
                            if (Tile.tiles[id] != null) {
                                Tile.tiles[id].SetIsSolid(true);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Eroare la încărcarea proprietăților tileset: " + path);
            e.printStackTrace();
        }
    }
}