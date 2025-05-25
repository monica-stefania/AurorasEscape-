package PaooGame.Questions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class QuestionBank {
    private List<Question> questions;
    private Random rand = new Random();

    public QuestionBank() {
        questions = new ArrayList<>();
        questions.add(new Question("Care este capitala Frantei?", Arrays.asList("Paris")));
        questions.add(new Question("Cate planete are sistemul solar?", Arrays.asList("8", "opt")));
        questions.add(new Question("Ce animal face 'miau'?", Arrays.asList("pisica", "motan", "pisoi")));
        questions.add(new Question("Care este capitala Romaniei?", Arrays.asList("Bucuresti")));
        questions.add(new Question("Care este capitala Italiei?", Arrays.asList("Roma")));
        questions.add(new Question("Ce merge si nu are picioare?", Arrays.asList("viata", "apa")));
        questions.add(new Question("Cat face 2+2", Arrays.asList("4", "patru")));

    }

    public boolean isEmpty() {
        return questions.isEmpty();
    }

    public Question getRandomQuestion() {
        if(questions.isEmpty()) return null;

        int index = rand.nextInt(questions.size());
        return questions.remove(index);    }
}
