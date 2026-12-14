package service;

import java.util.Random;

public class GameService {

    private int secretNumber, maxNumber, maxTries, triesLeft, guessCount;
    private boolean gameOver;
    private int bestScore = Integer.MAX_VALUE;

    public void startGame(String difficulty) {
        if (difficulty.equals("Easy")) {
            maxNumber = 50;  maxTries = 10;
        } else if (difficulty.equals("Medium")) {
            maxNumber = 100; maxTries = 7;
        } else {
            maxNumber = 200; maxTries = 5;
        }
        secretNumber = new Random().nextInt(maxNumber) + 1;
        triesLeft    = maxTries;
        guessCount   = 0;
        gameOver     = false;
    }

    public String checkGuess(int guess) {
        guessCount++;
        triesLeft--;

        if (guess == secretNumber) {
            gameOver = true;
            if (guessCount < bestScore) bestScore = guessCount;
            return "CORRECT";
        } else if (guess < secretNumber) {
            if (triesLeft == 0) { gameOver = true; return "GAMEOVER"; }
            return "LOW";
        } else {
            if (triesLeft == 0) { gameOver = true; return "GAMEOVER"; }
            return "HIGH";
        }
    }

    public int getTriesLeft()    { return triesLeft; }
    public int getGuessCount()   { return guessCount; }
    public int getMaxTries()     { return maxTries; }
    public int getMaxNumber()    { return maxNumber; }
    public int getSecretNumber() { return secretNumber; }
    public boolean isGameOver()  { return gameOver; }
    public String getBestScore() { return bestScore == Integer.MAX_VALUE ? "—" : String.valueOf(bestScore); }
}
