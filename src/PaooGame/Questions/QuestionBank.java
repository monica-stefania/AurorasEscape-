// PaooGame/Questions/QuestionBank.java
package PaooGame.Questions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Clasa QuestionBank gestionează un set de întrebări de tip quiz
 * care pot fi utilizate în cadrul jocului. Permite extragerea aleatoare a întrebărilor
 * și resetarea listei pentru reutilizare.
 */
public class QuestionBank {
    private List<Question> allInitialQuestions; // Stochează TOATE întrebările
    private List<Question> questions; // Lista de întrebări disponibile acum
    private Random rand = new Random(); // Generator de numere aleatoare pentru generarea unei întrebări aleatoare.

    /**
     * Constructorul clasei QuestionBank.
     * Inițializează setul de întrebări și pregătește lista pentru extragere.
     */
    public QuestionBank() {
        allInitialQuestions = new ArrayList<>();
        allInitialQuestions.add(new Question("Ce este numai al tău, dar toată lumea îl folosește?", Arrays.asList("numele")));
        allInitialQuestions.add(new Question("Ce roată nu se mișcă atunci când o mașină virează la dreapta?\n", Arrays.asList("roata de rezerva")));
        allInitialQuestions.add(new Question("Cu cât scoți mai mult din ea, cu atât devine mai mare. Ce e?\n", Arrays.asList("groapa")));
        allInitialQuestions.add(new Question("Care cer n-are stele?", Arrays.asList("cerul gurii")));
        allInitialQuestions.add(new Question("ce trece prin perete și nu îl sparge?", Arrays.asList("gandul")));
        allInitialQuestions.add(new Question("Ce merge și nu are picioare?", Arrays.asList("viata")));
        allInitialQuestions.add(new Question("Ce are patru picioare, dar nu merge", Arrays.asList("scaunul","masa")));

        resetQuestions(); // Inițial, populează lista de întrebări disponibile
    }

    /**
     * Verifică dacă mai sunt întrebări disponibile pentru a fi extrase.
     *
     * @return true dacă lista de întrebări este goală, altfel false.
     */
    public boolean isEmpty() {
        return questions.isEmpty();
    }

    /**
     * Returnează o întrebare aleatorie din lista curentă și o elimină din listă.
     *
     * @return O instanță Question sau null dacă lista este goală.
     */
    public Question getRandomQuestion() {
        if(questions.isEmpty()) return null;

        int index = rand.nextInt(questions.size());
        return questions.remove(index);
    }

    /**
     * Resetează lista de întrebări disponibile, reîncărcând toate întrebările inițiale.
     */
    public void resetQuestions() {
        questions = new ArrayList<>(allInitialQuestions);
        Collections.shuffle(questions); // Amestecă-le, dacă vrei
    }
}