// TrueFalseQuestion.java

/**
 * Creator: Muhammad Arif bin Saji (99895) 
 * Testers: Cyndelyn Devung Elisa (97337), Mary Natasha anak Atar (99631), Nuaim Nuqman bin Arman (100214)
 */

public class TrueFalseQuestion extends Question {
    private boolean answer;

    public TrueFalseQuestion(String questionText, boolean answer) {
        super(questionText);
        this.answer = answer;
    }

    public boolean getAnswer() {
        return answer;
    }

    @Override
    public boolean isCorrectAnswer(int selectedIndex) {
        // 0 = True, 1 = False
        return (answer && selectedIndex == 0) || (!answer && selectedIndex == 1);
    }
}