package engine;

import adt.LinkedQueue;
import app.RuleConfig;
import model.Deck;
import model.Hand;
import model.MatchRecord;
import ui.InputHelper;
import model.Player;

import java.util.Random;

// Plays a full match between two players: rounds, alternating turn order
// running score, target adjustment and the final winner.
public class Match {
    private final RuleConfig config;
    private final ScoreCalculator calc;
    private final InputHelper input;
    private final Deck deck = new Deck();
    private final Random random = new Random();

    private final Player playerOne;
    private final Player playerTwo;
    private int scoreOne = 0;
    private int scoreTwo = 0;

    public Match(Player playerOne, Player playerTwo, RuleConfig config, InputHelper input) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.config = config;
        this.input = input;
        calc = new ScoreCalculator(config);

    }

    public void play(){
        int target = config.getInitialTarget();
        LinkedQueue<Player> turnOrder = new LinkedQueue<>();
        if(random.nextBoolean()){
            turnOrder.enqueue(playerOne);
            turnOrder.enqueue(playerTwo);
        }else{
            turnOrder.enqueue(playerTwo);
            turnOrder.enqueue(playerOne);
        }

        for(int round = 1; round <= config.getRoundsPerMatch(); round++){
            deck.reset();// Fresh shuffled deck for each round
            Player first = turnOrder.dequeue(); // take the first player off the front
            Player second = turnOrder.getFront(); // the other player is now at the front

            System.out.println("=== Round " + round + " | Target " + target +" "+ first.getName() + " goes first===");
            TurnResult firstResult = playTurn(first,target,0);
            TurnResult secondResult = playTurn(second,target,firstResult.getGuess());

            addScore(first,firstResult.getScore());
            addScore(second,secondResult.getScore());
            System.out.println(playerOne.getName() + ": " + scoreOne + " | " + playerTwo.getName() + ": " + scoreTwo);

            // Round winner: lower score wins the round
            if (firstResult.getScore() < secondResult.getScore()) {
                System.out.println(first.getName() + " wins the round");
            } else if (secondResult.getScore() < firstResult.getScore()) {
                System.out.println(second.getName() + " wins the round");
            } else {
                System.out.println("Round drawn");
            }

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
        System.out.println(playerOne.getName() + ": " + scoreOne + " | " + playerTwo.getName() + ": " + scoreTwo);
        if(scoreOne > scoreTwo){
            System.out.println(playerTwo.getName() + " WINS THE MATCH!!!");
        } else if (scoreOne < scoreTwo) {
            System.out.println(playerOne.getName() + " WINS THE MATCH!!!");
        } else{
            System.out.println("ITS A DRAW!!!");
        }

        playerOne.recordMatch(new MatchRecord(playerTwo.getName(), scoreOne,scoreTwo));
        playerTwo.recordMatch(new MatchRecord(playerOne.getName(), scoreTwo, scoreOne));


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
    private void addScore(Player player, int score){
        if(player == playerOne){
            scoreOne += score;
        }else{
            scoreTwo += score;
        }
    }

    // One players turn: moved here from payload pursuit and it now returns a TurnResult;
    private TurnResult playTurn(Player player, int target, int firstGuess){
        System.out.println("\n--- " + player.getName() +"'s turn (target " + target +") ---");

        if(!player.isBot()){
            System.out.printf("Payload Advisor: %d cards left, average value %.1f -> suggest about %d cards%n",
                    deck.cardsRemaining(), deck.averageCardValue(),
                    PayloadAdvisor.suggestCards(deck, target, config.getMaxGuess()));
        }
        int guess = player.chooseGuess(input, config, firstGuess);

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

        return new TurnResult(guess,finalTotal,score);

    }

    public int getScoreOne(){
        return scoreOne;
    }

    public int getScoreTwo(){
        return scoreTwo;
    }

}
