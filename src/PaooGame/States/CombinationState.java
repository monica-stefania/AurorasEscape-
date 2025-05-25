package PaooGame.States;

import PaooGame.DataBase.LoadGame;
import PaooGame.DataBase.database;
import PaooGame.Effects.SoundPlayer;
import PaooGame.Items.Key;
import PaooGame.Items.Lock;
import PaooGame.RefLinks;

import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;


public class CombinationState extends State {
    private final List<Key> collectedKeys;
    private Lock lock;
    private String currentInput = "";
    private String currectCombination = "";
    private boolean combinationFound = false;
    private boolean enterProcessed = false;
    private long startTime;
    private static final int timeLimitSeconds = 20; // exemplu: 20 de secunde
    private static final int penaltySeconds = 5;    // penalizare la răspuns greșit
    private boolean timeExpired = false;
    private boolean shouldExit = false;
    private boolean warningSoundPlayed = false;
    private String message = "Introdu combinația (numai cifre):";
    private LoadGame loadGame = database.loadLatestSave();

    public CombinationState(RefLinks refLinks, Lock lock, List<Key> collectedKeys) {
        super(refLinks);
        this.collectedKeys = collectedKeys;
        this.startTime = System.currentTimeMillis();
        this.lock = lock;
        generateCorrectCombination(); // Generăm combinația corectă la inițializare
        refLink.GetKeyManager().resetTypedCharacter(); // Resetăm buffer-ul tastaturii
        currentInput = "";
    }

    private void generateCorrectCombination() {
        if (loadGame != null) {
            currectCombination = "";
            for(int i=0; i < 3; i++) {
                int keyValue = loadGame.getDbkeysID(i);
                currectCombination += keyValue;
            }
        } else if(!collectedKeys.isEmpty()){
            currectCombination = collectedKeys.stream()
                    .map(k -> String.valueOf(k.getKeyValue()))
                    .collect(Collectors.joining());
        }
        System.out.println("Combinația corectă: " + currectCombination);
    }
    @Override
    public void Update() {
        long currentTime = System.currentTimeMillis();
        int elapsedSeconds = (int) ((currentTime - startTime) / 1000);

        int remaining = Math.max(0, timeLimitSeconds - elapsedSeconds);

        // PLAY TICKING
        if (remaining <= 5 && remaining > 0 && !warningSoundPlayed) {
            SoundPlayer.playSound("res/sounds/ticking.wav");
            warningSoundPlayed = true;
        }

        // TIME EXPIRED
        if (!shouldExit && elapsedSeconds >= timeLimitSeconds) {
            timeExpired = true;
            shouldExit = true;
            message = "Timpul a expirat!";
            SoundPlayer.stopSound("res/sounds/ticking.wav");
            refLink.GetHero().setLife(refLink.GetHero().getLife() - 20);
            State.SetState(GetPreviousState());
            return;
        }

        // NU MAI PROCESA DACĂ E TERMINAT
        if (combinationFound || timeExpired) {
            return;
        }

        // ENTER PRESSED
        if (refLink.GetKeyManager().enter && !enterProcessed) {
            enterProcessed = true;
            if (currentInput.equals(currectCombination)) {
                combinationFound = true;
                message = "Combinație corectă!";
                shouldExit = true;
                lock.setCollected(true);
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

        // INPUT TASTAT
        char typed = refLink.GetKeyManager().getTypedCharacter();
        if (typed != 0) {
            System.out.println("Received char: " + typed);
            if (typed == '\b' && currentInput.length() > 0) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
            } else if (Character.isDigit(typed) && currentInput.length() < currectCombination.length()) {
                currentInput += typed;
            }
        }
    }


    @Override
    public void Draw(Graphics g) {
        int windowWidth = refLink.GetWidth();
        int windowHeight = refLink.GetHeight();

        int rectWidth = 600;
        int rectHeight = 300;
        int rectX = (windowWidth - rectWidth) / 2;
        int rectY = (windowHeight - rectHeight) / 2;

        g.setColor(new Color(0, 0, 0, 200)); // Fundal negru transparent
        g.fillRoundRect(rectX, rectY, rectWidth, rectHeight, 30, 30);
        g.setColor(Color.WHITE); // Bordură
        g.drawRoundRect(rectX, rectY, rectWidth, rectHeight, 30, 30);

        int textOffsetX = 20;
        int textOffsetY = 50;

        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("Combinația Secretă", rectX + textOffsetX, rectY + textOffsetY);

        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString(message, rectX + textOffsetX, rectY + textOffsetY + 40);

        // Afișăm valorile cheilor colectate pentru a ajuta jucătorul (opțional)
        String collectedKeyValues = collectedKeys.stream()
                .map(k -> String.valueOf(k.getKeyValue()))
                .collect(Collectors.joining(" "));
        g.drawString("Chei colectate: " + collectedKeyValues, rectX + textOffsetX, rectY + textOffsetY + 80);


        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("Input: " + currentInput, rectX + textOffsetX, rectY + textOffsetY + 120);

        g.setFont(new Font("Arial", Font.ITALIC, 18));
        g.drawString("Apasă ENTER pentru a verifica.", rectX + textOffsetX, rectY + textOffsetY + 160);
        int elapsedSeconds = (int) ((System.currentTimeMillis() - startTime) / 1000);
        int remaining = Math.max(0, timeLimitSeconds - elapsedSeconds);

        g.setFont(new Font("Arial", Font.PLAIN, 18));
        g.setColor(Color.YELLOW);
        g.drawString("Timp rămas: " + remaining + "s", rectX + textOffsetX, rectY + textOffsetY + 200);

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