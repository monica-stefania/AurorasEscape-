package PaooGame.Graphics;

import java.awt.image.BufferedImage;

/*! \class public class Assets
    \brief Clasa incarca fiecare element grafic necesar jocului.

    Game assets include tot ce este folosit intr-un joc: imagini, sunete, harti etc.
 */
public class Assets
{
    /// Referinte catre elementele grafice (dale) utilizate in joc.
    public static BufferedImage princessLeft1,princessRight1,princessFront1,princessBack1;
    public static BufferedImage princessLeft2,princessRight2,princessFront2,princessBack2;
    public static BufferedImage princessLeft3,princessRight3,princessFront3,princessBack3;
    public static BufferedImage princessLeft4,princessRight4,princessFront4, princessBack4;

    public static BufferedImage libraryTopLeft;
    public static BufferedImage libraryBottomLeft;
    public static BufferedImage libraryTopRight;
    public static BufferedImage libraryBottomRight;
    public static BufferedImage libraryTop, libraryTopWithBooks1, libraryTopWithBooks2;
    public static BufferedImage libraryBottom;

    public static BufferedImage chessTable;

    public static BufferedImage chairFront;
    public static BufferedImage chairBack;
    public static BufferedImage chairLeft;
    public static BufferedImage chairRight;

    public static BufferedImage floor;
    public static BufferedImage wall;
    public static BufferedImage carpetTopLeft, carpetTopMiddle, carpetTopRight, carpetBottomLeft, carpetBottomMiddle, carpetBottomRight;
    public static BufferedImage bedTopLeft, bedTopRight, bedMiddleLeft, bedMiddleRight, bedBottomLeft, bedBottomRight;
    public static BufferedImage sofaFrontLeft, sofaFrontRight;
    public static BufferedImage sofaTopLeft, sofaBottomLeft, sofaTopRight, sofaBottomRight;
    public static BufferedImage tableTop, tableBottom;
    public static BufferedImage invizibleTile;
    public static BufferedImage chairPink, chairPurple, tableWithPinkFlower, tableWithPurpleFlower, deskTopLeft, deskTopRight, deskBottomLeft, deskBottomRight;
    public static BufferedImage bedSideLeftTop, bedSideRightTop,bedSideLeftBottom, bedSideRightBottom;
    public static BufferedImage deerTopLeft, deerTopRight, deerBottomLeft, deerBottomRight;
    public static BufferedImage pictureTop, pictureBottom,picture;
    public static BufferedImage makeupTableTop, makeupTableBottom;
    public static BufferedImage cornerTopLeft, cornerTopRight, cornerTop, cornerBottomLeft, cornerBottomRight, cornerBottom, cornerLeft, cornerRight;
    public static BufferedImage miniDeskLeft, miniDeskMiddle, miniDeskRight;
    public static BufferedImage horizontalTableBottomRight, horizontalTableBottomLeft, horizontalTableTopLeft, horizontalTableTopRight;
    public static BufferedImage clockTop,clockBottom;
    public static BufferedImage diningTableTopLeft,diningTableTopRight,diningTableMiddleLeft,diningTableMiddleRight,diningTableBottomLeft,diningTableBottomRight;
    public static BufferedImage diningChairLeft, diningChairRight;
    public static BufferedImage deskReversedTopRight,deskReversedTopLeft,deskReversedBottomLeft,deskReversedBottomRight;
    public static BufferedImage counterBottom,counterTopDown,counterBottomLeft,counterTopLeft,counterTopCorner,barChair;
    /*! \fn public static void Init()
        \brief Functia initializaza referintele catre elementele grafice utilizate.

        Aceasta functie poate fi rescrisa astfel incat elementele grafice incarcate/utilizate
        sa fie parametrizate. Din acest motiv referintele nu sunt finale.
     */
    public static void Init()
    {
        /// Se creaza temporar un obiect SpriteSheet initializat prin intermediul clasei ImageLoader
        SpriteSheet furniture = new SpriteSheet(ImageLoader.LoadImage("/textures/furniture.png"));
        SpriteSheet princessSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/princess.png"));
        SpriteSheet floorSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/floor-walls.png"));
        SpriteSheet house_inside = new SpriteSheet(ImageLoader.LoadImage("/textures/house_inside.png"));

        /// Se obtin subimaginile corespunzatoare elementelor necesare.
        libraryTopLeft = furniture.crop(0, 7);
        libraryBottomLeft = furniture.crop(0, 8);
        libraryTopRight = furniture.crop(1, 7);
        libraryBottomRight = furniture.crop(1, 8);
        libraryTop= furniture.crop(2, 7);
        libraryBottom = furniture.crop(2, 8);
        libraryTopWithBooks1= furniture.crop(3,7);
        libraryTopWithBooks2=furniture.crop(4,7);

        floor = floorSheet.crop(21, 0);

        carpetTopLeft = floorSheet.crop(13, 0);
        carpetTopMiddle=floorSheet.crop(14,0);
        carpetTopRight=floorSheet.crop(15,0);
        carpetBottomLeft=floorSheet.crop(16,0);
        carpetBottomMiddle=floorSheet.crop(17,0);
        carpetBottomRight=floorSheet.crop(18,0);

        princessLeft1 = princessSheet.crop(0, 1);
        princessRight1 = princessSheet.crop(0, 3);
        princessFront1 = princessSheet.crop(0, 2);
        princessBack1 = princessSheet.crop(0, 0);

        princessLeft2 = princessSheet.crop(1, 1);
        princessRight2 = princessSheet.crop(1, 3);
        princessFront2 = princessSheet.crop(1, 2);
        princessBack2 = princessSheet.crop(1, 0);

        princessLeft3 = princessSheet.crop(2, 1);
        princessRight3 = princessSheet.crop(2, 3);
        princessFront3 = princessSheet.crop(2, 2);
        princessBack3 = princessSheet.crop(2, 0);

        princessLeft4 = princessSheet.crop(3, 1);
        princessRight4 = princessSheet.crop(3, 3);
        princessFront4 = princessSheet.crop(3, 2);
        princessBack4 = princessSheet.crop(3, 0);

        chessTable = furniture.crop(4, 2);

        chairFront = furniture.crop(2, 2);
        chairBack = furniture.crop(3, 2);
        chairLeft = furniture.crop(3, 3);
        chairRight = furniture.crop(2,3);

        wall = floorSheet.crop(20,0);

        bedTopLeft=furniture.crop(6, 4);
        bedTopRight= furniture.crop(7,4);
        bedMiddleLeft= furniture.crop(6,5);
        bedMiddleRight=furniture.crop(7,5);
        bedBottomLeft=furniture.crop(6,6);
        bedBottomRight=furniture.crop(6,7);

        sofaFrontLeft=furniture.crop(0,2);
        sofaFrontRight=furniture.crop(1,2);
        sofaTopLeft=furniture.crop(0,3);
        sofaBottomLeft=furniture.crop(0,4);
        sofaTopRight=furniture.crop(1,3);
        sofaBottomRight=furniture.crop(1,4);
        tableTop=furniture.crop(7,2);
        tableBottom=furniture.crop(7,3);
        invizibleTile = furniture.crop(0,0);

        chairPink = furniture.crop(2,4);
        chairPurple = furniture.crop(3,4);
        tableWithPinkFlower = furniture.crop(6,2);
        tableWithPurpleFlower = furniture.crop(6,3);
        deskTopLeft = furniture.crop(3,0);
        deskTopRight = furniture.crop(4,0);
        deskBottomLeft = furniture.crop(3,1);
        deskBottomRight = furniture.crop(4,1);
        deskReversedTopLeft = furniture.crop(5,0);
        deskReversedTopRight = furniture.crop(6,0);
        deskReversedBottomLeft = furniture.crop(5,1);
        deskReversedBottomRight = furniture.crop(6,1);
        horizontalTableTopLeft = furniture.crop(1,0);
        horizontalTableTopRight = furniture.crop(2,0);
        horizontalTableBottomLeft = furniture.crop(1,1);
        horizontalTableBottomRight = furniture.crop(2,1);

        bedSideLeftTop = furniture.crop(0,5);
        bedSideRightTop= furniture.crop(1,5);
        bedSideLeftBottom= furniture.crop(0,6);
        bedSideRightBottom= furniture.crop(1,6);
        deerTopLeft= furniture.crop(0,9);
        deerTopRight= furniture.crop(1,9);
        deerBottomLeft= furniture.crop(0,10);
        deerBottomRight= furniture.crop(1,10);
        pictureTop= furniture.crop(2,9);
        pictureBottom= furniture.crop(2,10);
        picture= furniture.crop(3,9);
        makeupTableTop= furniture.crop(4,9);
        makeupTableBottom= furniture.crop(4,10);
        miniDeskLeft= furniture.crop(5,7);
        miniDeskMiddle= furniture.crop(4,8);
        miniDeskRight= furniture.crop(5,8);
        clockTop = furniture.crop(2,5);
        clockBottom = furniture.crop(2,6);

        cornerTopLeft = floorSheet.crop(12,0);
        cornerTopRight= floorSheet.crop(5,0);
        cornerTop= floorSheet.crop(7,0);
        cornerBottomLeft= floorSheet.crop(10,0);
        cornerBottomRight= floorSheet.crop(8,0);
        cornerBottom= floorSheet.crop(9,0);
        cornerLeft= floorSheet.crop(11,0);
        cornerRight= floorSheet.crop(6,0);

        diningTableTopLeft = house_inside.crop(4,5);
        diningTableTopRight=house_inside.crop(5,5);
        diningTableMiddleLeft=house_inside.crop(4,6);
        diningTableMiddleRight=house_inside.crop(5,6);
        diningTableBottomLeft=house_inside.crop(4,7);
        diningTableBottomRight=house_inside.crop(5,7);
        diningChairLeft = house_inside.crop(9,5);
        diningChairRight = house_inside.crop(10,5);
        counterBottom = house_inside.crop(3,4);
        counterTopDown = house_inside.crop(3,3);
        counterBottomLeft = house_inside.crop(5,1);
        counterTopLeft = house_inside.crop(5,0);
        counterTopCorner = house_inside.crop(0,0);
        barChair = house_inside.crop(6,5);
    }
}