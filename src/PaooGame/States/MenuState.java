package PaooGame.States;
import PaooGame.Graphics.ImageLoader;
import PaooGame.RefLinks;
import PaooGame.DataBase.LoadGame;
import PaooGame.DataBase.database;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Clasa MenuState reprezintă starea meniului principal din joc.
 * Oferă jucătorului opțiuni de a începe un joc nou, a încărca un joc salvat sau de a ieși din aplicație.
 */
public class MenuState extends State
{
    private BufferedImage background = ImageLoader.LoadImage("/textures/CastleBackground.png"); /* Fundalul grafic al meniului */
    private Font titleFont; /* Font pentru titlul jocului */
    private Font optionFont; /* Font pentru opțiunile meniului */
    private int currentSelection = 0; /* Indexul opțiunii curente selectate */
    private String[] options = { "New Game", "Load Game", "Exit" }; /* Lista de opțiuni din meniu */
    private long lastKeyPressTime = 0; /* Timpul ultimei apăsări de tastă pentru controlul selecției */
    private final long keyCooldown = 250; /* Timpul de întârziere (cooldown) între apăsările de taste */

    /*! \fn public MenuState(RefLinks refLink)
        \brief Constructorul de initializare al clasei.


        \param refLink O referinta catre un obiect "shortcut", obiect ce contine o serie de referinte utile in program.
     */
    public MenuState(RefLinks refLink)
    {
        ///Apel al constructorului clasei de baza.
        super(refLink);
        titleFont = new Font("Times New Roman", Font.BOLD, 48);
        optionFont = new Font("Times New Roman", Font.PLAIN, 24);
        database.initializeTable();
    }
    /*! \fn public void Update()
        \brief Actualizeaza starea curenta a meniului.
     */
    @Override
    public void Update()
    {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastKeyPressTime >= keyCooldown) {
            if (refLink.GetKeyManager().up) {
                currentSelection--;
                if (currentSelection < 0)
                    currentSelection = options.length - 1;
                lastKeyPressTime = currentTime;
            }

            if (refLink.GetKeyManager().down) {
                currentSelection++;
                if (currentSelection > options.length - 1)
                    currentSelection = 0;
                lastKeyPressTime = currentTime;
            }
            if (refLink.GetKeyManager().enter) {
                ExecuteOption(currentSelection);
                lastKeyPressTime = currentTime;
            }
        }
    }

    /**
     * Execută acțiunea asociată cu opțiunea selectată:
     * <ul>
     *     <li>0 - New Game: pornește joc nou și salvează progresul inițial.</li>
     *     <li>1 - Load Game: încarcă ultima salvare sau pornește joc nou dacă nu există salvare.</li>
     *     <li>2 - Exit: închide aplicația.</li>
     * </ul>
     *
     * @param option Indexul opțiunii selectate din meniu.
     */
    public void ExecuteOption(int optiune)
    {
        switch (optiune)
        {
            case 0:
                State.SetState(new PlayState(refLink));
                LoadGame loadGame = new LoadGame(1, refLink.GetHero().GetX(), refLink.GetHero().GetY(), 100, false, false, false, 0, refLink.GetBoss().GetX(), refLink.GetBoss().GetY(), 200,-1,-1,-1);
                database.saveGame(loadGame);
                break;
            case 1:
                LoadGame savedGame = database.loadLatestSave();
                if (savedGame != null) {
                    State.SetState(new PlayState(refLink, savedGame));
                } else {
                    System.out.println("No saved game found!");
                    State.SetState(new PlayState(refLink));
                }
                break;
            case 2:
                System.exit(0);
                break;
        }
    }

    /**
     * Desenează meniul pe ecran, inclusiv titlul și opțiunile, evidențiind selecția curentă.
     *
     * @param g Contextul grafic pentru desenare.
     */
    @Override
    public void Draw(Graphics g)
    {
        g.drawImage(background,0,0,refLink.GetWidth(),refLink.GetHeight(),null);

        // Titlu
        g.setFont(titleFont);
        g.setColor(Color.WHITE);
        String title = "Aurora's Escape";
        int titleWidth=g.getFontMetrics().stringWidth(title);
        g.drawString(title,(refLink.GetWidth() - titleWidth) / 2, 100);

        // Opțiuni
        g.setFont(optionFont);
        int optionsWidth;
        for (int i = 0; i < options.length; i++) {
            String cnt = options[i];
            optionsWidth=g.getFontMetrics().stringWidth(cnt);
            if(i == currentSelection)
            {
                g.setColor(Color.YELLOW);
                g.fillRect((refLink.GetWidth() - optionsWidth) / 2 - 10, 200 + i * 50 - 25, optionsWidth + 20, 35);
                g.setColor(Color.WHITE);
            }
            else
            {
                g.setColor(Color.WHITE);
            }
            g.drawString(options[i], (refLink.GetWidth() - optionsWidth) / 2, 200 + i * 50); // spațiere între opțiuni
        }
    }
}