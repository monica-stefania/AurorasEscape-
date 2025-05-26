package PaooGame.Levels;

import PaooGame.RefLinks;

/*! \class public class LevelFactory
    \brief Implementeaza sablonul de proiectare Factory Method pentru crearea obiectelor de tip Level.
 */
public class LevelFactory {

    /*! \fn public static Level createLevel(int levelNumber, RefLinks refLink)
        \brief Metoda statica ce creaza si returneaza o instanta a unui nivel specificat de numar.

        \param levelNumber Numarul nivelului ce trebuie creat.
        \param refLink O referinta catre obiectul shortcut (RefLinks), necesara pentru initializarea nivelului.
        \return O instanta a clasei Level corespunzatoare numarului. In caz de eroare, returneaza Level1 ca fallback.
     */
    public static Level createLevel(int levelNumber, RefLinks refLink) {
        Level level = null;
        try {
            switch (levelNumber) {
                case 1:
                    level = new Level1(refLink);
                    break;
                case 2:
                    level = new Level2(refLink);
                    break;
                case 3:
                    level = new Level3(refLink);
                    break;
                default:
                    // Dacă nivelul nu este definit explicit, aruncăm o excepție internă
                    throw new IllegalArgumentException("Nivel invalid: " + levelNumber);
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Eroare la crearea nivelului: " + e.getMessage() + ". Se încarcă Level1 ca fallback.");
            level = new Level1(refLink); // Fallback la nivelul 1
        } catch (Exception e) {
            // Prinde orice altă excepție neașteptată în timpul creării nivelului
            System.err.println("Eroare neașteptată la crearea nivelului " + levelNumber + ": " + e.getMessage() + ". Se încarcă Level1 ca fallback.");
            e.printStackTrace(); // Afișează stack trace pentru debugging detaliat
            level = new Level1(refLink); // Fallback la nivelul 1
        }
        return level;
    }
}