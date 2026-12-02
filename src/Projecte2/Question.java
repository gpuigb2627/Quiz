package Projecte2;

public class Question {

    private String category;
    private String statement;
    private Answer[] answers;

    public Question(String categoria, String statement, Answer[] answer) {
        this.category = categoria;
        this.statement = statement;
        answers = answer;
    }

    public String getCategory() {
        return category;
    }

    public String getStatement() {
        return statement;
    }

    public Answer[] getAnswers() {
        return answers;
    }
}
