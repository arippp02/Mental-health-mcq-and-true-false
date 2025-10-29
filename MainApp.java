import javax.swing.*;
import java.awt.*;

/**
 * Creator: Cyndelyn Devung Elisa (97337)
 * Testers: Mary Natasha anak Atar (99631), Muhammad Arif bin Saji (99895), Nuaim Nuqman bin Arman (100214)
 */

public class MainApp {
    private JFrame frame;
    private JPanel cardPanel;
    private CardLayout cardLayout;
    private LeaderboardPanel leaderboardPanel;

    public MainApp() {
        frame = new JFrame("Mental Health Awareness App");
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        JPanel homePanel = createHomePageWithBackground();
        JPanel learningModulePanel = new LearningModule(cardLayout, cardPanel);
        leaderboardPanel = new LeaderboardPanel(this);

        cardPanel.add(homePanel, "Home");
        cardPanel.add(learningModulePanel, "Learning");
        cardPanel.add(leaderboardPanel, "Leaderboard");

        frame.setContentPane(cardPanel);
        frame.setSize(420, 650);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private JPanel createHomePageWithBackground() {
        return new JPanel() {
            private Image backgroundImage;

            {
                try {
                    ImageIcon icon = new ImageIcon(getClass().getResource("/main_menu.jpg"));
                    backgroundImage = icon.getImage();
                } catch (Exception e) {
                    System.err.println("main_menu.jpg not found!");
                    backgroundImage = null;
                }

                setLayout(new BorderLayout());

                JPanel overlayPanel = new JPanel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        super.paintComponent(g);
                        Graphics2D g2d = (Graphics2D) g;
                        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                        Font titleFont = new Font("Century Gothic", Font.BOLD | Font.ITALIC, 38);
                        g2d.setFont(titleFont);
                        String title1 = "Mental Health";
                        String title2 = "Awareness App";

                        FontMetrics fm = g2d.getFontMetrics(titleFont);
                        int x1 = (getWidth() - fm.stringWidth(title1)) / 2;
                        int x2 = (getWidth() - fm.stringWidth(title2)) / 2;
                        int y1 = 80;
                        int y2 = y1 + fm.getHeight() + 10;

                        g2d.setColor(new Color(0, 0, 0, 180));
                        g2d.drawString(title1, x1 + 2, y1 + 2);
                        g2d.drawString(title2, x2 + 2, y2 + 2);

                        g2d.setColor(Color.WHITE);
                        g2d.drawString(title1, x1, y1);
                        g2d.drawString(title2, x2, y2);
                    }
                };

                overlayPanel.setOpaque(false);
                overlayPanel.setLayout(new BoxLayout(overlayPanel, BoxLayout.Y_AXIS));
                overlayPanel.add(Box.createVerticalStrut(220)); // Push buttons down

                JButton startLearningButton = createStyledButton("Start Learning");
                startLearningButton.addActionListener(e -> cardLayout.show(cardPanel, "Learning"));

                JButton startQuizButton = createStyledButton("Start Quiz");
                startQuizButton.addActionListener(e -> {
                    String userName = JOptionPane.showInputDialog(frame, "Enter your name:", "User Name", JOptionPane.PLAIN_MESSAGE);
                    if (userName != null || !userName.trim().isEmpty()) {
                        QuizModule quizPanel = new QuizModule(cardLayout, cardPanel, userName.trim());
                        cardPanel.add(quizPanel, "Quiz");
                        cardLayout.show(cardPanel, "Quiz");
                    }
                });

                JButton leaderboardButton = createStyledButton("Leaderboard");
                leaderboardButton.addActionListener(e -> {
                    leaderboardPanel.updateLeaderboard();
                    cardLayout.show(cardPanel, "Leaderboard");
                });

                overlayPanel.add(startLearningButton);
                overlayPanel.add(Box.createVerticalStrut(20));
                overlayPanel.add(startQuizButton);
                overlayPanel.add(Box.createVerticalStrut(20));
                overlayPanel.add(leaderboardButton);

                add(overlayPanel, BorderLayout.CENTER);
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40); // Oval shape
                super.paintComponent(g2);
                g2.dispose();
            }
        };

        button.setFont(new Font("Segoe UI Semibold", Font.BOLD, 17));
        button.setForeground(new Color(0, 100, 0)); // dark green
        button.setBackground(new Color(255, 248, 220)); // cream
        button.setFocusPainted(false);
        button.setContentAreaFilled(false); // allow custom paint
        button.setOpaque(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(280, 50));
        button.setMaximumSize(new Dimension(280, 50));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }

    public void showPanel(String name) {
        cardLayout.show(cardPanel, name);
    }

    public static void main(String[] args) {
        new MainApp();
    }
}
