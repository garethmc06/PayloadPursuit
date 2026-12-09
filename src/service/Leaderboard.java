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

    // head-to-head stats for two players side by side
    public void compare(Player a, Player b) {
        System.out.println("\n=== Compare Players ===");
        System.out.printf("%-15s %10s %10s%n", "", a.getName(), b.getName());
        System.out.printf("%-15s %10d %10d%n", "Matches played", a.getMatchesPlayed(), b.getMatchesPlayed());
        System.out.printf("%-15s %10d %10d%n", "Wins", a.getWins(), b.getWins());
        System.out.printf("%-15s %9.1f%% %9.1f%%%n", "Win %", a.getWinPercentage(), b.getWinPercentage());
    }

    // Filter, shows the players on the leaderboard above a certain win threshold
    public void displayMoreThan(int minWins) {
        Player[] sorted = getSorted();
        System.out.println("\n=== Players with more than " + minWins + " wins ===");

        boolean anyFound = false;
        for (Player p : sorted) {
            if (p.getWins() > minWins) {
                System.out.printf("%-15s %3d wins%n", p.getName(), p.getWins());
                anyFound = true;
            }
        }

        if (!anyFound) {
            System.out.println("No players have more than " + minWins + " wins.");
        }
    }

}
