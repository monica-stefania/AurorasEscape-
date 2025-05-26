package PaooGame.Items;

import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.image.BufferedImage;

/*! \class public abstract class Character extends Item
    \brief Defineste notiunea abstracta de caracter/individ/fiinta din joc.

    Notiunea este definita doar de viata, viteza de deplasare si distanta cu care trebuie sa se
    miste/deplaseze in urma calculelor.
 */
public abstract class Character extends Item
{
    public static final int DEFAULT_LIFE            = 100;   /*!< Valoarea implicita a vietii unui caracter.*/
    public static final float DEFAULT_SPEED         = 3.0f; /*!< Viteza implicita a unu caracter.*/
    public static final int DEFAULT_CREATURE_WIDTH  = 48;   /*!< Latimea implicita a imaginii caracterului.*/
    public static final int DEFAULT_CREATURE_HEIGHT = 48;   /*!< Inaltimea implicita a imaginii caracterului.*/

    protected int maxLife;   /*!< Retine viata maxima a caracterului.*/
    protected float speed;  /*!< Retine viteza de deplasare caracterului.*/
    protected float xMove;  /*!< Retine noua pozitie a caracterului pe axa X.*/
    protected float yMove;  /*!< Retine noua pozitie a caracterului pe axa Y.*/


    protected BufferedImage[][] animations;/*!< Referinta catre imaginea curenta a eroului.*/
    protected BufferedImage[][] attackAnimations; /*!< Referinta catre animatiile caracterului in timpul atacului.*/
    protected int animationIndex;  /*!< Indexul animatiei curente.*/
    protected int animationTick;  /*!< Timpul scurs pentru animatia curenta.*/
    protected int animationSpeed = 15;  /*!< Viteza animatiei normale.*/
    protected int attackAnimationSpeed = 3; /*!< Viteza animatiei de atac.*/
    protected int direction; // 0-down, 1-left, 2-right, 3-up
    /*! \fn public Character(RefLinks refLink, float x, float y, int width, int height)
        \brief Constructor de initializare al clasei Character

        \param refLink Referinta catre obiectul shortcut (care retine alte referinte utile/necesare in joc).
        \param x Pozitia de start pa axa X a caracterului.
        \param y Pozitia de start pa axa Y a caracterului.
        \param width Latimea imaginii caracterului.
        \param height Inaltimea imaginii caracterului.
     */
    public Character(RefLinks refLink, float x, float y, int width, int height)
    {
        ///Apel constructor la clasei de baza
        super(refLink, x,y, width, height);
        //Seteaza pe valorile implicite pentru viata, viteza si distantele de deplasare
        maxLife = DEFAULT_LIFE;
        speed   = DEFAULT_SPEED;
        xMove   = 0;
        yMove   = 0;
    }

    /*! \fn public void Move()
        \brief Modifica pozitia caracterului
     */
    public void Move()
    {
        ///Modifica pozitia caracterului pe axa X.
        ///Modifica pozitia caracterului pe axa Y.
        MoveX();
        MoveY();
    }

    /*! \fn public void MoveX()
        \brief Modifica pozitia caracterului pe axa X.
     */
    public void MoveX()
    {
        ///Aduna la pozitia curenta numarul de pixeli cu care trebuie sa se deplaseze pe axa X.
        x += xMove;
    }

    /*! \fn public void MoveY()
        \brief Modifica pozitia caracterului pe axa Y.
     */
    public void MoveY()
    {
        ///Aduna la pozitia curenta numarul de pixeli cu care trebuie sa se deplaseze pe axa Y.
        y += yMove;
    }

    /*! \fn public void updateAnimation(boolean isAttacking)
        \brief Actualizeaza animatia caracterului in functie de starea acestuia (atac sau miscare normala).

        \param isAttacking Indica daca caracterul se afla in starea de atac.
     */
    public void updateAnimation(boolean isAttacking)
    {
        animationTick++;
        int currentSpeed = isAttacking ? attackAnimationSpeed : animationSpeed;

        if(animationTick >= currentSpeed)
        {
            animationTick = 0;
            animationIndex++;
            if(animationIndex >= 4)
                animationIndex = 0;
        }
    }

    /*! \fn public void initAnimations(BufferedImage[][] assets)
        \brief Initializeaza animatiile normale ale caracterului.

        \param assets Matricea de imagini pentru animatii normale.
     */
    public void initAnimations(BufferedImage[][] assets) {
        this.animations = assets;
    }


    /*! \fn public void initAttackAnimations(BufferedImage[][] assets)
        \brief Initializeaza animatiile de atac ale caracterului.

        \param assets Matricea de imagini pentru animatii de atac.
     */
    public void initAttackAnimations(BufferedImage[][] assets) {
        this.attackAnimations = assets;
    }

    /*! \fn public int GetLife()
        \brief Returneaza viata caracterului.
     */
    public int GetLMaxife()
    {
        return maxLife;
    }

    /*! \fn public int GetSpeed()
        \brief Returneaza viteza caracterului.
     */
    public float GetSpeed()
    {
        return speed;
    }

    /*! \fn public void SetLife(int life)
        \brief Seteaza viata caracterului.
     */
    public void SetMaxLife(int life)
    {
        this.maxLife = life;
    }

    /*! \fn public void SetSpeed(float speed)
        \brief
     */
    public void SetSpeed(float speed) {
        this.speed = speed;
    }

    /*! \fn public float GetXMove()
        \brief Returneaza distanta in pixeli pe axa X cu care este actualizata pozitia caracterului.
     */
    public float GetXMove()
    {
        return xMove;
    }

    /*! \fn public float GetYMove()
        \brief Returneaza distanta in pixeli pe axa Y cu care este actualizata pozitia caracterului.
     */
    public float GetYMove()
    {
        return yMove;
    }

    /*! \fn public void SetXMove(float xMove)
        \brief Seteaza distanta in pixeli pe axa X cu care va fi actualizata pozitia caracterului.
     */
    public void SetXMove(float xMove)
    {
        this.xMove = xMove;
    }

    /*! \fn public void SetYMove(float yMove)
        \brief Seteaza distanta in pixeli pe axa Y cu care va fi actualizata pozitia caracterului.
     */
    public void SetYMove(float yMove)
    {
        this.yMove = yMove;
    }

}