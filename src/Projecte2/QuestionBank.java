package Projecte2;

public class QuestionBank {

    private Question[] dogQuestions;
    private Question[] catQuestions;

    public QuestionBank() {
        this.dogQuestions = new Question[20];
        this.catQuestions = new Question[20];
        loadCatQuestions();
        loadDogQuestions();
    }

    private void loadCatQuestions() {
        catQuestions[0] = new Question("Gat", "Quantes potes té un gat?",
                new Answer[]{new Answer('A', "2", false), new Answer('B', "4", true), new Answer('C', "6", false)});


    }

    private void loadDogQuestions() {
        dogQuestions[0] = new Question("Gossos", "Quantes potes té un gos?",
                new Answer[]{new Answer('A', "2", false), new Answer('B', "4", true), new Answer('C', "6", false)});

    }

    public Question[] getQuestionsByCategory(String category) {
        if (category.equalsIgnoreCase("Gossos"))
            return dogQuestions;
        return catQuestions;
    }
}
