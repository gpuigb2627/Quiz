package Projecte2;

public class Answer {

    private char label;
    private String text;
    private boolean isCorrect;

    public Answer(char label, String text, boolean iscorrect) {
        this.label = label;
        this.text = text;
        this.isCorrect = iscorrect;
    }

    public char getLabel() {
        return label;
    }

    public String getText() {
        return text;
    }

    public boolean isCorrect() {
        return isCorrect;
    }

}
