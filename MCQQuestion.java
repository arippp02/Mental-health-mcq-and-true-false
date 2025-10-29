// MCQQuestion.java

/**
 * Creator: Muhammad Arif bin Saji (99895) 
 * Testers: Cyndelyn Devung Elisa (97337), Mary Natasha anak Atar (99631), Nuaim Nuqman bin Arman (100214)
 */

public class MCQQuestion extends Question {
    private String[] options;
    private char correctAnswer; // A, B, C, D

    public MCQQuestion(String questionText, String[] options, char correctAnswer) {
        super(questionText);
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String[] getOptions() {
        return options;
    }

    public char getCorrectAnswer() {
        return correctAnswer;
    }

    @Override
    public boolean isCorrectAnswer(int selectedIndex) {
        return selectedIndex == (correctAnswer - 'A');
    }
}