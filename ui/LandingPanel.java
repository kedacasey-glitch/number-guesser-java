package ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class LandingPanel extends JPanel {

    private static final Color BG      = new Color(20, 5, 5);
    private static final Color CARD    = new Color(40, 10, 10);
    private static final Color ACCENT  = new Color(220, 38, 38);
    private static final Color SUCCESS = new Color(34, 197, 94);
    private static final Color WARNING = new Color(251, 191, 36);
    private static final Color INFO    = new Color(252, 165, 165);
    private static final Color TEXT    = new Color(255, 241, 241);
    private static final Color MUTED   = new Color(160, 100, 100);

    public JButton getStartedBtn;

    public LandingPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(50, 40, 50, 40));
        setBackground(BG);
        buildUI();
    }

    private void buildUI() {
        add(Box.createVerticalGlue());

        // ── Icon ─────────────────────────────────────────────
        JLabel icon = label("🎯", 64, Font.PLAIN, TEXT);
        icon.setAlignmentX(CENTER_ALIGNMENT);
        add(icon);
        add(Box.createVerticalStrut(20));

        // ── Title (centered) ──────────────────────────────────
        JLabel title = label("NUMBER GUESSER", 30, Font.BOLD, ACCENT);
        title.setAlignmentX(CENTER_ALIGNMENT);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title);
        add(Box.createVerticalStrut(8));

        // ── Subtitle (centered) ───────────────────────────────
        JLabel subtitle = label("Can you crack the secret number?", 14, Font.PLAIN, MUTED);
        subtitle.setAlignmentX(CENTER_ALIGNMENT);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        add(subtitle);
        add(Box.createVerticalStrut(40));

        // ── How to Play Card (centered content) ───────────────
        JPanel howCard = roundCard(CARD, 12);
        howCard.setLayout(new BoxLayout(howCard, BoxLayout.Y_AXIS));
        howCard.setBorder(new EmptyBorder(18, 20, 18, 20));
        howCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 170));

        JLabel howTitle = label("HOW TO PLAY", 11, Font.BOLD, MUTED);
        howTitle.setAlignmentX(CENTER_ALIGNMENT);
        howTitle.setHorizontalAlignment(SwingConstants.CENTER);
        howCard.add(howTitle);
        howCard.add(Box.createVerticalStrut(12));
        howCard.add(buildStep("1.", "Choose a difficulty level", ACCENT));
        howCard.add(Box.createVerticalStrut(6));
        howCard.add(buildStep("2.", "Guess the secret number", WARNING));
        howCard.add(Box.createVerticalStrut(6));
        howCard.add(buildStep("3.", "Use hints — Too High or Too Low", INFO));
        howCard.add(Box.createVerticalStrut(6));
        howCard.add(buildStep("4.", "Win before your tries run out!", SUCCESS));
        add(howCard);
        add(Box.createVerticalStrut(16));

        // ── Difficulty Preview Card ───────────────────────────
        JPanel diffCard = roundCard(CARD, 12);
        diffCard.setLayout(new GridLayout(1, 3, 10, 0));
        diffCard.setBorder(new EmptyBorder(14, 14, 14, 14));
        diffCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        diffCard.add(buildDiffBadge("Easy",   "1–50",  "10 tries", SUCCESS));
        diffCard.add(buildDiffBadge("Medium", "1–100", "7 tries",  WARNING));
        diffCard.add(buildDiffBadge("Hard",   "1–200", "5 tries",  ACCENT));
        add(diffCard);
        add(Box.createVerticalStrut(40));

        // ── Get Started Button ────────────────────────────────
        getStartedBtn = roundButton("Get Started →", ACCENT, Color.WHITE);
        getStartedBtn.setAlignmentX(CENTER_ALIGNMENT);
        getStartedBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        getStartedBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(getStartedBtn);
        add(Box.createVerticalStrut(16));

        // ── Footer (centered) ─────────────────────────────────
        JLabel footer = label("Good luck! 🔴", 12, Font.PLAIN, MUTED);
        footer.setAlignmentX(CENTER_ALIGNMENT);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        add(footer);

        add(Box.createVerticalGlue());
    }

    // ── Step Row (centered) ───────────────────────────────────
    private JPanel buildStep(String number, String text, Color color) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        row.setOpaque(false);
        row.setAlignmentX(CENTER_ALIGNMENT);
        row.add(label(number, 13, Font.BOLD,  color));
        row.add(label(text,   13, Font.PLAIN, TEXT));
        return row;
    }

    // ── Difficulty Badge ──────────────────────────────────────
    private JPanel buildDiffBadge(String title, String range, String tries, Color color) {
        JPanel badge = roundCard(new Color(color.getRed(), color.getGreen(), color.getBlue(), 20), 8);
        badge.setLayout(new BoxLayout(badge, BoxLayout.Y_AXIS));
        badge.setBorder(new CompoundBorder(
            new LineBorder(new Color(color.getRed(), color.getGreen(), color.getBlue(), 80), 1, true),
            new EmptyBorder(8, 6, 8, 6)
        ));
        JLabel t  = label(title, 13, Font.BOLD,  color);
        JLabel r  = label(range, 11, Font.PLAIN, TEXT);
        JLabel tr = label(tries, 10, Font.PLAIN, MUTED);
        t.setAlignmentX(CENTER_ALIGNMENT);
        r.setAlignmentX(CENTER_ALIGNMENT);
        tr.setAlignmentX(CENTER_ALIGNMENT);
        badge.add(t);  badge.add(Box.createVerticalStrut(3));
        badge.add(r);  badge.add(Box.createVerticalStrut(2));
        badge.add(tr);
        return badge;
    }

    // ── UI Helpers ────────────────────────────────────────────
    private JLabel label(String text, int size, int style, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", style, size));
        l.setForeground(color);
        return l;
    }

    private JPanel roundCard(Color bg, int radius) {
        return new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            }
            public boolean isOpaque() { return false; }
        };
    }

    private JButton roundButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? bg.darker() : getModel().isRollover() ? bg.brighter() : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        btn.setForeground(fg);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 18, 10, 18));
        return btn;
    }
}
