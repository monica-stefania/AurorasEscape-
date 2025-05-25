package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

import java.awt.image.BufferedImage;

public class OldWomanNPC extends StaticNPC{
    public OldWomanNPC(RefLinks refLink, float x, float y, String[] dialogues){
        super(refLink, x, y, dialogues);
        BufferedImage[][] npcAssets = new BufferedImage[4][1];
        npcAssets[0] = new BufferedImage[]{ Assets.oldWomanFront4};
        npcAssets[1] = new BufferedImage[]{Assets.oldWomanLeft4};
        npcAssets[2] = new BufferedImage[]{Assets.oldWomanRight4};
        npcAssets[3] = new BufferedImage[]{ Assets.oldWomanBack4};
        initAnimations(npcAssets);
    }

}
