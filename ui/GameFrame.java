package ui;

import service.GameService;
import javax.swing.*;

public class GameFrame extends JFrame {

    private GameService gameService;
    private LandingPanel landingPanel;
    private GamePanel gamePanel;

    public GameFrame() {
        setTitle("Number Guessing Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 680);
        setResizable(false);
        setLocationRelativeTo(null);

        gameService   = new GameService();
        landingPanel  = new LandingPanel();
        gamePanel     = new GamePanel();

        // Show landing panel first
        add(landingPanel);

        // When Get Started is clicked, switch to game panel
        landingPanel.getStartedBtn.addActionListener(e -> showGamePanel());

        // Game panel button listeners
        gamePanel.guessBtn.addActionListener(e -> processGuess());
        gamePanel.guessField.addActionListener(e -> processGuess());
        gamePanel.newGameBtn.addActionListener(e -> startGame());
        gamePanel.easyBtn.addActionListener(e -> startGame());
        gamePanel.mediumBtn.addActionListener(e -> startGame());
        gamePanel.hardBtn.addActionListener(e -> startGame());
    }

    private void showGamePanel() {
        getContentPane().removeAll();
        add(gamePanel);
        revalidate();
        repaint();
        startGame();
    }

    private void startGame() {
        String difficulty;
        if (gamePanel.easyBtn.isSelected()) {
            difficulty = "Easy";
        } else if (gamePanel.mediumBtn.isSelected()) {
            difficulty = "Medium";
        } else {
            difficulty = "Hard";
        }
        gameService.startGame(difficulty);
        gamePanel.resetUI(gameService.getMaxNumber(), gameService.getMaxTries());
        gamePanel.updateStats(gameService.getTriesLeft(), gameService.getGuessCount(), gameService.getBestScore());
    }

    private void processGuess() {
        int guess;
        try {
            guess = Integer.parseInt(gamePanel.guessField.getText().trim());
        } catch (NumberFormatException ex) {
            gamePanel.setFeedback("Please enter a valid number!", gamePanel.getWARNING());
            return;
        }

        if (guess < 1 || guess > gameService.getMaxNumber()) {
            gamePanel.setFeedback("Enter a number between 1 and " + gameService.getMaxNumber() + "!", gamePanel.getWARNING());
            return;
        }

        String result = gameService.checkGuess(guess);

        if (result.equals("CORRECT")) {
            gamePanel.addPill(guess, gamePanel.getSUCCESS(), "✓");
            gamePanel.setFeedback("You got it! The number was " + gameService.getSecretNumber() + ". Solved in " + gameService.getGuessCount() + " guess(es)!", gamePanel.getSUCCESS());
            gamePanel.disableInput();

        } else if (result.equals("LOW")) {
            gamePanel.addPill(guess, gamePanel.getWARNING(), "↑");
            gamePanel.setFeedback("Too low! Try higher. " + gameService.getTriesLeft() + " tr" + (gameService.getTriesLeft() == 1 ? "y" : "ies") + " left.", gamePanel.getWARNING());

        } else if (result.equals("HIGH")) {
            gamePanel.addPill(guess, gamePanel.getINFO(), "↓");
            gamePanel.setFeedback("Too high! Try lower. " + gameService.getTriesLeft() + " tr" + (gameService.getTriesLeft() == 1 ? "y" : "ies") + " left.", gamePanel.getINFO());

        } else if (result.equals("GAMEOVER")) {
            gamePanel.addPill(guess, gamePanel.getDANGER(), "✗");
            gamePanel.setFeedback("Game over! The secret number was " + gameService.getSecretNumber() + ".", gamePanel.getDANGER());
            gamePanel.disableInput();
        }

        gamePanel.updateStats(gameService.getTriesLeft(), gameService.getGuessCount(), gameService.getBestScore());
        gamePanel.updateBar(gameService.getGuessCount(), gameService.getMaxTries());
        gamePanel.guessField.setText("");
        gamePanel.guessField.requestFocus();
    }
}
