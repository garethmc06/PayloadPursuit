package model;

// Stores one finished match from one player's point of view
public class MatchRecord {
    public enum Outcome{
        WIN,LOSS,DRAW
    }

    private final String opponent;
    private final int ownScore;
    private final int opponentScore;
    private final Outcome outcome;

    public MatchRecord(String opponent, int ownScore, int opponentScore){
       this.opponent = opponent;
       this.ownScore = ownScore;
       this.opponentScore = opponentScore;

       if(ownScore < opponentScore){
           outcome = Outcome.WIN;
       }else if(ownScore > opponentScore){
           outcome = Outcome.LOSS;
       }else{
           outcome = Outcome.DRAW;
       }
    }

    //Getters
    public String getOpponent() {
        return opponent;
    }
    public int getOwnScore() {
        return ownScore;
    }
    public int getOpponentScore() {
        return opponentScore;
    }
    public Outcome getOutcome() {
        return outcome;
    }

    @Override
    public String toString() {
        return "vs " + opponent + ": " + ownScore + " - " + opponentScore + " (" + outcome + ")";
    }


}
