// Assigned Variant: A (student ID B01023520 ends in 0)
package app;

import model.MatchRecord;
import model.Player;
import service.PlayerRegistry;
import ui.InputHelper;
import engine.Match;



public class PayloadPursuit {
    public static void main(String[] args){

        //Set up rules and input
        RuleConfig config = RuleConfig.variantA();
        InputHelper input = new InputHelper();
        PlayerRegistry registry = new PlayerRegistry();

        //Welcome UI
        System.out.println("Welcome to Payload pursuit! (" + config.getVariantName() + ")");

        boolean running = true;
        while(running){
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Play Match");
            System.out.println("2. View Leaderboard");
            System.out.println("5. Search Player History");
            System.out.println("7. Exit");
            int choice = input.readInt("Choose an option: ", 1, 7);

                switch (choice){
                    case 1: playMatch(config, input, registry);
                        break;
                    case 2: System.out.println("(Leaderboard coming next)");
                        break;
                    case 5: System.out.println("(History search coming next)");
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

        one.recordMatch(new MatchRecord(p2, match.getScoreOne(), match.getScoreTwo()));
        two.recordMatch(new MatchRecord(p1, match.getScoreTwo(), match.getScoreOne()));






    }


}


