package PaooGame.Tiles;

import PaooGame.Graphics.Assets;

import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TileManager {
    // Inițializează toate tile-urile la începutul jocului
    public static void Init(int level) {
       try {
           // Resetăm toate tile-urile înainte de a încărca noi tile-uri
           Tile.resetTiles();
           System.out.println("Tile-uri resetate pentru nivelul " + level);
           // Încarcă tile-urile normale
           Tile.loadTilesFromTileset(Assets.tileset, Assets.TILES_PER_ROW);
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
    private static void loadSolidTiles(String path) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(path)));
            JSONObject tileset = new JSONObject(content);
            JSONArray tiles = tileset.getJSONArray("tiles");

            for (int i = 0; i < tiles.length(); i++) {
                JSONObject tile = tiles.getJSONObject(i);
                int id = tile.getInt("id");

                if (tile.has("properties")) {
                    JSONArray properties = tile.getJSONArray("properties");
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