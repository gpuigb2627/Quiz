package Projecte2;

import java.time.LocalDateTime;

public class GameRecord {

    private String username;
    private LocalDateTime dateTime;
    private int correctAnswers;
    private int incorrectAnswers;

    public GameRecord(String nom, LocalDateTime datahorari, int correctAnswers, int incorrectAnswers) {
        this.username = nom;
        this.dateTime = datahorari;
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
    }

    @Override
    public String toString() {
        return "GameRecord{" +
                "nom='" + username + '\'' +
                ", datahorari=" + dateTime +
                ", correctAnswers=" + correctAnswers +
                ", incorrectAnswers=" + incorrectAnswers +
                '}';
    }

    public String getUsername() {
        return username;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getIncorrectAnswers() {
        return incorrectAnswers;
    }
}
