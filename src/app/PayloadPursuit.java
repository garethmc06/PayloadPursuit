// Assigned Variant: A (student ID B01023520 ends in 0)
package app;

import model.MatchRecord;
import model.Player;
import service.Leaderboard;
import service.PlayerRegistry;
import ui.InputHelper;
import engine.Match;



public class PayloadPursuit {
    public static void main(String[] args){

        //Set up rules and input
        RuleConfig config = RuleConfig.variantA();
        InputHelper input = new InputHelper();
        PlayerRegistry registry = new PlayerRegistry();
        Leaderboard leaderboard = new Leaderboard(registry);

        //Welcome UI
        System.out.println("Welcome to Payload pursuit! (" + config.getVariantName() + ")");

        boolean running = true;
        while(running){
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Play Match");
            System.out.println("2. View Leaderboard");
            System.out.println("4. Compare Two Players");
            System.out.println("5. Search Player History");
            System.out.println("6. List Players > X Wins");
            System.out.println("7. Exit");
            int choice = input.readInt("Choose an option: ", 1, 7);

                switch (choice){
                    case 1: playMatch(config, input, registry);
                        break;
                    case 2: leaderboard.display();
                        break;
                    case 4: comparePlayers(input,registry,leaderboard)    ;
                        break;
                    case 5: searchHistory(input, registry);
                        break;
                    case 6: leaderboard.displayMoreThan(input.readInt("Show players with more than how many wins? ", 0, 1000));
                        break;
                    case 7:  running = false;
                        break;
                    default: System.out.println("That option isn't available yet.");
                        break;
                }
        }
        System.out.println("Thanks for playing!");



    }

    private static void playMatch(RuleConfig config, InputHelper input, PlayerRegistry registry) {
        System.out.println("---Enter the 2 Competitor Names---");

        //Read Player names
        String p1 = input.readName("Player 1 name: ");
        String p2 = input.readName("Player 2 name: ");

        //While loop to ensure names are different
        while(p2.equalsIgnoreCase(p1)) {
            System.out.println("Names must be different");
            p2 = input.readName("Player 2 name: ");
        }

        Player one = registry.getOrCreate(p1);
        Player two = registry.getOrCreate(p2);

        Match match = new Match(one.getName(), two.getName(), config, input);
        match.play();

        one.recordMatch(new MatchRecord(two.getName(), match.getScoreOne(), match.getScoreTwo()));
        two.recordMatch(new MatchRecord(one.getName(), match.getScoreTwo(), match.getScoreOne()));
    }

    private static void searchHistory(InputHelper input, PlayerRegistry registry) {
        String name = input.readName("Search Player Name: ");
        Player p = registry.findPlayer(name);
        if(p == null){
            System.out.println("No player called " + name + " found. ");
            return;
        }else{
            System.out.println("\n=== Match history for " + p.getName() + " ===");
            System.out.println("Wins: " + p.getWins() + " | Matches played: " + p.getMatchesPlayed()
                    + " | Win %: " + String.format("%.1f", p.getWinPercentage()));
        }
        MatchRecord[] history = p.getHistory();
        if(history.length == 0){
            System.out.println("No matches played yet.");
        }else{
            for(MatchRecord record: history){
                System.out.println(record.toString());
            }
        }
    }

    private static void comparePlayers(InputHelper input, PlayerRegistry registry, Leaderboard leaderboard) {
        String firstName = input.readName("Player 1 name: ");
        Player first = registry.findPlayer(firstName);
        if(first == null){
            System.out.println("No player called " + firstName + " found. ");
            return;
        }
        String secondName = input.readName("Player 2 name: ");
        Player second = registry.findPlayer(secondName);
        if(second == null){
            System.out.println("No player called " + secondName + " found. ");
            return;
        }

        leaderboard.compare(first, second);

    }


}


