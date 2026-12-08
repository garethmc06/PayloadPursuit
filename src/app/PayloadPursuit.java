// Assigned Variant: A (student ID B01023520 ends in 0)
package app;

import engine.ScoreCalculator;
import model.Deck;
import model.Hand;
import ui.InputHelper;
import java.util.Random;


public class PayloadPursuit {
    public static void main(String[] args){

        //Set up rules, input, deck and scorer
        RuleConfig config = RuleConfig.variantA();
        InputHelper input = new InputHelper();
        Deck deck = new Deck();
        ScoreCalculator calc = new ScoreCalculator(config);
        int  target = config.getInitialTarget();
        Random random = new Random();

        //Welcome UI
        System.out.println("Welcome to Payload pursuit! (" + config.getVariantName() + ")");
        System.out.println("---Enter the 2 Competitor Names---");

        //Read Player names
        String p1 = input.readName("Player 1 name: ");
        String p2 = input.readName("Player 2 name: ");

        //While loop to ensure names are different
        while(p2.equalsIgnoreCase(p1)) {
            System.out.println("Names must be different");
            p2 = input.readName("Player 2 name: ");
        }




        //Randomly choose who goes first
        String first;
        String second;
        if(random.nextBoolean()){
            first = p1;
            second = p2;
        }else{
            first = p2;
            second = p1;
        }
        System.out.println(first + " goes first!");

        //Play both turns
        int firstScore = playTurn(first,deck,input,calc,config,target);
        int secondScore = playTurn(second,deck,input,calc,config,target);

        //Decide the round winner
        if(firstScore < secondScore){
            System.out.println(first + " has won the round!");
        }else if(firstScore > secondScore){
            System.out.println(second + " has won the round!");
        }else{
            System.out.println("Its a draw!");
        }



    }

    // Plays one players turn: Asks for a guess, deals the cards, shows the result, returns the score
    private static int playTurn(String name, Deck deck, InputHelper input, ScoreCalculator calc, RuleConfig config, int target){
        System.out.println("\n--- " + name +"'s turn (target " + target +") ---");
        int guess = input.readInt(name + ", how many cards? (1-" + config.getMaxGuess() + "): ", 1, config.getMaxGuess());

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

        return score;

    }

}