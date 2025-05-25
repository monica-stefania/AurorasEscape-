package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.States.State;
import PaooGame.States.WinState;

import java.awt.image.BufferedImage;

public class HoriaNPC extends StaticNPC{

    public HoriaNPC(RefLinks refLink, float x, float y, String[] dialogues){
        super(refLink, x, y, dialogues);
        BufferedImage[][] horiaAssets = new BufferedImage[4][1];
        horiaAssets[0] = new BufferedImage[]{Assets.horiaFront1};
        horiaAssets[1] = new BufferedImage[]{Assets.horiaLeft1};
        horiaAssets[2] = new BufferedImage[]{Assets.horiaRight1};
        horiaAssets[3] = new BufferedImage[]{Assets.horiaBack1};
        initAnimations(horiaAssets);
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
            if (refLink.GetKeyManager().e) {
                State.SetState(new WinState(refLink));
            }
        } else {
            if (isShowingMessage)
                isShowingMessage = false;
        }
    }
}



