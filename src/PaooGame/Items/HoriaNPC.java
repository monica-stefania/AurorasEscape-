package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

import java.awt.image.BufferedImage;

public class HoriaNPC extends StaticNPC{
    public HoriaNPC(RefLinks refLink, float x, float y, String[] dialogues){
        super(refLink, x, y, dialogues);
        BufferedImage[][] npcAssets = new BufferedImage[4][1];
        npcAssets[0] = new BufferedImage[]{Assets.horiaFront1};
        npcAssets[1] = new BufferedImage[]{Assets.horiaLeft1};
        npcAssets[2] = new BufferedImage[]{Assets.horiaRight1};
        npcAssets[3] = new BufferedImage[]{Assets.horiaBack1};
        initAnimations(npcAssets);
    }
}
