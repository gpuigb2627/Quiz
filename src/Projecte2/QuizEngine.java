package Projecte2;

import java.time.LocalDateTime;
import java.util.Scanner;

public class QuizEngine {

    private QuestionBank questionBank;
    private GameRecord[] gameRecord;
    private int recordCount;
    private Scanner scanner;

    public QuizEngine() {
        this.questionBank = new QuestionBank();
        this.gameRecord = new GameRecord[50];
        this.recordCount = 0;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int option = 0;
        do {
            System.out.println("1. Jugar");
            System.out.println("2. Ver historial / ranking");
            System.out.println("3. Salir");
            option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {
                case 1:
                    playGame();
                    break;
                case 2:
                    showHistory();
                    break;
                case 3:
                    System.out.println("Fins aviat!");
                    break;
                default:
                    System.out.println("opcio no valida.");
                    break;
            }
        } while (option != 3);
    }

    private void playGame() {
        System.out.println("Introdueix el teu nom: ");
        String username = scanner.nextLine();
        System.out.println("Tria la categoria(Gossos/Gats): ");
        String category = scanner.nextLine();
        Question[] questions = questionBank.getQuestionsByCategory(category);
        int correctAnswers = 0;
        int incorrectAnswers = 0;
        for (int i =0; i< questions.length; i++){
            if (questions[i]== null){
                break;
            }
            System.out.println(questions[i].getStatement());
            Answer[] answers = questions [i].getAnswers();
            System.out.println("1: " + answers[0].getText());
            System.out.println("2: " + answers[1].getText());
            System.out.println("3: " + answers[2].getText());
            System.out.println("Tria una opcio (1-3): ");
            int userChoice = scanner.nextInt();
            scanner.nextLine();
            int index = userChoice -1;
            if (answers[index].isCorrect()){
                correctAnswers++;
                System.out.println("Correcte! ");
            }else{
                incorrectAnswers++;
                System.out.println("Incorrecte! ");
            }
        }
        System.out.println("Encerts: " + correctAnswers + "Errors: " + incorrectAnswers);
        if (recordCount < gameRecord.length){
            gameRecord [recordCount] = new GameRecord(username, LocalDateTime.now(), correctAnswers, incorrectAnswers);
            recordCount++;
        }
    }
    private void showHistory() {
        if (recordCount == 0) {
            System.out.println("Encara no hi ha partides registrades");
            return;
        }
        for (int i = 0; i < recordCount; i++) {
            System.out.println(gameRecord[i]);
        }
    }
}

