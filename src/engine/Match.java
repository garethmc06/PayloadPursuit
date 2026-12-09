package engine;

import adt.LinkedQueue;
import app.RuleConfig;
import model.Deck;
import model.Hand;
import ui.InputHelper;

import java.util.Random;

// Plays a full match between two players: rounds, alternating turn order
// running score, target adjustment and the final winner.
public class Match {
    private final RuleConfig config;
    private final ScoreCalculator calc;
    private final InputHelper input;
    private final Deck deck = new Deck();
    private final Random random = new Random();

    private final String playerOne;
    private final String playerTwo;
    private int scoreOne = 0;
    private int scoreTwo = 0;

    public Match(String playerOne, String playerTwo, RuleConfig config, InputHelper input) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.config = config;
        this.input = input;
        calc = new ScoreCalculator(config);

    }

    public void play(){
        int target = config.getInitialTarget();
        LinkedQueue<String> turnOrder = new LinkedQueue<>();
        if(random.nextBoolean()){
            turnOrder.enqueue(playerOne);
            turnOrder.enqueue(playerTwo);
        }else{
            turnOrder.enqueue(playerTwo);
            turnOrder.enqueue(playerOne);
        }

        for(int round = 1; round <= config.getRoundsPerMatch(); round++){
            deck.reset();// Fresh shuffled deck for each round
            String first = turnOrder.dequeue(); // take the first player off the front
            String second = turnOrder.getFront(); // the other player is now at the front

            System.out.println("=== Round " + round + " | Target " + target +" "+ first + " goes first===");
            TurnResult firstResult = playTurn(first,target);
            TurnResult secondResult = playTurn(second,target);

            addScore(first,firstResult.getScore());
            addScore(second,secondResult.getScore());
            System.out.println(playerOne + ": " + scoreOne + " | " + playerTwo + ": " + scoreTwo);


            int newTarget = adjustTarget(target,firstResult.getTotal(),secondResult.getTotal());

            if(newTarget != target) {
                if (newTarget > target) {
                    System.out.println("Both undershot: target " + target + " -> " + newTarget);
                } else {
                    System.out.println("Both overshot: target " + target + " -> " + newTarget);
                }
            }

            target = newTarget;
            turnOrder.enqueue(first);

        }

        System.out.println("=== Final Scores ===");
        System.out.println(playerOne + ": " + scoreOne + " | " + playerTwo + ": " + scoreTwo);
        if(scoreOne > scoreTwo){
            System.out.println(playerTwo + " WINS THE MATCH!!!");
        } else if (scoreOne < scoreTwo) {
            System.out.println(playerOne + " WINS THE MATCH!!!");
        } else{
            System.out.println("ITS A DRAW!!!");
        }


    }


    public int adjustTarget(int target, int totalOne, int totalTwo){
        if(totalOne < target && totalTwo < target){
            return target + config.getUndershootShift();
        }else if(totalOne > target && totalTwo > target){
            return target + config.getOvershootShift();
        }else{
            return target;
        }
    }

    // Adds the scores
    private void addScore(String name, int score){
        if(name.equals(playerOne)){
            scoreOne += score;
        }else{
            scoreTwo += score;
        }
    }

    // One players turn: moved here from payload pursuit and it now returns a TurnResult;
    private TurnResult playTurn(String name, int target){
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

        return new TurnResult(finalTotal,score);

    }

    public int getScoreOne(){
        return scoreOne;
    }

    public int getScoreTwo(){
        return scoreTwo;
    }

}
