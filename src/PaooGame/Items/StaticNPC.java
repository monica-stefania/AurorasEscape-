package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.sql.SQLOutput;

public class StaticNPC extends Character {
    private String[] dialogues;
    private int currentDialogue;
    private boolean isShowingMessage;
    private float detectionRange = 48.0f;

    public StaticNPC(RefLinks refLink, float x, float y, String[] dialogues) {
        super(refLink, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
        this.dialogues = dialogues;
        this.currentDialogue = 0;
        this.isShowingMessage = false;
        normalBounds.x = 10;
        normalBounds.y = 16;
        normalBounds.width = 28;
        normalBounds.height = 30;

        BufferedImage[][] npcAssets = new BufferedImage[4][4];
        npcAssets[0] = new BufferedImage[]{Assets.oldWomanFront1, Assets.oldWomanFront2, Assets.oldWomanFront3, Assets.oldWomanFront4};
        npcAssets[1] = new BufferedImage[]{Assets.oldWomanLeft1, Assets.oldWomanLeft2, Assets.oldWomanLeft3, Assets.oldWomanLeft4};
        npcAssets[2] = new BufferedImage[]{Assets.oldWomanRight1, Assets.oldWomanRight2, Assets.oldWomanRight3, Assets.oldWomanRight4};
        npcAssets[3] = new BufferedImage[]{Assets.oldWomanBack1, Assets.oldWomanBack2, Assets.oldWomanBack3, Assets.oldWomanBack4};
        initAnimations(npcAssets);
        direction = 0;
        animationIndex = 0;
    }

    @Override
    public void Update() {
        //verific distanta fata de erou
        Hero hero = refLink.GetHero();
        float dx = x - hero.GetX();
        float dy = y - hero.GetY();
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if (distance < detectionRange) {
            if (!isShowingMessage) {
                interact();
            }
            isShowingMessage = true;
            updateDirectionToHero();
        } else {
            if (isShowingMessage)
                isShowingMessage = false;
        }
        //System.out.println("NPC: "+GetX()+"x"+GetY());
    }

    @Override
    public void Draw(Graphics g) {
        g.drawImage(animations[direction][animationIndex],
                (int) (x - refLink.GetCamera().getxOffset()),
                (int) (y - refLink.GetCamera().getyOffset()),
                width, height, null);
        if (isShowingMessage) {
            drawSpeechBubble(g);
        }
    }

    public void interact() {
        isShowingMessage = true;
        currentDialogue = (currentDialogue + 1) % dialogues.length;
    }

    private void drawSpeechBubble(Graphics g) {
        String message = dialogues[currentDialogue];
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(message);
        int bubbleWidth = Math.max(textWidth + 20, 100);
        int bubbleHeight = 40;
        int arrowHeight = 10;

        int bubbleX = (int) (x - refLink.GetCamera().getxOffset() + width / 2 - bubbleWidth / 2);
        int bubbleY = (int) (y - refLink.GetCamera().getyOffset() - bubbleHeight - arrowHeight);

        g.setColor(Color.WHITE);
        g.fillRoundRect(bubbleX, bubbleY, bubbleWidth, bubbleHeight, 20, 20);

        int[] xPoints = {bubbleX + bubbleWidth / 2 - 5, bubbleX + bubbleWidth / 2 + 5, bubbleX + bubbleWidth / 2};
        int[] yPoints = {bubbleY + bubbleHeight, bubbleY + bubbleHeight, bubbleY + bubbleHeight + arrowHeight};
        g.fillPolygon(xPoints, yPoints, 3);

        g.setColor(Color.BLACK);
        g.drawRoundRect(bubbleX, bubbleY, bubbleWidth, bubbleHeight, 20, 20);
        g.drawPolygon(xPoints, yPoints, 3);

        int textX = bubbleX + (bubbleWidth - textWidth) / 2;
        int textY = bubbleY + bubbleHeight / 2 + fm.getAscent() / 2 - 2;
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString(message, textX, textY);
    }

    @Override
    public void Move() {
        // NPC-ul static nu se mișcă
    }

    private void updateDirectionToHero() {
        Hero hero = refLink.GetHero();
        float dx = hero.GetX() - x;
        float dy = hero.GetY() - y;

        if (Math.abs(dx) > Math.abs(dy)) {
            direction = (dx > 0) ? 1 : 2; // Right : Left
        } else {
            direction = (dy > 0) ? 0 : 3; // Down : Up
        }
    }
}
