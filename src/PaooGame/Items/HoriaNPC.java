package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.States.State;
import PaooGame.States.WinState;

import java.awt.image.BufferedImage;

/**
 * Clasa HoriaNPC definește un personaj NPC numit Horia,
 * care interacționează cu eroul atunci când acesta se apropie și poate declanșa finalul jocului.
 *
 * Horia este afișat cu un sprite static în funcție de direcția față de jucător.
 */
public class HoriaNPC extends StaticNPC{

    /**
     * Constructor pentru inițializarea obiectului HoriaNPC.
     *
     * @param refLink   Referință la obiectul RefLinks care oferă acces la resursele jocului.
     * @param x         Coordonata X a poziției pe hartă.
     * @param y         Coordonata Y a poziției pe hartă.
     * @param dialogues Array de stringuri care conține replicile NPC-ului.
     */
    public HoriaNPC(RefLinks refLink, float x, float y, String[] dialogues){
        super(refLink, x, y, dialogues);

        // Inițializarea sprite-urilor pentru fiecare direcție
        BufferedImage[][] horiaAssets = new BufferedImage[4][1];
        horiaAssets[0] = new BufferedImage[]{Assets.horiaFront1};
        horiaAssets[1] = new BufferedImage[]{Assets.horiaLeft1};
        horiaAssets[2] = new BufferedImage[]{Assets.horiaRight1};
        horiaAssets[3] = new BufferedImage[]{Assets.horiaBack1};
        initAnimations(horiaAssets);
    }

    /**
     * Actualizează comportamentul NPC-ului Horia:
     * - Verifică distanța față de erou.
     * - Afișează mesajul dacă jucătorul este aproape.
     * - Se orientează spre jucător.
     * - Dacă tasta 'E' este apăsată, trece la starea de victorie (WinState).
     */
    @Override
    public void Update() {
        //verific distanta fata de erou
        Hero hero = refLink.GetHero();
        float dx = x - hero.GetX();
        float dy = y - hero.GetY();
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        // Dacă eroul este destul de aproape
        if (distance < detectionRange) {
            // Dacă nu s-a afișat deja mesajul, inițiază interacțiunea
            if (!isShowingMessage) {
                interact();
            }
            isShowingMessage = true;
            // Se orientează spre erou
            updateDirectionToHero();
            // Dacă jucătorul apasă tasta E, se trece la starea de câștig
            if (refLink.GetKeyManager().e) {
                State.SetState(new WinState(refLink));
            }
        } else {
            // Dacă jucătorul se îndepărtează, ascunde mesajul
            if (isShowingMessage)
                isShowingMessage = false;
        }
    }
}



