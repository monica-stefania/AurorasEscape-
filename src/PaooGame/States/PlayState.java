package PaooGame.States;

import PaooGame.Items.Hero;
import PaooGame.RefLinks;
import PaooGame.Maps.Map;
import PaooGame.GameWindow.Camera;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.geom.AffineTransform;

/*! \class public class PlayState extends State
    \brief Implementeaza/controleaza jocul.
 */
public class PlayState extends State
{
    private Hero hero;  /*!< Referinta catre obiectul animat erou (controlat de utilizator).*/
    private Map map;    /*!< Referinta catre harta curenta.*/
    private Camera camera; //Referinta catre camera

    /*! \fn public PlayState(RefLinks refLink)
        \brief Constructorul de initializare al clasei

        \param refLink O referinta catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.
     */
    public PlayState(RefLinks refLink)
    {
        ///Apel al constructorului clasei de baza
        super(refLink);
        ///Construieste harta jocului
        map = new Map(refLink);
        ///Referinta catre harta construita este setata si in obiectul shortcut pentru a fi accesibila si in alte clase ale programului.
        refLink.SetMap(map);

        camera = new Camera(0,0,refLink.GetGame().GetWidth(), refLink.GetGame().GetHeight());
        refLink.SetCamera(camera);
        hero = new Hero(refLink,100, 100);
    }

    /*! \fn public void Update()
        \brief Actualizeaza starea curenta a jocului.
     */
    @Override
    public void Update() {
        map.Update();
        hero.Update();
        // Calculează poziția camerei ținând cont de scală
        double scale = camera.getScale();
        double halfViewWidth = refLink.GetGame().GetWidth() / (2.0 * scale);
        double halfViewHeight = refLink.GetGame().GetHeight() / (2.0 * scale);

        // Poziția camerei centrată pe erou
        double targetX = hero.GetX() - halfViewWidth;
        double targetY = hero.GetY() - halfViewHeight;

        // Aplică limitările
        double maxX = map.GetWidth() * Tile.TILE_WIDTH  - (refLink.GetGame().GetWidth() / scale);
        double maxY = map.GetHeight() * Tile.TILE_HEIGHT - (refLink.GetGame().GetHeight() / scale);

        targetX = Math.max(0, Math.min(targetX, maxX));
        targetY = Math.max(0, Math.min(targetY, maxY));

        camera.setPosition(targetX, targetY);

        System.out.println("Erou X: " + hero.GetX() + ", Erou Y: " + hero.GetY());
        System.out.println("Target X: " + targetX + ", Target Y: " + targetY);
        System.out.println("Max X: " + maxX + ", Max Y: " + maxY);
        System.out.println("Camera X: " + camera.GetX() + ", Camera Y: " + camera.GetY());
    }

    /*! \fn public void Draw(Graphics g)
        \brief Deseneaza (randeaza) pe ecran starea curenta a jocului.

        \param g Contextul grafic in care trebuie sa deseneze starea jocului pe ecran.
     */
    @Override
    public void Draw(Graphics g)
    {
        Graphics2D g2d =(Graphics2D) g;
        refLink.GetCamera().apply(g2d);
        map.Draw(g2d);
        hero.Draw(g2d);
        g2d.setTransform(new AffineTransform()); // Resetezi transformarea

        //map.Draw(g);
        //hero.Draw(g);
    }
}