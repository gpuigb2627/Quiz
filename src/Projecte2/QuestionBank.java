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
        catQuestions[0] = new Question("Gats", "Quantes potes té un gat?",
                new Answer[]{new Answer('A', "2", false), new Answer('B', "4", true), new Answer('C', "6", false)});
        catQuestions[1] = new Question("Gats", "Quantes hores al dia dorm de mitjana un gat adult?",
                new Answer[]{new Answer('A', "Entre 6 i 8 hores", false), new Answer('B', "Entre 12 i 16 hores", true), new Answer('C', "Més de 20 hores", false)});
        catQuestions[2] = new Question("Gats", "Quin gust no poden detectar els gats?",
                new Answer[]{new Answer('A', "El salat", false), new Answer('B', "L'amarg", false), new Answer('C', "El dolç", true)});
        catQuestions[3] = new Question("Gats", "Per a què fan servir principalment els bigotis els gats?",
                new Answer[]{new Answer('A', "Per mesurar espais i orientar-se", true), new Answer('B', "Per regular la temperatura corporal", false), new Answer('C', "Per atraure altres gats", false)});
    }
    private void loadDogQuestions() {
        dogQuestions[0] = new Question("Gossos", "Quantes potes té un gos?",
                new Answer[]{new Answer('A', "2", false), new Answer('B', "4", true), new Answer('C', "6", false)});
        dogQuestions[1] = new Question("Gossos", "Per on suen principalment els gossos?",
                new Answer[]{new Answer('A', "Per la llengua", false), new Answer('B', "Pels coixinets de les potes", true), new Answer('C', "Per les orelles", false)});
        dogQuestions[2] = new Question("Gossos", "Quina és la raça de gos més ràpida del món?",
                new Answer[]{new Answer('A', "Llebrer anglès (Greyhound)", true), new Answer('B', "Pastor alemany", false), new Answer('C', "Husky siberià", false)});
        dogQuestions[3] = new Question("Gossos", "Quantes dents té un gos adult?",
                new Answer[]{new Answer('A', "32 dents", false), new Answer('B', "42 dents", true), new Answer('C', "28 dents", false)});

    }

    public Question[] getQuestionsByCategory(String category) {
        if (category.equalsIgnoreCase("Gossos"))
            return dogQuestions;
        return catQuestions;
    }
}
