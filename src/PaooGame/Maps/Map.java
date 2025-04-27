package PaooGame.Maps;

import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;
import PaooGame.Tiles.TileManager;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*! \class public class Map
    \brief Implementeaza notiunea de harta a jocului.
 */
public class Map
{
    private RefLinks refLink;   /*!< O referinte catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.*/
    private int width;          /*!< Latimea hartii in numar de dale.*/
    private int height;         /*!< Inaltimea hartii in numar de dale.*/
    private int [][] baseLayer;     /*!< Referinta catre o matrice cu codurile dalelor ce vor construi harta.*/
    private int [][] objectLayer;
    private int [][] objectLayer2;
    /*! \fn public Map(RefLinks refLink)
        \brief Constructorul de initializare al clasei.

        \param refLink O referinte catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.
     */
    public Map(RefLinks refLink)
    {
        /// Retine referinta "shortcut".
        this.refLink = refLink;
        ///incarca harta de start. Functia poate primi ca argument id-ul hartii ce poate fi incarcat.
        LoadWorld();
    }

    /*! \fn public  void Update()
        \brief Actualizarea hartii in functie de evenimente (un copac a fost taiat)
     */
    public  void Update()
    {

    }

    /*! \fn public void Draw(Graphics g)
        \brief Functia de desenare a hartii.

        \param g Contextl grafi in care se realizeaza desenarea.
     */
    public void Draw(Graphics g)
    {
        double cameraX = refLink.GetCamera().GetX();
        double cameraY = refLink.GetCamera().GetY();
        double scale = refLink.GetCamera().getScale();

        // Calculează de unde începi și unde termini să desenezi, bazat pe poziția camerei
        int startX = (int)(cameraX / Tile.TILE_WIDTH);
        int startY = (int)(cameraY / Tile.TILE_HEIGHT);
        int endX = (int)((cameraX + refLink.GetGame().GetWidth()) / Tile.TILE_WIDTH) + 1;
        int endY = (int)((cameraY + refLink.GetGame().GetHeight())  / Tile.TILE_HEIGHT) + 1;

        // Ne asigurăm că nu ieșim din matricea hărții
        startX = Math.max(0, startX);
        startY = Math.max(0, startY);
        endX = Math.min(width, endX);
        endY = Math.min(height, endY);


        //Se parcurge matricea de dale (codurile aferente) si se deseneaza harta respectiva
        for(int y = startY; y < endY; y++)
        {
            for(int x = startX; x < endX; x++)
            {
                //Calculeaza coordonatele corecte in raport cu camera
                int drawX = (int) ((x * Tile.TILE_WIDTH - cameraX));
                int drawY = (int) ((y * Tile.TILE_HEIGHT - cameraY));

                // Desenează dala de bază
                Tile baseTile = GetBaseTile(x, y);
                if (baseTile != null) {
                    baseTile.Draw(g, drawX, drawY);
                }

                /// Desenează obiectul deasupra dacă există
                Tile objectTile = GetObjectTile(x, y, objectLayer);
                if (objectTile != null) {
                    objectTile.Draw(g, drawX, drawY);
                }

                // Desenează cel de al doilea obiect deasupra dacă există
                Tile objectTile2 = GetObjectTile(x, y, objectLayer2);
                if (objectTile2 != null) {
                    objectTile2.Draw(g, drawX, drawY);
                }

            }
        }
    }

    /*! \fn public Tile GetTile(int x, int y)
        \brief Intoarce o referinta catre dala aferenta codului din matrice de dale.

        In situatia in care dala nu este gasita datorita unei erori ce tine de cod dala, coordonate gresite etc se
        intoarce o dala predefinita (ex. grassTile, mountainTile)
     */
    public Tile GetBaseTile(int x, int y)
    {
        if(x < 0 || y < 0 || x >= width || y >= height)
        {
            return TileManager.floor;
        }
        Tile t = Tile.tiles[baseLayer[x][y]];
        if(t == null)
        {
            return TileManager.floor;
        }
        return t;
    }
    public Tile GetObjectTile(int x, int y, int[][] layer)
    {
        if(x < 0 || y < 0 || x >= width || y >= height)
        {
            return null;
        }
        if (layer[x][y] != 0) { // Presupunem că 0 indică absența unui obiect
            Tile t = Tile.tiles[layer[x][y]];
            return t;
        }
        return null;
    }
    /*! \fn private void LoadWorld()
        \brief Functie de incarcare a hartii jocului.
        Aici se poate genera sau incarca din fisier harta. Momentan este incarcata static.
     */
    private void LoadWorld()
    {
        //atentie latimea si inaltimea trebuiesc corelate cu dimensiunile ferestrei sau
        //se poate implementa notiunea de camera/cadru de vizualizare al hartii
        ///Se stabileste latimea hartii in numar de dale.
        width = 30;
        ///Se stabileste inaltimea hartii in numar de dale
        height = 20;
        ///Se construieste matricea de coduri de dale
        baseLayer = new int[width][height];
        objectLayer = new int[width][height];
        objectLayer2 = new int[width][height];
        LoadTileMatrix("res/map/map01.txt", baseLayer);
        LoadTileMatrix("res/map/map02.txt", objectLayer);
        LoadTileMatrix("res/map/map03.txt", objectLayer2);
    }
    private void LoadTileMatrix(String path, int [][] matrix){
        try {
            Scanner sc = new Scanner(new File(path));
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

    /*! \fn private int MiddleEastMap(int x ,int y)
        \brief O harta incarcata static.

        \param x linia pe care se afla codul dalei de interes.
        \param y coloana pe care se afla codul dalei de interes.
     */
    /*private int MiddleEastMap(int x ,int y)
    {
        ///Definire statica a matricei de coduri de dale.
        final int map[][] = {
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}};
        return map[x][y];
    }

     */
}
