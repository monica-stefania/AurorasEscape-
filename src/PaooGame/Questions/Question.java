package PaooGame.Questions;

import java.util.List;

/**
 * Clasa Question reprezintă un model pentru o întrebare de tip quiz
 * care este utilizată în cadrul jocului pentru teste, provocări sau alte interacțiuni.
 */
public class Question {
    private String question;         // Textul întrebării
    private List<String> answers;   // Lista de răspunsuri corecte la întrebări

    /**
     * Constructor pentru clasa Question.
     *
     * @param question Textul întrebării.
     * @param answers Lista de răspunsuri posibile.
     */
    public Question(String question, List<String> answers) {
        this.question = question;
        this.answers = answers;
    }

    /**
     * Returnează textul întrebării.
     *
     * @return Un String ce conține întrebarea.
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Setează textul întrebării.
     *
     * @param question Noul text al întrebării.
     */
    public void setQuestion(String question) {
        this.question = question;
    }

    /**
     * Returnează lista răspunsurilor corecte.
     *
     * @return O listă de String-uri reprezentând răspunsurile corecte la întrebări.
     */
    public List<String> getAnswers() {
        return answers;
    }

    /**
     * Setează lista răspunsurilor corecte.
     *
     * @param answers Noua listă de răspunsuri corecte.
     */
    public void setAnswers(List<String> answers) {
        this.answers = answers;
    }
}
