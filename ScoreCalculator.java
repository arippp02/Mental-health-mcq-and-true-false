import java.util.List;

/**
 * Creator: Muhammad Arif bin Saji (99895) 
 * Testers: Cyndelyn Devung Elisa (97337), Mary Natasha anak Atar (99631), Nuaim Nuqman bin Arman (100214)
 */

public class ScoreCalculator {

    // Method to calculate the total score for a quiz
    public static int calculateScore(List<Question> questions, List<Integer> userAnswers) {
        int score = 0;

        // Iterate through all the questions and compare user answers with correct answers
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            int userAnswer = userAnswers.get(i);
            if (question.isCorrectAnswer(userAnswer)) {
                score += 1;  // Add points for a correct answer
            }
        }
        return score;
    }

    // Method to calculate the percentage score for general tests
    public static int calculatePercentage(int correctAnswers, int totalQuestions) {
        return (correctAnswers * 100) / totalQuestions;
    }

    // Method to return a motivational message based on the score
    public static String getMotivationalMessage(int scorePercentage) {
        if (scorePercentage >= 80) {
            return "Outstanding!🏆";
        } else if (scorePercentage >= 60) {
            return "That’s good!👍";
        } else if (scorePercentage >= 40) {
            return "Good try!👏";
        } else if (scorePercentage >= 20) {
            return "You can do better!💪";
        } else {
            return "Don’t give up!🙌";
        }
    }

    //Method to return badge emoji and badge name based on percentage
    public static String[] getBadgeInfo(int score, int totalQuestions) {
        int percentage = calculatePercentage(score, totalQuestions);
        String badgeEmoji;
        String badgeName;

        if (percentage >= 80) {
            badgeEmoji = "🏅";
            badgeName = "Mental Health Champion";
        } else if (percentage >= 60) {
            badgeEmoji = "🥈";
            badgeName = "Mental Health Advocate";
        } else if (percentage >= 40) {
            badgeEmoji = "🥉";
            badgeName = "Mental Health Supporter";
        } else {
            badgeEmoji = "💡";
            badgeName = "Mental Health Learner";
        }

        return new String[]{badgeEmoji, badgeName, String.valueOf(percentage)};
    }
}
