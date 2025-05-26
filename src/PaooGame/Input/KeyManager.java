package PaooGame.Input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/*! \class public class KeyManager implements KeyListener
    \brief Gestioneaza intrarea (input-ul) de tastatura.

    Clasa citeste daca au fost apasata o tasta, stabiliteste ce tasta a fost actionata si seteaza corespunzator un flag.
    In program trebuie sa se tina cont de flagul aferent tastei de interes. Daca flagul respectiv este true inseamna
    ca tasta respectiva a fost apasata si false nu a fost apasata.
 */
public class KeyManager implements KeyListener {
    private boolean[] keys; /*!< Vector de flaguri pentru toate tastele. Tastele vor fi regasite dupa cod [0 - 255]*/
    private char typedChar = 0;
    public boolean up;      /*!< Flag pentru tasta "sus" apasata.(mișcare prin meniu și a eroului)*/
    public boolean down;    /*!< Flag pentru tasta "jos" apasata. (mișcare prin meniu și a eroului)*/
    public boolean left;    /*!< Flag pentru tasta "stanga" apasata. (mișcare a eroului)*/
    public boolean right;   /*!< Flag pentru tasta "dreapta" apasata. (mișcare a eroului)*/
    public boolean esc; /*!< Flag pentru tasta "esc" apasata.(accesează meniul)*/
    public boolean enter; /*!< Flag pentru tasta "enter" apasata.(diferite interacțiuni:
    introducerea unui raspuns corect la întrebare, selectarea stării dorite a jocului din meniu)*/
    public boolean space; /*!< Flag pentru tasta "space" apasata.(atacul eroului)*/
    public boolean f5; /*!< Flag pentru tasta "f5" apasata.(salvează progresul)*/
    public boolean e; /*!< Flag pentru tasta "e" apasata.(interacțiunea cu cheile și cu Horia)*/
    /*! \fn public KeyManager()
        \brief Constructorul clasei.
     */
    public KeyManager() {
        ///Constructie vector de flaguri aferente tastelor.
        keys = new boolean[256];
    }


    public void Update() {
        up = keys[KeyEvent.VK_W];
        down = keys[KeyEvent.VK_S];
        left = keys[KeyEvent.VK_A];
        right = keys[KeyEvent.VK_D];
        esc = keys[KeyEvent.VK_ESCAPE];
        enter = keys[KeyEvent.VK_ENTER];
        space = keys[KeyEvent.VK_SPACE];
        f5 = keys[KeyEvent.VK_F5];
        e = keys[KeyEvent.VK_E];
    }


    /*! \fn public void keyPressed(KeyEvent e)
        \brief Functie ce va fi apelata atunci cand un un eveniment de tasta apasata este generat.

         \param e obiectul eveniment de tastatura.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        ///se retine in vectorul de flaguri ca o tasta a fost apasata.
        keys[e.getKeyCode()] = true;
    }

    /*! \fn public void keyReleased(KeyEvent e)
        \brief Functie ce va fi apelata atunci cand un un eveniment de tasta eliberata este generat.

         \param e obiectul eveniment de tastatura.
     */
    @Override
    public void keyReleased(KeyEvent e) {
        ///se retine in vectorul de flaguri ca o tasta a fost eliberata.
        keys[e.getKeyCode()] = false;
    }

    /*! \fn public void keyTyped(KeyEvent e)
        \brief Functie ce va fi apelata atunci cand o tasta a fost apasata si eliberata.
        Momentan aceasta functie nu este utila in program.
     */
    @Override
    public void keyTyped(KeyEvent e) {
        typedChar = e.getKeyChar();
    }
    public char getTypedCharacter() {
        char c = typedChar;
        typedChar = 0;
        return c;
    }
    public void resetTypedCharacter() {
        typedChar = 0;
    }
}