package PaooGame.Items;

import PaooGame.Effects.FloatingText;
import PaooGame.Graphics.Assets;
import PaooGame.Questions.Question;
import PaooGame.Questions.QuestionBank;
import PaooGame.RefLinks;
import PaooGame.States.QuestionState;
import PaooGame.States.State;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Clasa Key definește un obiect cheie colectabil pe hartă.
 * Cheia poate fi colectată de jucător dacă se află în apropiere și
 * răspunde corect la o întrebare aleatoare.
 * Fiecare cheie are un ID, un index unic și o valoare generată aleatoriu.
 */
public class Key extends Item {
    private String id; /* ID-ul unic al cheii */
    private boolean collected = false;  /* Starea cheii: colectată sau nu */
    private BufferedImage imgKey; /* Imaginea asociată cheii */
    private final int keyIndex; /* Indexul cheii */
    private boolean isNearHero = false; /* Indică dacă eroul este aproape de cheie */
    private int keyValue;  /* Valoarea generată aleator pentru cheie */

    /**
     * Constructor pentru inițializarea unei chei la o anumită poziție.
     *
     * @param refLink  Referință către obiectul global RefLinks.
     * @param id       ID-ul text al cheii.
     * @param x        Coordonata X a cheii pe hartă.
     * @param y        Coordonata Y a cheii pe hartă.
     * @param keyIndex Indexul numeric unic al cheii.
     */
    public Key(RefLinks refLink, String id, float x, float y, int keyIndex) {
        super(refLink, x, y, Assets.key.getWidth(), Assets.key.getHeight());
        this.id = id;
        this.keyIndex = keyIndex;
        this.imgKey = Assets.key;
        // Setează zona de coliziune
        normalBounds = new Rectangle(8, 8, width - 8, height - 8);
        bounds = normalBounds;

        this.keyValue = -1;
    }

    /**
     * Returnează ID-ul cheii.
     *
     * @return String ID-ul unic.
     */
    public String getId() {
        return id;
    }

    /**
     * Returnează indexul numeric al cheii.
     *
     * @return Indexul cheii.
     */
    public int getKeyIndex() {
        return keyIndex;
    }

    /**
     * Marchează cheia ca fiind colectată și generează o valoare aleatoare pentru ea.
     */
    public void collect() {
        collected = true;
        Random rand = new Random();
        this.keyValue = rand.nextInt(10); // Valoare între 0 și 9
        String keyValue = "Value: " + this.keyValue;
    }

    /**
     * Verifică dacă cheia a fost colectată.
     *
     * @return true dacă cheia este colectată, altfel false.
     */
    public boolean isCollected() {
        return collected;
    }

    /**
     * Returnează dreptunghiul de coliziune al cheii.
     *
     * @return Rectangle ce reprezintă zona de coliziune.
     */
    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) x + bounds.x, (int) y + bounds.y, bounds.width, bounds.height);
    }

    /**
     * Returnează valoarea numerică asociată cheii (după colectare).
     *
     * @return Valoarea cheii.
     */
    public int getKeyValue() {
        return keyValue;
    }

    /**
     * Setează starea de colectare a cheii (pentru restaurare din salvare).
     *
     * @param collected true dacă cheia este colectată.
     */
    public void setCollected(boolean collected) {
        this.collected = collected;
    }

    /**
     * Setează manual valoarea numerică a cheii (pentru restaurare din salvare).
     *
     * @param keyValue Valoarea de atribuit cheii.
     */
    public void setKeyValue(int keyValue) {
        this.keyValue = keyValue;
    }

    /**
     * Actualizează logica cheii:
     * - Verifică dacă eroul este aproape.
     * - Dacă jucătorul apasă tasta E, inițiază o întrebare.
     */
    @Override
    public void Update() {
        Hero hero = refLink.GetHero();
        if (hero == null) {
            System.out.println("Key.Update(): Hero is null. Skipping update.");
            return;
        }

        // Dacă cheia e deja colectată conform datelor RefLinks
        if (refLink.isKeyCollected(keyIndex)) {
            collected = true;
            this.keyValue = refLink.getCollectedKeyValues().get(keyIndex);
        }

        // Dacă cheia nu este colectată, verificăm interacțiunea cu eroul
        if (!collected) {
            isNearHero = hero.getBounds().intersects(getBounds());

            if (isNearHero && refLink.GetKeyManager().e) {
                Question question = refLink.GetQuestionBank().getRandomQuestion();
                if (question != null) {
                    State.SetPreviousState(State.GetState());
                    State.SetState(new QuestionState(refLink, question, this));
                }
            }
        }
    }

    /**
     * Desenează cheia pe ecran dacă nu este colectată.
     * - Afișează mesajul dacă jucătorul este în apropiere.
     *
     * @param g Obiectul Graphics folosit pentru desen.
     */
    @Override
    public void Draw(Graphics g) {
        if (!collected) {
            g.setColor(Color.RED);
            Rectangle keyBounds = getBounds();
            g.drawRect(
                    (int) (keyBounds.x - refLink.GetCamera().getxOffset()),
                    (int) (keyBounds.y - refLink.GetCamera().getyOffset()),
                    keyBounds.width, keyBounds.height
            );
            g.drawImage(imgKey,
                    (int) (x - refLink.GetCamera().getxOffset()),
                    (int) (y - refLink.GetCamera().getyOffset()),
                    width, height, null
            );
        }

        // Mesaj de interacțiune dacă jucătorul este aproape
        if (isNearHero && !collected) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Apasă E pentru a răspunde la întrebare!",
                    (int) (x - refLink.GetCamera().getxOffset()),
                    (int) (y - refLink.GetCamera().getyOffset() - 20)
            );
        }

        // Afișăm valoarea cheii dacă e colectată
        if (collected) {
            g.setColor(Color.BLUE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Cheie: " + keyValue,
                    (int) (x - refLink.GetCamera().getxOffset()),
                    (int) (y - refLink.GetCamera().getyOffset() + 50)
            );
        }
    }
}
