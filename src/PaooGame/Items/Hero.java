package PaooGame.Items;

import java.awt.*;
import java.awt.image.BufferedImage;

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
    private BufferedImage[][] animations;/*!< Referinta catre imaginea curenta a eroului.*/
    private int animationIndex;
    private int animationTick;
    private int animationSpeed = 15;
    private int direction; // 0-down, 1-left, 2-right, 3-up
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

        initAnimations();
        animationIndex = 0;
        animationTick = 0;
        direction = 0;
    }

    private void initAnimations()
    {
        animations = new BufferedImage[4][4];

        animations[0][0] = Assets.princessFront1;
        animations[0][1] = Assets.princessFront2;
        animations[0][2] = Assets.princessFront3;
        animations[0][3] = Assets.princessFront4;

        // Left
        animations[1][0] = Assets.princessLeft1;
        animations[1][1] = Assets.princessLeft2;
        animations[1][2] = Assets.princessLeft3;
        animations[1][3] = Assets.princessLeft4;

        // Right
        animations[2][0] = Assets.princessRight1;
        animations[2][1] = Assets.princessRight2;
        animations[2][2] = Assets.princessRight3;
        animations[2][3] = Assets.princessRight4;

        // Up
        animations[3][0] = Assets.princessBack1;
        animations[3][1] = Assets.princessBack2;
        animations[3][2] = Assets.princessBack3;
        animations[3][3] = Assets.princessBack4;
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

    private void updateAnimation()
    {
        animationTick++;
        if(animationTick >= animationSpeed)
        {
            animationTick = 0;
            animationIndex++;
            if(animationIndex >= 4)
                animationIndex = 0;
        }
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
        // Aplică scalarea corectă la desenarea personajului
        double scale = refLink.GetCamera().getScale();
        int drawX = (int)((x - refLink.GetCamera().GetX()));
        int drawY = (int)((y - refLink.GetCamera().GetY()));

        g.drawImage(animations[direction][animationIndex], drawX, drawY, width, height, null);
        ///doar pentru debug daca se doreste vizualizarea dreptunghiului de coliziune altfel se vor comenta urmatoarele doua linii
        //g.setColor(Color.blue);
        //g.fillRect((int)(x + bounds.x), (int)(y + bounds.y), bounds.width, bounds.height);
    }
    @Override
    public void Move() {
        // Verificări pentru coliziunea cu marginile hărții
        if (x + xMove < 0 || // Coliziune cu marginea din stânga
                x + xMove + bounds.width > refLink.GetMap().GetWidth() * Tile.TILE_WIDTH || // Coliziune cu marginea din dreapta
                y + yMove < 0 || // Coliziune cu marginea de sus
                y + yMove + bounds.height > refLink.GetMap().GetHeight() * Tile.TILE_HEIGHT) { // Coliziune cu marginea de jos
            // Dacă următoarea mișcare ar scoate eroul din hartă, nu actualiza poziția
            xMove = 0;
            yMove = 0;
            return;
        }

        // Dacă nu există coliziuni cu marginile hărții, actualizează poziția
        x += xMove;
        y += yMove;
    }
}