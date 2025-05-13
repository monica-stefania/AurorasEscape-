package PaooGame.Tiles;

import java.awt.*;
import java.awt.image.BufferedImage;

/** \class public class Tile
    \brief Retine toate dalele intr-un vector si ofera posibilitatea regasirii dupa un id.
 */
public class Tile
{
    public static final int NO_TILES   = 1000;
    public static Tile[] tiles          = new Tile[NO_TILES];       /**< Vector de referinte de tipuri de dale.*/
    public static final int TILE_WIDTH  = 48;                       /**< Latimea unei dale.*/
    public static final int TILE_HEIGHT = 48;                       /**< Inaltimea unei dale.*/
    protected BufferedImage img;                                    /**< Imaginea aferenta tipului de dala.*/
    protected final int id;                                         /**< Id-ul unic aferent tipului de dala.*/
    protected boolean isSolid;                                      /**< Dala daca este solida sau nu (pentru coliziuni).*/

    /** \fn public Tile(BufferedImage image, int idd)
        \brief Constructorul aferent clasei.

        \param image Imaginea corespunzatoare dalei.
        \param id Id-ul dalei.
     */
    public Tile(BufferedImage image, int idd) {
        img = image;
        id = idd;
        isSolid = false;
        tiles[id] = this;
    }
    /** \fn public void Update()
        \brief Actualizeaza proprietatile dalei.
     */
    public void Update()
    {

    }

    /** \fn public void Draw(Graphics g, int x, int y)
        \brief Deseneaza in fereastra dala.

        \param g Contextul grafic in care sa se realizeze desenarea
        \param x Coordonata x in cadrul ferestrei unde sa fie desenata dala
        \param y Coordonata y in cadrul ferestrei unde sa fie desenata dala
     */
    public void Draw(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_WIDTH, TILE_HEIGHT, null);
    }

    /** \fn public boolean GetIsSolid()
        \brief Returneaza proprietatea de dala solida (supusa coliziunilor) sau nu.
     */
    public boolean GetIsSolid()
    {
        return isSolid;
    }
    /** \fn public boolean SetIsSolid(boolean solid)
     \brief Seteaza proprietatea de dala solida (supusa coliziunilor) sau nu.
     */
    public void SetIsSolid(boolean solid) {
        isSolid = solid;
    }

    /** \fn public int GetId()
        \brief Returneaza id-ul dalei.
     */
    public int GetId()
    {
        return id;
    }

    /** \fn public static void loadTilesFromTileset(BufferedImage tileset)
     * @param tileset Imaginea tilesetului
     */
    public static void loadTilesFromTileset(BufferedImage tileset){
        int tileCount = 0;
        for (int y = 0; y < tileset.getHeight(); y += TILE_HEIGHT) {
            for (int x = 0; x < tileset.getWidth() && tileCount < NO_TILES; x += TILE_WIDTH) {
                BufferedImage tileImg = tileset.getSubimage(x, y, TILE_WIDTH, TILE_HEIGHT);
                new Tile(tileImg, tileCount);
                tileCount++;
            }
        }
    }
    /**
     * Reseteaza toate dalele.
     */
    public static void resetTiles() {
        for (int i = 0; i < tiles.length; i++) {
            tiles[i] = null;
        }
    }
}