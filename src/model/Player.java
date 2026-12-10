package model;

import adt.LinkedQueue;
import app.RuleConfig;
import ui.InputHelper;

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

    // How many cards the player wants to draw
    // Default behaviour = a human typing it in. BotPlayer overrides this (polymorphism)
    // firstGuess = the other player's guess this round, or 0 if this player is going first
    public int chooseGuess(InputHelper input, RuleConfig config, int firstGuess){
        return input.readInt(name + ", how many cards? (1-" + config.getMaxGuess() + "): ",
                1, config.getMaxGuess());
    }

    // Method made for Level 7 payload advisor implementation
    // Whether this player is a bot. Humans return false; Bot player overrides this to return true
    // Used so only human players are shown the Payload advisor.
    public boolean isBot(){
        return false;
    }


}
