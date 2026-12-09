package service;

import model.Player;

//Builds the leaderboard: every player sorted by wins (highest to lowest)
public class Leaderboard {
    private final PlayerRegistry registry;

    public Leaderboard(PlayerRegistry registry) {
        this.registry = registry;

    }
    // Returns all players sorted for the leaderboard
    // Insertion sort.
    public Player[] getSorted(){
        Player[] a = registry.getAllPlayers();
        for(int i = 1; i < a.length; i++){
            Player nextToInsert = a[i];
            int index = i-1;
            while(index >= 0 && comesBefore(nextToInsert, a[index])){
                a[index+1] = a[index];
                index--;
            }
            a[index+1] = nextToInsert;
        }
        return a;
    }

    // true if p should appear above q in leaderboard
    //more wins first, if wins are ties then higher win % is first, else alphabetical order.
    private boolean comesBefore(Player p, Player q){
        if(p.getWins() != q.getWins()){
            return p.getWins() > q.getWins();
        }else if(p.getWinPercentage() != q.getWinPercentage()){
            return p.getWinPercentage() > q.getWinPercentage();
        }else{
            return p.getName().compareToIgnoreCase(q.getName()) < 0;
        }
    }

    public void display(){
        Player[] sorted = getSorted();
        if(sorted.length == 0){
            System.out.println("No players yet - play a match first. ");
            return;
        }
        System.out.println("\n=== Leaderboard ===");
        System.out.printf("%-4s %-15s %5s %8s %7s%n", "Pos", "Player", "Wins", "Played", "Win %");

        int position = 1;
        for (Player p : sorted) {
            System.out.printf("%-4d %-15s %5d %8d %6.1f%%%n",
                    position, p.getName(), p.getWins(), p.getMatchesPlayed(), p.getWinPercentage());
            position++;
        }

    }

}
