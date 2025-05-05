package PaooGame.States;

import PaooGame.Items.Hero;
import PaooGame.Items.SoldierNPC;
import PaooGame.Levels.LevelManager;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.util.ArrayList;
import java.util.List;
import java.awt.*;
import java.util.Random;

/*! \class public class PlayState extends State
    \brief Implementeaza/controleaza jocul.
 */
public class PlayState extends State
{
    private Hero hero;  /*!< Referinta catre obiectul animat erou (controlat de utilizator).*/
    private List<SoldierNPC> soldiers;
    private LevelManager level;    /*!< Referinta catre nivelul curent.*/
    private Random random;
    private boolean soldiersSpawned;
    /*! \fn public PlayState(RefLinks refLink)
        \brief Constructorul de initializare al clasei

        \param refLink O referinta catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.
     */
    public PlayState(RefLinks refLink)
    {
        ///Apel al constructorului clasei de baza
        super(refLink);
        soldiers = new ArrayList<>();
        random = new Random();
        ///Construieste harta jocului
        level = new LevelManager(refLink);
        ///Referinta catre harta construita este setata si in obiectul shortcut pentru a fi accesibila si in alte clase ale programului.
        // refLink.SetMap(map);
        ///Construieste eroul
        hero = new Hero(refLink,100, 100);
        refLink.SetHero(hero);
        soldiersSpawned = false;
        for(SoldierNPC soldier : soldiers)
            refLink.SetSoldier(soldier);
    }

    private void spawnSoldiers(){
        for (int i = 0; i < 10; i++){
            float x = random.nextInt(refLink.GetMap().GetWidth() * Tile.TILE_WIDTH);
            float y = random.nextInt(refLink.GetMap().GetHeight() * Tile.TILE_HEIGHT);
            soldiers.add(new SoldierNPC(refLink,x,y));

        }
    }

    /*! \fn public void Update()
        \brief Actualizeaza starea curenta a jocului.
     */
    @Override
    public void Update()
    {
        level.update();
        hero.Update();
        // Resetează soldații dacă nu mai sunt în nivelul 2
        if (level.getCurrentLevelNumber() != 2 && soldiersSpawned) {
            soldiers.clear();
            soldiersSpawned = false;
        }
        // Spawneaza soldatii doar in nivelul 2
        if(level.getCurrentLevelNumber() == 2 && !soldiersSpawned)
        {
            spawnSoldiers();
            soldiersSpawned = true;
        }
        for(SoldierNPC soldier : soldiers)
            soldier.Update();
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
        for(SoldierNPC soldier : soldiers)
            soldier.Draw(g);
    }
}