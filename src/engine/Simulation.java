package engine;

import app.RuleConfig;
import model.Player;
import service.PlayerRegistry;
import ui.InputHelper;

import java.util.Random;


// Runs N bot vs bot matches between BotPlayer 1-10, results recorded like any other match
public class Simulation {
    private static final int BOT_COUNT = 10;

    private final RuleConfig config;
    private final InputHelper input;
    private final PlayerRegistry registry;
    private final Random random = new Random();

    public Simulation(RuleConfig config, InputHelper input, PlayerRegistry registry) {
        this.config = config;
        this.input = input;
        this.registry = registry;
    }

    public void run(int numberOfMatches){
        for(int m = 1; m <= numberOfMatches; m++){
            int a = 1 + random.nextInt(BOT_COUNT);  // gives 1-10;
            int b = 1 + random.nextInt(BOT_COUNT);
            while(b == a){                          // Stops a bot being matched against itself
                b= 1 + random.nextInt(BOT_COUNT);
            }
            Player botA = registry.getOrCreateBot("BotPlayer" + a);  // getOrCreateBot means BotPlayer3 is the same player every time its
                                                                            // picked, so wins build up and simulation is meaningful
            Player botB = registry.getOrCreateBot("BotPlayer" + b);

            System.out.println("\n##### Simulated match " + m + " of " + numberOfMatches + " #####");
            new Match(botA,botB,config,input).play();
        }
        System.out.println("\nSimulation complete: " + numberOfMatches + " matches played. Check the leaderboard!");
    }

}
