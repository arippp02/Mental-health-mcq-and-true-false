import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Creator: Mary Natasha anak Atar (99631)
 * Testers: Cyndelyn Devung Elisa (97337) Muhammad Arif bin Saji (99895), Nuaim Nuqman bin Arman (100214)
 */

public class Gamification extends JPanel {
    private int points;
    private String badge;
    private JLabel label;

    public Gamification() {
        this.setLayout(new BorderLayout());
        this.points = 0;
        this.badge = "💡 Mental Health Learner";

        label = new JLabel(getLabelText(), JLabel.CENTER);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        this.add(label, BorderLayout.CENTER);

        JButton earnButton = new JButton("Earn Points/Badge");
        earnButton.addActionListener(e -> earnPoints());
        this.add(earnButton, BorderLayout.SOUTH);
    }

    // Earn points and update the badge
    private void earnPoints() {
        this.points += 10;
        this.badge = getBadge(this.points);
        label.setText(getLabelText());
    }

    // Determine badge based on points
    private String getBadge(int pts) {
        if (pts >= 80) {
            return "🏅 Mental Health Champion";
        } else if (pts >= 60) {
            return "🥈 Mental Health Advocate";
        } else if (pts >= 40) {
            return "🥉 Mental Health Supporter";
        } else {
            return "💡 Mental Health Learner";
        }
    }

    // Format label text
    private String getLabelText() {
        return "<html><div style='text-align:center;'>"
                + "Points: " + points + "<br>"
                + "<span style='font-size:32px;'>" + badge.split(" ")[0] + "</span><br>"
                + badge.substring(badge.indexOf(" ") + 1)
                + "</div></html>";
    }
}
