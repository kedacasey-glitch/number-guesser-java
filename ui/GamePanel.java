package ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class GamePanel extends JPanel {

    private static final Color BG      = new Color(20, 5, 5);
    private static final Color CARD    = new Color(40, 10, 10);
    private static final Color ACCENT  = new Color(220, 38, 38);
    private static final Color SUCCESS = new Color(34, 197, 94);
    private static final Color DANGER  = new Color(239, 68, 68);
    private static final Color WARNING = new Color(251, 191, 36);
    private static final Color INFO    = new Color(252, 165, 165);
    private static final Color TEXT    = new Color(255, 241, 241);
    private static final Color MUTED   = new Color(160, 100, 100);
    private static final Color BORDER  = new Color(80, 20, 20);

    public JLabel feedbackLabel, rangeLabel;
    public JLabel triesValue, guessesValue, bestValue, barRightLabel;
    public JTextField guessField;
    public JButton guessBtn, newGameBtn;
    public JProgressBar attemptsBar;
    public JPanel historyPanel;
    public JRadioButton easyBtn, mediumBtn, hardBtn;

    public GamePanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(30, 30, 30, 30));
        setBackground(BG);
        buildUI();
    }

    private void buildUI() {
        add(centered(label("NUMBER GUESSER", 26, Font.BOLD, ACCENT)));
        add(Box.createVerticalStrut(4));
        add(centered(label("Can you crack the secret number?", 13, Font.PLAIN, MUTED)));
        add(Box.createVerticalStrut(22));

        JPanel diffPanel = roundCard(CARD, 12);
        diffPanel.setLayout(new GridLayout(1, 3, 8, 0));
        diffPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        diffPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 68));
        ButtonGroup group = new ButtonGroup();
        easyBtn   = diffRadio("Easy",   "1–50 · 10 tries");
        mediumBtn = diffRadio("Medium", "1–100 · 7 tries");
        hardBtn   = diffRadio("Hard",   "1–200 · 5 tries");
        easyBtn.setSelected(true);
        group.add(easyBtn); group.add(mediumBtn); group.add(hardBtn);
        diffPanel.add(easyBtn); diffPanel.add(mediumBtn); diffPanel.add(hardBtn);
        add(diffPanel);
        add(Box.createVerticalStrut(18));

        JPanel statsRow = new JPanel(new GridLayout(1, 3, 10, 0));
        statsRow.setOpaque(false);
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        triesValue   = label("10", 22, Font.BOLD, TEXT);
        guessesValue = label("0",  22, Font.BOLD, TEXT);
        bestValue    = label("—",  22, Font.BOLD, TEXT);
        statsRow.add(statCard("Tries Left", triesValue));
        statsRow.add(statCard("Guesses",    guessesValue));
        statsRow.add(statCard("Best",       bestValue));
        add(statsRow);
        add(Box.createVerticalStrut(14));

        JPanel barPanel = new JPanel(new BorderLayout(0, 5));
        barPanel.setOpaque(false);
        barPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        JPanel barLabelRow = new JPanel(new BorderLayout());
        barLabelRow.setOpaque(false);
        barLabelRow.add(label("Attempts used", 11, Font.PLAIN, MUTED), BorderLayout.WEST);
        barRightLabel = label("0 / 10", 11, Font.PLAIN, MUTED);
        barLabelRow.add(barRightLabel, BorderLayout.EAST);
        attemptsBar = new JProgressBar(0, 10);
        attemptsBar.setValue(0);
        attemptsBar.setBackground(BORDER);
        attemptsBar.setForeground(ACCENT);
        attemptsBar.setBorderPainted(false);
        attemptsBar.setPreferredSize(new Dimension(0, 7));
        barPanel.add(barLabelRow,  BorderLayout.NORTH);
        barPanel.add(attemptsBar,  BorderLayout.CENTER);
        add(barPanel);
        add(Box.createVerticalStrut(14));

        rangeLabel = label("Guess a number between 1 and 50", 13, Font.PLAIN, MUTED);
        add(centered(rangeLabel));
        add(Box.createVerticalStrut(10));

        JPanel inputPanel = new JPanel(new BorderLayout(8, 0));
        inputPanel.setOpaque(false);
        inputPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        guessField = new JTextField();
        guessField.setFont(new Font("Monospaced", Font.BOLD, 22));
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.setBackground(CARD);
        guessField.setForeground(TEXT);
        guessField.setCaretColor(ACCENT);
        guessField.setBorder(new CompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(6, 12, 6, 12)
        ));
        guessBtn = roundButton("Guess →", ACCENT, Color.WHITE);
        guessBtn.setPreferredSize(new Dimension(115, 50));
        inputPanel.add(guessField, BorderLayout.CENTER);
        inputPanel.add(guessBtn,   BorderLayout.EAST);
        add(inputPanel);
        add(Box.createVerticalStrut(12));

        feedbackLabel = label("Enter your first guess above", 14, Font.PLAIN, MUTED);
        feedbackLabel.setHorizontalAlignment(SwingConstants.CENTER);
        feedbackLabel.setAlignmentX(CENTER_ALIGNMENT);
        feedbackLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        add(feedbackLabel);
        add(Box.createVerticalStrut(14));

        historyPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
        historyPanel.setOpaque(false);
        historyPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        add(historyPanel);
        add(Box.createVerticalStrut(10));

        newGameBtn = roundButton("↺  New Game", BORDER, MUTED);
        newGameBtn.setAlignmentX(CENTER_ALIGNMENT);
        newGameBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        add(newGameBtn);
    }

    public void updateStats(int triesLeft, int guessCount, String best) {
        triesValue.setText(String.valueOf(triesLeft));
        guessesValue.setText(String.valueOf(guessCount));
        bestValue.setText(best);
    }

    public void updateBar(int guessCount, int maxTries) {
        attemptsBar.setValue(guessCount);
        barRightLabel.setText(guessCount + " / " + maxTries);
    }

    public void setFeedback(String msg, Color color) {
        feedbackLabel.setText(msg);
        feedbackLabel.setForeground(color);
    }

    public void addPill(int number, Color color, String arrow) {
        JLabel pill = new JLabel(number + " " + arrow);
        pill.setFont(new Font("Monospaced", Font.BOLD, 12));
        pill.setForeground(color);
        pill.setBackground(new Color(color.getRed(), color.getGreen(), color.getBlue(), 35));
        pill.setOpaque(true);
        pill.setBorder(new CompoundBorder(
            new LineBorder(color, 1, true),
            new EmptyBorder(3, 10, 3, 10)
        ));
        historyPanel.add(pill);
        historyPanel.revalidate();
        historyPanel.repaint();
    }

    public void resetUI(int maxNumber, int maxTries) {
        rangeLabel.setText("Guess a number between 1 and " + maxNumber);
        attemptsBar.setMaximum(maxTries);
        attemptsBar.setValue(0);
        barRightLabel.setText("0 / " + maxTries);
        feedbackLabel.setText("Enter your first guess above");
        feedbackLabel.setForeground(MUTED);
        historyPanel.removeAll();
        historyPanel.revalidate();
        historyPanel.repaint();
        guessField.setText("");
        guessField.setEnabled(true);
        guessBtn.setEnabled(true);
        guessField.requestFocus();
    }

    public void disableInput() {
        guessField.setEnabled(false);
        guessBtn.setEnabled(false);
    }

    public Color getSUCCESS() { return SUCCESS; }
    public Color getDANGER()  { return DANGER; }
    public Color getWARNING() { return WARNING; }
    public Color getINFO()    { return INFO; }

    private JLabel label(String text, int size, int style, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", style, size));
        l.setForeground(color);
        return l;
    }

    private JPanel centered(JLabel lbl) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, lbl.getPreferredSize().height + 4));
        p.add(lbl);
        return p;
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

    private JPanel statCard(String labelText, JLabel valueLabel) {
        JPanel card = roundCard(CARD, 10);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(10, 8, 10, 8));
        JLabel lbl = new JLabel(labelText.toUpperCase());
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lbl.setForeground(MUTED);
        lbl.setAlignmentX(CENTER_ALIGNMENT);
        valueLabel.setAlignmentX(CENTER_ALIGNMENT);
        card.add(lbl);
        card.add(Box.createVerticalStrut(4));
        card.add(valueLabel);
        return card;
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

    private JRadioButton diffRadio(String title, String sub) {
        JRadioButton btn = new JRadioButton("<html><center><b>" + title + "</b><br><font size='2' color='#888888'>" + sub + "</font></center></html>") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isSelected()) {
                    g2.setColor(new Color(220, 38, 38, 45));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    g2.setColor(ACCENT);
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 8, 8);
                }
                super.paintComponent(g);
            }
        };
        btn.setHorizontalAlignment(SwingConstants.CENTER);
        btn.setForeground(TEXT);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setIcon(null);
        btn.setBorder(new EmptyBorder(6, 4, 6, 4));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
