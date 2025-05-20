package PaooGame.States;

import PaooGame.Effects.SoundPlayer;
import PaooGame.Items.Key;
import PaooGame.RefLinks;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CombinationState extends State {
    private List<Key> collectedKeys;
    private String currentInput = "";
    private String correctCombination = "";
    private boolean combinationFound = false;
    private boolean enterProcessed = false;
    private long startTime;
    private int timeLimitSeconds = 20; // exemplu: 20 de secunde
    private int penaltySeconds = 5;    // penalizare la răspuns greșit
    private boolean timeExpired = false;
    private boolean shouldExit = false;
    private boolean warningSoundPlayed = false;
    private String message = "Introdu combinația (numai cifre):";

    public CombinationState(RefLinks refLinks, List<Key> collectedKeys) {
        super(refLinks);
        this.collectedKeys = collectedKeys;
        this.startTime = System.currentTimeMillis();
        generateCorrectCombination(); // Generăm combinația corectă la inițializare
        refLink.GetKeyManager().resetTypedCharacter(); // Resetăm buffer-ul tastaturii
        currentInput = "";
    }

    private void generateCorrectCombination() {
        //collectedKeys.sort((k1, k2) -> Float.compare(k1.getX(), k2.getX()));

        StringBuilder sb = new StringBuilder();
        for (Key key : collectedKeys) {
            sb.append(key.getKeyValue());
        }
        correctCombination = sb.toString();
        System.out.println("Combinația corectă (DEBUG): " + correctCombination); // Pentru debugging
    }

    @Override
    public void Update() {
        long currentTime = System.currentTimeMillis();
        int elapsedSeconds = (int) ((currentTime - startTime) / 1000);

        int remaining = Math.max(0, timeLimitSeconds - elapsedSeconds);

        if (remaining <= 5 && remaining>=0 && !warningSoundPlayed) {
            SoundPlayer.playSound("res/sounds/ticking.wav"); // Un sunet care are toate ticăiturile
            warningSoundPlayed = true;
        }

        // Timeout
        if (!shouldExit && elapsedSeconds >= timeLimitSeconds) {
            timeExpired = true;
            shouldExit = true;
            State.SetState(GetPreviousState());
            return;
        }
        if (combinationFound) {
            return; // Nu mai procesăm input dacă s-a găsit combinația
        }

        if (refLink.GetKeyManager().enter && !enterProcessed) {
            enterProcessed = true; // Setăm flag-ul pentru a preveni procesarea multiplă
            String playerAttempt = currentInput.trim();

            if (playerAttempt.equals(correctCombination)) {
                combinationFound = true;
                message = "Combinație corectă! Felicitări!";
                new java.util.Timer().schedule(
                        new java.util.TimerTask() {
                            @Override
                            public void run() {
                                State.SetState(GetPreviousState()); // Te întorci la state-ul anterior
                            }
                        },
                        2000 // Așteaptă 2 secunde înainte de a părăsi state-ul
                );

            } else {
                message = "Combinație incorectă. Reîncearcă!";
                currentInput = ""; // Răspuns greșit, golește inputul
                startTime -= penaltySeconds * 1000L; // scade timpul rămas
                SoundPlayer.playSound("res/sounds/wrong.wav");
            }
        } else if (!refLink.GetKeyManager().enter) {
            enterProcessed = false; // Resetăm flag-ul când ENTER este eliberat
        }

        // Procesare input de la tastatură (doar cifre)
        char typed = refLink.GetKeyManager().getTypedCharacter();
        if (typed != 0) {
            if (typed == '\b' && currentInput.length() > 0) { // Backspace
                currentInput = currentInput.substring(0, currentInput.length() - 1);
            } else if (Character.isDigit(typed) && currentInput.length() < correctCombination.length()) {
                // Permitem doar cifre și limităm lungimea input-ului la lungimea combinației corecte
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
    }
}