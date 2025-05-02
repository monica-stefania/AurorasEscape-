package PaooGame.Tiles;

import PaooGame.Graphics.Assets;

public class TileManager {
    // Inițializează toate tile-urile la începutul jocului
    public static void Init() {
        // Încarcă tile-urile normale
        Tile.loadTilesFromTileset(Assets.tileset, Assets.TILES_PER_ROW);

        // Setează tile-urile solide (folosind ID-urile corespunzătoare)
        //setSolidTiles();
    }

    private static void setSolidTiles() {
        // Exemplu: ID-urile 13, 7-12, etc. sunt solide (adapteză la tileset-ul tău)
        int[] solidTileIds = {13, 7, 8, 9, 10, 11, 12, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90};

        for (int id : solidTileIds) {
            if (id < Tile.tiles.length && Tile.tiles[id] != null) {
                Tile.tiles[id] = new SolidTile(Tile.tiles[id].img, id);
            }
        }
    }
}

