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
        allInitialQuestions.add(new Question("Care este capitala Frantei?", Arrays.asList("Paris")));
        allInitialQuestions.add(new Question("Cate planete are sistemul solar?", Arrays.asList("8", "opt")));
        allInitialQuestions.add(new Question("Ce animal face 'miau'?", Arrays.asList("pisica", "motan", "pisoi")));
        allInitialQuestions.add(new Question("Care este capitala Romaniei?", Arrays.asList("Bucuresti")));
        allInitialQuestions.add(new Question("Care este capitala Italiei?", Arrays.asList("Roma")));
        allInitialQuestions.add(new Question("Ce merge si nu are picioare?", Arrays.asList("viata", "apa")));
        allInitialQuestions.add(new Question("Cat face 2+2", Arrays.asList("4", "patru")));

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
        System.out.println("QuestionBank has been reset. Total questions: " + questions.size());
    }
}