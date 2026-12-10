package engine;

// The outcome of one player's turn: their final total (after Aces) and their score.
// Needed because the target rule uses the TOTAL, while the winner uses the score
public class TurnResult {
    private final int total;
    private final int score;
    private final int guess;

    public TurnResult(int guess, int total, int score) {
        this.total = total;
        this.score = score;
        this.guess = guess;
    }
    public int getTotal() {
        return total;
    }
    public int getScore() {
        return score;
    }

    public int getGuess() {
        return guess;
    }
}
