import javax.swing.*;
import java.awt.*;

/**
 * Creator: Mary Natasha anak Atar (99631)
 * Testers: Cyndelyn Devung Elisa (97337) Muhammad Arif bin Saji (99895), Nuaim Nuqman bin Arman (100214)
 */

public class QuizModule extends JPanel {
    private Question[] questions;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private String userName;
    private JTextArea questionArea;
    private JRadioButton[] options;
    private ButtonGroup optionGroup;
    private JLabel timerLabel;

    private CardLayout cardLayout;
    private JPanel cardPanel;

    private Timer questionTimer;
    private int timeRemaining;

    public QuizModule(CardLayout cardLayout, JPanel cardPanel, String userName) {
        this.cardLayout = cardLayout;
        this.cardPanel = cardPanel;
        this.userName = (userName == null || userName.trim().isEmpty()) ? "Anonymous" : userName.trim();

        setLayout(new GridLayout(2, 1));
        setBackground(new Color(144, 238, 144));  // Light green background color

        questions = new Question[] {
            new MCQQuestion("What is mental health?", new String[]{
                "Physical strength",
                "Emotional and psychological well-being",
                "Intelligence",
                "Wealth"
            }, 'B'),

            new TrueFalseQuestion("Mental health affects how we think, feel, and act.", true),

            new MCQQuestion("Which of the following can improve mental health?", new String[]{
                "Regular exercise",
                "Skipping meals",
                "Overthinking",
                "Avoiding social contact"
            }, 'A'),

            new TrueFalseQuestion("Only adults can have mental health issues.", false),

            new MCQQuestion("Which professional should you talk to for mental health support?", new String[]{
                "Mechanic",
                "Chef",
                "Therapist",
                "Pilot"
            }, 'C'),

            new TrueFalseQuestion("Meditation can help reduce stress and improve focus.", true),

            new MCQQuestion("Which of these is a common symptom of stress?", new String[]{
                "Calm breathing",
                "Restful sleep",
                "Irritability",
                "Happiness"
            }, 'C'),

            new MCQQuestion("How much sleep is generally recommended for adults?", new String[]{
                "3 hours",
                "5 hours",
                "7–9 hours",
                "12 hours"
            }, 'C'),

            new TrueFalseQuestion("It’s a sign of weakness to ask for help with mental health.", false),

            new MCQQuestion("What is anxiety?", new String[]{
                "Feeling happy all the time",
                "Only physical pain",
                "Feeling worried or nervous",
                "A type of food craving"
            }, 'C'),

            new TrueFalseQuestion("Being constantly tired can be a symptom of poor mental health.", true),

            new MCQQuestion("Which activity can help reduce anxiety?", new String[]{
                "Avoiding everyone",
                "Deep breathing exercises",
                "Constant phone use",
                "Overeating"
            }, 'B'),

            new TrueFalseQuestion("Ignoring stress will make it go away on its own.", false),

            new MCQQuestion("Which of the following can be a cause of depression?", new String[]{
                "Losing a loved one",
                "Drinking water",
                "Laughing too much",
                "Eating chocolate"
            }, 'A'),

            new TrueFalseQuestion("Healthy eating and sleep are important for mental well-being.", true),

            new MCQQuestion("How can you help a friend struggling with mental health?", new String[]{
                "Ignore them",
                "Listen and support them",
                "Tell them to 'get over it'",
                "Mock them in public"
            }, 'B'),

            new TrueFalseQuestion("You should always judge someone based on their mental health condition.", false),

            new MCQQuestion("Which of the following is a common mental health disorder?", new String[]{
                "Flu",
                "Asthma",
                "Anxiety disorder",
                "Appendicitis"
            }, 'C'),

            new MCQQuestion("What can be a sign someone is struggling with mental health?", new String[]{
                "Frequent mood changes",
                "Winning a lottery",
                "Cooking new recipes",
                "Buying new clothes"
            }, 'A'),

            new TrueFalseQuestion("Talking openly about mental health can reduce stigma.", true)
        };

        // Question area with timer label on top
        questionArea = new JTextArea();
        questionArea.setFont(new Font("Arial", Font.BOLD, 16));
        questionArea.setEditable(false);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setMargin(new Insets(10, 10, 10, 10));
        questionArea.setBackground(new Color(230, 255, 230));  // Lighter green background for text area

        timerLabel = new JLabel("Time left: 30s");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 14));
        timerLabel.setForeground(Color.RED);
        timerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(144, 238, 144));  // Same light green for the top panel
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(timerLabel, BorderLayout.NORTH);
        topPanel.add(new JScrollPane(questionArea), BorderLayout.CENTER);
        add(topPanel);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(144, 238, 144));  // Consistent green background

        JPanel optionPanel = new JPanel();
        optionPanel.setLayout(new BoxLayout(optionPanel, BoxLayout.Y_AXIS));
        optionPanel.setBackground(new Color(144, 238, 144));
        optionPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        options = new JRadioButton[4];
        optionGroup = new ButtonGroup();

        for (int i = 0; i < options.length; i++) {
            options[i] = new JRadioButton();
            options[i].setFont(new Font("Arial", Font.PLAIN, 14));
            options[i].setBackground(new Color(144, 238, 144));  // Green for the radio buttons
            optionPanel.add(Box.createVerticalStrut(5));
            optionPanel.add(options[i]);
            optionGroup.add(options[i]);
        }

        JButton nextButton = new JButton("Next");
        nextButton.setFont(new Font("Arial", Font.BOLD, 14));
        nextButton.setPreferredSize(new Dimension(100, 35));
        nextButton.addActionListener(e -> nextQuestion());

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setPreferredSize(new Dimension(100, 35));
        cancelButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel the quiz?", "Cancel Quiz", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                stopTimer();
                cardLayout.show(cardPanel, "Home");
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(new Color(144, 238, 144));  // Background consistency for button panel
        buttonPanel.add(nextButton);
        buttonPanel.add(cancelButton);

        bottomPanel.add(optionPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(bottomPanel);

        loadQuestion();
    }

    private void startTimer() {
        stopTimer();
        timeRemaining = 30;
        timerLabel.setText("Time left: " + timeRemaining + "s");

        questionTimer = new Timer(1000, e -> {
            timeRemaining--;
            timerLabel.setText("Time left: " + timeRemaining + "s");
            if (timeRemaining <= 0) {
                stopTimer();
                JOptionPane.showMessageDialog(this, "⏰ Time's up! Moving to next question.", "Timeout", JOptionPane.WARNING_MESSAGE);
                currentQuestionIndex++;
                if (currentQuestionIndex < questions.length) {
                    loadQuestion();
                } else {
                    showResult();
                }
            }
        });
        questionTimer.start();
    }

    private void stopTimer() {
        if (questionTimer != null && questionTimer.isRunning()) {
            questionTimer.stop();
        }
    }

    private void loadQuestion() {
        optionGroup.clearSelection();
        Question question = questions[currentQuestionIndex];
        String numberedText = (currentQuestionIndex + 1) + ". " + question.getQuestionText();
        questionArea.setText(numberedText);

        if (question instanceof MCQQuestion) {
            String[] opts = ((MCQQuestion) question).getOptions();
            for (int i = 0; i < 4; i++) {
                if (i < opts.length) {
                    options[i].setText((char) ('A' + i) + ". " + opts[i]);
                    options[i].setVisible(true);
                } else {
                    options[i].setVisible(false);
                }
            }
        } else if (question instanceof TrueFalseQuestion) {
            options[0].setText("True");
            options[1].setText("False");
            options[0].setVisible(true);
            options[1].setVisible(true);
            options[2].setVisible(false);
            options[3].setVisible(false);
        }
        startTimer();
    }

    private void nextQuestion() {
        stopTimer();

        Question question = questions[currentQuestionIndex];
        int selectedIndex = -1;
        for (int i = 0; i < options.length; i++) {
            if (options[i].isVisible() && options[i].isSelected()) {
                selectedIndex = i;
                break;
            }
        }

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select an answer.", "No Selection", JOptionPane.WARNING_MESSAGE);
            startTimer();
            return;
        }

        boolean correct = question.isCorrectAnswer(selectedIndex);
        if (correct) {
            JOptionPane.showMessageDialog(this, "✔ Correct!", "Feedback", JOptionPane.INFORMATION_MESSAGE);
            score++;
        } else {
            if (question instanceof MCQQuestion) {
                char correctChar = ((MCQQuestion) question).getCorrectAnswer();
                String correctText = ((MCQQuestion) question).getOptions()[correctChar - 'A'];
                JOptionPane.showMessageDialog(this, "✖ Incorrect!\nCorrect answer: " + correctChar + ". " + correctText, "Feedback", JOptionPane.ERROR_MESSAGE);
            } else if (question instanceof TrueFalseQuestion) {
                String correctText = ((TrueFalseQuestion) question).getAnswer() ? "True" : "False";
                JOptionPane.showMessageDialog(this, "✖ Incorrect!\nCorrect answer: " + correctText, "Feedback", JOptionPane.ERROR_MESSAGE);
            }
        }

        currentQuestionIndex++;
        if (currentQuestionIndex < questions.length) {
            loadQuestion();
        } else {
            showResult();
        }
    }

    private void showResult() {
    stopTimer();

    String[] badgeInfo = ScoreCalculator.getBadgeInfo(score, questions.length);
    String badge = badgeInfo[0];
    String badgeName = badgeInfo[1];
    int percentage = Integer.parseInt(badgeInfo[2]);

    String message = ScoreCalculator.getMotivationalMessage(percentage);

    String result = "<html>"
        + "<div style='text-align:center;'>"
        + "<b>Congratulations, " + userName + "!</b><br>"
        + "You have earned:<br>"
        + "<span style='font-size:32px;'>" + badge + "</span><br>"
        + badgeName + "<br><br>"
        + "Your score: " + score + "/" + questions.length + "<br>"
        + "Percentage: " + percentage + "%<br>"
        + message
        + "</div></html>";

    ScoreStorage.saveScore(userName, score);

    JOptionPane.showMessageDialog(this, result, "Quiz Completed", JOptionPane.INFORMATION_MESSAGE);
    cardLayout.show(cardPanel, "Home");
}

}
