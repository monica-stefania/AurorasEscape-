package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

import java.awt.image.BufferedImage;

/**
 * Clasa OldWomanNPC definește un personaj NPC static,
 * reprezentând o bătrână care poate interacționa cu jucătorul prin dialoguri.
 * Aceasta extinde funcționalitatea clasei de bază StaticNPC.
 */
public class OldWomanNPC extends StaticNPC{

    /**
     * Constructor pentru obiectul OldWomanNPC.
     *
     * @param refLink    Referință către obiectul principal al jocului (contextul jocului).
     * @param x          Coordonata X unde se va poziționa NPC-ul în lumea jocului.
     * @param y          Coordonata Y unde se va poziționa NPC-ul în lumea jocului.
     * @param dialogues  Array de texte care reprezintă replicile acestui NPC.
     */
    public OldWomanNPC(RefLinks refLink, float x, float y, String[] dialogues){
        super(refLink, x, y, dialogues);
        // Inițializează sprite-urile pentru fiecare direcție (sus, jos, stânga, dreapta)
        BufferedImage[][] npcAssets = new BufferedImage[4][1];
        npcAssets[0] = new BufferedImage[]{ Assets.oldWomanFront4};
        npcAssets[1] = new BufferedImage[]{Assets.oldWomanLeft4};
        npcAssets[2] = new BufferedImage[]{Assets.oldWomanRight4};
        npcAssets[3] = new BufferedImage[]{ Assets.oldWomanBack4};
        // Inițializează animațiile NPC-ului cu sprite-urile definite
        initAnimations(npcAssets);
    }

}
