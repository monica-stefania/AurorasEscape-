package PaooGame.States;

import PaooGame.Game;
import PaooGame.GameWindow.GameWindow;
import PaooGame.Graphics.ImageLoader;
import PaooGame.Items.Hero;
import PaooGame.RefLinks;
import PaooGame.DataBase.database;
import PaooGame.DataBase.LoadGame;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Reprezintă starea jocului în care jucătorul a murit.
 * Afișează un mesaj de eșec și permite reînceperea jocului prin apăsarea tastei ENTER.
 */
public class DeathState extends State {
    private BufferedImage background = ImageLoader.LoadImage("/textures/CastleBackground.png"); /* Imaginea de fundal pentru ecranul de moarte */
    private Hero hero; /* Referință către eroul jucătorului */

    /**
     * Constructorul clasei DeathState.
     * Inițializează starea cu referințele necesare și referința către erou.
     *
     * @param refLink Referință comună către instanțele jocului.
     */
    public DeathState(RefLinks refLink) {
        super(refLink);
        hero = refLink.GetHero();
    }

    /**
     * Actualizează logica stării de moarte.
     * Dacă jucătorul apasă ENTER, se reîncepe jocul și se salvează o nouă stare în baza de date.
     */
    @Override
    public void Update() {
        if (refLink.GetKeyManager().enter) {
            State.SetState(new PlayState(refLink));
            LoadGame loadGame = new LoadGame(
                    1,                                      // Nivelul jocului
                    refLink.GetHero().GetX(),               // Poziția X a eroului
                    refLink.GetHero().GetY(),               // Poziția Y a eroului
                    100,                                    // Viața resetată
                    false, false, false,                    // Chei și lacăte resetate
                    0,                                      // Scorul
                    refLink.GetBoss().GetX(),               // Poziția boss-ului X
                    refLink.GetBoss().GetY(),               // Poziția boss-ului Y
                    200,                                    // Viața boss-ului
                    -1, -1, -1                              // Valori implicite pentru chei
            );
            database.saveGame(loadGame);
        }
    }

    /**
     * Desenează pe ecran fundalul și mesajele legate de moartea jucătorului.
     *
     * @param g Contextul grafic utilizat pentru desenare.
     */
    @Override
    public void Draw(Graphics g) {
        int screenWidth = refLink.GetWidth();
        int screenHeight = refLink.GetHeight();

        g.drawImage(background, 0, 0, screenWidth, screenHeight, null);

        // Textul principal "AI MURIT"
        g.setFont(new Font("Times New Roman", Font.BOLD, 60));
        g.setColor(Color.RED);
        String deathText = "GAME OVER";

        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(deathText);
        int textHeight = fm.getHeight();
        int x = (screenWidth - textWidth) / 2;
        int y = (screenHeight - textHeight) / 2;
        g.drawString(deathText, x, y);

        // Instrucțiuni pentru reîncepere
        g.setFont(new Font("Arial", Font.PLAIN, 30));
        g.setColor(Color.WHITE);
        String instructionText = "Apasă ESC pentru a reveni la meniu";

        fm = g.getFontMetrics(); // Recalculăm pentru noul font
        int instructionWidth = fm.stringWidth(instructionText);
        int instrX = (screenWidth - instructionWidth) / 2;
        int instrY = y + 80;

        g.drawString(instructionText, instrX, instrY);
    }
}