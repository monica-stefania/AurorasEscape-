package PaooGame.Graphics;

import java.awt.image.BufferedImage;

/*! \class public class Assets
    \brief Clasa incarca fiecare element grafic necesar jocului.

    Game assets include tot ce este folosit intr-un joc: imagini, sunete, harti etc.
 */
public class Assets {

    public static final int TILE_WIDTH = 48;
    public static final int TILE_HEIGHT = 48;
    public static final int TILES_PER_ROW = 16; // Numărul de tile-uri pe un rând în tileset

    public static BufferedImage tileset; // Imaginea mare cu toate tile-urile
    public static BufferedImage princessLeft1, princessRight1, princessFront1, princessBack1;
    public static BufferedImage princessLeft2, princessRight2, princessFront2, princessBack2;
    public static BufferedImage princessLeft3, princessRight3, princessFront3, princessBack3;
    public static BufferedImage princessLeft4, princessRight4, princessFront4, princessBack4;

    public static BufferedImage princessAttackLeft1, princessAttackRight1, princessAttackFront1, princessAttackBack1;
    public static BufferedImage princessAttackLeft2, princessAttackRight2, princessAttackFront2, princessAttackBack2;
    public static BufferedImage princessAttackLeft3, princessAttackRight3, princessAttackFront3, princessAttackBack3;
    public static BufferedImage princessAttackLeft4, princessAttackRight4, princessAttackFront4, princessAttackBack4;

    public static BufferedImage soldierLeft1, soldierRight1, soldierFront1, soldierBack1;
    public static BufferedImage soldierLeft2, soldierRight2, soldierFront2, soldierBack2;
    public static BufferedImage soldierLeft3, soldierRight3, soldierFront3, soldierBack3;
    public static BufferedImage soldierLeft4, soldierRight4, soldierFront4, soldierBack4;

    public static BufferedImage key;
    public static BufferedImage healthPotion;
    public static BufferedImage oldWomanLeft1, oldWomanRight1, oldWomanFront1, oldWomanBack1;
    public static BufferedImage oldWomanLeft2, oldWomanRight2, oldWomanFront2, oldWomanBack2;
    public static BufferedImage oldWomanLeft3, oldWomanRight3, oldWomanFront3, oldWomanBack3;
    public static BufferedImage oldWomanLeft4, oldWomanRight4, oldWomanFront4, oldWomanBack4;

    public static BufferedImage skelletonLeft1, skelletonRight1, skelletonFront1, skelletonBack1;
    public static BufferedImage skelletonLeft2, skelletonRight2, skelletonFront2, skelletonBack2;
    public static BufferedImage skelletonLeft3, skelletonRight3, skelletonFront3, skelletonBack3;
    public static BufferedImage skelletonLeft4, skelletonRight4, skelletonFront4, skelletonBack4;

    public static BufferedImage skelletonAttackFront1, skelletonAttackFront2, skelletonAttackFront3, skelletonAttackFront4;
    public static BufferedImage skelletonAttackLeft1, skelletonAttackLeft2, skelletonAttackLeft3, skelletonAttackLeft4;
    public static BufferedImage skelletonAttackRight1, skelletonAttackRight2, skelletonAttackRight3, skelletonAttackRight4;
    public static BufferedImage skelletonAttackBack1, skelletonAttackBack2, skelletonAttackBack3, skelletonAttackBack4;

    public static BufferedImage princeLeft1, princeRight1, princeFront1, princeBack1;
    public static BufferedImage princeLeft2, princeRight2, princeFront2, princeBack2;
    public static BufferedImage princeLeft3, princeRight3, princeFront3, princeBack3;
    public static BufferedImage princeLeft4, princeRight4, princeFront4, princeBack4;

    public static BufferedImage princeAttackLeft1, princeAttackRight1, princeAttackFront1, princeAttackBack1;
    public static BufferedImage princeAttackLeft2, princeAttackRight2, princeAttackFront2, princeAttackBack2;
    public static BufferedImage princeAttackLeft3, princeAttackRight3, princeAttackFront3, princeAttackBack3;
    public static BufferedImage princeAttackLeft4, princeAttackRight4, princeAttackFront4, princeAttackBack4;
    public static BufferedImage lock;

    public static BufferedImage horiaLeft1, horiaRight1, horiaFront1, horiaBack1;


    /*! \fn public static void Init()
        \brief Functia initializaza referintele catre elementele grafice utilizate.

        Aceasta functie poate fi rescrisa astfel incat elementele grafice incarcate/utilizate
        sa fie parametrizate. Din acest motiv referintele nu sunt finale.
*/
    public static void Init() {
        SpriteSheet princessSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/princess.png"));
        SpriteSheet soldierSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/soldat_spritesheet.png"));
        SpriteSheet keySheet = new SpriteSheet(ImageLoader.LoadImage("/textures/key.png"));
        SpriteSheet oldWomanSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/batrana_spritesheet.png"));
        SpriteSheet skelletonSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/skelleton.png"));
        SpriteSheet princessAttackSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/slash.png"));
        SpriteSheet potion = new SpriteSheet(ImageLoader.LoadImage("/textures/potions.png"));
        SpriteSheet skelletonAttackSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/skelleton_attack.png"));
        SpriteSheet princeWalkSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/print_walk.png"));
        SpriteSheet princeSlashSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/print_slash.png"));
        SpriteSheet lockSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/lock.png"));
        SpriteSheet horiaSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/horia_spritesheet.png"));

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

        soldierLeft1 = soldierSheet.crop(0, 1);
        soldierRight1 = soldierSheet.crop(0, 3);
        soldierFront1 = soldierSheet.crop(0, 2);
        soldierBack1 = soldierSheet.crop(0, 0);

        soldierLeft2 = soldierSheet.crop(1, 1);
        soldierRight2 = soldierSheet.crop(1, 3);
        soldierFront2 = soldierSheet.crop(1, 2);
        soldierBack2 = soldierSheet.crop(1, 0);

        soldierLeft3 = soldierSheet.crop(2, 1);
        soldierRight3 = soldierSheet.crop(2, 3);
        soldierFront3 = soldierSheet.crop(2, 2);
        soldierBack3 = soldierSheet.crop(2, 0);

        soldierLeft4 = soldierSheet.crop(3, 1);
        soldierRight4 = soldierSheet.crop(3, 3);
        soldierFront4 = soldierSheet.crop(3, 2);
        soldierBack4 = soldierSheet.crop(3, 0);

        key = keySheet.crop(0, 0);
        healthPotion = potion.crop(1,1);

        oldWomanLeft1 = oldWomanSheet.crop(0, 3);
        oldWomanRight1 = oldWomanSheet.crop(0, 1);
        oldWomanFront1 = oldWomanSheet.crop(0, 2);
        oldWomanBack1 = oldWomanSheet.crop(0, 0);

        oldWomanLeft2 = oldWomanSheet.crop(1, 3);
        oldWomanRight2 = oldWomanSheet.crop(1, 1);
        oldWomanFront2 = oldWomanSheet.crop(1, 2);
        oldWomanBack2 = oldWomanSheet.crop(1, 0);

        oldWomanLeft3 = oldWomanSheet.crop(2, 3);
        oldWomanRight3 = oldWomanSheet.crop(2, 1);
        oldWomanFront3 = oldWomanSheet.crop(2, 2);
        oldWomanBack3 = oldWomanSheet.crop(2, 0);

        oldWomanLeft4 = oldWomanSheet.crop(3, 3);
        oldWomanRight4 = oldWomanSheet.crop(3, 1);
        oldWomanFront4 = oldWomanSheet.crop(3, 2);
        oldWomanBack4 = oldWomanSheet.crop(3, 0);

        skelletonLeft1 = skelletonSheet.crop(0, 3);
        skelletonRight1 = skelletonSheet.crop(0, 1);
        skelletonFront1 = skelletonSheet.crop(0, 2);
        skelletonBack1 = skelletonSheet.crop(0, 0);

        skelletonLeft2 = skelletonSheet.crop(1, 3);
        skelletonRight2 = skelletonSheet.crop(1, 1);
        skelletonFront2 = skelletonSheet.crop(1, 2);
        skelletonBack2 = skelletonSheet.crop(1, 0);

        skelletonLeft3 = skelletonSheet.crop(2, 3);
        skelletonRight3 = skelletonSheet.crop(2, 1);
        skelletonFront3 = skelletonSheet.crop(2, 2);
        skelletonBack3 = skelletonSheet.crop(2, 0);

        skelletonLeft4 = skelletonSheet.crop(3, 3);
        skelletonRight4 = skelletonSheet.crop(3, 1);
        skelletonFront4 = skelletonSheet.crop(3, 2);
        skelletonBack4 = skelletonSheet.crop(3, 0);

        princessAttackLeft1 = princessAttackSheet.crop(0, 1);
        princessAttackRight1 = princessAttackSheet.crop(0, 3);
        princessAttackFront1 = princessAttackSheet.crop(0, 2);
        princessAttackBack1 = princessAttackSheet.crop(0, 0);

        princessAttackLeft2 = princessAttackSheet.crop(1, 1);
        princessAttackRight2 = princessAttackSheet.crop(1, 3);
        princessAttackFront2 = princessAttackSheet.crop(1, 2);
        princessAttackBack2 = princessAttackSheet.crop(1, 0);

        princessAttackLeft3 = princessAttackSheet.crop(2, 1);
        princessAttackRight3 = princessAttackSheet.crop(2, 3);
        princessAttackFront3 = princessAttackSheet.crop(2, 2);
        princessAttackBack3 = princessAttackSheet.crop(2, 0);

        princessAttackLeft4 = princessAttackSheet.crop(3, 1);
        princessAttackRight4 = princessAttackSheet.crop(3, 3);
        princessAttackFront4 = princessAttackSheet.crop(3, 2);
        princessAttackBack4 = princessAttackSheet.crop(3, 0);

        skelletonAttackLeft1 = skelletonAttackSheet.crop(0,1);
        skelletonAttackRight1 = skelletonAttackSheet.crop(0,3);
        skelletonAttackFront1 = skelletonAttackSheet.crop(0, 2);
        skelletonAttackBack1 = skelletonAttackSheet.crop(0,0);

        skelletonAttackLeft2 = skelletonAttackSheet.crop(1, 1);
        skelletonAttackRight2 = skelletonAttackSheet.crop(1, 3);
        skelletonAttackFront2 = skelletonAttackSheet.crop(1, 2);
        skelletonAttackBack2 = skelletonAttackSheet.crop(1, 0);

        skelletonAttackLeft3 = skelletonAttackSheet.crop(2, 1);
        skelletonAttackRight3 = skelletonAttackSheet.crop(2, 3);
        skelletonAttackFront3 = skelletonAttackSheet.crop(2,2);
        skelletonAttackBack3 = skelletonAttackSheet.crop(2, 0);

        skelletonAttackLeft4 = skelletonAttackSheet.crop(3, 1);
        skelletonAttackRight4 = skelletonAttackSheet.crop(3, 3);
        skelletonAttackFront4 = skelletonAttackSheet.crop(3, 2);
        skelletonAttackBack4 = skelletonAttackSheet.crop(3, 3);

        princeLeft1 = princeWalkSheet.crop(0, 1);
        princeRight1 = princeWalkSheet.crop(0, 3);
        princeFront1 = princeWalkSheet.crop(0, 2);
        princeBack1 = princeWalkSheet.crop(0, 0);

        princeLeft2 = princeWalkSheet.crop(1, 1);
        princeRight2 = princeWalkSheet.crop(1, 3);
        princeFront2 = princeWalkSheet.crop(1, 2);
        princeBack2 = princeWalkSheet.crop(1, 0);

        princeLeft3 = princeWalkSheet.crop(2, 1);
        princeRight3 = princeWalkSheet.crop(2, 3);
        princeFront3 = princeWalkSheet.crop(2, 2);
        princeBack3 = princeWalkSheet.crop(2, 0);

        princeLeft4 = princeWalkSheet.crop(3, 1);
        princeRight4 = princeWalkSheet.crop(3, 3);
        princeFront4 = princeWalkSheet.crop(3, 2);
        princeBack4 = princeWalkSheet.crop(3, 0);

        princeAttackLeft1 = princeSlashSheet.crop(0, 1);
        princeAttackRight1 = princeSlashSheet.crop(0, 3);
        princeAttackFront1 = princeSlashSheet.crop(0, 2);
        princeAttackBack1 = princeSlashSheet.crop(0, 0);

        princeAttackLeft2 = princeSlashSheet.crop(1, 1);
        princeAttackRight2 = princeSlashSheet.crop(1, 3);
        princeAttackFront2 = princeSlashSheet.crop(1, 2);
        princeAttackBack2 = princeSlashSheet.crop(1, 0);

        princeAttackLeft3 = princeSlashSheet.crop(2, 1);
        princeAttackRight3 = princeSlashSheet.crop(2, 3);
        princeAttackFront3 = princeSlashSheet.crop(2, 2);
        princeAttackBack3 = princeSlashSheet.crop(2, 0);

        princeAttackLeft4 = princeSlashSheet.crop(3, 1);
        princeAttackRight4 = princeSlashSheet.crop(3, 3);
        princeAttackFront4 = princeSlashSheet.crop(3, 2);
        princeAttackBack4 = princeSlashSheet.crop(3, 0);

        lock = lockSheet.crop(0,0);

        horiaLeft1 = horiaSheet.crop(3, 1);
        horiaRight1 = horiaSheet.crop(3, 3);
        horiaFront1 = horiaSheet.crop(3, 2);
        horiaBack1 = horiaSheet.crop(3, 0);

    }
    /*! \fn public static void InitLevelTiles(int level)
        \brief Loads level-specific tileset image.
    */
    public static void InitLevelTiles(int level) {
        // Load the tileset based on the level number
        if (level == 1)
            tileset = ImageLoader.LoadImage("/textures/interior.png");
        else if (level == 2)
            tileset = ImageLoader.LoadImage("/textures/castle.png");
        else if (level == 3)
            tileset = ImageLoader.LoadImage("/textures/exterior.png");
        else
            tileset = ImageLoader.LoadImage("/textures/exterior.png"); // Default or error case
    }

}