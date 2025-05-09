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
import java.util.Random;

/*! \class public class PlayState extends State
    \brief Implementeaza/controleaza jocul.
 */
public class PlayState extends State
{
    private Hero hero;  /*!< Referinta catre obiectul animat erou (controlat de utilizator).*/
    private List<SoldierNPC> soldiers;
    private List<Key> keys;
    private LevelManager level;    /*!< Referinta catre nivelul curent.*/
    private Random random;
    private boolean soldiersSpawned;
    private int collectedKeys;
    /*! \fn public PlayState(RefLinks refLink)
        \brief Constructorul de initializare al clasei

        \param refLink O referinta catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.
     */
    public PlayState(RefLinks refLink)
    {
        ///Apel al constructorului clasei de baza
        super(refLink);
        soldiers = new ArrayList<>();
        keys = new ArrayList<>();
        random = new Random();
        ///Construieste harta jocului
        level = new LevelManager(refLink);
        ///Referinta catre harta construita este setata si in obiectul shortcut pentru a fi accesibila si in alte clase ale programului.
        // refLink.SetMap(map);
        ///Construieste eroul
        hero = new Hero(refLink,100, 100);
        refLink.SetHero(hero);
        soldiersSpawned = false;
        collectedKeys = 0;

        spawnKeys();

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

    private void spawnKeys()
    {
        keys.add(new Key(refLink, 5 * Tile.TILE_WIDTH, 3 * Tile.TILE_HEIGHT));
        keys.add(new Key(refLink, 15 * Tile.TILE_WIDTH, 8 * Tile.TILE_HEIGHT));
        keys.add(new Key(refLink, 10 * Tile.TILE_WIDTH, 15 * Tile.TILE_HEIGHT));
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
        List<Key> keysToRemove = new ArrayList<>();
            for (Key key : keys) {
                key.Update();
                if (key.isCollected()) {
                    keysToRemove.add(key);
                    collectedKeys++;
                }
            }
            keys.removeAll(keysToRemove);


        // Verifică dacă toate cheile au fost colectate
        if (collectedKeys >= 3) {
        }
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

        for(Key key : keys)
            key.Draw(g);

        for(SoldierNPC soldier : soldiers)
            soldier.Draw(g);

        g.setColor(Color.YELLOW);
        g.setFont(new Font("Times New Roman", Font.BOLD, 20));
        g.drawString("Chei colectate: " + collectedKeys + "/3", 20, 30);
    }
}