package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.States.CombinationState;
import PaooGame.States.State;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class Lock extends Item{
    private boolean collected = false;
    private BufferedImage imgLock;
    private boolean isNearHero = false;
    private List<Key> collectedKeys;

    public Lock(RefLinks refLink, float x, float y, List<Key> collectedKeys) {
        super(refLink, x, y, Assets.TILE_WIDTH, Assets.TILE_HEIGHT);
        this.collectedKeys = collectedKeys;
        this.imgLock = Assets.lock;
        normalBounds = new Rectangle(8,8,width-8,height-8);
        bounds = normalBounds;
    }

    @Override
    public void Update()
    {
        if(!collected) {
            isNearHero = refLink.GetHero().getBounds().intersects(getBounds());
            if (isNearHero && refLink.GetKeyManager().e){
                    State.SetPreviousState(State.GetState());
                    State.SetState(new CombinationState(refLink,this, collectedKeys));
                }
            }
    }

    @Override
    public Rectangle getBounds()
    {
        return new Rectangle((int)x + bounds.x , (int)y + bounds.y, bounds.width, bounds.height);

    }
    @Override
    public void Draw(Graphics g) {
        g.drawImage(imgLock, (int)(x - refLink.GetCamera().getxOffset()),
                (int)(y - refLink.GetCamera().getyOffset()), width, height, null);

        g.setColor(Color.RED); // Culoare vizibilă
        g.drawRect((int)(x + bounds.x - refLink.GetCamera().getxOffset()),
                (int)(y + bounds.y - refLink.GetCamera().getyOffset()),
                bounds.width, bounds.height);


        if (isNearHero) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Apasă E pentru a introduce combinația!",
                    (int) (x - refLink.GetCamera().getxOffset()),
                    (int) (y - refLink.GetCamera().getyOffset() - 20));
        }
    }
    public boolean isCollected() {
        return collected;
    }

    public void setCollected(boolean collected) {
        this.collected = collected;
    }
}
