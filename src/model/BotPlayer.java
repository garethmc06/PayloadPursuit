package model;

import app.RuleConfig;
import ui.InputHelper;

import java.util.Random;


// A simulated player, follows the variant's simulation rules
public class BotPlayer extends Player {
    private final Random random = new Random();

    public BotPlayer(String name) {
        super(name);
    }

    @Override
    public int chooseGuess(InputHelper input, RuleConfig config, int firstGuess){
        int guess;

        if(firstGuess == 0){
            guess = random.nextInt(config.getSimMinGuess(), config.getSimMaxGuess() + 1);

        }else{
            guess = Math.min(firstGuess + config.getSimSecondOffset(), config.getMaxGuess());
        }

        System.out.println(getName() + " (bot) draws " + guess + " cards");
        return guess;


    }

    @Override
    public boolean isBot(){
        return true;
    }

}
