package PaooGame.Tiles;

import PaooGame.Graphics.Assets;

public class TileManager {
    public static Tile floor = new Tile(Assets.floor, 0);
    public static Tile invisible = new Tile(Assets.invizibleTile, 99);
    public static Tile carpetTopLeft = new Tile(Assets.carpetTopLeft, 1);
    public static Tile carpetTopMiddle = new Tile(Assets.carpetTopMiddle, 2);
    public static Tile carpetTopRight = new Tile(Assets.carpetTopRight, 3);
    public static Tile carpetBottomLeft = new Tile(Assets.carpetBottomLeft, 4);
    public static Tile carpetBottomMiddle = new Tile(Assets.carpetBottomMiddle, 5);
    public static Tile carpetBottomRight = new Tile(Assets.carpetBottomRight, 6);


    public static Tile wall= new SolidTile(Assets.wall, 13);
    public static Tile libraryTopLeft = new SolidTile(Assets.libraryTopLeft, 7);
    public static Tile libraryTopRight = new SolidTile(Assets.libraryTopRight, 8);
    public static Tile libraryBottomLeft = new SolidTile(Assets.libraryBottomLeft, 9);
    public static Tile libraryBottomRight = new SolidTile(Assets.libraryBottomRight, 10);
    public static Tile libraryTopBooks1 = new SolidTile(Assets.libraryTopWithBooks1, 11);
    public static Tile libraryTopBooks2 = new SolidTile(Assets.libraryTopWithBooks2, 12);
    public static Tile libraryTop = new SolidTile(Assets.libraryTop, 14);
    public static Tile libraryBottom = new SolidTile(Assets.libraryBottom, 15);


    public static Tile chairFront = new SolidTile(Assets.chairFront, 16);
    public static Tile chairBack = new SolidTile(Assets.chairBack, 17);
    public static Tile chairLeft = new SolidTile(Assets.chairLeft, 18);
    public static Tile chairRight = new SolidTile(Assets.chairRight, 19);

    public static Tile bedTopLeft = new SolidTile(Assets.bedTopLeft, 20);
    public static Tile bedTopRight = new SolidTile(Assets.bedTopRight, 21);
    public static Tile bedMiddleLeft = new SolidTile(Assets.bedMiddleLeft, 22);
    public static Tile bedMiddleRight = new SolidTile(Assets.bedMiddleRight, 23);
    public static Tile bedBottomLeft = new SolidTile(Assets.bedBottomLeft, 24);
    public static Tile bedBottomRight= new SolidTile(Assets.bedBottomLeft, 25);

    public static Tile sofaFrontLeft = new SolidTile(Assets.sofaFrontLeft, 26);
    public static Tile sofaFrontRight = new SolidTile(Assets.sofaFrontRight, 27);
    public static Tile sofaTopLeft = new SolidTile(Assets.sofaTopLeft, 28);
    public static Tile sofaBottomLeft = new SolidTile(Assets.sofaBottomLeft, 29);
    public static Tile sofaTopRight = new SolidTile(Assets.sofaTopRight, 30);
    public static Tile sofaBottomRight = new SolidTile(Assets.sofaBottomRight, 31);

    public static Tile tableTop = new SolidTile(Assets.tableTop, 32);
    public static Tile tableBottom = new SolidTile(Assets.tableBottom, 33);
    public static Tile chessTable = new SolidTile(Assets.chessTable, 34);

    public static Tile chairPink = new SolidTile(Assets.chairPink, 35);
    public static Tile chairPurple = new SolidTile(Assets.chairPurple, 36);
    public static Tile tableWithPinkFlower = new SolidTile(Assets.tableWithPinkFlower, 37);
    public static Tile tableWithPurpleFlower = new SolidTile(Assets.tableWithPurpleFlower, 38);
    public static Tile deskTopLeft = new SolidTile(Assets.deskTopLeft, 39);
    public static Tile deskTopRight = new SolidTile(Assets.deskTopRight, 40);
    public static Tile deskBottomLeft = new SolidTile(Assets.deskBottomLeft, 41);
    public static Tile deskBottomRight = new SolidTile(Assets.deskBottomRight, 42);

    public static Tile bedSideLeftTop = new SolidTile(Assets.bedSideLeftTop, 43);
    public static Tile  bedSideRightTop= new SolidTile(Assets.bedSideRightTop, 44);
    public static Tile  bedSideLeftBottom=new SolidTile(Assets.bedSideLeftBottom, 45);
    public static Tile  bedSideRightBottom= new SolidTile(Assets.bedSideRightBottom, 46);
    public static Tile  deerTopLeft= new SolidTile(Assets.deerTopLeft, 47);
    public static Tile  deerTopRight=new SolidTile(Assets.deerTopRight, 48);
    public static Tile  deerBottomLeft= new SolidTile(Assets.deerBottomLeft, 49);
    public static Tile  dearBottomRight=new SolidTile(Assets.deerBottomRight, 50);
    public static Tile pictureTop= new SolidTile(Assets.pictureTop, 51);
    public static Tile  pictureBottom= new SolidTile(Assets.pictureBottom, 52);
    public static Tile  makeupTableTop= new SolidTile(Assets.makeupTableTop, 53);
    public static Tile  makeupTableBottom= new SolidTile(Assets.makeupTableBottom, 54);

    public static Tile  cornerTopLeft = new SolidTile(Assets.cornerTopLeft, 55);
    public static Tile  cornerTopRight= new SolidTile(Assets.cornerTopRight, 56);
    public static Tile cornerTop= new SolidTile(Assets.cornerTop, 57);
    public static Tile  cornerBottomLeft= new SolidTile(Assets.cornerBottomLeft, 58);
    public static Tile  cornerBottomRight= new SolidTile(Assets.cornerBottomRight, 59);
    public static Tile cornerBottom= new SolidTile(Assets.cornerBottom, 60);
    public static Tile cornerLeft= new SolidTile(Assets.cornerLeft, 61);
    public static Tile cornerRight= new SolidTile(Assets.cornerRight, 62);

    public static Tile miniDeskLeft= new SolidTile(Assets.miniDeskLeft, 63);
    public static Tile miniDeskMiddle= new SolidTile(Assets.miniDeskMiddle, 64);
    public static Tile miniDeskRight = new SolidTile(Assets.miniDeskRight, 65);

    public static Tile horizontalTableTopLeft = new SolidTile(Assets.horizontalTableTopLeft, 66);
    public static Tile horizontalTableTopRight = new SolidTile(Assets.horizontalTableTopRight, 67);
    public static Tile horizontalTableBottomLeft = new SolidTile(Assets.horizontalTableBottomLeft, 68);
    public static Tile horizontalTableBottomRight = new SolidTile(Assets.horizontalTableBottomRight, 69);

    public static Tile clockTop = new SolidTile(Assets.clockTop, 70);
    public static Tile clockBottom = new SolidTile(Assets.clockBottom, 71);

    public static Tile diningTableTopLeft = new SolidTile(Assets.diningTableTopLeft, 72);
    public static Tile diningTableTopRight = new SolidTile(Assets.diningTableTopRight, 73);
    public static Tile diningTableMiddleLeft = new SolidTile(Assets.diningTableMiddleLeft, 74);
    public static Tile diningTableMiddleRight = new SolidTile(Assets.diningTableMiddleRight, 75);
    public static Tile diningTableBottomLeft = new SolidTile(Assets.diningTableBottomLeft, 76);
    public static Tile diningTableBottomRight = new SolidTile(Assets.diningTableBottomRight, 77);

    public static Tile diningChairLeft = new SolidTile(Assets.diningChairLeft, 78);
    public static Tile diningChairRight = new SolidTile(Assets.diningChairRight, 79);

    public static Tile deskReversedTopLeft = new SolidTile(Assets.deskReversedTopLeft, 80);
    public static Tile deskReversedTopRight = new SolidTile(Assets.deskReversedTopRight, 81);
    public static Tile deskReversedBottomLeft = new SolidTile(Assets.deskReversedBottomLeft, 82);
    public static Tile deskReversedBottomRight = new SolidTile(Assets.deskReversedBottomRight, 83);

    public static Tile picture = new SolidTile(Assets.picture, 84);

    public static Tile counterBottom = new SolidTile(Assets.counterBottom, 85);
    public static Tile counterTopDown = new SolidTile(Assets.counterTopDown, 86);
    public static Tile counterBottomLefy = new SolidTile(Assets.counterBottomLeft, 87);
    public static Tile counterTopLeft = new SolidTile(Assets.counterTopLeft, 88);
    public static Tile counterTopCorner = new SolidTile(Assets.counterTopCorner, 89);
    public static Tile barChair = new SolidTile(Assets.barChair, 90);
}
