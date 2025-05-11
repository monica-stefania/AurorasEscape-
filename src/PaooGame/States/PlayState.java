package PaooGame.States;

import PaooGame.Items.Hero;
import PaooGame.Items.SoldierNPC;
import PaooGame.Items.Key;
import PaooGame.Levels.LevelManager;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.util.ArrayList;
import java.util.List;
import java.awt.*;


/*! \class public class PlayState extends State
    \brief Implementeaza/controleaza jocul.
 */
public class PlayState extends State
{
    private Hero hero;  /*!< Referinta catre obiectul animat erou (controlat de utilizator).*/
    private LevelManager level;    /*!< Referinta catre nivelul curent.*/
    /*! \fn public PlayState(RefLinks refLink)
        \brief Constructorul de initializare al clasei

        \param refLink O referinta catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.
     */
    public PlayState(RefLinks refLink)
    {
        ///Apel al constructorului clasei de baza
        super(refLink);
        ///Construieste eroul
        hero = new Hero(refLink,100, 100);
        refLink.SetHero(hero);

        ///Construieste harta jocului
        level = new LevelManager(refLink);


    }


    /*! \fn public void Update()
        \brief Actualizeaza starea curenta a jocului.
     */
    @Override
    public void Update()
    {
        level.update();
        hero.Update();

    }

    /*! \fn public void Draw(Graphics g)
        \brief Deseneaza (randeaza) pe ecran starea curenta a jocului.

        \param g Contextul grafic in care trebuie sa deseneze starea jocului pe ecran.
     */
    @Override
    public void Draw(Graphics g)
    {
        level.draw(g);
        hero.Draw(g);

    }
}