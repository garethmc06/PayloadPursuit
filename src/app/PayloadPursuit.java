// Assigned Variant: A (student ID B01023520 ends in 0)
package app;

import engine.ScoreCalculator;
import model.Deck;
import model.Hand;
import ui.InputHelper;


public class PayloadPursuit {
    public static void main(String[] args){

        //Set up rules, input, deck and scorer
        RuleConfig config = RuleConfig.variantA();
        InputHelper input = new InputHelper();
        Deck deck = new Deck();
        ScoreCalculator calc = new ScoreCalculator(config);
        int  target = config.getInitialTarget();

        //Welcome UI
        System.out.println("Welcome to Payload pursuit! (" + config.getVariantName() + ")");
        System.out.println("Your Target is: " + target);
        int guess = input.readInt("How many cards? (1-" + config.getMaxGuess() + "): ", 1, config.getMaxGuess());

        Hand hand = new Hand();

        //Draws a card from the top of the deck and adds it to hand
        for(int i = 0; i < guess; i++){
            hand.addCard(deck.draw());
        }


        int rawTotal = hand.getRawTotal();
        int finalTotal = calc.optimiseTotal(hand,target);
        int score = calc.score(finalTotal, target);

        // End Results
        System.out.println("Cards Held: " +  hand.toString());
        if(finalTotal != rawTotal){
            System.out.println("Ace reduced: " + rawTotal + " -> " + finalTotal);
        }
        System.out.println("Final Total: " + finalTotal);
        System.out.println("Final Score: " + score);


    }
}
