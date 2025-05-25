package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.Questions.Question;
import PaooGame.Questions.QuestionBank;
import PaooGame.RefLinks;
import PaooGame.States.QuestionState;
import PaooGame.States.State;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class Key extends Item{
    private String id;
    private boolean collected = false;
    private BufferedImage imgKey;
    private final int keyIndex; // Indexul cheii
    private boolean isNearHero = false;
    private int keyValue;

    public Key(RefLinks refLink, String id, float x, float y, int keyIndex)
    {
        super(refLink, x, y, Assets.key.getWidth(), Assets.key.getHeight());
        this.id = id;
        this.keyIndex = keyIndex;
        this.imgKey = Assets.key;
        //Setam bounds-ul pentru coliziune
        normalBounds = new Rectangle(8,8,width-8,height-8);
        bounds = normalBounds;
        this.keyValue = -1;
    }
    public String getId() {
        return id;
    }
    public int getKeyIndex() {
        return keyIndex;
    }

    public void collect()
    {
        collected = true;
        Random rand = new Random();
        this.keyValue = rand.nextInt(10);
        System.out.println("Cheia " + id + " colectată! Valoare: " + keyValue); // Pentru debugging
    }

    public boolean isCollected()
    {
        return collected;
    }

    @Override
    public Rectangle getBounds()
    {
        return new Rectangle((int)x + bounds.x , (int)y + bounds.y, bounds.width, bounds.height);

    }
    public int getKeyValue() {
        return keyValue;
    }
    public void setCollected(boolean collected) {
        this.collected = collected;
    }

    public void setKeyValue(int keyValue) {
        this.keyValue = keyValue;
    }
    @Override
    public void Update()
    {
        Hero hero = refLink.GetHero();
        if (hero == null) { // Verifica dacă eroul este null
            System.out.println("Key.Update(): Hero is null. Skipping update.");
            return;
        }
        if(refLink.isKeyCollected(keyIndex)) {
            collected = true; // Dacă RefLinks zice că e colectată, o marcăm și vizual ca atare
            // Asigură-te că valoarea cheii este preluată din RefLinks dacă este deja colectată
            this.keyValue = refLink.getCollectedKeyValues().get(keyIndex);
        }
        if(!collected) {
            isNearHero = refLink.GetHero().getBounds().intersects(getBounds());
            if (isNearHero && refLink.GetKeyManager().e) {
                Question question = refLink.GetQuestionBank().getRandomQuestion();
                if (question != null) {
                    State.SetPreviousState(State.GetState());
                    State.SetState(new QuestionState(refLink, question, this));
                }
            }
        }
    }

    @Override
    public void Draw(Graphics g)
    {
        if(!collected) {
            g.setColor(Color.RED);
            Rectangle keyBounds = getBounds();
            g.drawRect((int)(keyBounds.x - refLink.GetCamera().getxOffset()),
                    (int)(keyBounds.y - refLink.GetCamera().getyOffset()),
                    keyBounds.width, keyBounds.height);
            g.drawImage(imgKey, (int) (x - refLink.GetCamera().getxOffset()), (int) (y - refLink.GetCamera().getyOffset()), width, height, null);
        }

       // Afișăm un mesaj dacă jucătorul este aproape
        if (isNearHero && !collected) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Apasă E pentru a răspunde la întrebare!",
                    (int) (x - refLink.GetCamera().getxOffset()),
                    (int) (y - refLink.GetCamera().getyOffset() - 20)
            );
        }
        if (collected) {
            g.setColor(Color.BLUE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Cheie: " + keyValue, (int) (x - refLink.GetCamera().getxOffset()), (int) (y - refLink.GetCamera().getyOffset() + 50));
        }
    }
}
