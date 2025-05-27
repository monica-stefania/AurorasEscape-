package PaooGame.States;

import PaooGame.Effects.SoundPlayer;
import PaooGame.Items.Lock;
import PaooGame.RefLinks;

import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Collections;

/**
 * Reprezintă starea jocului în care jucătorul trebuie să introducă o combinație numerică
 * corectă formată din valorile cheilor colectate pentru a debloca un lacăt.
 */
public class CombinationState extends State {
    private final List<Integer> collectedKeys;  /* Lista valorilor cheilor colectate */
    private Lock lock; /* Lacătul care urmează să fie deblocat */
    private String currentInput = ""; /* Textul introdus de jucător */
    private String correctCombination = ""; /* Combinația corectă formată din valorile cheilor colectate */
    private boolean combinationFound = false; /* Indică dacă jucătorul a introdus combinația corectă */
    private boolean enterProcessed = false;  /* Flag pentru a evita procesarea dublă a tastei ENTER */
    private long startTime; /* Timpul la care a început starea */
    private static final int timeLimitSeconds = 35; /* Timpul limită alocat pentru rezolvarea combinației (în secunde) */
    private static final int penaltySeconds = 3;    /* Penalizarea de timp aplicată pentru o combinație greșită (în secunde) */
    private boolean timeExpired = false; /* Indică dacă timpul a expirat */
    private boolean shouldExit = false; /* Indică dacă trebuie să se iasă din această stare */
    private boolean warningSoundPlayed = false;  /* Flag pentru a reda sunetul de avertizare o singură dată */
    private String message = "Introdu combinația (numai cifre):";  /* Mesaj informativ afișat pe ecran */
    private boolean isShuffeled = false;
    /**
     * Constructor pentru starea CombinationState.
     *
     * @param refLinks Obiectul de referință principal al jocului.
     * @param lock     Lacătul ce trebuie deblocat.
     */
    public CombinationState(RefLinks refLinks, Lock lock) {
        super(refLinks);
        this.collectedKeys = refLinks.getCollectedKeyValues();
        this.startTime = System.currentTimeMillis();
        this.lock = lock;
        generateCorrectCombination();
        refLink.GetKeyManager().resetTypedCharacter();
        currentInput = "";
    }

    /**
     * Generează combinația corectă pe baza valorilor cheilor colectate.
     * Valoarea este un șir format prin concatenarea valorilor cheilor.
     */
    private void generateCorrectCombination() {

        correctCombination = collectedKeys.stream()
                .map(String::valueOf)
                .collect(Collectors.joining());
    }

    /**
     * Actualizează logica stării, verificând timpul, inputul tastat și validarea combinației.
     * Aplica penalizări sau efecte în funcție de acțiunile jucătorului.
     */
    @Override
    public void Update() {
        long currentTime = System.currentTimeMillis();
        int elapsedSeconds = (int) ((currentTime - startTime) / 1000);

        int remaining = Math.max(0, timeLimitSeconds - elapsedSeconds);

        // Redă sunetul de avertizare dacă mai sunt sub 5 secunde
        if (remaining <= 5 && remaining > 0 && !warningSoundPlayed) {
            SoundPlayer.playSound("res/sounds/ticking.wav");
            warningSoundPlayed = true;
        }

        // Dacă timpul a expirat
        if (!shouldExit && elapsedSeconds >= timeLimitSeconds) {
            timeExpired = true;
            shouldExit = true;
            message = "Timpul a expirat!";
            SoundPlayer.stopSound("res/sounds/ticking.wav");
            refLink.GetHero().setLife(refLink.GetHero().getLife() - 20);
            State.SetState(GetPreviousState());
            return;
        }

        if (combinationFound || timeExpired) {
            return;
        }

        // Verifică dacă ENTER a fost apăsat
        if (refLink.GetKeyManager().enter && !enterProcessed) {
            enterProcessed = true;
            if (currentInput.equals(correctCombination)) {
                combinationFound = true;
                message = "Combinație corectă!";
                shouldExit = true;
                lock.setCollected(true);
                SoundPlayer.stopSound("res/sounds/ticking.wav");
                State.SetState(GetPreviousState());
                refLink.GetKeyManager().enter = false;
            } else {
                message = "Combinatie gresita! Penalizare -5 sec";
                currentInput = "";
                startTime -= penaltySeconds * 1000L;
                SoundPlayer.playSound("res/sounds/wrong.wav");
            }
        } else if (!refLink.GetKeyManager().enter) {
            enterProcessed = false;
        }

        // Preia caracterul tastat de la utilizator
        char typed = refLink.GetKeyManager().getTypedCharacter();
        if (typed != 0) {
            if (typed == '\b' && currentInput.length() > 0) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
            } else if (Character.isDigit(typed) && currentInput.length() < correctCombination.length()) {
                currentInput += typed;
            }
        }
    }

    /**
     * Desenează interfața grafică a stării pe ecran:
     * mesajele, inputul utilizatorului, timpul rămas și bara de timp.
     *
     * @param g Contextul grafic în care se desenează.
     */
    @Override
    public void Draw(Graphics g) {
        int windowWidth = refLink.GetWidth();
        int windowHeight = refLink.GetHeight();

        int rectWidth = 600;
        int rectHeight = 300;
        int rectX = (windowWidth - rectWidth) / 2;
        int rectY = (windowHeight - rectHeight) / 2;

        g.setColor(new Color(0, 0, 0, 200));
        g.fillRoundRect(rectX, rectY, rectWidth, rectHeight, 30, 30);
        g.setColor(Color.WHITE);
        g.drawRoundRect(rectX, rectY, rectWidth, rectHeight, 30, 30);

        int textOffsetX = 20;
        int textOffsetY = 50;

        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("Combinația Secretă", rectX + textOffsetX, rectY + textOffsetY);

        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString(message, rectX + textOffsetX, rectY + textOffsetY + 40);
        if(!isShuffeled) {
            Collections.shuffle(collectedKeys);
            isShuffeled = true;
        }
        String collectedKeyValuesStr = collectedKeys.stream()
                .filter(value -> value != -1)
                .map(String::valueOf)
                .collect(Collectors.joining(" "));
        // Amestecă ordinea elementelor din lista de chei colectate
        g.drawString("Chei colectate: " + collectedKeyValuesStr, rectX + textOffsetX, rectY + textOffsetY + 80);

        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("Input: " + currentInput, rectX + textOffsetX, rectY + textOffsetY + 120);

        g.setFont(new Font("Arial", Font.ITALIC, 18));
        g.drawString("Apasă ENTER pentru a verifica.", rectX + textOffsetX, rectY + textOffsetY + 160);

        int elapsedSeconds = (int) ((System.currentTimeMillis() - startTime) / 1000);
        int remaining = Math.max(0, timeLimitSeconds - elapsedSeconds);

        g.setFont(new Font("Arial", Font.PLAIN, 18));
        g.setColor(Color.YELLOW);
        g.drawString("Timp rămas: " + remaining + "s", rectX + textOffsetX, rectY + textOffsetY + 200);

        int barWidth = 500;
        int timeBar = (int) (((double) remaining / timeLimitSeconds) * barWidth);
        g.setColor(Color.GRAY);
        g.fillRect(rectX + textOffsetX, rectY + textOffsetY + 180, barWidth, 20);
        g.setColor(Color.GREEN);
        g.fillRect(rectX + textOffsetX, rectY + textOffsetY + 180, timeBar, 20);
        g.setColor(Color.WHITE);
        g.drawRect(rectX + textOffsetX, rectY + textOffsetY + 180, barWidth, 20);
    }
}