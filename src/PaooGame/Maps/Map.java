package PaooGame.Maps;

import PaooGame.Items.SoldierNPC;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;
import PaooGame.Tiles.TileManager;
import PaooGame.GameWindow.Camera;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLOutput;
import java.util.Scanner;

/**
 * Clasa {@code Map} reprezintă o hartă a jocului, alcătuită din mai multe layere de dale (tiles).
 * <p>
 * Conține logica de inițializare, desenare, verificare a coliziunilor și încărcare din fișiere.
 */
public class Map {
    private RefLinks refLink;
    /**
     * < O referinte catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.
     */
    private int width;
    /**
     * < Latimea hartii in numar de dale.
     */
    private int height;
    /**
     * < Inaltimea hartii in numar de dale.
     */
    private int[][] baseLayer;
    /**
     * < Referinta catre o matrice cu codurile dalelor ce vor construi harta.
     */
    private int[][] objectLayer;
    private int[][] objectLayer2;

    /**
     * Constructorul clasei {@code Map}.
     *
     * @param refLink Referință la obiectul de tip {@code RefLinks}, ce conține referințe utile în aplicație.
     * @param mapName Numele hărții care trebuie încărcată (folosit pentru a accesa fișierele de hartă).
     */
    public Map(RefLinks refLink, String mapName) {
        /// Retine referinta "shortcut".
        this.refLink = refLink;
        ///incarca harta de start. Functia poate primi ca argument id-ul hartii ce poate fi incarcat.
        LoadWorld(mapName);
    }

    /**
     * Actualizează starea hărții. (placeholder pentru viitoare modificări dinamice)
     */
    public void Update() {

    }

    /**
     * Desenează harta pe ecran, ținând cont de poziția camerei.
     *
     * @param g Obiectul grafic folosit pentru desenare.
     */
    public void Draw(Graphics g) {
        try {
            Camera camera = refLink.GetCamera();
            float xOffset = camera.getxOffset();
            float yOffset = camera.getyOffset();

            // Calculează indecșii de început și sfârșit pentru a optimiza randarea
            int startX = (int) (xOffset / Tile.TILE_WIDTH);
            int startY = (int) (yOffset / Tile.TILE_HEIGHT);
            int endX = (int) ((xOffset + refLink.GetGame().GetWidth()) / Tile.TILE_WIDTH) + 1;
            int endY = (int) ((yOffset + refLink.GetGame().GetHeight()) / Tile.TILE_HEIGHT) + 1;

            // Asigură-te că indecșii sunt în limitele hărții
            startX = Math.max(0, startX);
            startY = Math.max(0, startY);
            endX = Math.min(width, endX);
            endY = Math.min(height, endY);

            for (int y = startY; y < endY; y++) {
                for (int x = startX; x < endX; x++) {
                    try {
                        // Desenează dala de bază
                        Tile baseTile = GetBaseTile(x, y);
                        if (baseTile != null) {
                            baseTile.Draw(g, (int) (x * Tile.TILE_WIDTH - xOffset),
                                    (int) (y * Tile.TILE_HEIGHT - yOffset));
                        }

                        // Desenează obiectul deasupra dacă există
                        Tile objectTile = GetObjectTile(x, y, objectLayer);
                        if (objectTile != null) {
                            objectTile.Draw(g, (int) (x * Tile.TILE_WIDTH - xOffset),
                                    (int) (y * Tile.TILE_HEIGHT - yOffset));
                        }

                        // Desenează cel de al doilea obiect deasupra dacă există
                        Tile objectTile2 = GetObjectTile(x, y, objectLayer2);
                        if (objectTile2 != null) {
                            objectTile2.Draw(g, (int) (x * Tile.TILE_WIDTH - xOffset),
                                    (int) (y * Tile.TILE_HEIGHT - yOffset));
                        }
                    } catch (Exception e) {
                        System.err.println("Eroare la desenarea tile-ului la (" + x + "," + y + "): " + e.getMessage());
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Eroare la desenarea hărții: " + e.getMessage());
        }
    }

    /**
     * Returnează dala de bază aflată la coordonatele (x, y).
     *
     * @param x Coloana în matrice.
     * @param y Linia în matrice.
     * @return Obiect de tip {@code Tile} sau o dală default dacă indexul este invalid.
     */
    public Tile GetBaseTile(int x, int y) {
        try {
            if (x < 0 || y < 0 || x >= baseLayer.length || y >= baseLayer[0].length) {
                return Tile.tiles[0];
            }
            Tile t = Tile.tiles[baseLayer[x][y]];
            if (t == null) {
                return Tile.tiles[0];
            }
            return t;
        } catch (Exception e) {
            System.err.println("Eroare la obținerea base tile: " + e.getMessage());
            return Tile.tiles[0];
        }
    }

    /**
     * Returnează o dală dintr-un anumit layer la coordonatele (x, y).
     *
     * @param x     Coloana.
     * @param y     Linia.
     * @param layer Layer-ul din care se ia dala.
     * @return Dala sau {@code null} dacă nu există.
     */
    public Tile GetObjectTile(int x, int y, int[][] layer) {
        try {
            if (x < 0 || y < 0 || x >= layer.length || y >= layer[0].length) {
                return null;
            }
            int tileId = layer[x][y];
            if (tileId == -1) {
                return null; // Sau un EmptyTile, dacă preferi
            }

            Tile t = Tile.tiles[tileId];
            return (t != null) ? t : null;
        } catch (Exception e) {
            System.err.println("Eroare la obținerea object tile: " + e.getMessage());
            return null;
        }
    }

    /**
     * Încarcă o hartă din fișiere și construiește layerele.
     *
     * @param mapName Numele hărții.
     */
    private void LoadWorld(String mapName) {
        //atentie latimea si inaltimea trebuiesc corelate cu dimensiunile ferestrei sau
        //se poate implementa notiunea de camera/cadru de vizualizare al hartii
        try {
            int[] size = readMapSize("res/maps/" + mapName + "/map01.txt"); // <- citește width și height

            ///Se stabileste latimea hartii in numar de dale.
            width = size[0];
            ///Se stabileste inaltimea hartii in numar de dale
            height = size[1];


            ///Se construieste matricea de coduri de dale
            baseLayer = new int[width][height];
            objectLayer = new int[width][height];
            objectLayer2 = new int[width][height];
            LoadTileMatrix("res/maps/" + mapName + "/map01.txt", baseLayer);
            LoadTileMatrix("res/maps/" + mapName + "/map02.txt", objectLayer);
            LoadTileMatrix("res/maps/" + mapName + "/map03.txt", objectLayer2);
        } catch (Exception e) {
            System.err.println("Eroare la încărcarea lumii: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Citește dimensiunea hărții din fișier.
     *
     * @param path Calea către fișierul de hartă.
     * @return Array de 2 elemente: {width, height}.
     */
    private int[] readMapSize(String path) {
        try {
            Scanner sc = new Scanner(new File(path));
            int width = sc.nextInt();
            int height = sc.nextInt();
            sc.close();
            return new int[]{width, height};
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return new int[]{30, 20}; // fallback
        }
    }

    /**
     * Încarcă conținutul unei matrice de tile-uri dintr-un fișier.
     *
     * @param path   Calea către fișier.
     * @param matrix Matricea în care se vor încărca valorile.
     */
    private void LoadTileMatrix(String path, int[][] matrix) {
        try {
            Scanner sc = new Scanner(new File(path));
            sc.nextInt(); // ignoră width
            sc.nextInt(); // ignoră height
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    if (sc.hasNextInt()) {
                        matrix[x][y] = sc.nextInt();
                    }
                }
            }
            sc.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * @return Lățimea hărții în tile-uri.
     */
    public int GetWidth() {
        return width;
    }

    /**
     * @return Înălțimea hărții în tile-uri.
     */
    public int GetHeight() {
        return height;
    }

    /**
     * @param width Lățimea de setat pentru hartă.
     */
    public void SetWidth(int width) {
        this.width = width;
    }

    /**
     * @param height Înălțimea de setat pentru hartă.
     */
    public void SetHeight(int height) {
        this.height = height;
    }

    /**
     * Verifică dacă un tile este solid.
     *
     * @param x     Coordonata x în tile-uri.
     * @param y     Coordonata y în tile-uri.
     * @param layer Layer-ul în care se caută.
     * @return {@code true} dacă dala este solidă.
     */
    private boolean isTileSolid(int x, int y, int[][] layer) {
        if (x < 0 || y < 0 || x >= layer.length || y >= layer[0].length) {
            return true; // Consideră marginile hărții ca solide
        }

        int tileId = layer[x][y];
        if (tileId == -1) {
            return false; // -1 reprezintă absența unui tile
        }

        Tile tile = Tile.tiles[tileId];
        return tile != null && tile.GetIsSolid();
    }


    /**
     * Verifică dacă un dreptunghi se ciocnește de dale solide de pe hartă.
     *
     * @param bounds Dreptunghiul de coliziune (de exemplu, al jucătorului).
     * @return {@code true} dacă există coliziune.
     */
    public boolean checkCollision(Rectangle bounds) {
        // Verifică marginile hărții
        if (bounds.x < 0 || bounds.y < 0 ||
                bounds.x + bounds.width > width * Tile.TILE_WIDTH ||
                bounds.y + bounds.height > height * Tile.TILE_HEIGHT) {
            return true;
        }

        // Converteste coordonatele în tile-uri
        int startX = bounds.x / Tile.TILE_WIDTH;
        int startY = bounds.y / Tile.TILE_HEIGHT;
        int endX = (bounds.x + bounds.width) / Tile.TILE_WIDTH;
        int endY = (bounds.y + bounds.height) / Tile.TILE_HEIGHT;

        // Verifică fiecare tile din aria entității
        for (int y = startY; y <= endY; y++) {
            for (int x = startX; x <= endX; x++) {
                // Verifică toate cele 3 layere
                if (isTileSolid(x, y, baseLayer) ||
                        isTileSolid(x, y, objectLayer) ||
                        isTileSolid(x, y, objectLayer2)) {
                    return true;
                }
            }
        }
        return false;
    }
}