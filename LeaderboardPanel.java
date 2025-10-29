import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Creator: Nuaim Nuqman bin Arman (100214)
 * Testers: Cyndelyn Devung Elisa (97337), Mary Natasha anak Atar (99631), Muhammad Arif bin Saji (99895)
 */

public class LeaderboardPanel extends JPanel {
    private MainApp mainApp;
    private Image backgroundImage;
    private JTable table;
    private DefaultTableModel tableModel;
    
    // Constructor
    public LeaderboardPanel(MainApp mainApp) {
        this.mainApp = mainApp;
        setLayout(new BorderLayout());

        // Load the background image properly from resources
        backgroundImage = new ImageIcon(getClass().getResource("/leaderboard.jpg")).getImage();

        // Transparent overlay panel setup
        JPanel overlay = new JPanel(new BorderLayout());
        overlay.setOpaque(false);

        // Title section
        setupTitleSection(overlay);

        // Table section
        setupTableSection(overlay);

        // Back button section
        setupBackButtonSection(overlay);

        add(overlay, BorderLayout.CENTER);

        // Initial leaderboard data update
        updateLeaderboard();
    }

    // Title section: Adds the "Leaderboard" title
    private void setupTitleSection(JPanel overlay) {
        JLabel titleLabel = new JLabel("Leaderboard", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);
        overlay.add(titleLabel, BorderLayout.NORTH);
    }

    // Table section: Sets up the leaderboard table
    private void setupTableSection(JPanel overlay) {
        String[] columns = {"Rank", "Name", "Score", "Badge", "Date/Time"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setEnabled(false);
        table.setOpaque(false);
        table.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.setRowHeight(25);

        // Adjust column widths for better logical fit
        TableColumn column = table.getColumnModel().getColumn(0);
        column.setPreferredWidth(50);  // Rank column is smaller

        column = table.getColumnModel().getColumn(1);
        column.setPreferredWidth(200); // Name column takes more space

        column = table.getColumnModel().getColumn(2);
        column.setPreferredWidth(100); // Score column

        column = table.getColumnModel().getColumn(3);
        column.setPreferredWidth(100); // Badge column

        column = table.getColumnModel().getColumn(4);
        column.setPreferredWidth(150); // Date/Time column

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        overlay.add(scrollPane, BorderLayout.CENTER);

        // Add MouseListener to show full text on click
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());

                if (row != -1 && col != -1) {
                    String cellValue = table.getValueAt(row, col).toString();
                    String columnName = table.getColumnName(col);

                    // Dynamically set the popup message based on the column clicked
                    String message = columnName + ": " + cellValue;

                    // Show popup with respective content (no "Details for")
                    JOptionPane.showMessageDialog(null, message, columnName, JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
    }

    // Back button section: Adds the "Back to Main Menu" button
    private void setupBackButtonSection(JPanel overlay) {
        JButton backButton = new JButton("Back to Main Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.addActionListener(e -> mainApp.showPanel("Home"));
        overlay.add(backButton, BorderLayout.SOUTH);
    }

    // Update leaderboard data (loads and sorts scores)
    public void updateLeaderboard() {
        tableModel.setRowCount(0); // Clear table

        List<String> scores = ScoreStorage.loadScores();
        
        // Sort scores in descending order
        Collections.sort(scores, new Comparator<String>() {
            public int compare(String a, String b) {
                int scoreA = Integer.parseInt(a.split(",")[1]);
                int scoreB = Integer.parseInt(b.split(",")[1]);
                return Integer.compare(scoreB, scoreA); // descending order
            }
        });

        int rank = 1;
        for (String entry : scores) {
            String[] parts = entry.split(",");
            if (parts.length >= 3 && rank <= 10) {
                String name = parts[0];
                String score = parts[1];
                String date = parts[2];

                // Determine badge based on score
                int scoreValue = Integer.parseInt(score);
                String[] badgeInfo = ScoreCalculator.getBadgeInfo(scoreValue, 20);
                String badge = badgeInfo[0] + " " + badgeInfo[1];

                // Add row to table
                tableModel.addRow(new Object[]{rank, name, score, badge, date});
                rank++;
            }
        }
    }

    // Override paintComponent to properly set the background image
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
