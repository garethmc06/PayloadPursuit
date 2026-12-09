package model;

import adt.LinkedQueue;

// A player remembered for this session, includes their name, total wins, matches played and match history
public class Player {

    private final String name;
    private int wins;
    private int matchesPlayed;
    private final LinkedQueue<MatchRecord> history = new LinkedQueue<>();

    public Player(String name){
        this.name = name;
    }

    public void recordMatch(MatchRecord record){
        history.enqueue(record);
        matchesPlayed++;
        if(record.getOutcome() == MatchRecord.Outcome.WIN){
            wins++;
        }
    }

    public double getWinPercentage(){
        if(matchesPlayed == 0){
            return 0;
        }else{
            return wins * 100.0 / matchesPlayed;
        }
    }

    public MatchRecord [] getHistory(){
        Object[] items = history.toArray();
        MatchRecord[] result  = new MatchRecord[items.length];
        for(int i = 0; i < items.length; i++){
            result[i] = (MatchRecord) items[i];
        }
        return result;
    }

    //Getters


    public String getName() {
        return name;
    }

    public int getWins() {
        return wins;
    }

    public int getMatchesPlayed() {
        return matchesPlayed;
    }
}
