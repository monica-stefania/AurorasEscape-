package PaooGame.States;

import PaooGame.Effects.SoundPlayer;
import PaooGame.Items.Key;
import PaooGame.Questions.Question;
import PaooGame.RefLinks;

import java.awt.*;
import java.util.List;

/**
 * Clasa QuestionState reprezintă starea în care jocul afișează o întrebare jucătorului.
 * Jucătorul trebuie să introducă răspunsul corect în limita de timp specificată pentru a colecta cheia asociată.
 * În cazul unui răspuns incorect se aplică o penalizare de timp.
 */
public class QuestionState extends State {
    private Question question; /* Întrebarea curentă afișată jucătorului. */
    private String currentInput = ""; /* Textul introdus de jucător ca răspuns la întrebare. */
    private boolean answeredCorrectly = false; /* Flag care indică dacă răspunsul a fost introdus corect. */
    private Key key; /* Cheia asociată întrebării, care va fi colectată la un răspuns corect. */
    private long startTime; /* Timpul de început al stării (momentul în care întrebarea este afișată). */
    private static final int timeLimitSeconds = 20; /* Timpul limită pentru a răspunde la întrebare, în secunde. */
    private static final int penaltySeconds = 5;  /* Penalizarea în secunde aplicată după un răspuns greșit. */
    boolean timeExpired = false; /* Flag care indică dacă timpul a expirat. */
    private boolean shouldExit = false; /* Flag care indică dacă starea ar trebui să iasă. */
    private boolean enterProcessed = false; /* Flag folosit pentru a evita procesarea repetată a tastei ENTER. */
    private boolean warningSoundPlayed = false; /* Flag care indică dacă s-a redat sunetul de avertizare (ticăit) în apropierea expirării timpului. */

    /**
     * Constructorul pentru clasa <code>QuestionState</code>.
     *
     * @param refLinks Referința comună către resursele jocului.
     * @param question Întrebarea ce urmează să fie afișată.
     * @param key      Cheia asociată întrebării care va fi colectată la un răspuns corect.
     */
    public QuestionState(RefLinks refLinks, Question question, Key key) {
        super(refLinks);
        this.question = question;
        this.key = key;
        this.startTime = System.currentTimeMillis();

        refLink.GetKeyManager().resetTypedCharacter();
        currentInput = "";

    }

    /**
     * Actualizează logica stării.
     *
     *     Verifică timpul scurs și redă un sunet de avertizare când mai sunt sub 5 secunde.
     *     Dacă timpul a expirat, se oprește starea și se revine la starea anterioară.
     *     La apăsarea tastei ENTER, se verifică dacă răspunsul introdus este corect:
     *        Dacă răspunsul este corect, cheia este colectată și se revine la starea anterioară.
     *        Dacă răspunsul este greșit, se resetează inputul și se aplică o penalizare de timp.
     *     Preia caracterele tastate pentru a construi răspunsul curent.
     */
    @Override
    public void Update() {
        long currentTime = System.currentTimeMillis();
        int elapsedSeconds = (int) ((currentTime - startTime) / 1000);

        int remaining = Math.max(0, timeLimitSeconds - elapsedSeconds);

        if (remaining <= 5 && remaining >= 0 && !warningSoundPlayed) {
            SoundPlayer.playSound("res/sounds/ticking.wav"); // Un sunet care are toate ticăiturile
            warningSoundPlayed = true;
        }

        // Timeout
        if (!shouldExit && elapsedSeconds >= timeLimitSeconds) {
            timeExpired = true;
            shouldExit = true;
            refLink.GetHero().setLife(refLink.GetHero().getLife()-10);
            SoundPlayer.stopSound("res/sounds/ticking.wav");
            State.SetState(GetPreviousState());
            return;
        }
        if (refLink.GetKeyManager().enter && !enterProcessed) {
            enterProcessed = true;

            String playerAnswer = currentInput.trim();
            List<String> correctAnswers = question.getAnswers();

            if (correctAnswers.stream().anyMatch(ans -> ans.equalsIgnoreCase(playerAnswer))) {
                key.collect();
                refLink.setCollectedKeyValue(key.getKeyIndex(), key.getKeyValue());
                shouldExit = true;
                SoundPlayer.stopSound("res/sounds/ticking.wav");
                State.SetState(GetPreviousState());
                refLink.GetKeyManager().enter = false;

            } else {
                currentInput = ""; // Răspuns greșit, golește inputul
                startTime -= penaltySeconds * 1000L; // scade timpul rămas
                SoundPlayer.playSound("res/sounds/wrong.wav");
            }
        }
        else if (!refLink.GetKeyManager().enter) {
            enterProcessed = false; // Resetăm flag-ul când ENTER e eliberat
        }

        // Input character typing (simplificat)
        char typed = refLink.GetKeyManager().getTypedCharacter();
        if (typed != 0) {
            if (typed == '\b' && currentInput.length() > 0) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
            } else if (Character.isLetterOrDigit(typed) || typed == ' ') {
                currentInput += typed;
            }
        }
    }

    /**
     * Desenează interfața grafică a stării curente:
     * @param g Contextul grafic utilizat pentru desenare.
     */
    @Override
    public void Draw(Graphics g) {
        int windowWidth = refLink.GetWidth();
        int windowHeight = refLink.GetHeight();

        // Dimensiuni pentru dreptunghiul negru
        int rectWidth = 600;
        int rectHeight = 300;

        // Calculăm poziția pentru a centra dreptunghiul
        int rectX = (windowWidth - rectWidth) / 2;
        int rectY = (windowHeight - rectHeight) / 2;

        // Fundal negru transparent
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRoundRect(rectX, rectY, rectWidth, rectHeight, 30, 30);

        // Bordură
        g.setColor(Color.WHITE);
        g.drawRoundRect(rectX, rectY, rectWidth, rectHeight, 30, 30);

        // Poziționare text relativ la dreptunghi
        int textOffsetX = 20;
        int textOffsetY = 50;

        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("Întrebare:", rectX + textOffsetX, rectY + textOffsetY);

        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString(question.getQuestion(), rectX + textOffsetX, rectY + textOffsetY + 30);

        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("Răspuns: " + currentInput, rectX + textOffsetX, rectY + textOffsetY + 80);

        g.setFont(new Font("Arial", Font.ITALIC, 18));
        g.drawString("Apasă ENTER pentru a trimite.", rectX + textOffsetX, rectY + textOffsetY + 120);

        // Afișare timp rămas
        int elapsedSeconds = (int) ((System.currentTimeMillis() - startTime) / 1000);
        int remaining = Math.max(0, timeLimitSeconds - elapsedSeconds);

        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Timp rămas: " + remaining + " sec", rectX + textOffsetX, rectY + textOffsetY + 160);

        // Bară de timp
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
