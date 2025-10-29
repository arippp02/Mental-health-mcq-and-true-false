import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Creator: Cyndelyn Devung Elisa (97337)
 * Testers: Mary Natasha anak Atar (99631), Muhammad Arif bin Saji (99895), Nuaim Nuqman bin Arman (100214)
 */

public class LearningModule extends JPanel {
    private int currentPage = 0;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private Image backgroundImage;

    private String[] questions = new String[10];
    private String[] answers = new String[10];

    public LearningModule(CardLayout cardLayout, JPanel cardPanel) {
        this.cardLayout = cardLayout;
        this.cardPanel = cardPanel;

        // Load background image
        backgroundImage = new ImageIcon(getClass().getResource("/learning_module.jpg")).getImage();

        initializeLearningModuleData();
        setLayout(new BorderLayout());

        refreshPage();
    }

    // Draw the background image
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }

    private void refreshPage() {
        removeAll();

        // Center panel for content
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false); // Transparent to show background
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        // Question and answer content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        JLabel questionLabel = new JLabel(
            "<html><div style='text-align: center; color: white; width: 240px;'>" +
            questions[currentPage] + "</div></html>",
            SwingConstants.CENTER
        );
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 22));
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel answerLabel = new JLabel(
            "<html><div style='text-align: center; color: white; width: 240px;'>" +
            answers[currentPage] + "</div></html>",
            SwingConstants.CENTER
        );
        answerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        answerLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        answerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(questionLabel);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(answerLabel);

        centerPanel.add(contentPanel, gbc);
        add(centerPanel, BorderLayout.CENTER);

        // Bottom navigation buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false); // Transparent to show background

        JButton prevButton = new JButton("Previous");
        prevButton.setEnabled(currentPage > 0);
        prevButton.addActionListener(e -> {
            if (currentPage > 0) {
                currentPage--;
                refreshPage();
            }
        });
        prevButton.setPreferredSize(new Dimension(120, 35)); // Smaller button size
        buttonPanel.add(prevButton);

        if (currentPage < questions.length - 1) {
            JButton nextButton = new JButton("Next");
            nextButton.addActionListener(e -> {
                if (currentPage < questions.length - 1) {
                    currentPage++;
                    refreshPage();
                }
            });
            nextButton.setPreferredSize(new Dimension(120, 35)); // Smaller button size
            buttonPanel.add(nextButton);
        }

        if (currentPage == questions.length - 1) {
            JButton doneButton = new JButton("Done");
            doneButton.setPreferredSize(new Dimension(120, 35)); // Smaller button size
            doneButton.addActionListener(e -> {
                JOptionPane.showMessageDialog(LearningModule.this, "Returning to the Main Menu...");
                cardLayout.show(cardPanel, "Home");
                resetToFirstPage();  // Reset to first page when returning to home page
            });
            buttonPanel.add(doneButton);
        }

        // Cancel button to return to home page
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setPreferredSize(new Dimension(120, 35)); // Smaller button size
        cancelButton.addActionListener(e -> {
            // Show confirmation dialog before going back
            int option = JOptionPane.showConfirmDialog(
                    LearningModule.this,
                    "Are you sure you want to cancel and return to the main menu?",
                    "Cancel Confirmation",
                    JOptionPane.YES_NO_OPTION
            );
            if (option == JOptionPane.YES_OPTION) {
                cardLayout.show(cardPanel, "Home"); // Show home page
                resetToFirstPage();  // Reset to first page when returning to home page
            }
        });
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);
        revalidate();
        repaint();
    }

    private void initializeLearningModuleData() {
        questions[0] = "What is mental health?";
        answers[0] = "Mental health affects how we think, feel, and act in daily life.";

        questions[1] = "What causes it?";
        answers[1] = "Mental illness can be caused by genetics, environment, or trauma.";

        questions[2] = "What are the symptoms?";
        answers[2] = "Common signs include sadness, anxiety, sleep issues, and low focus.";

        questions[3] = "How does stress affect us?";
        answers[3] = "Stress affects the heart, digestion, and can trigger mental health issues.";

        questions[4] = "How to handle stress?";
        answers[4] = "Exercise, meditation, sleep, and talking to someone all help.";

        questions[5] = "What is depression?";
        answers[5] = "Depression causes sadness and loss of interest in normal activities.";

        questions[6] = "What is anxiety?";
        answers[6] = "Anxiety is constant worry or fear, sometimes with physical effects.";

        questions[7] = "Why seek help?";
        answers[7] = "Getting help improves mental health and overall quality of life.";

        questions[8] = "Stress management tips?";
        answers[8] = "Try breathing exercises, balanced lifestyle, and regular breaks.";

        questions[9] = "What is awareness?";
        answers[9] = "It means understanding mental health and reducing the stigma.";
    }

    // This method should be called when the LearningModule is shown again to reset to the first page
    public void resetToFirstPage() {
        currentPage = 0;
        refreshPage();
    }
}
