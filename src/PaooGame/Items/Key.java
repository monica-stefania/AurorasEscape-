package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Key extends Item{
    private boolean collected;
    private BufferedImage imgKey;

    public Key(RefLinks refLink, float x, float y)
    {
        super(refLink, x, y, Assets.key.getWidth(), Assets.key.getHeight());
        collected = false;
        imgKey = Assets.key;

        //Setam bounds-ul pentru coliziune
        normalBounds = new Rectangle(8,8,width-16,height-16);
        bounds = normalBounds;
    }

    public void collect()
    {
        collected = true;
    }

    public boolean isCollected()
    {
        return collected;
    }

    @Override
    public Rectangle getBounds()
    {
        return new Rectangle(
                (int) (x - refLink.GetCamera().getxOffset()),
                (int) (y - refLink.GetCamera().getyOffset()),
                width,
                height
        );
    }

    @Override
    public void Update()
    {
        if(!collected && refLink.GetHero().getBounds().intersects(getBounds()))
            collect();
    }

    @Override
    public void Draw(Graphics g)
    {
        if(!collected)
            g.drawImage(imgKey,(int)(x - refLink.GetCamera().getxOffset()),(int)(y - refLink.GetCamera().getyOffset()),width,height,null);
    }
}
