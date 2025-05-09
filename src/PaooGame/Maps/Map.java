package PaooGame.Maps;

import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;
import PaooGame.Tiles.TileManager;
import PaooGame.GameWindow.Camera;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLOutput;
import java.util.Scanner;

/*! \class public class Map
    \brief Implementeaza notiunea de harta a jocului.
 */
public class Map {
    private RefLinks refLink;   /*!< O referinte catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.*/
    private int width;          /*!< Latimea hartii in numar de dale.*/
    private int height;         /*!< Inaltimea hartii in numar de dale.*/
    private int[][] baseLayer;     /*!< Referinta catre o matrice cu codurile dalelor ce vor construi harta.*/
    private int[][] objectLayer;
    private int[][] objectLayer2;

    /*! \fn public Map(RefLinks refLink)
        \brief Constructorul de initializare al clasei.

        \param refLink O referinte catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.
     */
    public Map(RefLinks refLink, String mapName) {
        /// Retine referinta "shortcut".
        this.refLink = refLink;
        ///incarca harta de start. Functia poate primi ca argument id-ul hartii ce poate fi incarcat.
        LoadWorld(mapName);
        System.out.println(width + "x" + height);
    }

    /*! \fn public  void Update()
        \brief Actualizarea hartii in functie de evenimente (un copac a fost taiat)
     */
    public void Update() {

    }

    /*! \fn public void Draw(Graphics g)
        \brief Functia de desenare a hartii.

        \param g Contextl grafi in care se realizeaza desenarea.
     */
    public void Draw(Graphics g) {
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
            }
        }
    }

    /*! \fn public Tile GetTile(int x, int y)
        \brief Intoarce o referinta catre dala aferenta codului din matrice de dale.

        In situatia in care dala nu este gasita datorita unei erori ce tine de cod dala, coordonate gresite etc se
        intoarce o dala predefinita (ex. grassTile, mountainTile)
     */
    public Tile GetBaseTile(int x, int y) {
        if (x < 0 || y < 0 || x >= baseLayer.length || y >= baseLayer[0].length) {
            return Tile.tiles[0];
        }
        Tile t = Tile.tiles[baseLayer[x][y]];
        if (t == null) {
            return Tile.tiles[0];
        }
        return t;
    }

    public Tile GetObjectTile(int x, int y, int[][] layer) {
        if (x < 0 || y < 0 || x >= layer.length || y >= layer[0].length) {
            return null;
        }
        int tileId = layer[x][y];
        if (tileId == -1) {
            return null; // Sau un EmptyTile, dacă preferi
        }

        Tile t = Tile.tiles[tileId];
        return (t != null) ? t : null;
    }

    /*! \fn private void LoadWorld()
        \brief Functie de incarcare a hartii jocului.
        Aici se poate genera sau incarca din fisier harta. Momentan este incarcata static.
     */
    private void LoadWorld(String mapName) {
        //atentie latimea si inaltimea trebuiesc corelate cu dimensiunile ferestrei sau
        //se poate implementa notiunea de camera/cadru de vizualizare al hartii
        int[] size = readMapSize("res/maps/" + mapName + "/map01.txt"); // <- citește width și height
        System.out.println("Încărcare hartă: " + mapName);

        ///Se stabileste latimea hartii in numar de dale.
        width = size[0];
        ///Se stabileste inaltimea hartii in numar de dale
        height = size[1];

        System.out.println("Dimensiuni hartă: " + width + "x" + height);

        ///Se construieste matricea de coduri de dale
        baseLayer = new int[width][height];
        objectLayer = new int[width][height];
        objectLayer2 = new int[width][height];
        LoadTileMatrix("res/maps/" + mapName + "/map01.txt", baseLayer);
        LoadTileMatrix("res/maps/" + mapName + "/map02.txt", objectLayer);
        LoadTileMatrix("res/maps/" + mapName + "/map03.txt", objectLayer2);
    }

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

    public int GetWidth() {
        return width;
    }

    public int GetHeight() {
        return height;
    }

    public void SetWidth(int width) {
        this.width = width;
    }

    public void SetHeight(int height) {
        this.height = height;
    }

    /**
     * Verifică dacă un tile specific dintr-un layer este solid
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
     * Verifică coliziunea pentru un dreptunghi (entitate/jucător)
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