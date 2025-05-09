package PaooGame.Items;

import java.awt.*;
import java.awt.image.BufferedImage;

import PaooGame.GameWindow.Camera;
import PaooGame.RefLinks;
import PaooGame.Graphics.Assets;
import PaooGame.Tiles.Tile;

/*! \class public class Hero extends Character
    \brief Implementeaza notiunea de erou/player (caracterul controlat de jucator).

    Elementele suplimentare pe care le aduce fata de clasa de baza sunt:
        imaginea (acest atribut poate fi ridicat si in clasa de baza)
        deplasarea
        atacul (nu este implementat momentan)
        dreptunghiul de coliziune
 */
public class Hero extends Character
{
    /*! \fn public Hero(RefLinks refLink, float x, float y)
        \brief Constructorul de initializare al clasei Hero.

        \param refLink Referinta catre obiectul shortcut (obiect ce retine o serie de referinte din program).
        \param x Pozitia initiala pe axa X a eroului.
        \param y Pozitia initiala pe axa Y a eroului.
     */
    public Hero(RefLinks refLink, float x, float y)
    {
        ///Apel al constructorului clasei de baza
        super(refLink, x,y, Character.DEFAULT_CREATURE_WIDTH, Character.DEFAULT_CREATURE_HEIGHT);
        ///Seteaza imaginea de start a eroului
        ///Stabilieste pozitia relativa si dimensiunea dreptunghiului de coliziune, starea implicita(normala)
        normalBounds.x = 16;
        normalBounds.y = 16;
        normalBounds.width = 16;
        normalBounds.height = 32;

        ///Stabilieste pozitia relativa si dimensiunea dreptunghiului de coliziune, starea de atac
        attackBounds.x = 10;
        attackBounds.y = 10;
        attackBounds.width = 38;
        attackBounds.height = 38;

        BufferedImage[][] heroAssets = new BufferedImage[4][4];
        heroAssets[0] = new BufferedImage[]{Assets.princessFront1, Assets.princessFront2, Assets.princessFront3, Assets.princessFront4};
        heroAssets[1] = new BufferedImage[]{Assets.princessLeft1, Assets.princessLeft2, Assets.princessLeft3, Assets.princessLeft4};
        heroAssets[2] = new BufferedImage[]{Assets.princessRight1, Assets.princessRight2, Assets.princessRight3, Assets.princessRight4};
        heroAssets[3] = new BufferedImage[]{Assets.princessBack1, Assets.princessBack2, Assets.princessBack3, Assets.princessBack4};

        initAnimations(heroAssets);
    }

    /*! \fn public void Update()
        \brief Actualizeaza pozitia si imaginea eroului.
     */
    @Override
    public void Update()
    {
        ///Verifica daca a fost apasata o tasta
        GetInput();
        ///Actualizeaza pozitia
        Move();

        refLink.GetCamera().centerOnEntity(this);
        ///Actualizeaza imaginea
        if(xMove < 0) direction = 1; //left
        else if (xMove > 0) direction = 2; //right
        else if (yMove < 0) direction = 3; //up
        else if (yMove > 0) direction = 0; //down

        if(xMove != 0 || yMove != 0)
            updateAnimation();
        else
            animationIndex = 0;
    }


    /*! \fn private void GetInput()
        \brief Verifica daca a fost apasata o tasta din cele stabilite pentru controlul eroului.
     */
    private void GetInput()
    {
        ///Implicit eroul nu trebuie sa se deplaseze daca nu este apasata o tasta
        xMove = 0;
        yMove = 0;
        ///Verificare apasare tasta "sus"
        if(refLink.GetKeyManager().up)
        {
            yMove = -speed;
        }
        ///Verificare apasare tasta "jos"
        if(refLink.GetKeyManager().down)
        {
            yMove = speed;
        }
        ///Verificare apasare tasta "left"
        if(refLink.GetKeyManager().left)
        {
            xMove = -speed;
        }
        ///Verificare apasare tasta "dreapta"
        if(refLink.GetKeyManager().right)
        {
            xMove = speed;
        }
    }

    /*! \fn public void Draw(Graphics g)
        \brief Randeaza/deseneaza eroul in noua pozitie.

        \brief g Contextul grafi in care trebuie efectuata desenarea eroului.
     */
    @Override
    public void Draw(Graphics g)
    {
        Camera camera = refLink.GetCamera();
        g.drawImage(animations[direction][animationIndex], (int)(x - camera.getxOffset()), (int)(y - camera.getyOffset()), width, height, null);

        ///doar pentru debug daca se doreste vizualizarea dreptunghiului de coliziune altfel se vor comenta urmatoarele doua linii
        //g.setColor(Color.blue);
        //g.fillRect((int)(x + bounds.x), (int)(y + bounds.y), bounds.width, bounds.height);
    }
    @Override
    public void Move() {
        // Verificări pentru coliziunea cu marginile hărții
        float newX = x + xMove;
        float newY = y + yMove;

        // Blochează mișcarea dacă iese din hartă
        if (newX < 0) newX = 0;
        if (newY < 0) newY = 0;
        if (newX + width > refLink.GetMap().GetWidth() * Tile.TILE_WIDTH)
            newX = refLink.GetMap().GetWidth() * Tile.TILE_WIDTH - width;
        if (newY + height > refLink.GetMap().GetHeight() * Tile.TILE_HEIGHT)
            newY = refLink.GetMap().GetHeight() * Tile.TILE_HEIGHT - height;

        x = newX;
        y = newY;
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle((int)(x + bounds.x), (int)(y + bounds.y), bounds.width, bounds.height);
    }
}