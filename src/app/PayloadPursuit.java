// Assigned Variant: A (student ID B01023520 ends in 0)
package app;

import engine.Simulation;
import model.MatchRecord;
import model.Player;
import service.Leaderboard;
import service.PlayerRegistry;
import ui.InputHelper;
import engine.Match;


public class PayloadPursuit {
    public static void main(String[] args) {

        //Set up rules and input
        RuleConfig config = RuleConfig.variantA();
        InputHelper input = new InputHelper();
        PlayerRegistry registry = new PlayerRegistry();
        Leaderboard leaderboard = new Leaderboard(registry);

        //Welcome UI
        System.out.println("Welcome to Payload pursuit! (" + config.getVariantName() + ")");

        boolean running = true;
        while (running) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Play Match");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Run a Simulation");
            System.out.println("4. Compare Two Players");
            System.out.println("5. Search Player History");
            System.out.println("6. List Players > X Wins");
            System.out.println("7. Exit");
            int choice = input.readInt("Choose an option: ", 1, 7);

            switch (choice) {
                case 1:
                    playMatch(config, input, registry);
                    break;
                case 2:
                    leaderboard.display();
                    break;
                case 3:
                    int n = input.readInt("How many matches to simulate? 1-100: ", 1, 100);
                    new Simulation(config, input, registry).run(n);
                    break;
                case 4:
                    comparePlayers(input, registry, leaderboard);
                    break;
                case 5:
                    searchHistory(input, registry);
                    break;
                case 6:
                    leaderboard.displayMoreThan(input.readInt("Show players with more than how many wins? ", 0, 1000));
                    break;
                case 7:
                    running = false;
                    break;
                default:
                    System.out.println("That option isn't available yet.");
                    break;
            }
        }
        System.out.println("Thanks for playing!");


    }

    // Plays a match: two people, or one person against a bot (Level 6). Match records the result itself.
    private static void playMatch(RuleConfig config, InputHelper input, PlayerRegistry registry) {
        int mode = input.readInt("1. Two players   2. Play against a bot\nChoose: ", 1, 2);

        String p1 = readHumanName(input, "Player 1 name: ");
        Player one = registry.getOrCreate(p1);
        Player two;

        if (mode == 2) {
            int botNumber = input.readInt("Which bot? (1-10): ", 1, 10);
            two = registry.getOrCreateBot("BotPlayer" + botNumber);
        } else {
            String p2 = readHumanName(input, "Player 2 name: ");
            while (p2.equalsIgnoreCase(p1)) {
                System.out.println("Names must be different.");
                p2 = readHumanName(input, "Player 2 name: ");
            }
            two = registry.getOrCreate(p2);
        }

        new Match(one, two, config, input).play();
    }

    // Reads a human player's name, rejecting names reserved for bots (BotPlayer1–10).
    // Prevents a human taking a bot's record, or a "human" bot pausing a simulation for keyboard input.
    private static String readHumanName(InputHelper input, String prompt) {
        String name = input.readName(prompt);
        while (name.toLowerCase().startsWith("botplayer")) {
            System.out.println("Names starting with 'BotPlayer' are reserved for bots.");
            name = input.readName(prompt);
        }
        return name;
    }

    private static void searchHistory(InputHelper input, PlayerRegistry registry) {
        String name = input.readName("Search Player Name: ");
        Player p = registry.findPlayer(name);
        if (p == null) {
            System.out.println("No player called " + name + " found. ");
            return;
        } else {
            System.out.println("\n=== Match history for " + p.getName() + " ===");
            System.out.println("Wins: " + p.getWins() + " | Matches played: " + p.getMatchesPlayed()
                    + " | Win %: " + String.format("%.1f", p.getWinPercentage()));
        }
        MatchRecord[] history = p.getHistory();
        if (history.length == 0) {
            System.out.println("No matches played yet.");
        } else {
            for (MatchRecord record : history) {
                System.out.println(record.toString());
            }
        }
    }

    private static void comparePlayers(InputHelper input, PlayerRegistry registry, Leaderboard leaderboard) {
        String firstName = input.readName("Player 1 name: ");
        Player first = registry.findPlayer(firstName);
        if (first == null) {
            System.out.println("No player called " + firstName + " found. ");
            return;
        }
        String secondName = input.readName("Player 2 name: ");
        Player second = registry.findPlayer(secondName);
        if (second == null) {
            System.out.println("No player called " + secondName + " found. ");
            return;
        }

        leaderboard.compare(first, second);

    }


}


