// Question.java

/**
 * Creator: Muhammad Arif bin Saji (99895) 
 * Testers: Cyndelyn Devung Elisa (97337), Mary Natasha anak Atar (99631), Nuaim Nuqman bin Arman (100214)
 */

public abstract class Question {
    protected String questionText;

    public Question(String questionText) {
        this.questionText = questionText;
    }

    public String getQuestionText() {
        return questionText;
    }

    public abstract boolean isCorrectAnswer(int selectedIndex);
}