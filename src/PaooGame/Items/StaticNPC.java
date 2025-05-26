package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.sql.SQLOutput;

/**
 * Clasa StaticNPC reprezintă un personaj NPC care stă pe loc
 * și interacționează cu jucătorul afișând mesaje de dialog atunci când acesta se apropie.
 * NPC-ul se uită automat spre jucător când este în apropiere.
 */
public class StaticNPC extends Character {
    private String[] dialogues; // Lista de replici ale NPC-ului
    private int currentDialogue; // Indexul curent al replicii afișate
    protected boolean isShowingMessage; // Indică dacă NPC-ul afișează un mesaj
    protected float detectionRange = 48.0f; // Raza în care detectează jucătorul

    /**
     * Constructor pentru NPC-ul static.
     *
     * @param refLink   Referință către obiectul principal al jocului (contextul).
     * @param x         Coordonata X a poziției NPC-ului în lume.
     * @param y         Coordonata Y a poziției NPC-ului în lume.
     * @param dialogues Lista de replici afișate de NPC la interacțiune.
     */
    public StaticNPC(RefLinks refLink, float x, float y, String[] dialogues) {
        super(refLink, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
        this.dialogues = dialogues;
        this.currentDialogue = 0;
        this.isShowingMessage = false;
        normalBounds.x = 8;
        normalBounds.y = 8;
        normalBounds.width = 32;
        normalBounds.height = 32;
        bounds = normalBounds;

        // Setări implicite pentru animație
        direction = 0;         // 0 = jos
        animationIndex = 0;
    }

    /**
     * Actualizează starea NPC-ului în fiecare cadru.
     * Verifică dacă jucătorul este în apropiere și inițiază dialogul dacă este cazul.
     */
    @Override
    public void Update() {
        Hero hero = refLink.GetHero();
        float dx = x - hero.GetX();
        float dy = y - hero.GetY();
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if (distance < detectionRange) {
            if (!isShowingMessage) {
                interact(); // Afișează următorul mesaj
            }
            isShowingMessage = true;
            updateDirectionToHero(); // Întoarce NPC-ul către jucător
        } else {
            isShowingMessage = false;
        }
    }

    /**
     * Desenează NPC-ul pe ecran și, dacă este cazul, balonul de dialog.
     *
     * @param g Obiectul Graphics folosit pentru desenare.
     */
    @Override
    public void Draw(Graphics g) {
        // Desenează sprite-ul curent
        g.drawImage(animations[direction][animationIndex],
                (int) (x - refLink.GetCamera().getxOffset()),
                (int) (y - refLink.GetCamera().getyOffset()),
                width, height, null);

        // Desenează balonul de dialog dacă e cazul
        if (isShowingMessage) {
            drawSpeechBubble(g);
        }

    }

    /**
     * Comută la următorul mesaj de dialog din listă.
     */
    public void interact() {
        isShowingMessage = true;
        currentDialogue = (currentDialogue + 1) % dialogues.length;
    }

    /**
     * Desenează un balon de vorbire deasupra capului NPC-ului cu mesajul curent.
     *
     * @param g Obiectul Graphics folosit pentru desenare.
     */
    private void drawSpeechBubble(Graphics g) {
        String message = dialogues[currentDialogue]; //ia textul curent din lista de dialoguri
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(message);     //masoara latimea textului in pixeli
        int bubbleWidth = Math.max(textWidth + 20, 100);
        int bubbleHeight = 40;
        int arrowHeight = 10;
        //calculam pozitia bubble speech-ului pe ecran pentru a fi pozitionat deasupra npc-ului
        int bubbleX = (int) (x - refLink.GetCamera().getxOffset() + width / 2 - bubbleWidth / 2);
        int bubbleY = (int) (y - refLink.GetCamera().getyOffset() - bubbleHeight - arrowHeight);
        //desenam dreptunghiul alb cu colturile rotunjite
        g.setColor(Color.WHITE);
        g.fillRoundRect(bubbleX, bubbleY, bubbleWidth, bubbleHeight, 20, 20);
        //desenam o sageata triunghiulara orientata in jos, care ies din balon si arata spre npc
        int[] xPoints = {bubbleX + bubbleWidth / 2 - 5, bubbleX + bubbleWidth / 2 + 5, bubbleX + bubbleWidth / 2};
        int[] yPoints = {bubbleY + bubbleHeight, bubbleY + bubbleHeight, bubbleY + bubbleHeight + arrowHeight};
        g.fillPolygon(xPoints, yPoints, 3);
        //adauga contur negru balonului si sagetii
        g.setColor(Color.BLACK);
        g.drawRoundRect(bubbleX, bubbleY, bubbleWidth, bubbleHeight, 20, 20);
        g.drawPolygon(xPoints, yPoints, 3);
        //calculam pozitia la care trebuie scris textul, astfel incat sa fie centrat in balon
        int textX = bubbleX + (bubbleWidth - textWidth) / 2;    //cât să înceapa textul ca să fie centrat pe orizontala
        int textY = bubbleY + bubbleHeight / 2 + fm.getAscent() / 2 - 2; //vertical, se folosește fm.getAscent() pentru a-l alinia inauntru.
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString(message, textX, textY);
    }

    /**
     * Suprascrie metoda Move pentru că NPC-ul static nu se mișcă.
     */
    @Override
    public void Move() {
        // NPC-ul static nu se mișcă
    }

    /**
     * Actualizează direcția în care se uită NPC-ul, în funcție de poziția jucătorului.
     */
    public void updateDirectionToHero() {
        Hero hero = refLink.GetHero();
        float dx = hero.GetX() - x;
        float dy = hero.GetY() - y;

        if (Math.abs(dx) > Math.abs(dy)) {
            direction = (dx > 0) ? 1 : 2; // Dreapta : Stânga
        } else {
            direction = (dy > 0) ? 0 : 3; // Jos : Sus
        }
    }

    /**
     * Returnează dreptunghiul de coliziune pentru NPC.
     *
     * @return Obiect Rectangle ce definește zona de coliziune.
     */
    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) x + bounds.x, (int) y + bounds.y, bounds.width, bounds.height);
    }
    public void cleanUp() {
        dialogues = null;        // Eliberează referința la array-ul de dialoguri
        isShowingMessage = false;
        currentDialogue = 0;
    }

}
