package PaooGame;

import PaooGame.GameWindow.GameWindow;

public class Main
{
    public static void main(String[] args)
    {
        Game paooGame = new Game("Aurora's Escape", 960, 480);
        paooGame.StartGame();
    }
}
